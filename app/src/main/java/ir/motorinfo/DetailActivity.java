package ir.motorinfo;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class DetailActivity extends Activity {
    int theme,bg,card,text,muted,accent,field;
    LinearLayout content;
    String title,description;
    boolean isCar;

    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        title=getIntent().getStringExtra("title");
        description=getIntent().getStringExtra("description");
        isCar=getIntent().getBooleanExtra("isCar",true);
        if(title==null)title="اطلاعات موتور";
        if(description==null)description="";
        theme=getSharedPreferences("motorinfo",MODE_PRIVATE).getInt("theme",0);
        palette(); build();
    }
    void palette(){
        if(theme==1){bg=Color.rgb(246,247,250);card=Color.WHITE;text=Color.rgb(27,35,48);muted=Color.rgb(111,121,137);accent=Color.rgb(22,126,104);field=Color.rgb(235,239,244);}
        else if(theme==2){bg=Color.rgb(10,22,42);card=Color.rgb(20,39,67);text=Color.rgb(239,246,255);muted=Color.rgb(164,184,211);accent=Color.rgb(67,154,255);field=Color.rgb(28,50,80);}
        else{bg=Color.rgb(17,19,24);card=Color.rgb(31,34,41);text=Color.rgb(248,249,251);muted=Color.rgb(166,171,181);accent=Color.rgb(255,132,48);field=Color.rgb(39,42,50);}
    }
    void build(){
        ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);scroll.setBackgroundColor(bg);
        content=new LinearLayout(this);content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(18),dp(14),dp(18),dp(32));content.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        scroll.addView(content);setContentView(scroll);
        LinearLayout bar=new LinearLayout(this);bar.setGravity(Gravity.CENTER_VERTICAL);
        TextView back=label("→ بازگشت",14,accent,true);back.setPadding(dp(12),dp(10),dp(12),dp(10));
        back.setOnClickListener(v->finish());bar.addView(back);
        TextView brand=label("موتورنامه",19,text,true);bar.addView(brand);
        content.addView(bar);
        TextView category=label(isCar?"دانشنامه موتور خودرو":"دانشنامه موتورسیکلت",12,accent,true);
        category.setPadding(0,dp(16),0,dp(7));content.addView(category);
        content.addView(label(title,26,text,true));
        TextView hint=label("راهنمای تصویری و آموزشی",13,muted,false);hint.setPadding(0,dp(5),0,dp(14));content.addView(hint);

        FrameLayout photoFrame=new FrameLayout(this);
        photoFrame.setBackground(round(field,22));
        ImageView photo=new ImageView(this);photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        photoFrame.addView(photo,new FrameLayout.LayoutParams(-1,-1));
        TextView fallback=label(isCar?"🚘":"🏍️",56,accent,true);fallback.setGravity(Gravity.CENTER);
        photoFrame.addView(fallback,new FrameLayout.LayoutParams(-1,-1));
        LinearLayout.LayoutParams fp=params(-1,220);fp.bottomMargin=dp(16);content.addView(photoFrame,fp);
        loadPhoto(photo,fallback);

        section("خلاصه موضوع",description);
        String[] extra=detailsFor(title,isCar);
        section("این بخش دقیقاً چیست؟",extra[0]);
        section("چطور کار می‌کند؟",extra[1]);
        section("اجزا و نکات مهم",extra[2]);
        section("نکات نگهداری و ایمنی",extra[3]);
        TextView note=label("توجه: این مطالب برای آموزش عمومی هستند. برای تعمیرات تخصصی، از دفترچه سازنده و تعمیرکار متخصص کمک بگیر.",12,muted,false);
        note.setPadding(dp(14),dp(14),dp(14),dp(14));note.setBackground(round(field,16));content.addView(note);
    }
    void section(String heading,String body){
        LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16),dp(15),dp(16),dp(15));box.setBackground(round(card,18));
        LinearLayout.LayoutParams p=params(-1,-2);p.bottomMargin=dp(12);content.addView(box,p);
        TextView h=label(heading,17,accent,true);box.addView(h);
        TextView t=label(body,14,text,false);t.setLineSpacing(dp(4),1f);t.setPadding(0,dp(9),0,0);box.addView(t);
    }
    String[] detailsFor(String t,boolean car){
        if(t.contains("چرخه")||t.contains("دوزمانه"))return new String[]{
            "چرخه احتراق، مجموعه مراحلی است که انرژی شیمیایی سوخت را به حرکت چرخشی میل‌لنگ تبدیل می‌کند.",
            "در موتور چهارزمانه، پیستون چهار مرحله مکش، تراکم، قدرت و تخلیه را طی می‌کند. سوپاپ‌ها ورود مخلوط هوا و سوخت و خروج دود را کنترل می‌کنند.",
            "پیستون، سیلندر، شاتون، میل‌لنگ، سوپاپ‌ها، میل‌سوپاپ و شمع از بخش‌های اصلی هستند. زمان‌بندی دقیق قطعات برای عملکرد درست ضروری است.",
            "از روغن با گرانروی توصیه‌شده استفاده کن، سرویس دوره‌ای را عقب نینداز و در صورت صدای غیرعادی یا افت قدرت، موتور را بررسی کن."
        };
        if(t.contains("قطعات"))return new String[]{
            "موتور از قطعات هماهنگی ساخته شده که هر کدام وظیفه مشخصی در تولید قدرت، کنترل دما و انتقال حرکت دارند.",
            "سوخت و هوا وارد محفظه احتراق می‌شوند؛ احتراق پیستون را حرکت می‌دهد و شاتون این حرکت را به چرخش میل‌لنگ تبدیل می‌کند.",
            "بلوک و سرسیلندر بدنه اصلی را می‌سازند؛ پیستون و رینگ در سیلندر حرکت می‌کنند؛ شاتون و میل‌لنگ نیرو را منتقل می‌کنند؛ سوپاپ‌ها جریان گازها را کنترل می‌کنند.",
            "نشتی روغن و آب، صدای ضربه، لرزش و چراغ هشدار را جدی بگیر. بازکردن موتور به ابزار و تخصص نیاز دارد."
        };
        if(t.contains("آرایش"))return new String[]{
            "آرایش سیلندرها شکل قرارگیری سیلندرها در بلوک موتور است و روی اندازه، وزن، لرزش و صدای موتور اثر می‌گذارد.",
            "در نوع خطی، سیلندرها در یک ردیف قرار دارند. در نوع V دو ردیف با زاویه نسبت به هم قرار می‌گیرند. در باکسر پیستون‌ها روبه‌روی هم حرکت می‌کنند.",
            "موتور خطی معمولاً ساده و کم‌هزینه‌تر است؛ V شکل می‌تواند جمع‌وجورتر باشد؛ باکسر مرکز ثقل پایینی دارد.",
            "هیچ آرایشی به‌تنهایی بهترین نیست؛ طراحی، حجم موتور، کاربرد و کیفیت ساخت مهم‌اند."
        };
        if(t.contains("جوش"))return new String[]{
            "جوش آوردن یعنی دمای موتور از محدوده کاری ایمن بالاتر رفته است. ادامه رانندگی می‌تواند به واشر سرسیلندر و قطعات داخلی آسیب بزند.",
            "مایع خنک‌کننده گرما را از موتور به رادیاتور می‌برد. فن و جریان هوا گرما را به محیط منتقل می‌کنند و ترموستات جریان را تنظیم می‌کند.",
            "رادیاتور، فن، واترپمپ، ترموستات، شیلنگ‌ها و مخزن انبساط اجزای مهم سیستم خنک‌کاری هستند.",
            "در جای امن توقف کن و اجازه بده موتور خنک شود. هرگز درِ رادیاتور داغ را باز نکن. در صورت تکرار، خودرو باید بررسی تخصصی شود."
        };
        if(t.contains("روشن"))return new String[]{
            "روشن نشدن می‌تواند از سیستم برق، سوخت‌رسانی، جرقه یا سیستم ضدسرقت ناشی شود.",
            "باتری برق استارت را فراهم می‌کند؛ پمپ سوخت بنزین را می‌رساند و شمع مخلوط را مشتعل می‌کند.",
            "باتری و سرباتری، فیوزها، استارت، پمپ سوخت، شمع و سنسورها از موارد قابل بررسی هستند.",
            "از اتصال کوتاه و دستکاری سیم‌کشی خودداری کن. اگر بوی سوخت یا دود دیدی، استارت‌زدن را متوقف کن."
        };
        if(t.contains("دود"))return new String[]{
            "رنگ دود اگزوز می‌تواند سرنخی درباره وضعیت احتراق و سلامت موتور باشد؛ البته تشخیص قطعی به بررسی نیاز دارد.",
            "دود آبی معمولاً به سوختن روغن، دود سیاه به مخلوط بیش از حد غنی و بخار سفید مداوم می‌تواند به ورود مایع خنک‌کننده اشاره کند.",
            "سطح روغن و مایع خنک‌کننده، شمع‌ها، فیلتر هوا و در صورت نیاز کمپرس سیلندر باید بررسی شوند.",
            "اگر دود غلیظ و مداوم است یا موتور بد کار می‌کند، رانندگی را ادامه نده و خودرو را به تعمیرکار نشان بده."
        };
        if(t.contains("خنک"))return new String[]{
            "سیستم خنک‌کاری دمای موتور را در محدوده مناسب نگه می‌دارد تا قطعات آسیب نبینند.",
            "در هواخنک، جریان هوا گرما را از پره‌های سیلندر می‌گیرد. در آب‌خنک، مایع خنک‌کننده گرما را به رادیاتور منتقل می‌کند.",
            "پره‌ها، رادیاتور، فن، واترپمپ، ترموستات و مسیرهای عبور مایع از اجزای مهم هستند.",
            "سطح مایع و تمیزی رادیاتور را طبق دفترچه بررسی کن. روی موتور داغ آب سرد نریز."
        };
        if(t.contains("زنجیر"))return new String[]{
            "زنجیر نیروی خروجی گیربکس را به چرخ عقب موتورسیکلت منتقل می‌کند.",
            "چرخ‌دنده جلو زنجیر را می‌چرخاند و زنجیر چرخ‌دنده عقب و چرخ را به حرکت درمی‌آورد.",
            "زنجیر، دنده جلو و عقب، تنظیم‌کننده‌های کشش و محافظ زنجیر اجزای اصلی‌اند.",
            "کشش و روغن‌کاری را طبق دفترچه کنترل کن. پیش از لمس زنجیر موتور را خاموش کن و دست را از چرخ‌دنده دور نگه دار."
        };
        if(t.contains("روغن"))return new String[]{
            "روغن موتور اصطکاک را کاهش می‌دهد، گرما را جابه‌جا می‌کند و به پاکیزگی قطعات داخلی کمک می‌کند.",
            "پمپ روغن، روغن را در کانال‌ها به یاتاقان‌ها و بخش‌های متحرک می‌رساند و سپس روغن به کارتل برمی‌گردد.",
            "روغن مناسب، فیلتر روغن و مسیرهای روغن‌رسانی برای سلامت موتور ضروری‌اند.",
            "نوع روغن و فاصله تعویض را از دفترچه سازنده انتخاب کن و سطح روغن را در شرایط توصیه‌شده اندازه بگیر."
        };
        return new String[]{
            "این سامانه یکی از بخش‌های مهم عملکرد مطمئن و ایمن موتور است و اجزای آن باید هماهنگ کار کنند.",
            "نیروی تولیدشده در موتور از راه مجموعه قطعات مکانیکی و الکتریکی به عملکرد نهایی وسیله نقلیه تبدیل می‌شود.",
            "قطعات اصلی را از نظر فرسودگی، نشتی، اتصال و عملکرد دوره‌ای بررسی کن و از قطعات استاندارد استفاده کن.",
            "سرویس منظم و رعایت دستورالعمل سازنده بهترین راه افزایش عمر قطعات است. تعمیرات تخصصی را به فرد ماهر بسپار."
        };
    }
    void loadPhoto(ImageView target,TextView fallback){
        final String url=isCar
            ?"https://images.unsplash.com/photo-1486262715619-67b85e0b08d3?w=1200&auto=format&fit=crop&q=85"
            :"https://images.unsplash.com/photo-1558981806-ec527fa84c39?w=1200&auto=format&fit=crop&q=85";
        new Thread(()->{
            try{
                HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();
                c.setConnectTimeout(9000);c.setReadTimeout(12000);c.setInstanceFollowRedirects(true);
                Bitmap bmp=BitmapFactory.decodeStream(c.getInputStream());c.disconnect();
                if(bmp!=null)runOnUiThread(()->{target.setImageBitmap(bmp);fallback.setVisibility(View.GONE);});
            }catch(Exception ignored){}
        }).start();
    }
    TextView label(String s,int size,int color,boolean bold){
        TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;
    }
    GradientDrawable round(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
    LinearLayout.LayoutParams params(int w,int h){return new LinearLayout.LayoutParams(w<0?w:dp(w),h<0?h:dp(h));}
    int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
}