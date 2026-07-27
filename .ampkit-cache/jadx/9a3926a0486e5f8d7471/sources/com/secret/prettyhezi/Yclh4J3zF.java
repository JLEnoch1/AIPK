package com.secret.prettyhezi;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.CursorLoader;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.controls.a0;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.controls.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import okhttp3.HttpUrl;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class Yclh4J3zF extends Activity {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f8216m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static ArrayList f8217n = new ArrayList(10);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static Point f8218o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f8219p = "keyLanguage";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f8225g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8220b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8221c = Color.parseColor("#ff00aa00");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f8222d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8223e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f8224f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.secret.AD.d f8226h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.secret.AD.d f8227i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Dialog f8228j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Runnable f8229k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    r f8230l = null;

    class a implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f8231b;

        a(s sVar) {
            this.f8231b = sVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            this.f8231b.a();
        }
    }

    class b implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LinearLayout f8233b;

        b(LinearLayout linearLayout) {
            this.f8233b = linearLayout;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            Object tag = this.f8233b.getTag();
            Yclh4J3zF yclh4J3zF = Yclh4J3zF.this;
            if (tag == yclh4J3zF.f8228j) {
                yclh4J3zF.f8228j = null;
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinearLayout f8235a;

        c(LinearLayout linearLayout) {
            this.f8235a = linearLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object tag = this.f8235a.getTag();
            Dialog dialog = Yclh4J3zF.this.f8228j;
            if (tag == dialog) {
                try {
                    dialog.dismiss();
                } catch (Exception unused) {
                }
                Yclh4J3zF.this.f8228j = null;
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f8237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8238b;

        d(Bitmap bitmap, String str) {
            this.f8237a = bitmap;
            this.f8238b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00ab A[LOOP:0: B:18:0x00a9->B:19:0x00ab, LOOP_END] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i6;
            Bitmap bitmapDecodeFile;
            int iRandom;
            int width;
            int height;
            float fMax = Math.max(this.f8237a.getWidth() / 1024.0f, this.f8237a.getHeight() / 1024.0f);
            if (fMax < 1.0f) {
                fMax = 1.0f;
            }
            int width2 = (int) (this.f8237a.getWidth() / fMax);
            int height2 = (int) (this.f8237a.getHeight() / fMax);
            Paint paint = new Paint();
            paint.setColor(Color.parseColor("#ff0000"));
            paint.setTextSize(24.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            int i7 = 1;
            canvas.drawBitmap(Bitmap.createScaledBitmap(this.f8237a, width2, height2, true), 0.0f, 0.0f, paint);
            int i8 = 20;
            try {
                bitmapDecodeFile = BitmapFactory.decodeFile(this.f8238b);
                iRandom = (int) (Math.random() * 4.0d);
            } catch (Exception unused) {
            }
            if (iRandom == 0) {
                width = 20;
            } else {
                if (iRandom != 1) {
                    if (iRandom == 2) {
                        height = (height2 - 20) - bitmapDecodeFile.getHeight();
                        width = 20;
                    } else {
                        width = (width2 - 20) - bitmapDecodeFile.getWidth();
                        height = (height2 - 20) - bitmapDecodeFile.getHeight();
                    }
                    canvas.translate(width, height);
                    canvas.drawBitmap(bitmapDecodeFile, 0.0f, 0.0f, paint);
                    canvas.translate(-width, -height);
                    i6 = 0;
                    while (i6 < i8) {
                        int iRandom2 = ((int) (Math.random() * ((double) (width2 - 5)))) + i7;
                        int iRandom3 = ((int) (Math.random() * ((double) (height2 - 5)))) + i7;
                        paint.setColor(Color.argb(5, (int) (Math.random() * 255.0d), (int) (Math.random() * 255.0d), (int) (255.0d * Math.random())));
                        canvas.drawPoint(iRandom2, iRandom3, paint);
                        i6++;
                        i8 = 20;
                        i7 = 1;
                    }
                    Yclh4J3zF.this.k(bitmapCreateBitmap);
                }
                width = (width2 - 20) - bitmapDecodeFile.getWidth();
            }
            height = 20;
            canvas.translate(width, height);
            canvas.drawBitmap(bitmapDecodeFile, 0.0f, 0.0f, paint);
            canvas.translate(-width, -height);
            i6 = 0;
            while (i6 < i8) {
            }
            Yclh4J3zF.this.k(bitmapCreateBitmap);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f8240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8241b;

        e(Bitmap bitmap, String str) {
            this.f8240a = bitmap;
            this.f8241b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream fileOutputStream;
            String str = "BeautyBox_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".jpg";
            StringBuilder sb = new StringBuilder();
            String str2 = File.separator;
            sb.append(str2);
            sb.append("BeautyBox");
            String string = sb.toString();
            String str3 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString() + string;
            String str4 = str3 + str2 + str;
            try {
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 29) {
                    ContentResolver contentResolver = Yclh4J3zF.this.getContentResolver();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + string);
                    fileOutputStream = contentResolver.openOutputStream(contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues));
                } else {
                    File file = new File(str3);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    fileOutputStream = new FileOutputStream(new File(str3, str));
                }
                if (fileOutputStream != null) {
                    this.f8240a.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                    if (i6 < 29) {
                        Yclh4J3zF.this.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str4)));
                    }
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            String str5 = this.f8241b;
            if (str5 == null || str5.length() == 0) {
                str5 = "Saved to " + str4;
            }
            Yclh4J3zF.this.I(str5);
        }
    }

    class f extends s {
        f() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            Yclh4J3zF.this.requestPermissions(com.secret.prettyhezi.Device.a.p(), 3);
        }
    }

    class g implements com.secret.prettyhezi.e {
        g() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            Yclh4J3zF yclh4J3zF;
            String str;
            Yclh4J3zF.this.k0();
            if (i6 == 200) {
                if (MainApplication.f6868r.r().bindstatus == 0) {
                    yclh4J3zF = Yclh4J3zF.this;
                    str = "当前设备是绑定设备，你可以继续操作进行下一步";
                } else {
                    yclh4J3zF = Yclh4J3zF.this;
                    str = "当前设备不是绑定设备，请在绑定的设备上进行本操作";
                }
                yclh4J3zF.E(str, null, false);
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f8245a;

        h(r rVar) {
            this.f8245a = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF yclh4J3zF;
            Intent intentCreateChooser;
            Yclh4J3zF.this.f8230l = this.f8245a;
            boolean z5 = g4.f.a().d("keySupportPick", 0) == 0;
            try {
                if (z5) {
                    intentCreateChooser = new Intent("android.intent.action.PICK");
                    intentCreateChooser.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
                    yclh4J3zF = Yclh4J3zF.this;
                } else {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("image/*");
                    yclh4J3zF = Yclh4J3zF.this;
                    intentCreateChooser = Intent.createChooser(intent, "选择一张图片");
                }
                yclh4J3zF.startActivityForResult(intentCreateChooser, 2);
            } catch (Exception unused) {
                if (z5) {
                    g4.f.a().o("keySupportPick", 1);
                }
                r rVar = Yclh4J3zF.this.f8230l;
                if (rVar != null) {
                    rVar.a();
                }
            }
        }
    }

    class i extends s {
        i() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            Yclh4J3zF.this.m0();
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            Yclh4J3zF.this.N0(CfTs9fWO.class);
        }
    }

    class j extends s {
        j() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            Yclh4J3zF.this.finish();
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF.this.k0();
        }
    }

    class l implements DialogInterface.OnDismissListener {
        l() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            Yclh4J3zF yclh4J3zF = Yclh4J3zF.this;
            if (yclh4J3zF.f8224f && yclh4J3zF.f8223e == 2) {
                Yclh4J3zF.this.f8224f = false;
            }
        }
    }

    class m extends g4.e {
        m() {
        }

        @Override // g4.e
        public void a(View view) {
            Yclh4J3zF.this.w0();
        }
    }

    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        public void a(View view) {
            Yclh4J3zF.this.v0();
        }
    }

    class o extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f8253d;

        o(String str) {
            this.f8253d = str;
        }

        @Override // g4.e
        public void a(View view) {
            Yclh4J3zF.g(this.f8253d);
            Yclh4J3zF.this.I("已复制到剪贴板");
        }
    }

    class p implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f8256b;

        p(com.secret.prettyhezi.controls.x xVar, s sVar) {
            this.f8255a = xVar;
            this.f8256b = sVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            s sVar;
            if (!Yclh4J3zF.this.j(this.f8255a) || (sVar = this.f8256b) == null) {
                return;
            }
            sVar.b();
        }
    }

    class q implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f8259b;

        q(com.secret.prettyhezi.controls.x xVar, s sVar) {
            this.f8258a = xVar;
            this.f8259b = sVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            s sVar;
            if (!Yclh4J3zF.this.j(this.f8258a) || (sVar = this.f8259b) == null) {
                return;
            }
            if (i6 == 0) {
                sVar.a();
            } else if (i6 == 1) {
                sVar.b();
            }
        }
    }

    public interface r {
        void a();

        void b(Bitmap bitmap);
    }

    public static class s {
        public void a() {
        }

        public void b() {
        }
    }

    private String K() {
        Locale locale = Build.VERSION.SDK_INT >= 24 ? getResources().getConfiguration().getLocales().get(0) : getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        if (locale.getCountry().length() > 0) {
            language = language + "-" + locale.getCountry();
        }
        return language.equals("zh-CN") ? "zh" : language.startsWith("zh") ? "zh-rTW" : "en";
    }

    public static void S(Yclh4J3zF yclh4J3zF, LinearLayout linearLayout, int i6, float f6, int i7, int i8, int i9) {
        View view = new View(yclh4J3zF);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(2);
        gradientDrawable.setStroke(g4.h.r(f6), i6, g4.h.r(4.0f), g4.h.r(4.0f));
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, j0(f6 + 1.0f));
        layoutParams.leftMargin = j0(i7);
        layoutParams.topMargin = j0(i8);
        layoutParams.rightMargin = j0(i9);
        linearLayout.addView(view, layoutParams);
    }

    public static void g(String str) {
        ((ClipboardManager) g4.h.j().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", str));
    }

    public static GradientDrawable g0(int i6, float f6) {
        return h0(i6, f6, 0, 0.0f);
    }

    public static GradientDrawable h0(int i6, float f6, int i7, float f7) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i6);
        gradientDrawable.setCornerRadius(j0(f6));
        if (f7 > 0.0f) {
            gradientDrawable.setStroke(j0(f7), i7);
        }
        return gradientDrawable;
    }

    public static int j0(float f6) {
        return g4.h.r(f6);
    }

    public static String m() {
        ClipData.Item itemAt;
        ClipData primaryClip = ((ClipboardManager) g4.h.j().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null) {
            return null;
        }
        return itemAt.getText().toString();
    }

    public void A(String str) {
        J(str, Color.parseColor("#cc000000"));
    }

    public void A0(Class cls) {
        boolean z5;
        int size = f8217n.size() - 1;
        while (true) {
            if (size < 0) {
                z5 = false;
                break;
            } else {
                if (((Activity) f8217n.get(size)).getClass() == cls) {
                    z5 = true;
                    break;
                }
                size--;
            }
        }
        if (!z5) {
            N0(cls);
            return;
        }
        for (int size2 = f8217n.size() - 1; size2 >= 0; size2--) {
            Activity activity = (Activity) f8217n.get(size2);
            if (activity.getClass() == cls) {
                return;
            }
            activity.finish();
        }
    }

    public void AnimateZoomOut(View view) {
        f(view, 1.5f);
    }

    public void B(a0.f fVar) {
        View a0Var = new a0(this, 0, fVar);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(324.0f), g4.h.r(380.0f));
        layoutParams.addRule(13, -1);
        a0Var.setLayoutParams(layoutParams);
        y(a0Var, null, false);
    }

    public FrameLayout B0(int i6, int i7) {
        FrameLayout frameLayout = new FrameLayout(this);
        x(frameLayout, i6, i7);
        return frameLayout;
    }

    public com.secret.prettyhezi.controls.x C(String str, s sVar, boolean z5) {
        return D(str, new String[]{t0(R.string.cancel), t0(R.string.ok)}, sVar, z5);
    }

    public LinearLayout C0(int i6, int i7) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        x(linearLayout, i6, i7);
        return linearLayout;
    }

    public com.secret.prettyhezi.controls.x D(String str, String[] strArr, s sVar, boolean z5) {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        xVar.f(str);
        xVar.d(strArr, new q(xVar, sVar));
        y(xVar, sVar, z5);
        return xVar;
    }

    public LinearLayout D0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#ececec"));
        setContentView(linearLayout);
        return linearLayout;
    }

    public com.secret.prettyhezi.controls.x E(String str, s sVar, boolean z5) {
        return F(str, null, sVar, z5);
    }

    public RelativeLayout E0(int i6, int i7) {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        x(relativeLayout, i6, i7);
        return relativeLayout;
    }

    public com.secret.prettyhezi.controls.x F(String str, String str2, s sVar, boolean z5) {
        return G(str, str2, t0(R.string.ok), sVar, z5);
    }

    public RelativeLayout F0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(Color.parseColor("#ececec"));
        setContentView(relativeLayout);
        return relativeLayout;
    }

    public com.secret.prettyhezi.controls.x G(String str, String str2, String str3, s sVar, boolean z5) {
        return H(str, str2, str3, sVar, z5, 0);
    }

    public void G0(int i6) {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i6);
        this.f8221c = i6;
    }

    public com.secret.prettyhezi.controls.x H(String str, String str2, String str3, s sVar, boolean z5, int i6) {
        if (isFinishing() || isDestroyed()) {
            return null;
        }
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        if (str2 == null || str2.length() <= 0) {
            xVar.f(str);
        } else {
            xVar.i(str, str2);
        }
        xVar.d(new String[]{str3}, new p(xVar, sVar));
        if (i6 > 0) {
            xVar.c(0, i6);
        }
        y(xVar, sVar, z5);
        return xVar;
    }

    public void H0() {
        L0(null, 2);
    }

    public void I(String str) {
        A(str);
    }

    protected void I0() {
        if (g4.f.a().c().length() > 10) {
            TT1Mz2uDC.S0(this, false);
        }
    }

    public void J(String str, int i6) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        boolean zAreNotificationsEnabled = Build.VERSION.SDK_INT >= 24 ? ((NotificationManager) getSystemService("notification")).areNotificationsEnabled() : true;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setBackground(g0(i6, 12.0f));
        TextView textViewC = g4.d.c(this, 18, -1, str, 17);
        textViewC.setPadding(g4.h.r(20.0f), g4.h.r(16.0f), g4.h.r(20.0f), g4.h.r(16.0f));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(-2, -2));
        if (zAreNotificationsEnabled) {
            Toast toast = new Toast(this);
            toast.setGravity(17, 0, 0);
            toast.setDuration(0);
            toast.setView(linearLayout);
            toast.show();
            return;
        }
        Dialog dialog = this.f8228j;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception unused) {
            }
            this.f8228j = null;
        }
        Dialog dialog2 = new Dialog(this, R.style.TransparentDialog);
        this.f8228j = dialog2;
        dialog2.setContentView(linearLayout);
        Window window = this.f8228j.getWindow();
        window.addFlags(8);
        window.addFlags(32);
        window.addFlags(16);
        window.setLayout(-2, -2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        window.setAttributes(attributes);
        this.f8228j.setCancelable(true);
        this.f8228j.setOnDismissListener(new b(linearLayout));
        linearLayout.setTag(this.f8228j);
        linearLayout.postDelayed(new c(linearLayout), 1000L);
        this.f8228j.show();
    }

    public void J0() {
        K0(null);
    }

    public void K0(String str) {
        L0(str, 1);
    }

    public void L0(String str, int i6) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        this.f8225g = str;
        showDialog(i6);
        this.f8224f = true;
        this.f8223e = i6;
    }

    public RelativeLayout M(LinearLayout linearLayout) {
        RelativeLayout relativeLayoutB0 = b0();
        linearLayout.addView(relativeLayoutB0, new LinearLayout.LayoutParams(-1, g4.h.r(52.0f)));
        return relativeLayoutB0;
    }

    public boolean M0() {
        return this.f8224f;
    }

    public RelativeLayout N(LinearLayout linearLayout, String str) {
        RelativeLayout relativeLayoutC0 = c0(str);
        linearLayout.addView(relativeLayoutC0, new LinearLayout.LayoutParams(-1, g4.h.r(52.0f)));
        return relativeLayoutC0;
    }

    public void N0(Class cls) {
        startActivity(new Intent(this, (Class<?>) cls));
    }

    public RelativeLayout O(LinearLayout linearLayout, String str, String str2, View.OnClickListener onClickListener) {
        RelativeLayout relativeLayoutN = N(linearLayout, str);
        TextView textViewB = g4.d.b(this, 16.0f, Color.parseColor("#333333"), str2);
        textViewB.setTextColor(g4.h.q(Color.parseColor("#333333"), -16777216, -7829368, -7829368));
        textViewB.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        textViewB.setGravity(17);
        textViewB.setTextAlignment(4);
        textViewB.setBackground(g4.h.f(0, Color.parseColor("#f0f0f0")));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(11, -1);
        relativeLayoutN.addView(textViewB, layoutParams);
        textViewB.setId(13);
        textViewB.setOnClickListener(onClickListener);
        return relativeLayoutN;
    }

    public void O0(Class cls, long j6) {
        Intent intent = new Intent(this, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putLong("id", j6);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public RelativeLayout P(LinearLayout linearLayout, String str) {
        RelativeLayout relativeLayoutD0 = d0(str);
        linearLayout.addView(relativeLayoutD0, new LinearLayout.LayoutParams(-1, g4.h.r(52.0f)));
        return relativeLayoutD0;
    }

    public void P0(Class cls, long j6, int i6) {
        Intent intent = new Intent(this, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putLong("id", j6);
        bundle.putInt("type", i6);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public RelativeLayout Q(LinearLayout linearLayout, String str) {
        RelativeLayout relativeLayoutN = N(linearLayout, str);
        z zVar = new z(this, R.drawable.ic_settings);
        int iR = g4.h.r(12.0f);
        zVar.setPadding(iR, iR, iR, iR);
        zVar.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#cccccc"), 4.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(52.0f), -1);
        layoutParams.addRule(21, -1);
        relativeLayoutN.addView(zVar, layoutParams);
        zVar.setOnClickListener(new n());
        return relativeLayoutN;
    }

    public void Q0(Class cls, long j6, int i6, int i7) {
        Intent intent = new Intent(this, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putLong("id", j6);
        bundle.putInt("type", i6);
        bundle.putInt("extra", i7);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void R(LinearLayout linearLayout, int i6, float f6, int i7, int i8, int i9) {
        S(this, linearLayout, i6, f6, i7, i8, i9);
    }

    protected void R0(String str) {
        Locale locale;
        Resources resources = getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        str.hashCode();
        switch (str) {
            case "zh-rTW":
                locale = Locale.TRADITIONAL_CHINESE;
                break;
            case "en":
                locale = Locale.ENGLISH;
                break;
            case "zh":
                locale = Locale.CHINESE;
                break;
            default:
                locale = Locale.US;
                break;
        }
        configuration.locale = locale;
        resources.updateConfiguration(configuration, displayMetrics);
        com.secret.prettyhezi.c.a(str);
    }

    public void RemoveParentScrollView(View view) {
        ScrollView scrollView;
        ViewParent parent;
        ViewParent parent2 = view.getParent();
        if (parent2 == null || !(parent2 instanceof ScrollView) || (parent = (scrollView = (ScrollView) parent2).getParent()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
        scrollView.removeView(view);
        ((ViewGroup) parent).addView(view, layoutParams);
    }

    public void T(LinearLayout linearLayout, String str) {
        W(linearLayout, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#666666"), str);
        textViewB.setPadding(g4.h.r(12.0f), 0, 0, 0);
        textViewB.setBackgroundColor(Color.parseColor("#dddddd"));
        textViewB.setGravity(16);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
        W(linearLayout, Color.parseColor("#cccccc"), 0.5f, 0, 0);
    }

    public LinearLayout U(LinearLayout linearLayout, String str) {
        T(linearLayout, str);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout2;
    }

    public TextView V(LinearLayout linearLayout, String str, int i6, int i7) {
        TextView textViewB = g4.d.b(this, 16.0f, -1, str);
        textViewB.setGravity(17);
        textViewB.setBackground(g4.h.e(g0(Color.parseColor("#ff0000"), 2.5f), g0(Color.parseColor("#aa0000"), 2.5f), g0(Color.parseColor("#cccccc"), 2.5f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, j0(42.0f));
        float f6 = i7;
        layoutParams.setMargins(j0(f6), j0(i6), j0(f6), 0);
        linearLayout.addView(textViewB, layoutParams);
        return textViewB;
    }

    public void W(LinearLayout linearLayout, int i6, float f6, int i7, int i8) {
        View view = new View(this);
        view.setBackgroundColor(i6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, j0(f6));
        layoutParams.leftMargin = j0(i7);
        layoutParams.topMargin = j0(i8);
        linearLayout.addView(view, layoutParams);
    }

    public void X(LinearLayout linearLayout, int i6, float f6, int i7, int i8, int i9) {
        View view = new View(this);
        view.setBackgroundColor(i6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, j0(f6));
        layoutParams.leftMargin = j0(i7);
        layoutParams.topMargin = j0(i8);
        layoutParams.rightMargin = j0(i9);
        linearLayout.addView(view, layoutParams);
    }

    public boolean Y() {
        com.secret.prettyhezi.Server.a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null || a0VarR.grade != 0) {
            return false;
        }
        com.secret.prettyhezi.User.g.j(this);
        return true;
    }

    void Z() {
        if (f8217n.size() > 7) {
            for (int i6 = 1; i6 < f8217n.size() - 2; i6++) {
                Activity activity = (Activity) f8217n.get(i6);
                if (!(activity instanceof ZIgnJ)) {
                    activity.finish();
                    return;
                }
            }
        }
    }

    public void a0() {
        for (int size = f8217n.size() - 1; size >= 0; size--) {
            ((Activity) f8217n.get(size)).finish();
        }
    }

    public RelativeLayout b0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(-1);
        com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(new z(this, R.drawable.ic_back), 32, 32);
        uVarA.setBackground(g4.h.d(new ColorDrawable(-1), g4.h.b(Color.parseColor("#cccccc"), 20.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
        layoutParams.leftMargin = g4.h.r(6.0f);
        layoutParams.addRule(15, -1);
        relativeLayout.addView(uVarA, layoutParams);
        uVarA.setId(11);
        uVarA.setOnClickListener(new m());
        return relativeLayout;
    }

    public RelativeLayout c0(String str) {
        RelativeLayout relativeLayoutB0 = b0();
        TextView textViewB = g4.d.b(this, 18.0f, Color.parseColor("#333333"), str);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        relativeLayoutB0.addView(textViewB, layoutParams);
        textViewB.setId(12);
        return relativeLayoutB0;
    }

    public void d() {
        if (this.f8222d <= 0 || MainApplication.f() <= 0) {
            return;
        }
        MainApplication.f6868r.f6879h += ((System.currentTimeMillis() / 1000) - this.f8222d) - 1;
        this.f8222d = System.currentTimeMillis() / 1000;
    }

    public RelativeLayout d0(String str) {
        RelativeLayout relativeLayoutB0 = b0();
        TextView textViewB = g4.d.b(this, 18.0f, Color.parseColor("#333333"), str);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15, -1);
        layoutParams.leftMargin = g4.h.r(80.0f);
        relativeLayoutB0.addView(textViewB, layoutParams);
        textViewB.setId(12);
        return relativeLayoutB0;
    }

    public LinearLayout e(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setScrollBarSize(0);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        scrollView.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout2;
    }

    public RotateAnimation e0() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 3600.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(8000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        return rotateAnimation;
    }

    public void f(View view, float f6) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f6, 1.0f, f6, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setRepeatCount(2);
        scaleAnimation.setRepeatMode(2);
        view.clearAnimation();
        view.startAnimation(scaleAnimation);
    }

    public View f0() {
        View view = new View(this);
        view.setBackgroundResource(R.drawable.ic_waiting);
        view.startAnimation(e0());
        return view;
    }

    public TextView h(String str, String str2) {
        TextView textViewC = g4.d.c(this, 16, -1, str, 17);
        textViewC.setPadding(g4.h.r(10.0f), 0, g4.h.r(10.0f), 0);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#555555"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        textViewC.setLayoutParams(new LinearLayout.LayoutParams(-2, g4.h.r(36.0f)));
        textViewC.setOnClickListener(new o(str2));
        return textViewC;
    }

    protected String i() {
        String strI = g4.f.a().i(f8219p, HttpUrl.FRAGMENT_ENCODE_SET);
        if (strI.length() != 0) {
            return strI;
        }
        String strK = K();
        g4.f.a().q("keySysLanguage", strK);
        v(strK);
        return strK;
    }

    Bitmap i0(String str) {
        if (str == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
            int i6 = options.outWidth;
            if (i6 == 0) {
                return null;
            }
            float fMax = Math.max(Math.min(i6 / 1024.0f, options.outHeight / 1024.0f) + 0.2f, 1.0f);
            int i7 = 0;
            options.inJustDecodeBounds = false;
            options.inSampleSize = (int) fMax;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 6) {
                i7 = 90;
            } else if (attributeInt == 3) {
                i7 = 180;
            } else if (attributeInt == 8) {
                i7 = 270;
            }
            if (i7 == 0) {
                return bitmapDecodeFile;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i7);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
            bitmapDecodeFile.recycle();
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean j(View view) {
        Object tag = view.getTag();
        if (tag == null) {
            return false;
        }
        view.setTag(null);
        ((AlertDialog) tag).dismiss();
        return true;
    }

    public void k(Bitmap bitmap) {
        l(bitmap, null);
    }

    public void k0() {
        if (this.f8224f) {
            this.f8224f = false;
            removeDialog(this.f8223e);
            this.f8223e = 0;
            this.f8225g = null;
        }
    }

    public void l(Bitmap bitmap, String str) {
        s(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new e(bitmap, str));
    }

    public void l0() {
        runOnUiThread(new k());
    }

    public void m0() {
        for (int size = f8217n.size() - 1; size >= 0; size--) {
            ((Yclh4J3zF) f8217n.get(size)).finish();
        }
        f8217n.clear();
        System.exit(0);
    }

    public String n() {
        return HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public View n0() {
        return findViewById(android.R.id.content);
    }

    public Point o() {
        Point point = f8218o;
        if (point != null) {
            return point;
        }
        f8218o = new Point();
        getWindowManager().getDefaultDisplay().getRealSize(f8218o);
        return f8218o;
    }

    public View o0() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onActivityResult(int i6, int i7, Intent intent) {
        if (i6 == 2) {
            if (i7 != -1) {
                this.f8230l.a();
            } else {
                Uri data = intent.getData();
                Bitmap bitmapI0 = i0(data.getPath());
                if (bitmapI0 == null) {
                    try {
                        Cursor cursorQuery = getContentResolver().query(data, null, null, null, null);
                        cursorQuery.moveToFirst();
                        String string = cursorQuery.getString(1);
                        if (string != null) {
                            bitmapI0 = i0(string);
                        }
                        cursorQuery.close();
                    } catch (Exception unused) {
                        bitmapI0 = null;
                    }
                }
                if (bitmapI0 == null) {
                    try {
                        Cursor cursorLoadInBackground = new CursorLoader(this, data, new String[]{"_data"}, null, null, null).loadInBackground();
                        int columnIndexOrThrow = cursorLoadInBackground.getColumnIndexOrThrow("_data");
                        cursorLoadInBackground.moveToFirst();
                        String string2 = cursorLoadInBackground.getString(columnIndexOrThrow);
                        cursorLoadInBackground.close();
                        if (string2 != null) {
                            bitmapI0 = i0(string2);
                        }
                    } catch (Exception unused2) {
                        bitmapI0 = null;
                    }
                }
                if (bitmapI0 == null) {
                    try {
                        bitmapI0 = MediaStore.Images.Media.getBitmap(getContentResolver(), data);
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        bitmapI0 = null;
                    }
                }
                if (bitmapI0 != null) {
                    this.f8230l.b(bitmapI0);
                }
            }
            this.f8230l = null;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g4.h.n(this);
        R0(i());
        f8217n.add(this);
        if (p0.e.b().f()) {
            m0();
        }
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().build());
        Z();
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i6) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setBackground(g0(Color.parseColor("#cc000000"), 5.0f));
        linearLayout.setPadding(j0(20.0f), j0(10.0f), j0(20.0f), j0(10.0f));
        linearLayout.setGravity(16);
        linearLayout.addView(f0(), new LinearLayout.LayoutParams(j0(34.0f), j0(34.0f)));
        String str = this.f8225g;
        if (str != null && str.length() > 0) {
            TextView textViewB = g4.d.b(this, 16.0f, Color.parseColor("#fff0f0f0"), this.f8225g);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = j0(15.0f);
            linearLayout.addView(textViewB, layoutParams);
        }
        Dialog dialog = new Dialog(this, R.style.loading_dialog);
        if (i6 == 2) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(false);
        } else {
            dialog.setCancelable(false);
        }
        dialog.setContentView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        dialog.setOnDismissListener(new l());
        return dialog;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        f8217n.remove(this);
        com.secret.AD.d dVar = this.f8227i;
        if (dVar != null) {
            dVar.b();
        }
        com.secret.AD.d dVar2 = this.f8226h;
        if (dVar2 != null) {
            dVar2.b();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        d();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 1) {
            if (i6 != 3) {
                return;
            }
            if (!q0(com.secret.prettyhezi.Device.a.p())) {
                com.secret.prettyhezi.User.f.j(this);
                return;
            } else {
                J0();
                com.secret.prettyhezi.Device.a.f(new g());
                return;
            }
        }
        com.secret.prettyhezi.Device.a.e();
        if (iArr.length <= 0 || iArr[0] != 0) {
            this.f8229k = null;
            com.secret.prettyhezi.User.f.l(this, "请在设置中允许本App使用存储权限，不然无法保持图片到本地，或者上传本地图片", null);
            return;
        }
        Runnable runnable = this.f8229k;
        if (runnable != null) {
            runnable.run();
            this.f8229k = null;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f8222d = System.currentTimeMillis() / 1000;
        g4.h.n(this);
        com.secret.prettyhezi.Device.a.o();
        if (!f8216m && u0() && (!(this instanceof TT1Mz2uDC) || ((TT1Mz2uDC) this).f7363q)) {
            I0();
        }
        if (!f8216m) {
            com.secret.prettyhezi.Device.a.h();
        }
        f8216m = true;
        com.secret.AD.d dVar = this.f8227i;
        if (dVar != null) {
            dVar.setVisibility(0);
        }
        com.secret.AD.d dVar2 = this.f8226h;
        if (dVar2 != null) {
            dVar2.setVisibility(0);
        }
        com.secret.prettyhezi.i iVar = com.secret.prettyhezi.i.f8614j;
        if (iVar != null) {
            iVar.u(this);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        boolean z5 = !g4.h.P();
        f8216m = z5;
        if (z5) {
            return;
        }
        g4.b.b();
    }

    public String p() {
        Point pointO = o();
        return pointO.x + "x" + pointO.y;
    }

    public boolean p0(String str) {
        return Build.VERSION.SDK_INT < 23 || checkSelfPermission(str) == 0;
    }

    public void q(String str) {
        z(str);
    }

    public boolean q0(String[] strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        for (String str : strArr) {
            if (checkSelfPermission(str) != 0) {
                return false;
            }
        }
        return true;
    }

    public void r() {
        E("你曾经绑定过设备，支付密码只能在绑定设备上使用，需要存储权限确认当前设备是否是绑定设备", new f(), false);
    }

    public void r0(EditText editText) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 2);
        }
    }

    public void s(String[] strArr, Runnable runnable) {
        int length = strArr.length;
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                z5 = true;
                break;
            } else if (!p0(strArr[i6])) {
                break;
            } else {
                i6++;
            }
        }
        if (z5) {
            runnable.run();
        } else {
            this.f8229k = runnable;
            requestPermissions(strArr, 1);
        }
    }

    public void s0() {
        o0().setSystemUiVisibility(5894);
        if (o0().getParent() != null) {
            o0().getParent().recomputeViewAttributes(o0());
        }
    }

    public void t(Bitmap bitmap) {
        u(bitmap, com.secret.prettyhezi.share.m.f9233a);
    }

    public String t0(int i6) {
        return getResources().getString(i6);
    }

    public void u(Bitmap bitmap, String str) {
        s(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new d(bitmap, str));
    }

    protected boolean u0() {
        return true;
    }

    protected void v(String str) {
        g4.f.a().q(f8219p, str);
    }

    protected void v0() {
        N0(IfiGsMFRT.class);
    }

    public void w(r rVar) {
        s(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new h(rVar));
    }

    protected void w0() {
        finish();
    }

    public void x(View view, int i6, int i7) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#ececec"));
        setContentView(linearLayout);
        if (i6 > 0) {
            if (!(this instanceof EkHbSOqG) && com.secret.prettyhezi.Game.c.a() && (Math.random() > 0.8500000238418579d || !com.secret.AD.c.b(i6))) {
                com.secret.prettyhezi.Game.d dVar = new com.secret.prettyhezi.Game.d(this);
                linearLayout.addView(dVar, new RelativeLayout.LayoutParams(-1, dVar.f()));
            } else if (com.secret.AD.c.b(i6)) {
                com.secret.AD.d dVar2 = new com.secret.AD.d(this, i6);
                this.f8227i = dVar2;
                linearLayout.addView(dVar2, new LinearLayout.LayoutParams(-1, this.f8227i.f()));
            }
        }
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        if (i7 <= 0 || !com.secret.AD.c.b(i7)) {
            return;
        }
        com.secret.AD.d dVar3 = new com.secret.AD.d(this, i7);
        this.f8226h = dVar3;
        linearLayout.addView(dVar3, new LinearLayout.LayoutParams(-1, this.f8226h.f()));
    }

    public void x0(com.secret.prettyhezi.Server.w wVar) {
        String str = wVar.err;
        if (str.equals("AccountByAnother")) {
            E("账号在别的设备登录，请重新登录", new i(), false);
            return;
        }
        if (!str.equals("IsNewUser")) {
            G(com.secret.prettyhezi.c.b(str), null, t0(R.string.IKnow), new j(), false);
            return;
        }
        Yclh4J3zF yclh4J3zFY0 = y0();
        finish();
        if (yclh4J3zFY0 != null) {
            com.secret.prettyhezi.User.g.j(yclh4J3zFY0);
        }
    }

    public AlertDialog y(View view, s sVar, boolean z5) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(z5);
        if (z5 && sVar != null) {
            builder.setOnDismissListener(new a(sVar));
        }
        AlertDialog alertDialogShow = builder.setView(view).show();
        view.setTag(alertDialogShow);
        return alertDialogShow;
    }

    public Yclh4J3zF y0() {
        if (f8217n.size() <= 1) {
            return null;
        }
        return (Yclh4J3zF) f8217n.get(r0.size() - 2);
    }

    public void z(String str) {
        J(str, Color.parseColor("#ccff0000"));
    }

    protected void z0() {
        getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
    }
}
