package com.example.zakatpaycalc;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.*;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.textfield.TextInputLayout;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private TextInputLayout layoutWeight, layoutValue;
    private EditText etWeight, etValue;
    private RadioGroup rgType;
    private Button btnCalculate, btnReset;
    private View cardResult;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private MaterialToolbar topAppBar;

    private final double KEEP_THRESHOLD = 85.0;
    private final double WEAR_THRESHOLD = 200.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // INPUT FIELDS
        layoutWeight = findViewById(R.id.layoutWeight);
        layoutValue = findViewById(R.id.layoutValue);
        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);

        rgType = findViewById(R.id.rgType);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);

        cardResult = findViewById(R.id.cardResult);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        // NAVIGATION DRAWER
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        topAppBar = findViewById(R.id.topAppBar);

        setSupportActionBar(topAppBar);

        // HAMBURGER MENU
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                topAppBar,
                R.string.app_name,
                R.string.app_name
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.bringToFront();
        navigationView.setNavigationItemSelectedListener(this);

        // BUTTON ACTIONS
        btnCalculate.setOnClickListener(v -> calculateZakat());
        btnReset.setOnClickListener(v -> resetForm());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_share) {
            shareApp();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void shareApp() {
        String appUrl = "https://play.google.com/store/apps/details?id=" + getPackageName();

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name));
        intent.putExtra(Intent.EXTRA_TEXT, "Try this ZakatPay Calculator! " + appUrl);

        startActivity(Intent.createChooser(intent, "Share app via"));
    }

    private void calculateZakat() {
        layoutWeight.setError(null);
        layoutValue.setError(null);

        String weightText = etWeight.getText().toString().trim();
        String valueText = etValue.getText().toString().trim();

        boolean hasError = false;

        if (weightText.isEmpty()) {
            layoutWeight.setError(getString(R.string.error_required));
            hasError = true;
        }
        if (valueText.isEmpty()) {
            layoutValue.setError(getString(R.string.error_required));
            hasError = true;
        }

        if (hasError) return;

        double weight = Double.parseDouble(weightText);
        double perGram = Double.parseDouble(valueText);

        boolean isKeep = rgType.getCheckedRadioButtonId() == R.id.rbKeep;
        double threshold = isKeep ? KEEP_THRESHOLD : WEAR_THRESHOLD;

        double totalValue = weight * perGram;
        double taxableWeight = Math.max(0, weight - threshold);
        double payableValue = taxableWeight * perGram;
        double totalZakat = payableValue * 0.025;

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("ms", "MY"));

        tvTotalValue.setText(getString(R.string.result_total_value) + " " + nf.format(totalValue));
        tvPayableValue.setText(getString(R.string.result_payable_value) + " " + nf.format(payableValue));
        tvTotalZakat.setText(getString(R.string.result_total_zakat) + " " + nf.format(totalZakat));

        cardResult.setVisibility(View.VISIBLE);
    }

    private void resetForm() {
        etWeight.setText("");
        etValue.setText("");
        rgType.check(R.id.rbKeep);
        layoutWeight.setError(null);
        layoutValue.setError(null);
        cardResult.setVisibility(View.GONE);
        Toast.makeText(this, "Form reset", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_about) {
            startActivity(new Intent(this, AboutActivity.class));
        }
        else if (id == R.id.menu_instructions) {
            startActivity(new Intent(this, InstructionsActivity.class));
        }

        drawerLayout.closeDrawers();
        return true;
    }
}
