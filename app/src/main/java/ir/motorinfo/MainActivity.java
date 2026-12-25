package ir.motorinfo;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    static final String[][] CAR = {
        {"چرخه چهارزمانه", "مکش، تراکم، انفجار (قدرت) و تخلیه. هر چرخه دو دور کامل میل‌لنگ است."},
        {"قطعات اصلی", "بلوک سیلندر، سرسیلندر، پیستون، رینگ، شاتون، میل‌لنگ، میل‌سوپاپ و سوپاپ‌ها."},
        {"انواع آرایش سیلندر", "خطی (I4)، خورجینی (V6 و V8) و تخت (باکسر)."},
        {"جوش آوردن موتور", "مایع خنک‌کننده، نشتی، فن، ترموستات و واترپمپ را بررسی کنید. درِ رادیاتور را وقتی داغ است باز نکنید."},
        {"روشن نشدن", "باتری و اتصالاتش، استارت، سوخت، شمع و فیوزها را بررسی کنید."},
        {"دود اگزوز", "آبی: روغن‌سوزی. سیاه: سوخت زیاد. سفیدِ غلیظ و مداوم: احتمال ورود مایع خنک‌کننده به سیلندر."}
    };
    static final String[][] BIKE = {
        {"دوزمانه و چهارزمانه", "دوزمانه در هر دور میل‌لنگ یک انفجار دارد و روغن را معمولاً همراه سوخت می‌سوزاند. چهارزمانه در هر دو دور یک انفجار دارد."},
        {"قطعات اصلی", "سیلندر، پیستون، میل‌لنگ، کاربراتور یا انژکتور، شمع، کلاچ، گیربکس و زنجیر."},
        {"خنک‌کاری", "هوا خنک، روغن خنک یا آب خنک."},
        {"روشن نشدن", "کلید قطع‌کن، جک بغل، باتری، شیر بنزین و شمع را بررسی کنید."},
        {"زنجیر", "خلاصی و روغن‌کاری آن را مرتب بررسی کنید؛ مقدار درست در دفترچه موتور آمده است."},
        {"روغن", "نوع و زمان تعویض را طبق دفترچه سازنده انتخاب کنید."}
    };

    int theme = 0;
    boolean showingCars = true;
    String searchText = "";
    LinearLayout root, list, categoryRow;
    EditText search;
    TextView themeButton, carTab, bikeTab, count;
    SharedPreferences prefs;

    int bg, card, text, muted, accent, field;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("motorinfo", MODE_PRIVATE);
        theme = prefs.getInt("theme", 0);
        applyPalette();
        buildScreen();
    }

    void applyPalette() {
        if (theme == 1) {
            bg = Color.rgb(246,247,250); card = Color.WHITE; text = Color.rgb(27,35,48);
            muted = Color.rgb(111,121,137); accent = Color.rgb(22,126,104); field = Color.rgb(235,239,244);
        } else if (theme == 2) {
            bg = Color.rgb(10,22,42); card = Color.rgb(20,39,67); text = Color.rgb(239,246,255);
            muted = Color.rgb(164,184,211); accent = Color.rgb(67,154,255); field = Color.rgb(28,50,80);
        } else {
            bg = Color.rgb(17,19,24); card = Color.rgb(31,34,41); text = Color.rgb(248,249,251);
            muted = Color.rgb(166,171,181); accent = Color.rgb(255,132,48); field = Color.rgb(39,42,50);
        }
    }

    void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(bg);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(30));
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        scroll.addView(root);
        setContentView(scroll);

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.setOrientation(LinearLayout.HORIZONTAL);
        TextView logo = new TextView(this);
        logo.setText("🏁");
        logo.setTextSize(30);
        top.addView(logo, new LinearLayout.LayoutParams(dp(48), dp(52)));
        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        TextView name = label("موتورنامه", 25, text, true);
        TextView subtitle = label("دانشنامه دنیای موتور و موتورسیکلت", 12, muted, false);
        titles.addView(name); titles.addView(subtitle);
        top.addView(titles, new LinearLayout.LayoutParams(0, -2, 1));
        themeButton = new TextView(this);
        themeButton.setText("🎨");
        themeButton.setTextSize(22);
        themeButton.setGravity(Gravity.CENTER);
        themeButton.setBackground(round(field, 16));
        top.addView(themeButton, new LinearLayout.LayoutParams(dp(48), dp(48)));
        themeButton.setOnClickListener(v -> chooseTheme());
        root.addView(top);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(20), dp(20), dp(20));
        hero.setBackground(gradient(accent, theme == 1 ? Color.rgb(30,165,137) : (theme == 2 ? Color.rgb(32,83,153) : Color.rgb(173,67,35))));
        LinearLayout.LayoutParams hp = params(-1, -2); hp.topMargin = dp(20);
        root.addView(hero, hp);
        TextView heroTitle = label("دنیای موتور،\nبا انتخاب تو!", 25, Color.WHITE, true);
        hero.addView(heroTitle);
        TextView heroSub = label("از شناخت قطعات تا عیب‌یابی و نگهداری", 13, Color.WHITE, false);
        heroSub.setPadding(0, dp(8), 0, 0); hero.addView(heroSub);

        TextView section = label("از کجا شروع کنیم؟", 18, text, true);
        section.setPadding(0, dp(24), 0, dp(12)); root.addView(section);

        categoryRow = new LinearLayout(this);
        categoryRow.setOrientation(LinearLayout.HORIZONTAL);
        root.addView(categoryRow);
        carTab = tab("🚗  موتور خودرو", true);
        bikeTab = tab("🏍️  موتورسیکلت", false);
        categoryRow.addView(carTab, new LinearLayout.LayoutParams(0, dp(52), 1));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(0, dp(52), 1); bp.leftMargin = dp(8);
        categoryRow.addView(bikeTab, bp);
        carTab.setOnClickListener(v -> { showingCars = true; refreshTabs(); renderItems(); });
        bikeTab.setOnClickListener(v -> { showingCars = false; refreshTabs(); renderItems(); });

        search = new EditText(this);
        search.setSingleLine(true);
        search.setTextSize(14);
        search.setTextColor(text);
        search.setHintTextColor(muted);
        search.setHint("🔎  جستجو در موضوعات...");
        search.setPadding(dp(16), 0, dp(16), 0);
        search.setBackground(round(field, 15));
        LinearLayout.LayoutParams sp = params(-1, dp(52)); sp.topMargin = dp(18);
        root.addView(search, sp);
        count = label("", 12, muted, false);
        count.setPadding(0, dp(14), 0, dp(8)); root.addView(count);
        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        root.addView(list);

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int before, int count) { searchText = s.toString(); renderItems(); }
            public void afterTextChanged(Editable e) {}
        });
        refreshTabs();
        renderItems();

        TextView footer = label("موتورنامه  •  همیشه در حال یادگیری", 11, muted, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(28), 0, dp(4));
        root.addView(footer);
    }

    TextView tab(String title, boolean selected) {
        TextView t = new TextView(this);
        t.setText(title); t.setTextSize(13); t.setTypeface(null, Typeface.BOLD);
        t.setGravity(Gravity.CENTER); t.setTextColor(selected ? Color.WHITE : muted);
        t.setBackground(round(selected ? accent : card, 15));
        return t;
    }

    void refreshTabs() {
        carTab.setTextColor(showingCars ? Color.WHITE : muted);
        bikeTab.setTextColor(showingCars ? muted : Color.WHITE);
        carTab.setBackground(round(showingCars ? accent : card, 15));
        bikeTab.setBackground(round(showingCars ? card : accent, 15));
    }

    void renderItems() {
        if (list == null) return;
        list.removeAllViews();
        String[][] data = showingCars ? CAR : BIKE;
        int shown = 0;
        for (final String[] item : data) {
            if (!item[0].contains(searchText) && !item[1].contains(searchText)) continue;
            shown++;
            LinearLayout tile = new LinearLayout(this);
            tile.setGravity(Gravity.CENTER_VERTICAL);
            tile.setOrientation(LinearLayout.HORIZONTAL);
            tile.setPadding(dp(15), dp(15), dp(15), dp(15));
            tile.setBackground(round(card, 17));
            LinearLayout.LayoutParams tp = params(-1, -2); tp.bottomMargin = dp(10);
            list.addView(tile, tp);
            TextView icon = label(showingCars ? "⚙️" : "🏍️", 21, accent, true);
            icon.setGravity(Gravity.CENTER);
            tile.addView(icon, new LinearLayout.LayoutParams(dp(42), dp(42)));
            LinearLayout info = new LinearLayout(this);
            info.setOrientation(LinearLayout.VERTICAL);
            TextView title = label(item[0], 15, text, true);
            TextView desc = label("برای مطالعه و مشاهده توضیحات لمس کن", 11, muted, false);
            desc.setPadding(0, dp(5), 0, 0);
            info.addView(title); info.addView(desc);
            LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(0, -2, 1);
            ip.rightMargin = dp(8); tile.addView(info, ip);
            TextView arrow = label("‹", 25, accent, true); tile.addView(arrow);
            tile.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle(item[0]).setMessage(item[1])
                .setPositiveButton("متوجه شدم", null).show());
        }
        count.setText(shown + " موضوع برای مطالعه");
        if (shown == 0) {
            TextView empty = label("موضوعی پیدا نشد؛ عبارت دیگری را جستجو کن.", 13, muted, false);
            empty.setPadding(dp(8), dp(18), dp(8), dp(18)); list.addView(empty);
        }
    }

    void chooseTheme() {
        String[] options = {"مشکی و نارنجی  🟠", "روشن و مینیمال  ☀️", "آبی اسپرت  🔵"};
        new AlertDialog.Builder(this).setTitle("ظاهر برنامه را انتخاب کن")
            .setSingleChoiceItems(options, theme, (dialog, which) -> {
                theme = which;
                prefs.edit().putInt("theme", theme).apply();
                dialog.dismiss();
                applyPalette();
                buildScreen();
            }).setNegativeButton("بستن", null).show();
    }

    TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    GradientDrawable gradient(int a, int b) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{a,b});
        d.setCornerRadius(dp(22)); return d;
    }
    LinearLayout.LayoutParams params(int w, int h) { return new LinearLayout.LayoutParams(w < 0 ? w : dp(w), h < 0 ? h : dp(h)); }
    int dp(int n) { return (int)(n * getResources().getDisplayMetrics().density + 0.5f); }
}
