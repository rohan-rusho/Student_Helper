package com.ulytrapyyyuro.studenthelper;
import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class PercentageFragment extends Fragment {
    EditText inputTotalMarks, inputObtainedMarks;
    TextView textPercentageResult, textPercentageInfo;
    Button btnCalculatePercentage, btnResetPercentage, btnCopyPercentage, btnSharePercentage;

    public PercentageFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_percentage, container, false);
        inputTotalMarks = root.findViewById(R.id.inputTotalMarks);
        inputObtainedMarks = root.findViewById(R.id.inputObtainedMarks);
        textPercentageResult = root.findViewById(R.id.textPercentageResult);
        textPercentageInfo = root.findViewById(R.id.textPercentageInfo);
        btnCalculatePercentage = root.findViewById(R.id.btnCalculatePercentage);
        btnResetPercentage = root.findViewById(R.id.btnResetPercentage);
        btnCopyPercentage = root.findViewById(R.id.btnCopyPercentage);
        btnSharePercentage = root.findViewById(R.id.btnSharePercentage);

        btnCalculatePercentage.setOnClickListener(v -> calculate());
        btnResetPercentage.setOnClickListener(v -> reset());
        btnCopyPercentage.setOnClickListener(v -> copy());
        btnSharePercentage.setOnClickListener(v -> share());
        return root;
    }

    private void calculate() {
        String tot = inputTotalMarks.getText().toString().trim();
        String ob = inputObtainedMarks.getText().toString().trim();
        if (tot.isEmpty() || ob.isEmpty()) { Toast.makeText(getContext(),"Enter inputs",Toast.LENGTH_SHORT).show(); return; }
        try {
            double total = Double.parseDouble(tot);
            double obtained = Double.parseDouble(ob);
            if (total <= 0) { Toast.makeText(getContext(),"Total must be > 0",Toast.LENGTH_SHORT).show(); return; }
            double percent = (obtained / total) * 100.0;
            textPercentageResult.setText(String.format("Percentage: %.2f%%", percent));
            String grade = "";
            if (percent >= 90) grade = "A+";
            else if (percent >= 80) grade = "A";
            else if (percent >= 70) grade = "B";
            else if (percent >= 60) grade = "C";
            else grade = "F";
            textPercentageInfo.setText("Estimated grade: " + grade);
            btnCopyPercentage.setVisibility(View.VISIBLE);
            btnSharePercentage.setVisibility(View.VISIBLE);
        } catch (Exception e) { Toast.makeText(getContext(),"Invalid input",Toast.LENGTH_SHORT).show(); }
    }

    private void reset() {
        inputTotalMarks.setText("");
        inputObtainedMarks.setText("");
        textPercentageResult.setText("Percentage: --");
        textPercentageInfo.setText("");
        btnCopyPercentage.setVisibility(View.GONE);
        btnSharePercentage.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("percentage", textPercentageResult.getText().toString()));
        Toast.makeText(getContext(),"Copied",Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, textPercentageResult.getText().toString()+"\n"+textPercentageInfo.getText().toString());
        startActivity(Intent.createChooser(i,"Share"));
    }
}
