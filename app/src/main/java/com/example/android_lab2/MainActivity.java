package com.example.android_lab2;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    static final String PREFS_NAME = "settings";
    static final String KEY_LANGUAGE = "language";
    static final String KEY_TEXT_SIZE = "text_size";

    SharedPreferences prefs;
    TextView tvContent;
    RadioGroup rgLanguage, rgSize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedLang = prefs.getString(KEY_LANGUAGE, "en");
        String savedSize = prefs.getString(KEY_TEXT_SIZE, "medium");

        setAppLanguage(savedLang);
        setContentView(R.layout.activity_main);

        tvContent = findViewById(R.id.tvContent);
        rgLanguage = findViewById(R.id.rgLanguage);
        rgSize = findViewById(R.id.rgSize);

        applyTextSize(savedSize);

        if (savedLang.equals("ar")) {
            rgLanguage.check(R.id.rbArabic);
        } else {
            rgLanguage.check(R.id.rbEnglish);
        }

        if (savedSize.equals("small")) {
            rgSize.check(R.id.rbSmall);
        } else if (savedSize.equals("large")) {
            rgSize.check(R.id.rbLarge);
        } else {
            rgSize.check(R.id.rbMedium);
        }

        rgLanguage.setOnCheckedChangeListener((group, checkedId) -> {
            String newLang = (checkedId == R.id.rbArabic) ? "ar" : "en";
            prefs.edit().putString(KEY_LANGUAGE, newLang).apply();
            recreate();
        });

        rgSize.setOnCheckedChangeListener((group, checkedId) -> {
            String newSize;
            if (checkedId == R.id.rbSmall) {
                newSize = "small";
            } else if (checkedId == R.id.rbLarge) {
                newSize = "large";
            } else {
                newSize = "medium";
            }
            prefs.edit().putString(KEY_TEXT_SIZE, newSize).apply();
            applyTextSize(newSize);
        });
    }

    private void setAppLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }

    private void applyTextSize(String size) {
        float sp;
        if (size.equals("small")) {
            sp = 14;
        } else if (size.equals("large")) {
            sp = 24;
        } else {
            sp = 18;
        }
        tvContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
    }
}