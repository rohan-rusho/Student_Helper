package com.ulytrapyyyuro.studenthelper;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class UnitFragment extends Fragment {
    EditText inputUnitValue;
    Spinner spinnerFromUnit, spinnerToUnit;
    TextView textUnitResult, textUnitInfo;
    Button btnCalculateUnit, btnResetUnit, btnCopyUnit, btnShareUnit;

    public UnitFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_unit, container, false);
        inputUnitValue = root.findViewById(R.id.inputUnitValue);
        spinnerFromUnit = root.findViewById(R.id.spinnerFromUnit);
        spinnerToUnit = root.findViewById(R.id.spinnerToUnit);
        textUnitResult = root.findViewById(R.id.textUnitResult);
        textUnitInfo = root.findViewById(R.id.textUnitInfo);
        btnCalculateUnit = root.findViewById(R.id.btnCalculateUnit);
        btnResetUnit = root.findViewById(R.id.btnResetUnit);
        btnCopyUnit = root.findViewById(R.id.btnCopyUnit);
        btnShareUnit = root.findViewById(R.id.btnShareUnit);

        btnCalculateUnit.setOnClickListener(v -> calculate());
        btnResetUnit.setOnClickListener(v -> reset());
        btnCopyUnit.setOnClickListener(v -> copy());
        btnShareUnit.setOnClickListener(v -> share());
        return root;
    }

    private void calculate() {
        String s = inputUnitValue.getText().toString().trim();
        if (s.isEmpty()) { Toast.makeText(getContext(),"Enter value",Toast.LENGTH_SHORT).show(); return; }
        try {
            double v = Double.parseDouble(s);
            int from = spinnerFromUnit.getSelectedItemPosition();
            int to = spinnerToUnit.getSelectedItemPosition();
            double meters = toMeters(v, from);
            double out = fromMeters(meters, to);
            String unitTo = spinnerToUnit.getSelectedItem().toString();
            textUnitResult.setText(String.format("Result: %.6f %s", out, unitTo));
            textUnitInfo.setText(String.format("Intermediate: %.6f m", meters));
            btnCopyUnit.setVisibility(View.VISIBLE);
            btnShareUnit.setVisibility(View.VISIBLE);
        } catch (Exception e) { Toast.makeText(getContext(),"Invalid input",Toast.LENGTH_SHORT).show(); }
    }

    private double toMeters(double value, int idx) {
        // 0 m, 1 km, 2 cm
        switch (idx) {
            case 0: return value;
            case 1: return value * 1000.0;
            case 2: return value / 100.0;
        }
        return value;
    }

    private double fromMeters(double m, int idx) {
        switch (idx) {
            case 0: return m;
            case 1: return m / 1000.0;
            case 2: return m * 100.0;
        }
        return m;
    }

    private void reset() {
        inputUnitValue.setText("");
        spinnerFromUnit.setSelection(0);
        spinnerToUnit.setSelection(0);
        textUnitResult.setText("Result: --");
        textUnitInfo.setText("");
        btnCopyUnit.setVisibility(View.GONE);
        btnShareUnit.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("unit", textUnitResult.getText().toString()));
        Toast.makeText(getContext(),"Copied",Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, textUnitResult.getText().toString()+"\n"+textUnitInfo.getText().toString());
        startActivity(Intent.createChooser(i,"Share"));
    }
}
