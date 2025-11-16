package com.ulytrapyyyuro.studenthelper;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // default fragment
        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new CGPAFragment()).commit();

        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selected = null;
                int id = item.getItemId();
                if (id == R.id.nav_cgpa) selected = new CGPAFragment();
                else if (id == R.id.nav_attendance) selected = new AttendanceFragment();
                else if (id == R.id.nav_percentage) selected = new PercentageFragment();
                else if (id == R.id.nav_unit) selected = new UnitFragment();

                if (selected != null) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, selected).commit();
                    return true;
                }
                return false;
            }
        });
    }
}
