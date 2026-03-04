package com.quantumsparkconver.unitaraxapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Splash screen with teal/coral theme and animations.
 * Displays briefly before launching HomeActivity.
 */
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION_MS = 2500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View content = findViewById(R.id.splash_content);
        View logoContainer = findViewById(R.id.splash_logo_container);
        View title = findViewById(R.id.splash_title);
        View tagline = findViewById(R.id.splash_tagline);
        View loading = findViewById(R.id.splash_loading);
        View circleTeal = findViewById(R.id.splash_circle_teal);
        View circleCoral = findViewById(R.id.splash_circle_coral);
        View circleSmall = findViewById(R.id.splash_circle_small);

        // Start with elements invisible
        content.setAlpha(0f);
        logoContainer.setScaleX(0.5f);
        logoContainer.setScaleY(0.5f);
        logoContainer.setAlpha(0f);
        title.setAlpha(0f);
        title.setTranslationY(40f);
        tagline.setAlpha(0f);
        tagline.setTranslationY(30f);
        loading.setAlpha(0f);

        // Content fade-in
        content.animate()
                .alpha(1f)
                .setDuration(400)
                .setStartDelay(100)
                .start();

        // Logo scale-in with overshoot
        logoContainer.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(700)
                .setStartDelay(200)
                .setInterpolator(new OvershootInterpolator(1.2f))
                .start();

        // Title slide up + fade
        title.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(600)
                .setStartDelay(500)
                .start();

        // Tagline slide up + fade
        tagline.animate()
                .translationY(0f)
                .alpha(0.95f)
                .setDuration(600)
                .setStartDelay(650)
                .start();

        // Loading dots fade in
        loading.animate()
                .alpha(1f)
                .setDuration(400)
                .setStartDelay(900)
                .start();

        // Bouncing dots animation
        startDotAnimation(loading);

        // Floating circles - gentle float animation
        startCircleFloatAnimation(circleTeal, 1500, 0);
        startCircleFloatAnimation(circleCoral, 1800, 100);
        startCircleFloatAnimation(circleSmall, 1600, 50);

        // Navigate to HomeActivity after delay
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, HomeActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, SPLASH_DURATION_MS);
    }

    private void startDotAnimation(View loadingContainer) {
        View dot1 = loadingContainer.findViewById(R.id.dot1);
        View dot2 = loadingContainer.findViewById(R.id.dot2);
        View dot3 = loadingContainer.findViewById(R.id.dot3);

        Animation pulse = AnimationUtils.loadAnimation(this, R.anim.splash_pulse);
        pulse.setRepeatCount(Animation.INFINITE);
        pulse.setRepeatMode(Animation.REVERSE);

        pulse.setStartOffset(0);
        dot1.startAnimation(pulse);

        Animation pulse2 = AnimationUtils.loadAnimation(this, R.anim.splash_pulse);
        pulse2.setRepeatCount(Animation.INFINITE);
        pulse2.setRepeatMode(Animation.REVERSE);
        pulse2.setStartOffset(150);
        dot2.startAnimation(pulse2);

        Animation pulse3 = AnimationUtils.loadAnimation(this, R.anim.splash_pulse);
        pulse3.setRepeatCount(Animation.INFINITE);
        pulse3.setRepeatMode(Animation.REVERSE);
        pulse3.setStartOffset(300);
        dot3.startAnimation(pulse3);
    }

    private void startCircleFloatAnimation(View circle, int duration, int startDelay) {
        if (isFinishing()) return;
        circle.postDelayed(() -> {
            if (isFinishing() || circle.getParent() == null) return;
            circle.animate()
                    .translationY(-20f)
                    .setDuration(duration / 2)
                    .setInterpolator(new AccelerateDecelerateInterpolator())
                    .withEndAction(() -> {
                        if (isFinishing() || circle.getParent() == null) return;
                        circle.animate()
                                .translationY(0f)
                                .setDuration(duration / 2)
                                .setInterpolator(new AccelerateDecelerateInterpolator())
                                .start();
                    })
                    .start();
        }, startDelay);
    }
}
