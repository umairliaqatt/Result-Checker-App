package com.umair.resultchecker;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MainActivity extends Activity {

    static class Student {
        int roll; String name; String father; String program;
        int[][] marks; // [semester][subject]
        Student(int r, String n, String f) { roll = r; name = n; father = f; program = "BS Computer Science (Data Science)"; }
    }

    static final String[] SUBJECTS = {"Programming Fundamentals", "Data Structures", "Database Systems",
            "Operating Systems", "Computer Networks", "Statistics"};
    static final String[] SEMESTERS = {"Semester 1", "Semester 2", "Semester 3", "Semester 4",
            "Semester 5", "Semester 6", "Semester 7", "Semester 8"};

    final List<Student> students = new ArrayList<>();
    Spinner rollSpinner, semSpinner;
    LinearLayout resultBox, toppersBox;
    TextView tabResult, tabToppers, tabAbout;
    LinearLayout pageResult, pageToppers, pageAbout;

    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius));
        return d;
    }

    TextView tv(String text, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(text); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    void makeData() {
        String[] names = {"Muhammad Umair Liaqat","Ali Hassan","Fatima Noor","Ahmed Raza","Ayesha Khan",
            "Usman Tariq","Hira Shahid","Bilal Ahmed","Maryam Aslam","Hamza Iqbal",
            "Zainab Tariq","Omar Farooq","Iqra Bibi","Shahzaib Ali","Mahnoor Fatima",
            "Talha Mehmood","Areeba Khan","Danish Ali","Sana Javed","Waqas Ahmad",
            "Noor ul Ain","Arslan Haider","Rabia Saeed","Fahad Mustafa","Laiba Noor",
            "Hassan Raza","Amna Tariq","Shayan Ali","Eman Fatima","Kashif Mehmood"};
        String[] fathers = {"Muhammad Liaqat","Hassan Din","Noor Muhammad","Raza Ahmad","Imran Khan",
            "Tariq Mehmood","Shahid Iqbal","Ahmed Din","Aslam Pervez","Iqbal Hussain",
            "Tariq Aziz","Farooq Ahmad","Muhammad Ramzan","Ali Nawaz","Fatima Bibi",
            "Mehmood Ahmad","Khan Muhammad","Ali Raza","Javed Iqbal","Ahmad Yar",
            "Muhammad Sharif","Haider Ali","Saeed Ahmad","Mustafa Kamal","Noor Din",
            "Raza Hussain","Tariq Javed","Ali Hassan","Fatima Zahra","Mehmood Khan"};
        Random rnd = new Random(4662);
        for (int i = 0; i < names.length; i++) {
            Student s = new Student(i + 1, names[i], fathers[i]);
            s.marks = new int[8][6];
            int ability = 55 + rnd.nextInt(42);
            for (int sem = 0; sem < 8; sem++)
                for (int sub = 0; sub < 6; sub++) {
                    int m = ability + rnd.nextInt(21) - 10 + (sem > 4 ? 3 : 0);
                    s.marks[sem][sub] = Math.max(28, Math.min(99, m));
                }
            students.add(s);
        }
    }

    String grade(int m) {
        if (m >= 85) return "A"; if (m >= 80) return "A-"; if (m >= 75) return "B+";
        if (m >= 70) return "B"; if (m >= 65) return "B-"; if (m >= 60) return "C+";
        if (m >= 55) return "C"; if (m >= 50) return "D"; return "F";
    }
    double points(int m) {
        if (m >= 85) return 4.0; if (m >= 80) return 3.7; if (m >= 75) return 3.3;
        if (m >= 70) return 3.0; if (m >= 65) return 2.7; if (m >= 60) return 2.3;
        if (m >= 55) return 2.0; if (m >= 50) return 1.0; return 0.0;
    }

    LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setBackground(bg(Color.WHITE, 14));
        c.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(dp(14), dp(8), dp(14), dp(8));
        c.setLayoutParams(p); c.setElevation(dp(3));
        return c;
    }

    void showResult() {
        int roll = rollSpinner.getSelectedItemPosition() + 1;
        int sem = semSpinner.getSelectedItemPosition();
        Student s = students.get(roll - 1);
        resultBox.removeAllViews();

        LinearLayout head = card();
        head.setBackground(bg(Color.rgb(21, 101, 192), 14));
        head.addView(tv(s.name, 20, Color.WHITE, true));
        head.addView(tv("Roll No: 2023-uam-" + (4661 + roll) + "   |   " + SEMESTERS[sem], 14, Color.rgb(187, 222, 251), false));
        head.addView(tv("Father: " + s.father, 14, Color.WHITE, false));
        head.addView(tv(s.program, 13, Color.rgb(187, 222, 251), false));
        resultBox.addView(head);

        LinearLayout body = card();
        body.addView(tv("Subject-wise Marks (out of 100)", 16, Color.rgb(21, 101, 192), true));
        int total = 0; double gpaSum = 0; boolean fail = false;
        for (int i = 0; i < 6; i++) {
            int m = s.marks[sem][i]; total += m; gpaSum += points(m);
            if (m < 50) fail = true;
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, dp(7), 0, dp(7));
            TextView sub = tv(SUBJECTS[i], 14, Color.DKGRAY, false);
            sub.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
            row.addView(sub);
            TextView mk = tv(m + "  ", 15, Color.BLACK, true); row.addView(mk);
            TextView gr = tv(grade(m), 14, Color.WHITE, true);
            gr.setGravity(Gravity.CENTER);
            gr.setBackground(bg(m >= 50 ? Color.rgb(46, 125, 50) : Color.rgb(198, 40, 40), 8));
            gr.setPadding(dp(10), dp(2), dp(10), dp(2));
            row.addView(gr);
            body.addView(row);
            View line = new View(this);
            line.setBackgroundColor(Color.rgb(238, 238, 238));
            line.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(1)));
            body.addView(line);
        }
        double pct = total / 6.0, gpa = gpaSum / 6.0;
        body.addView(tv("Total: " + total + " / 600      Percentage: " + String.format("%.1f", pct) + "%", 15, Color.BLACK, true));
        body.addView(tv("Semester GPA: " + String.format("%.2f", gpa) + " / 4.00", 15, Color.BLACK, true));
        TextView status = tv(fail ? "Status: FAIL - repeat failed subject(s)" : "Status: PASS", 16,
                fail ? Color.rgb(198, 40, 40) : Color.rgb(46, 125, 50), true);
        status.setPadding(0, dp(6), 0, 0);
        body.addView(status);
        resultBox.addView(body);
        Toast.makeText(this, "Result loaded for Roll No " + roll, Toast.LENGTH_SHORT).show();
    }

    void showToppers() {
        toppersBox.removeAllViews();
        int sem = semSpinner.getSelectedItemPosition();
        List<Student> sorted = new ArrayList<>(students);
        Collections.sort(sorted, (a, b) -> {
            int ta = 0, tb = 0;
            for (int i = 0; i < 6; i++) { ta += a.marks[sem][i]; tb += b.marks[sem][i]; }
            return tb - ta;
        });
        LinearLayout c = card();
        c.addView(tv("Top 10 Students - " + SEMESTERS[sem], 17, Color.rgb(21, 101, 192), true));
        String[] medals = {"1st", "2nd", "3rd"};
        for (int i = 0; i < 10; i++) {
            Student s = sorted.get(i);
            int total = 0; for (int j = 0; j < 6; j++) total += s.marks[sem][j];
            String rank = i < 3 ? medals[i] : (i + 1) + "th";
            TextView row = tv(rank + "   " + s.name + "  (Roll " + s.roll + ")   -   " +
                    String.format("%.1f", total / 6.0) + "%", 14,
                    i == 0 ? Color.rgb(230, 126, 0) : Color.DKGRAY, i < 3);
            row.setPadding(0, dp(6), 0, dp(6));
            c.addView(row);
        }
        toppersBox.addView(c);
    }

    void selectTab(int idx) {
        pageResult.setVisibility(idx == 0 ? View.VISIBLE : View.GONE);
        pageToppers.setVisibility(idx == 1 ? View.VISIBLE : View.GONE);
        pageAbout.setVisibility(idx == 2 ? View.VISIBLE : View.GONE);
        TextView[] tabs = {tabResult, tabToppers, tabAbout};
        for (int i = 0; i < 3; i++) {
            tabs[i].setBackground(bg(i == idx ? Color.rgb(255, 193, 7) : Color.rgb(13, 71, 161), 10));
            tabs[i].setTextColor(i == idx ? Color.BLACK : Color.WHITE);
        }
        if (idx == 1) showToppers();
    }

    TextView tab(String label, final int idx) {
        TextView t = tv(label, 15, Color.WHITE, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(6), dp(10), dp(6), dp(10));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -2, 1);
        p.setMargins(dp(4), 0, dp(4), 0);
        t.setLayoutParams(p);
        t.setOnClickListener(v -> selectTab(idx));
        return t;
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        makeData();

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(227, 242, 253));
        scroll.addView(root);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setBackground(bg(Color.rgb(21, 101, 192), 0));
        header.setPadding(dp(18), dp(26), dp(18), dp(18));
        header.addView(tv("Result Checker", 26, Color.WHITE, true));
        header.addView(tv("Muhammad Nawaz Sharif University of Agriculture, Multan", 13, Color.rgb(187, 222, 251), false));
        header.addView(tv("Practice app with sample data", 12, Color.rgb(255, 213, 79), true));
        root.addView(header);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        tabs.setPadding(dp(10), dp(12), dp(10), dp(4));
        tabResult = tab("Check Result", 0);
        tabToppers = tab("Toppers", 1);
        tabAbout = tab("About", 2);
        tabs.addView(tabResult); tabs.addView(tabToppers); tabs.addView(tabAbout);
        root.addView(tabs);

        // Result page
        pageResult = new LinearLayout(this);
        pageResult.setOrientation(LinearLayout.VERTICAL);
        LinearLayout form = card();
        form.addView(tv("Please select Roll No.", 16, Color.rgb(21, 101, 192), true));
        List<String> rolls = new ArrayList<>();
        for (Student s : students) rolls.add("Roll No " + s.roll + " - " + s.name);
        rollSpinner = new Spinner(this);
        rollSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, rolls));
        form.addView(rollSpinner);
        form.addView(tv("Please select Semester", 16, Color.rgb(21, 101, 192), true));
        semSpinner = new Spinner(this);
        semSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, SEMESTERS));
        semSpinner.setSelection(6);
        form.addView(semSpinner);
        Button btn = new Button(this);
        btn.setText("CHECK RESULT");
        btn.setTextColor(Color.WHITE);
        btn.setBackground(bg(Color.rgb(46, 125, 50), 10));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(52));
        bp.setMargins(0, dp(14), 0, 0);
        btn.setLayoutParams(bp);
        btn.setOnClickListener(v -> showResult());
        form.addView(btn);
        pageResult.addView(form);
        resultBox = new LinearLayout(this);
        resultBox.setOrientation(LinearLayout.VERTICAL);
        pageResult.addView(resultBox);
        root.addView(pageResult);

        // Toppers page
        pageToppers = new LinearLayout(this);
        pageToppers.setOrientation(LinearLayout.VERTICAL);
        toppersBox = new LinearLayout(this);
        toppersBox.setOrientation(LinearLayout.VERTICAL);
        pageToppers.addView(toppersBox);
        root.addView(pageToppers);

        // About page
        pageAbout = new LinearLayout(this);
        pageAbout.setOrientation(LinearLayout.VERTICAL);
        LinearLayout about = card();
        about.addView(tv("About this app", 18, Color.rgb(21, 101, 192), true));
        about.addView(tv("This is a practice mobile app for checking semester results. " +
                "It contains sample data of 30 students (Roll No 1 to 30), 6 subjects and 8 semesters. " +
                "Select a roll number and semester, then tap CHECK RESULT to see subject marks, grades, " +
                "percentage, GPA and pass/fail status. The Toppers tab shows the top 10 students of the selected semester.\n\n" +
                "Developed by: Muhammad Umair Liaqat\nRoll No: 2023-uam-4662\n7th Semester, BS Computer Science (Data Science)\n" +
                "Muhammad Nawaz Sharif University of Agriculture, Multan", 14, Color.DKGRAY, false));
        pageAbout.addView(about);
        root.addView(pageAbout);

        setContentView(scroll);
        selectTab(0);
        showResult();
    }
}
