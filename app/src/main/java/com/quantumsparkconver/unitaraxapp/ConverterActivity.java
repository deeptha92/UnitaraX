package com.quantumsparkconver.unitaraxapp;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

/**
 * Reusable converter screen. Dynamically configures units and logic per category.
 */
public class ConverterActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY_KEY = "CATEGORY_KEY";

    private String categoryKey;
    private ConversionType conversionType;
    private List<UnitItem> units;

    private TextInputEditText inputValue;
    private Spinner spinnerFrom;
    private Spinner spinnerTo;
    private TextView textResult;
    private TextView noteText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_converter);

        categoryKey = getIntent().getStringExtra(EXTRA_CATEGORY_KEY);
        if (categoryKey == null) categoryKey = CategoryKey.LENGTH;

        conversionType = CategoryRegistry.getConversionType(categoryKey);
        units = CategoryRegistry.getUnits(categoryKey);

        String title = CategoryRegistry.getTitle(categoryKey) + " Converter";
        ((TextView) findViewById(R.id.toolbar_title)).setText(title);

        inputValue = findViewById(R.id.input_value);
        spinnerFrom = findViewById(R.id.spinner_from);
        spinnerTo = findViewById(R.id.spinner_to);
        textResult = findViewById(R.id.text_result);
        noteText = findViewById(R.id.note_text);

        setupNote();
        setupSpinners();
        setupInputListener();
        setupButtons();
        performConversion();
    }

    private void setupNote() {
        if (categoryKey.equals(CategoryKey.TEMPERATURE)) {
            noteText.setText(R.string.note_temperature);
            noteText.setVisibility(View.VISIBLE);
        } else if (categoryKey.equals(CategoryKey.MILEAGE)) {
            noteText.setText(R.string.note_fuel);
            noteText.setVisibility(View.VISIBLE);
        } else {
            noteText.setVisibility(View.GONE);
        }
    }

    private void setupSpinners() {
        ArrayAdapter<UnitItem> adapter = new ArrayAdapter<>(this,
                R.layout.spinner_item_unit, android.R.id.text1, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);
        spinnerFrom.setSelection(0);
        spinnerTo.setSelection(units.size() > 1 ? 1 : 0);

        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                performConversion();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };
        spinnerFrom.setOnItemSelectedListener(listener);
        spinnerTo.setOnItemSelectedListener(listener);
    }

    private void setupInputListener() {
        inputValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                performConversion();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupButtons() {
        findViewById(R.id.btn_swap).setOnClickListener(v -> swapUnits());
        findViewById(R.id.btn_copy).setOnClickListener(v -> copyResult());
        findViewById(R.id.btn_clear).setOnClickListener(v -> clearAll());
    }

    private void swapUnits() {
        int from = spinnerFrom.getSelectedItemPosition();
        int to = spinnerTo.getSelectedItemPosition();
        spinnerFrom.setSelection(to);
        spinnerTo.setSelection(from);
    }

    private void copyResult() {
        String result = textResult.getText().toString();
        if (result.equals("—")) return;
        ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText("result", result));
            Toast.makeText(this, R.string.result_copied, Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        inputValue.setText("");
        performConversion();
    }

    private void performConversion() {
        String inputStr = inputValue.getText() != null ? inputValue.getText().toString() : "";
        double input = FormatUtils.parseDouble(inputStr);

        if (Double.isNaN(input)) {
            textResult.setText("—");
            return;
        }

        UnitItem fromUnit = units.get(spinnerFrom.getSelectedItemPosition());
        UnitItem toUnit = units.get(spinnerTo.getSelectedItemPosition());

        double result;
        switch (conversionType) {
            case LINEAR:
                result = ConverterEngine.convertLinear(input, fromUnit.getToBaseFactor(), toUnit.getToBaseFactor());
                break;
            case TEMP:
                result = TemperatureConverter.convert(input, fromUnit.getSymbol(), toUnit.getSymbol());
                break;
            case FUEL:
                result = FuelEconomyConverter.convert(input, fromUnit.getSymbol(), toUnit.getSymbol());
                break;
            default:
                result = Double.NaN;
        }

        String formatted = FormatUtils.formatResult(result);
        if (!formatted.equals("—")) {
            formatted = FormatUtils.formatWithSymbol(result, toUnit.getSymbol());
        }
        textResult.setText(formatted);
    }
}
