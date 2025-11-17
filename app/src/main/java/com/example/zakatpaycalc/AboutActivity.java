package com.example.zakatpaycalc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.Menu;
import android.view.MenuItem;


import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.Calendar;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // TOP BAR
        MaterialToolbar toolbar = findViewById(R.id.topAppBarAbout);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setTitle("About");
        toolbar.setNavigationOnClickListener(v -> finish());

        // REFERENCES
        TextView tvName = findViewById(R.id.tvName);
        TextView tvId = findViewById(R.id.tvId);
        TextView tvClass = findViewById(R.id.tvClass);
        TextView tvGroup = findViewById(R.id.tvGroup);
        TextView tvCopyright = findViewById(R.id.tvCopyright);
        ImageView ivGithub = findViewById(R.id.ivGithub);
        Button btnVisitUs = findViewById(R.id.btnVisitUs);

        // SET TEXT
        tvName.setText(getString(R.string.developer_name));
        tvId.setText(getString(R.string.developer_id));
        tvClass.setText(getString(R.string.developer_class));
        tvGroup.setText("RCDCS2405B");

        // AUTO YEAR COPYRIGHT (Matches EXACT string you wrote)
        int year = Calendar.getInstance().get(Calendar.YEAR);
        String copy = "Copyright © " + year
                + " Izzany. All rights reserved.";
        tvCopyright.setText(copy);

        // GITHUB URL
        String githubUrl = getString(R.string.github_url);

        // ACTIONS
        ivGithub.setOnClickListener(v -> openGithub(githubUrl));
        btnVisitUs.setOnClickListener(v -> openGithub(githubUrl));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        // Handle Share button click
        if (id == R.id.action_share) {
            String appUrl = "https://play.google.com/store/apps/details?id=" + getPackageName();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Try this ZakatPay Calculator! " + appUrl);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }

        // Handle back arrow
        if (id == android.R.id.home) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    private void openGithub(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
