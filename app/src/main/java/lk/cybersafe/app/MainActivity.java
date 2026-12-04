package lk.cybersafe.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {
    LinearLayout root;
    int navy = Color.rgb(12,25,48), blue = Color.rgb(30,105,210);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showHome();
    }

    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        t.setPadding(4,8,4,8);
        return t;
    }

    void setup(String title) {
        ScrollView sc = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22,18,22,24);
        root.setBackgroundColor(Color.rgb(245,248,252));
        sc.addView(root);
        setContentView(sc);

        TextView head = text("🛡  CYBERSAFE LK",22,Color.WHITE,true);
        head.setBackgroundColor(navy);
        head.setPadding(16,18,16,18);
        root.addView(head);
        root.addView(text(title,24,navy,true));
    }

    void btn(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(blue));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,7,0,7);
        root.addView(b,p);
        b.setOnClickListener(v -> action.run());
    }

    void para(String s) {
        root.addView(text(s,16,Color.rgb(40,50,65),false));
    }

    void showHome() {
        setup("ඔබේ ඩිජිටල් ආරක්ෂාව");
        para("අන්තර්ජාලයේ ආරක්ෂිතව සිටීමට සිංහලෙන් සරල මඟපෙන්වීමක්.");
        btn("🔐 මුරපද ආරක්ෂාව පරීක්ෂා කරන්න", this::password);
        btn("🎣 වංචා සහිත පණිවිඩ හඳුනාගන්න", this::phishing);
        btn("📱 දුරකථනය ආරක්ෂා කරගන්න", this::phoneTips);
        btn("🧠 Cyber Safety Quiz", this::quiz);
        btn("ℹ️ App එක ගැන", this::about);
        para("සටහන: මෙම App එක අධ්‍යාපනික මඟපෙන්වීමක් පමණි. ඔබගේ මුරපද හෝ පෞද්ගලික දත්ත කිසිවක් App එකෙන් පිටතට යවන්නේ හෝ ගබඩා කරන්නේ නැත.");
    }

    void backButton() {
        btn("← මුල් පිටුවට", this::showHome);
    }

    void password() {
        setup("මුරපද ආරක්ෂාව");
        para("පරීක්ෂා කිරීමට මුරපදයක් ඇතුළත් කළ හැකියි. එය ඔබගේ දුරකථනය තුළ පමණක් පරීක්ෂා වේ. සැබෑ මුරපදයක් වෙනුවට උදාහරණයක් භාවිතා කිරීම වඩාත් ආරක්ෂිතයි.");
        EditText e = new EditText(this);
        e.setHint("උදා: SamplePass!2026");
        e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        root.addView(e);
        btn("පරීක්ෂා කරන්න", () -> {
            String p = e.getText().toString();
            int score = 0;
            if (p.length() >= 12) score++;
            if (p.matches(".*[A-Z].*")) score++;
            if (p.matches(".*[a-z].*")) score++;
            if (p.matches(".*[0-9].*")) score++;
            if (p.matches(".*[^A-Za-z0-9].*")) score++;
            String result = p.isEmpty()
                ? "මුරපදයක් ඇතුළත් කරන්න."
                : score >= 4
                    ? "හොඳ ආරම්භයක්! දිගු, අනන්‍ය මුරපදයක් භාවිතා කරන්න."
                    : "මෙම මුරපදය තවත් ශක්තිමත් කරන්න. දිග වැඩි කර අකුරු, ඉලක්කම් සහ සංකේත එකතු කරන්න.";
            new android.app.AlertDialog.Builder(this)
                .setTitle("ප්‍රතිඵලය")
                .setMessage(result + "\n\nමුරපදයක් වෙනත් වෙබ් අඩවියක නැවත භාවිතා නොකරන්න.")
                .setPositiveButton("හරි",null)
                .show();
        });
        backButton();
    }

    void phishing() {
        setup("Phishing / Online වංචා");
        para("• නොදන්නා අය එවන link එකක් ඉක්මනින් click කරන්න එපා.\n\n• බැංකු, තෑගි හෝ ගිණුම වසා දමන බව කියා හදිසි කරන පණිවිඩ ගැන සැලකිලිමත් වන්න.\n\n• OTP, PIN, මුරපද කිසිවෙකුට ලබා දෙන්න එපා.\n\n• වෙබ් අඩවියේ නම අකුරෙන් අකුර පරීක්ෂා කරන්න.\n\n• සැක සහිත attachment විවෘත නොකරන්න.\n\n• සැකයක් ඇත්නම් පණිවිඩයේ link එකෙන් නොව නිල App එකෙන් හෝ නිල දුරකථන අංකයෙන් තහවුරු කරන්න.");
        backButton();
    }

    void phoneTips() {
        setup("දුරකථනය ආරක්ෂා කරගන්න");
        para("1. Screen lock එකක් සහ හැකි නම් fingerprint භාවිතා කරන්න.\n\n2. Android සහ Apps යාවත්කාලීනව තබාගන්න.\n\n3. Play Store වැනි විශ්වාසදායක මූලාශ්‍රවලින් පමණක් Apps ගන්න.\n\n4. අවශ්‍ය නොවන App permissions ඉවත් කරන්න.\n\n5. Public Wi-Fi භාවිතයේදී බැංකු ගනුදෙනු නොකරන්න.\n\n6. Find My Device සක්‍රීය කර තබන්න.\n\n7. වැදගත් දත්ත backup කරන්න.");
        backButton();
    }

    int q = 0, correct = 0;
    String[] questions = {
        "OTP අංකය වෙනත් කෙනෙකුට දිය යුතුද?",
        "නොදන්නා link එකක් ලැබුණොත් කළ යුත්තේ?",
        "එකම මුරපදය හැම තැනම භාවිතා කිරීම ආරක්ෂිතද?"
    };
    String[][] opts = {
        {"ඔව්","නැහැ"},
        {"වහාම click කිරීම","නිල මූලාශ්‍රයකින් පරීක්ෂා කිරීම"},
        {"ඔව්","නැහැ"}
    };
    int[] answers = {1,1,1};

    void quiz() {
        q = 0;
        correct = 0;
        quizQuestion();
    }

    void quizQuestion() {
        setup("Cyber Safety Quiz");
        if (q >= questions.length) {
            para("ඔබගේ ලකුණු: " + correct + " / " + questions.length + "\n\nතවදුරටත් ඉගෙනගෙන ආරක්ෂිතව අන්තර්ජාලය භාවිතා කරන්න!");
            backButton();
            return;
        }
        final int current = q;
        para("ප්‍රශ්නය " + (q+1) + " / " + questions.length + "\n\n" + questions[q]);
        for (int i=0; i<2; i++) {
            final int choice = i;
            btn(opts[q][i], () -> {
                if (choice == answers[current]) correct++;
                q++;
                quizQuestion();
            });
        }
    }

    void about() {
        setup("App එක ගැන");
        para("CyberSafe LK v1.0\n\nසිංහල භාෂාවෙන් මූලික Cyber Safety දැනුම ලබාදීමට සකස් කළ නොමිලේ අධ්‍යාපනික App එකකි.\n\nමෙය hacking, account access හෝ network scanning සිදු නොකරයි. ඔබගේ දත්ත රැස් නොකරයි.");
        backButton();
    }
}
