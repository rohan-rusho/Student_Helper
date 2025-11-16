package com.ulytrapyyyuro.studenthelper;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class AttendanceFragment extends Fragment {
    EditText inputTotalClasses, inputAttended;
    TextView textAttendanceResult, textAttendanceInfo;
    Button btnCalculateAttendance, btnResetAttendance, btnCopyAttendance, btnShareAttendance;

    public AttendanceFragment() {}

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_attendance, container, false);
        inputTotalClasses = root.findViewById(R.id.inputTotalClasses);
        inputAttended = root.findViewById(R.id.inputAttended);
        textAttendanceResult = root.findViewById(R.id.textAttendanceResult);
        textAttendanceInfo = root.findViewById(R.id.textAttendanceInfo);
        btnCalculateAttendance = root.findViewById(R.id.btnCalculateAttendance);
        btnResetAttendance = root.findViewById(R.id.btnResetAttendance);
        btnCopyAttendance = root.findViewById(R.id.btnCopyAttendance);
        btnShareAttendance = root.findViewById(R.id.btnShareAttendance);

        btnCalculateAttendance.setOnClickListener(v -> calculate());
        btnResetAttendance.setOnClickListener(v -> reset());
        btnCopyAttendance.setOnClickListener(v -> copy());
        btnShareAttendance.setOnClickListener(v -> share());
        return root;
    }

    private void calculate() {
        String tot = inputTotalClasses.getText().toString().trim();
        String att = inputAttended.getText().toString().trim();
        if (tot.isEmpty() || att.isEmpty()) { Toast.makeText(getContext(),"Enter inputs",Toast.LENGTH_SHORT).show(); return; }
        try {
            double total = Double.parseDouble(tot);
            double attended = Double.parseDouble(att);
            if (total <= 0) { Toast.makeText(getContext(),"Total must be > 0",Toast.LENGTH_SHORT).show(); return; }
            double percent = (attended / total) * 100.0;
            textAttendanceResult.setText(String.format("Attendance: %.2f%%", percent));
            // classes needed to reach 75% (example threshold)
            double needed = 0;
            double threshold = 75.0;
            if (percent < threshold) {
                // Solve for x: (attended + x)/(total + x) *100 = threshold
                needed = Math.ceil(((threshold/100.0)*total - attended) / (1 - threshold/100.0));
                if (needed < 0) needed = 0;
                textAttendanceInfo.setText(String.format("Classes needed to reach %.0f%%: %.0f", threshold, needed));
            } else {
                textAttendanceInfo.setText("You have reached the threshold.");
            }
            btnCopyAttendance.setVisibility(View.VISIBLE);
            btnShareAttendance.setVisibility(View.VISIBLE);
        } catch (Exception e) { Toast.makeText(getContext(),"Invalid input",Toast.LENGTH_SHORT).show(); }
    }

    private void reset() {
        inputTotalClasses.setText("");
        inputAttended.setText("");
        textAttendanceResult.setText("Attendance: --");
        textAttendanceInfo.setText("");
        btnCopyAttendance.setVisibility(View.GONE);
        btnShareAttendance.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("attendance", textAttendanceResult.getText().toString()));
        Toast.makeText(getContext(),"Copied",Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, textAttendanceResult.getText().toString()+"\n"+textAttendanceInfo.getText().toString());
        startActivity(Intent.createChooser(i,"Share"));
    }
}
