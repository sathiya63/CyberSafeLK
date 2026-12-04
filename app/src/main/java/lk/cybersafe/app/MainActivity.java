package lk.cybersafe.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.*;
import android.text.InputType;
import java.util.*;

public class MainActivity extends Activity {
  LinearLayout root;
  final int BG=Color.rgb(8,16,35), CARD=Color.rgb(20,34,62), WHITE=Color.WHITE;
  final int MUTED=Color.rgb(177,193,219), CYAN=Color.rgb(56,189,248), GREEN=Color.rgb(52,211,153);
  int q=0, score=0;
  String[] questions={"OTP අංකය වෙනත් කෙනෙකුට දිය යුතුද?","නොදන්නා Link එකක් ලැබුණොත් කළ යුත්තේ?","එකම මුරපදය හැම තැනම භාවිතා කිරීම ආරක්ෂිතද?","2FA සක්‍රීය කිරීමෙන් ලැබෙන්නේ කුමක්ද?","සැක සහිත App එකක් Install කළ යුතුද?"};
  String[][] options={{"ඔව්","නැහැ"},{"වහාම click කිරීම","නිල මාර්ගයකින් පරීක්ෂා කිරීම"},{"ඔව්","නැහැ"},{"අමතර ආරක්ෂක තට්ටුවක්","කිසිම වෙනසක් නැහැ"},{"ඔව්","නැහැ"}};
  int[] answers={1,1,1,0,1};

  @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(BG);getWindow().setNavigationBarColor(BG);home();}
  GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
  TextView label(String s,int size,int color,boolean bold){
    TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);
    if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);t.setPadding(0,5,0,5);return t;
  }
  void page(String title,String subtitle){
    ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);
    root=new LinearLayout(this);root.setOrientation(1);root.setPadding(20,16,20,28);root.setBackgroundColor(BG);
    scroll.addView(root);setContentView(scroll);
    LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);top.setPadding(15,13,15,13);top.setBackground(shape(CARD,24));
    TextView logo=label("🛡",30,WHITE,true);top.addView(logo);
    LinearLayout names=new LinearLayout(this);names.setOrientation(1);names.setPadding(12,0,0,0);
    names.addView(label("CYBERSAFE LK • ETHICAL TOOLKIT",18,WHITE,true));names.addView(label("STAY SMART • STAY SAFE",10,CYAN,true));top.addView(names);
    root.addView(top);root.addView(label(title,25,WHITE,true));
    if(subtitle!=null&&!subtitle.isEmpty())root.addView(label(subtitle,14,MUTED,false));
    root.setAlpha(0f);root.animate().alpha(1f).setDuration(260).start();
  }
  void card(String title,String desc,String emoji,Runnable action){
    LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(16,13,16,13);c.setBackground(shape(CARD,20));
    LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,7,0,7);root.addView(c,lp);
    TextView h=label(emoji+"  "+title,17,WHITE,true);c.addView(h);c.addView(label(desc,13,MUTED,false));
    c.setOnClickListener(v->{TranslateAnimation a=new TranslateAnimation(0,0,5,0);a.setDuration(120);v.startAnimation(a);action.run();});
  }
  void button(String title,Runnable action){
    Button b=new Button(this);b.setText(title);b.setTextColor(WHITE);b.setTextSize(15);b.setAllCaps(false);b.setPadding(14,10,14,10);
    b.setBackground(shape(Color.rgb(18,116,180),18));b.setElevation(3);
    LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,7,0,7);root.addView(b,p);
    b.setOnClickListener(v->{AlphaAnimation a=new AlphaAnimation(.65f,1f);a.setDuration(130);v.startAnimation(a);action.run();});
  }
  void paragraph(String s){TextView t=label(s,15,MUTED,false);t.setPadding(3,12,3,12);root.addView(t);}
  void back(){button("←  මුල් පිටුවට",this::home);}
  void home(){
    page("ඔබේ Online ආරක්ෂාව","සිංහලෙන් Cyber Security ඉගෙනගන්න • v2.0");
    LinearLayout hero=new LinearLayout(this);hero.setOrientation(1);hero.setPadding(18,20,18,20);
    GradientDrawable gd=new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,new int[]{Color.rgb(20,74,130),Color.rgb(12,150,166)});gd.setCornerRadius(24);hero.setBackground(gd);
    hero.addView(label("ආරක්ෂිතව ඉන්න.\nවිශ්වාසයෙන් Browse කරන්න.",23,WHITE,true));
    hero.addView(label("ඔබේ ගිණුම්, දුරකථනය සහ පෞද්ගලික තොරතුරු රැකගන්න.",14,WHITE,false));root.addView(hero);
    root.addView(label("ඉක්මන් පහසුකම්",18,WHITE,true));
    card("Password Checker","මුරපදයක ශක්තිය පරීක්ෂා කරන්න","🔐",this::password);
    card("Scam Message Checker","SMS / WhatsApp පණිවිඩයක අවදානම් ලක්ෂණ බලන්න","💬",this::messageChecker);
    card("Link Safety Guide","සැක සහිත Link එකක් ගැන සැලකිලිමත් වන්න","🔗",this::phishing);
    card("Phone Security","දුරකථනය ආරක්ෂා කරන උපදෙස්","📱",this::phoneTips);
    card("Website Safety Checker","URL එකක සැක සහිත ලක්ෂණ offline පරීක්ෂා කරන්න","🌐",this::websiteChecker);
    card("IP Address Inspector","ඔබ ඇතුළත් කරන IP ලිපිනයේ format සහ private/public පරාසය බලන්න","🛰️",this::ipInspector);
    card("Wi-Fi Security Audit","ඔබට අයිති හෝ අවසර ඇති Wi-Fi එක ආරක්ෂිතද බලන්න","📶",this::wifiAudit);
    card("Digital Forensics Guide","අවසර ලත් digital evidence සුරක්ෂිතව සටහන් කරන්න","🧾",this::forensics);
    card("Webcam Privacy Check","ඔබගේම camera permissions සහ privacy පරීක්ෂා කරන්න","📷",this::cameraPrivacy);
    card("Ethical Hacking Lab","නීත්‍යානුකූල පුහුණු පරිසරයක ඉගෙනගන්න","🧪",this::ethicalLab);
    card("Social Media Safety","Facebook, Instagram, TikTok ආරක්ෂාව","👥",this::social);
    card("Online Job & Shopping","Online වංචාවලින් ආරක්ෂා වන්න","🛍️",this::shopping);
    card("Account Recovery","ගිණුම නැවත ලබාගන්නා ආරක්ෂිත පියවර","🔑",this::recovery);
    card("Cyber Safety Quiz","ප්‍රශ්න 5කින් දැනුම පරීක්ෂා කරන්න","🧠",this::quiz);
    card("App එක භාවිතා කරන හැටි","පහසුකම් භාවිතා කරන ආකාරය","📘",this::howTo);
    card("හදිසි ආරක්ෂක පියවර","ගිණුමක් අවදානමට ලක්වුණොත් කළ යුතු දේ","🚨",this::emergency);
    paragraph("🔒 Privacy: මෙම App එක ඔබගේ මුරපද හෝ පණිවිඩ අපගේ server එකකට යවන්නේ නැහැ. පරීක්ෂණ ඔබගේ දුරකථනයේම සිදු වේ.");
    paragraph("සටහන: මෙය අධ්‍යාපනික මඟපෙන්වීමක්. Antivirus එකක් හෝ සම්පූර්ණ Scam detector එකක් නොවේ.");
  }
  void info(String title,String body){page(title,"සරල මඟපෙන්වීම");paragraph(body);back();}
  void password(){
    page("Password Checker","ඔබගේ සැබෑ මුරපදය ඇතුළත් නොකර උදාහරණයක් භාවිතා කිරීම වඩාත් ආරක්ෂිතයි.");
    EditText e=new EditText(this);e.setSingleLine(true);e.setHint("උදා: SamplePass!2026");e.setInputType(129);e.setTextColor(WHITE);e.setHintTextColor(MUTED);e.setPadding(14,12,14,12);e.setBackground(shape(CARD,16));root.addView(e);
    TextView result=label("ප්‍රතිඵලය මෙතැන පෙන්වයි.",15,CYAN,true);root.addView(result);
    button("ශක්තිය පරීක්ෂා කරන්න",()->{String p=e.getText().toString();int n=0;if(p.length()>=12)n++;if(p.matches(".*[A-Z].*"))n++;if(p.matches(".*[a-z].*"))n++;if(p.matches(".*[0-9].*"))n++;if(p.matches(".*[^A-Za-z0-9].*"))n++;result.setText(p.isEmpty()?"මුරපදයක් ඇතුළත් කරන්න.": "ශක්ති මට්ටම: "+n+"/5\n"+(n>=4?"හොඳ ආරම්භයක්! දිගු සහ අනන්‍ය මුරපදයක් භාවිතා කරන්න.":"තවත් දිගු කර අකුරු, ඉලක්කම් සහ සංකේත එකතු කරන්න."));});
    paragraph("මුරපදයක් වෙනත් වෙබ් අඩවිවල නැවත භාවිතා නොකරන්න. මෙම පරීක්ෂාව සරල මාර්ගෝපදේශයක් පමණයි.");back();
  }
  String analyze(String raw){
    if(raw.trim().isEmpty())return "පණිවිඩයක් ඇතුළත් කරන්න.";
    String t=raw.toLowerCase(Locale.ROOT);ArrayList<String> f=new ArrayList<>();
    if(t.matches("(?s).*(otp|verification code|security code|මුරපදය|otp අංකය).*"))f.add("OTP / ආරක්ෂක කේතයක් ඉල්ලනවා විය හැකියි.");
    if(t.matches("(?s).*(urgent|immediately|account.*(block|suspend)|හදිසි|වහාම|අවහිර).*"))f.add("හදිසි තීරණයකට පීඩනයක් ඇති කරනවා විය හැකියි.");
    if(t.matches("(?s).*(prize|winner|lottery|free gift|තෑග්ග|ජයග්‍රහණය|නොමිලේ).*"))f.add("ත්‍යාගයක් හෝ නොමිලේ දෙයක් පොරොන්දු වෙනවා විය හැකියි.");
    if(t.matches("(?s).*(bank|wallet|payment|refund|transfer|බැංකු|මුදල්|ගෙවීම).*"))f.add("මුදල් හෝ ගිණුම් තොරතුරු ඉලක්ක කර තිබිය හැකියි.");
    if(t.matches("(?s).*(https?://|www\\.).*"))f.add("Link එකක් තිබෙනවා. විවෘත කිරීමට පෙර වෙනම පරීක්ෂා කරන්න.");
    if(f.isEmpty())return "සාමාන්‍ය අවදානම් වචන හමු වුණේ නැහැ. ඒත් මෙයින් පණිවිඩය ආරක්ෂිත බව තහවුරු වෙන්නේ නැහැ.";
    StringBuilder b=new StringBuilder("⚠️ අවධානය යොමු කරන්න:\n\n");for(String s:f)b.append("• ").append(s).append("\n\n");b.append("OTP / PIN / Password ලබා නොදෙන්න. යවන්නා නිල මාර්ගයකින් තහවුරු කරන්න.");return b.toString();
  }
  void messageChecker(){
    page("Scam Message Checker","පණිවිඩයේ රහස්‍ය තොරතුරු ඉවත් කරලා පමණක් Paste කරන්න.");
    EditText e=new EditText(this);e.setMinLines(4);e.setGravity(Gravity.TOP);e.setHint("සැක සහිත SMS / WhatsApp පණිවිඩය");e.setTextColor(WHITE);e.setHintTextColor(MUTED);e.setPadding(14,12,14,12);e.setBackground(shape(CARD,16));root.addView(e);
    TextView out=label("ප්‍රතිඵලය මෙතැන පෙන්වයි.",14,CYAN,false);root.addView(out);
    button("පරීක්ෂා කරන්න",()->out.setText(analyze(e.getText().toString())));
    paragraph("මෙය keyword මත පදනම් වූ සරල පරීක්ෂාවකි. 100% නිවැරදි තීරණයක් ලබා නොදේ.");back();
  }
  void phishing(){info("Phishing / Link Safety","• නොදන්නා Link click කරන්න එපා.\n\n• බැංකු හෝ තෑගි කියා හදිසි කරන පණිවිඩ ගැන සැලකිලිමත් වන්න.\n\n• OTP, PIN, Password කිසිවෙකුට දෙන්න එපා.\n\n• වෙබ් ලිපිනයේ අකුරු හොඳින් බලන්න.\n\n• සැකයක් ඇත්නම් link එකෙන් නොව නිල App එකෙන් තහවුරු කරන්න.");}
  void phoneTips(){info("Phone Security","1. Screen lock සහ fingerprint භාවිතා කරන්න.\n\n2. Android සහ Apps update කරන්න.\n\n3. විශ්වාසදායක Store වලින් පමණක් Apps ගන්න.\n\n4. අනවශ්‍ය permissions ඉවත් කරන්න.\n\n5. Public Wi-Fi මත සංවේදී ගනුදෙනු නොකරන්න.\n\n6. Find My Device සහ Backup සක්‍රීය කරන්න.");}
  void social(){info("Social Media Safety","• සෑම ගිණුමකටම වෙනස් මුරපදයක් භාවිතා කරන්න.\n\n• 2FA හෝ Passkey සක්‍රීය කරන්න.\n\n• Login alerts සහ active sessions බලන්න.\n\n• ලිපිනය, දුරකථන අංකය, පාසල සහ live location ප්‍රසිද්ධ නොකරන්න.\n\n• ව්‍යාජ ගිණුම් Report කරන්න.\n\n• Backup codes කිසිවෙකුට නොදෙන්න.");}
  void shopping(){info("Job & Shopping Scam Guide","🚩 රැකියාවට පෙර registration fee ඉල්ලීම, අසාමාන්‍ය වැටුප් පොරොන්දු, අසාමාන්‍ය අඩු මිල, seller විස්තර නොමැති වීම සහ ඉක්මනින් මුදල් යවන්න බල කිරීම ගැන සැලකිලිමත් වන්න.\n\nගෙවීමට පෙර සමාගම, seller reviews, warranty සහ return policy වෙනම තහවුරු කරන්න. OTP / PIN / card security code දෙන්න එපා.");}
  void recovery(){info("Account Recovery","1. නිල App එක හෝ වෙබ් අඩවිය විවෘත කරන්න.\n\n2. නිල Forgot Password ක්‍රියාවලිය භාවිතා කරන්න.\n\n3. Recovery email සහ phone number තහවුරු කරන්න.\n\n4. නව, අනන්‍ය මුරපදයක් සකසන්න.\n\n5. නොදන්නා devices වලින් Sign out කරන්න.\n\n6. 2FA සක්‍රීය කරන්න.\n\nRecovery code හෝ OTP කිසිවෙකුට දෙන්න එපා.");}
  void howTo(){info("App එක භාවිතා කරන හැටි","1. මුල් පිටුවේ කැමති පහසුකම තෝරන්න.\n\n2. Password Checker එකට සැබෑ මුරපදය වෙනුවට උදාහරණයක් යොදන්න.\n\n3. Scam Checker එකට රහස්‍ය තොරතුරු ඉවත් කළ පණිවිඩයක් Paste කර පරීක්ෂා කරන්න.\n\n4. Guides කියවා ආරක්ෂිත පුරුදු ඉගෙනගන්න.\n\n5. Quiz එක කරලා දැනුම පරීක්ෂා කරන්න.\n\n6. ← මුල් පිටුවට බොත්තමෙන් ආපසු යන්න.");}
  void emergency(){info("හදිසි ආරක්ෂක පියවර","ගිණුමට වෙනත් කෙනෙකු ඇතුළු වී ඇතැයි සැක නම්:\n\n1. විශ්වාසදායක device එකකින් නිල App / Website වෙත යන්න.\n\n2. මුරපදය වහාම වෙනස් කරන්න.\n\n3. සියලුම නොදන්නා sessions Sign out කරන්න.\n\n4. 2FA සක්‍රීය කරන්න.\n\n5. Recovery email එකත් ආරක්ෂා කරන්න.\n\n6. බැංකු තොරතුරු සම්බන්ධ නම් බැංකුවේ නිල අංකයට වහාම දැනුම් දෙන්න.\n\n7. සැක සහිත පණිවිඩ / ගනුදෙනු සාක්ෂි තබාගන්න.");}
  void websiteChecker(){
    page("Website Safety Checker","මෙය URL එක local ලෙස පරීක්ෂා කරයි. වෙබ් අඩවියට සම්බන්ධ වන්නේ නැහැ.");
    EditText e=new EditText(this);e.setSingleLine(true);e.setHint("https://example.com");e.setTextColor(WHITE);e.setHintTextColor(MUTED);e.setPadding(14,12,14,12);e.setBackground(shape(CARD,16));root.addView(e);
    TextView out=label("URL එකක් ඇතුළත් කරන්න.",14,CYAN,false);root.addView(out);
    button("URL පරීක්ෂා කරන්න",()->{
      String s=e.getText().toString().trim().toLowerCase(Locale.ROOT);if(s.isEmpty()){out.setText("URL එකක් ඇතුළත් කරන්න.");return;}
      ArrayList<String> flags=new ArrayList<>();
      if(!s.startsWith("https://"))flags.add("HTTPS නැහැ — නිල වෙබ් අඩවියදැයි වෙනම තහවුරු කරන්න.");
      if(s.contains("@"))flags.add("@ ලකුණක් තිබෙනවා — URL එකේ සැබෑ host එක පරීක්ෂා කරන්න.");
      if(s.contains("xn--"))flags.add("Punycode domain එකක් තිබෙනවා — සමාන අකුරු භාවිතා කරන වංචාවක් විය හැකියි.");
      if(s.matches(".*https?://[0-9.]+.*"))flags.add("Domain වෙනුවට IP ලිපිනයක් භාවිතා කර තිබිය හැකියි.");
      if(s.matches(".*(bit[.]ly|tinyurl|t[.]co|cutt[.]ly).*"))flags.add("Shortened link එකක් — destination එක නොපෙනේ.");
      if(s.matches(".*(login|verify|bonus|prize|wallet|bank|secure).*"))flags.add("Login / payment වැනි වචන තිබෙනවා — මේවා තනිවම වංචාවක් බව තහවුරු නොකරයි.");
      out.setText(flags.isEmpty()?"පැහැදිලි red flag එකක් හමු වුණේ නැහැ. මෙයින් website එක ආරක්ෂිත බව තහවුරු වෙන්නේ නැහැ.":"⚠️ පරීක්ෂා කළ යුතු ලක්ෂණ:\n\n• "+android.text.TextUtils.join("\n\n• ",flags)+"\n\nLink එක click කිරීමට පෙර නිල මාර්ගයකින් තහවුරු කරන්න.");
    });
    paragraph("සීමාව: මෙය reputation lookup, malware scan හෝ live vulnerability scan එකක් නොවේ.");back();
  }
  void ipInspector(){
    page("IP Address Inspector","ඔබ ලබාදෙන IP format එක පමණක් පරීක්ෂා කරයි.");
    EditText e=new EditText(this);e.setSingleLine(true);e.setHint("උදා: 192.168.1.1");e.setTextColor(WHITE);e.setHintTextColor(MUTED);e.setPadding(14,12,14,12);e.setBackground(shape(CARD,16));root.addView(e);
    TextView out=label("IP ලිපිනයක් ඇතුළත් කරන්න.",14,CYAN,false);root.addView(out);
    button("පරීක්ෂා කරන්න",()->{
      String s=e.getText().toString().trim();String[] p=s.split("[.]",-1);boolean valid=p.length==4;
      if(valid){for(String x:p){try{int n=Integer.parseInt(x);if(n<0||n>255||x.isEmpty()){valid=false;break;}}catch(Exception ex){valid=false;break;}}}
      if(!valid){out.setText("මෙය නිවැරදි IPv4 format එකක් නොවේ. IPv6 සඳහා වෙනම tool එකක් භාවිතා කරන්න.");return;}
      String[] a=s.split("[.]");int x=Integer.parseInt(a[0]),y=Integer.parseInt(a[1]);
      boolean priv=x==10||(x==172&&y>=16&&y<=31)||(x==192&&y==168)||(x==169&&y==254);
      out.setText("IPv4 format: නිවැරදියි\nAddress range: "+(priv?"Private / Local network":"Public-range candidate")+"\n\nමෙය owner හෝ පුද්ගල අනන්‍යතාව හඳුනාගැනීමක් නොවේ.");
    });
    paragraph("අනුමැතියකින් තොරව වෙනත් පුද්ගලයන් හඹායෑමට හෝ ඔවුන්ගේ devices scan කිරීමට මෙම tool එක භාවිතා නොකරන්න.");back();
  }
  void wifiAudit(){info("Wi-Fi Security Audit","ඔබට අයිති හෝ ලිඛිත අවසර ඇති router එකක් පමණක් පරීක්ෂා කරන්න.\n\n☑ WPA2-AES හෝ WPA3 භාවිතා කරන්න.\n\n☑ Router admin password එක default නොවන්න.\n\n☑ WPS අවශ්‍ය නැත්නම් off කරන්න.\n\n☑ Firmware update කරන්න.\n\n☑ Guest network එක වෙනම තබන්න.\n\n☑ Connected devices router admin page එකෙන් පරීක්ෂා කරන්න.\n\nඅසල්වැසි Wi-Fi passwords ලබාගැනීම හෝ අවසර නැති network access කිරීම මෙම App එකෙන් සිදු නොවේ.");}
  void forensics(){info("Digital Forensics Guide","1. නීත්‍යානුකූල අනුමැතිය සහ case reference තහවුරු කරන්න.\n\n2. Original evidence එක වෙනස් නොකර සුරක්ෂිත කරන්න.\n\n3. දිනය, වේලාව, source සහ handler සටහන් කරන්න.\n\n4. Working copy එකක් මත පමණක් analysis කරන්න.\n\n5. Evidence transfer කළ සෑම අවස්ථාවක්ම ලේඛනගත කරන්න.\n\n6. Chain of custody පවත්වාගන්න.\n\nමෙය මූලික අධ්‍යාපනික checklist එකකි; නිල forensic procedure වෙනුවට භාවිතා නොකරන්න.");}
  void cameraPrivacy(){info("Webcam & Camera Privacy","ඔබගේම device එකේ camera privacy පරීක්ෂා කරන්න.\n\n• Android Settings → Privacy → Permission Manager → Camera වෙත යන්න.\n\n• Camera permission අවශ්‍ය නැති apps සඳහා ඉවත් කරන්න.\n\n• Camera indicator එකක් දැල්වෙන විට භාවිතා කරන app එක පරීක්ෂා කරන්න.\n\n• OS සහ apps update කරන්න.\n\n• අන් අයගේ webcam එකකට අවසරයකින් තොරව පිවිසීම හෝ රහසිගතව පටිගත කිරීම පෞද්ගලිකත්වයට හානිදායකයි.");}
  void ethicalLab(){info("Ethical Hacking Learning Lab","පුහුණුව සඳහා ඔබගේම lab එකක් හෝ පැහැදිලි අවසර ඇති platform එකක් පමණක් භාවිතා කරන්න.\n\n• Networking basics සහ Linux ඉගෙනගන්න.\n\n• OWASP Top 10 සංකල්ප අධ්‍යයනය කරන්න.\n\n• Intentionally-vulnerable practice labs භාවිතා කරන්න.\n\n• සොයාගත් ගැටලු වගකීමෙන් වාර්තා කරන්න.\n\n• අවසර නැති public systems පරීක්ෂා නොකරන්න.");}
  void quiz(){q=0;score=0;quizPage();}
  void quizPage(){
    page("Cyber Safety Quiz","ප්‍රශ්නය "+Math.min(q+1,questions.length)+" / "+questions.length);
    if(q>=questions.length){paragraph("ඔබගේ ලකුණු: "+score+" / "+questions.length+"\n\n"+(score==questions.length?"නියමයි! සියල්ල නිවැරදියි.":"හොඳ උත්සාහයක්! Guides කියවා නැවත උත්සාහ කරන්න."));button("නැවත Quiz කරන්න",this::quiz);back();return;}
    paragraph(questions[q]);final int current=q;
    button(options[q][0],()->answer(current,0));button(options[q][1],()->answer(current,1));button("අත්හැර මුල් පිටුවට",this::home);
  }
  void answer(int current,int choice){if(choice==answers[current])score++;q++;quizPage();}
}
