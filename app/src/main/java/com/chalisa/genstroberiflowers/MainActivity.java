package com.chalisa.genstroberiflowers;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnSunflower, btnViolet, btnLily, btnAmarylis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSunflower = findViewById(R.id.btnSunflower);
        btnLily = findViewById(R.id.btnLily);
        btnViolet = findViewById(R.id.btnViolet);
        btnAmarylis = findViewById(R.id.btnAmarylis);

    }
    public void goToAmarylis(View v) {
        Intent goToAmarylis = new Intent(this, AnindyaActivity.class);
        startActivity(goToAmarylis);
        finish();
    }
    public void goToSunflower(View v) {
        Intent goToSunflower = new Intent(this, ChalisaActivity.class);
        startActivity(goToSunflower);
        finish();
    }
    public void goToLily(View v) {
        Intent goToLily = new Intent(this, MahiraActivity.class);
        startActivity(goToLily);
        finish();
    }
    public void goToViolet(View v) {
        Intent goToViolet = new Intent(this, KeishaActivity.class);
        startActivity(goToViolet);
        finish();
    }
}