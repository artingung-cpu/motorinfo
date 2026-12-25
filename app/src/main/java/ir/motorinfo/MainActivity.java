package ir.motorinfo;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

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

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        add(root, "موتور ماشین", CAR);
        add(root, "موتورسیکلت", BIKE);
        ScrollView s = new ScrollView(this);
        s.setFitsSystemWindows(true);
        s.addView(root);
        setContentView(s);
    }

    private void add(LinearLayout root, String title, String[][] items) {
        TextView t = new TextView(this);
        t.setText(title);
        t.setTextSize(22);
        t.setPadding(32, 32, 32, 16);
        root.addView(t);
        for (final String[] it : items) {
            Button btn = new Button(this);
            btn.setText(it[0]);
            btn.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle(it[0]).setMessage(it[1]).setPositiveButton("بستن", null).show());
            root.addView(btn);
        }
    }
}
