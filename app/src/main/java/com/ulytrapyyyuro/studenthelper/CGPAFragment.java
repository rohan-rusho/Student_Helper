package com.ulytrapyyyuro.studenthelper;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

public class CGPAFragment extends Fragment {
    EditText inputNumSubjects, inputGrades;
    TextView textCGPAResult, textCGPAInfo;
    Button btnCalculateCGPA, btnResetCGPA, btnCopyCGPA, btnShareCGPA;

    public CGPAFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_cgpa, container, false);
        inputNumSubjects = root.findViewById(R.id.inputNumSubjects);
        inputGrades = root.findViewById(R.id.inputGrades);
        textCGPAResult = root.findViewById(R.id.textCGPAResult);
        textCGPAInfo = root.findViewById(R.id.textCGPAInfo);
        btnCalculateCGPA = root.findViewById(R.id.btnCalculateCGPA);
        btnResetCGPA = root.findViewById(R.id.btnResetCGPA);
        btnCopyCGPA = root.findViewById(R.id.btnCopyCGPA);
        btnShareCGPA = root.findViewById(R.id.btnShareCGPA);

        btnCalculateCGPA.setOnClickListener(v -> calculate());
        btnResetCGPA.setOnClickListener(v -> reset());
        btnCopyCGPA.setOnClickListener(v -> copy());
        btnShareCGPA.setOnClickListener(v -> share());

        return root;
    }

    private void calculate() {
        String nStr = inputNumSubjects.getText().toString().trim();
        String gradesStr = inputGrades.getText().toString().trim();
        if (nStr.isEmpty() || gradesStr.isEmpty()) { Toast.makeText(getContext(), "Enter inputs", Toast.LENGTH_SHORT).show(); return; }

        try {
            int n = Integer.parseInt(nStr);
            String[] parts = gradesStr.split(",");
            double sum = 0;
            int count = 0;
            for (String p : parts) {
                p = p.trim();
                if (p.length()==0) continue;
                double gp = Double.parseDouble(p);
                sum += gp;
                count++;
            }
            if (count==0) { Toast.makeText(getContext(),"No grades found",Toast.LENGTH_SHORT).show(); return; }
            double cgpa = sum / count;
            textCGPAResult.setText(String.format("CGPA: %.2f", cgpa));
            textCGPAInfo.setText(String.format("Subjects counted: %d (expected %d)", count, n));
            btnCopyCGPA.setVisibility(View.VISIBLE);
            btnShareCGPA.setVisibility(View.VISIBLE);

        } catch (Exception e) {
            Toast.makeText(getContext(), "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        inputNumSubjects.setText("");
        inputGrades.setText("");
        textCGPAResult.setText("CGPA: --");
        textCGPAInfo.setText("");
        btnCopyCGPA.setVisibility(View.GONE);
        btnShareCGPA.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("cgpa", textCGPAResult.getText().toString()));
        Toast.makeText(getContext(),"Copied",Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, textCGPAResult.getText().toString() + "\n" + textCGPAInfo.getText().toString());
        startActivity(Intent.createChooser(i,"Share via"));
    }
}
