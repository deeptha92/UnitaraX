package com.quantumsparkconver.unitaraxapp;

import android.content.SharedPreferences;

import androidx.core.content.res.ResourcesCompat;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * Home screen displaying welcome header and grid of unit conversion categories.
 */
public class HomeActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "UnitaraXPrefs";
    private static final String KEY_USERNAME = "username";

    private TextView textUsername;
    private TextView textGreetingTime;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        setupUsername();
        setupGreeting();
        setupRecyclerView();
        setupOptionsMenu();
    }

    private void setupUsername() {
        textUsername = findViewById(R.id.text_welcome);
        String savedName = prefs.getString(KEY_USERNAME, null);
        String name = TextUtils.isEmpty(savedName) ? getString(R.string.default_username) : savedName;
        prefs.edit().putString(KEY_USERNAME, name).apply();

        textUsername.setOnClickListener(v -> showEditNameDialog());
    }

    private void showEditNameDialog() {
        EditText input = new EditText(this);
        input.setHint(R.string.edit_name_hint);
        String currentName = prefs.getString(KEY_USERNAME, getString(R.string.default_username));
        input.setText(currentName);
        input.setTypeface(ResourcesCompat.getFont(this, R.font.poppins_regular));
        input.setSelectAllOnFocus(true);
        int padding = (int) (24 * getResources().getDisplayMetrics().density);
        input.setPadding(padding, padding, padding, padding);

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.edit_name)
                .setView(input)
                .setPositiveButton(android.R.string.ok, (dialog, which) -> {
                    String name = input.getText().toString().trim();
                    if (TextUtils.isEmpty(name)) {
                        name = getString(R.string.default_username);
                    }
                    prefs.edit().putString(KEY_USERNAME, name).apply();
                    setupGreeting();
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    private void setupGreeting() {
        // Time-based: Good morning / afternoon / evening
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        int greetingRes;
        if (hour < 12) greetingRes = R.string.greeting_morning;
        else if (hour < 17) greetingRes = R.string.greeting_afternoon;
        else greetingRes = R.string.greeting_evening;

        textGreetingTime = findViewById(R.id.text_greeting_time);
        textGreetingTime.setText(greetingRes);

        // Hello user with waving emoji
        String name = prefs.getString(KEY_USERNAME, getString(R.string.default_username));
        textUsername.setText(getString(R.string.greeting_hello, name));
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recycler_categories);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        int outerSpacing = (int) getResources().getDimension(R.dimen.grid_spacing_outer);
        int innerSpacing = (int) getResources().getDimension(R.dimen.grid_spacing_inner);
        recyclerView.addItemDecoration(new SpacingItemDecoration(outerSpacing, innerSpacing, 2));

        List<UnitCategory> categories = createDummyCategories();
        CategoryAdapter adapter = new CategoryAdapter(this, categories);
        recyclerView.setAdapter(adapter);
    }

    private List<UnitCategory> createDummyCategories() {
        List<UnitCategory> list = new ArrayList<>();
        list.add(new UnitCategory("Area", R.drawable.ic_area, CategoryKey.AREA));
        list.add(new UnitCategory("Energy", R.drawable.ic_energy, CategoryKey.ENERGY));
        list.add(new UnitCategory("Data", R.drawable.ic_data, CategoryKey.DATA));
        list.add(new UnitCategory("Mileage", R.drawable.ic_mileage, CategoryKey.MILEAGE));
        list.add(new UnitCategory("Length", R.drawable.ic_length, CategoryKey.LENGTH));
        list.add(new UnitCategory("Power", R.drawable.ic_power, CategoryKey.POWER));
        list.add(new UnitCategory("Pressure", R.drawable.ic_pressure, CategoryKey.PRESSURE));
        list.add(new UnitCategory("Speed", R.drawable.ic_speed, CategoryKey.SPEED));
        list.add(new UnitCategory("Temperature", R.drawable.ic_temperature, CategoryKey.TEMPERATURE));
        list.add(new UnitCategory("Time", R.drawable.ic_time, CategoryKey.TIME));
        list.add(new UnitCategory("Volume", R.drawable.ic_volume, CategoryKey.VOLUME));
        list.add(new UnitCategory("Weight", R.drawable.ic_weight, CategoryKey.WEIGHT));
        return list;
    }

    private void setupOptionsMenu() {
        findViewById(R.id.btn_options).setOnClickListener(v -> showOptionsSheet());
    }

    private void showOptionsSheet() {
        BottomSheetDialog dialog = new BottomSheetDialog(this);
        View sheet = LayoutInflater.from(this).inflate(R.layout.layout_options_menu, null);
        dialog.setContentView(sheet);

        sheet.findViewById(R.id.option_settings).setOnClickListener(v -> {
            dialog.dismiss();
            showEditNameDialog();
        });
        sheet.findViewById(R.id.option_help).setOnClickListener(v -> {
            dialog.dismiss();
            showContentDialog(R.string.help_title, R.string.help_message);
        });
        sheet.findViewById(R.id.option_about).setOnClickListener(v -> {
            dialog.dismiss();
            showContentDialog(R.string.about_title, R.string.about_message);
        });
        sheet.findViewById(R.id.option_privacy).setOnClickListener(v -> {
            dialog.dismiss();
            showContentDialog(R.string.privacy_title, R.string.privacy_message);
        });
        sheet.findViewById(R.id.option_terms).setOnClickListener(v -> {
            dialog.dismiss();
            showContentDialog(R.string.terms_title, R.string.terms_message);
        });

        dialog.show();
    }

    private void showContentDialog(int titleResId, int messageResId) {
        View content = LayoutInflater.from(this).inflate(R.layout.dialog_content, null);
        ((TextView) content.findViewById(R.id.dialog_title)).setText(titleResId);
        ((TextView) content.findViewById(R.id.dialog_message)).setText(messageResId);

        new MaterialAlertDialogBuilder(this)
                .setView(content)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
