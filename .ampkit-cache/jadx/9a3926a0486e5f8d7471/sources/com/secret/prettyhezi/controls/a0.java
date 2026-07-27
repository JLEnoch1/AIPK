package com.secret.prettyhezi.controls;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends LinearLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static long f8407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static long f8408j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f8409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f8410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f8412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f8413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    FrameLayout f8414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f8415h;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if ((motionEvent.getAction() & 255) == 0) {
                int x5 = (int) motionEvent.getX();
                int y5 = (int) motionEvent.getY();
                String str = String.format("%d,%d", Integer.valueOf((x5 * 300) / a0.this.f8414g.getWidth()), Integer.valueOf((y5 * 240) / a0.this.f8414g.getHeight()));
                if (a0.this.f8415h.isEmpty()) {
                    a0.this.f8415h = str;
                } else {
                    StringBuilder sb = new StringBuilder();
                    a0 a0Var = a0.this;
                    sb.append(a0Var.f8415h);
                    sb.append(",");
                    sb.append(str);
                    a0Var.f8415h = sb.toString();
                }
                a0.this.a(x5, y5);
            }
            return true;
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            a0.this.b();
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8418d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f8419e;

        c(Yclh4J3zF yclh4J3zF, f fVar) {
            this.f8418d = yclh4J3zF;
            this.f8419e = fVar;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f8418d.j(a0.this);
            this.f8419e.a();
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            String str;
            if (a0.this.f8415h.isEmpty() || (str = a0.this.f8412e) == null || str.isEmpty()) {
                return;
            }
            a0.this.c();
        }
    }

    class e extends t.g {
        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            c0 c0Var = (c0) com.secret.prettyhezi.f.d(str, c0.class);
            if (c0Var.code != 200) {
                a0.this.f8409b.z(c0Var.err);
                a0.this.f8410c.a();
                return;
            }
            String str2 = a0.this.f8409b.getFilesDir().getAbsolutePath().toString() + "/tmp_robot_thumb.jpg";
            g4.h.U(c0Var.data.thumb, str2);
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str2);
            String str3 = a0.this.f8409b.getFilesDir().getAbsolutePath().toString() + "/tmp_robot_image.jpg";
            g4.h.U(c0Var.data.image, str3);
            Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str3);
            a0.this.f8413f.setBackground(new BitmapDrawable(bitmapDecodeFile));
            a0.this.f8414g.setBackground(new BitmapDrawable(bitmapDecodeFile2));
            a0 a0Var = a0.this;
            a0Var.f8412e = c0Var.data.key;
            a0Var.f8415h = HttpUrl.FRAGMENT_ENCODE_SET;
            a0Var.f8414g.removeAllViews();
        }
    }

    public static class f {
        public void a() {
        }

        public abstract void b(String str, String str2);
    }

    public a0(Yclh4J3zF yclh4J3zF, int i6, f fVar) {
        super(yclh4J3zF);
        this.f8415h = HttpUrl.FRAGMENT_ENCODE_SET;
        this.f8409b = yclh4J3zF;
        this.f8410c = fVar;
        this.f8411d = i6;
        setOrientation(1);
        setGravity(1);
        int iR = g4.h.r(12.0f);
        setPadding(0, iR, 0, iR);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(g4.h.r(300.0f), -2));
        linearLayout.addView(g4.d.b(yclh4J3zF, 16.0f, -16777216, "请在下图"), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.b(yclh4J3zF, 16.0f, -16776961, "依次"), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.b(yclh4J3zF, 16.0f, -16777216, "点击:"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        View view = new View(yclh4J3zF);
        this.f8413f = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(g4.h.r(150.0f), g4.h.r(40.0f)));
        this.f8414g = new FrameLayout(yclh4J3zF);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(300.0f), g4.h.r(240.0f));
        layoutParams.topMargin = g4.h.r(8.0f);
        layoutParams.bottomMargin = g4.h.r(16.0f);
        addView(this.f8414g, layoutParams);
        this.f8414g.setOnTouchListener(new a());
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        addView(linearLayout2, new LinearLayout.LayoutParams(g4.h.r(300.0f), -2));
        u uVarA = u.a(new z(yclh4J3zF, R.drawable.refresh2), 24, 24);
        linearLayout2.addView(uVarA, new LinearLayout.LayoutParams(g4.h.r(48.0f), g4.h.r(48.0f)));
        uVarA.setBackground(g4.h.f(0, Color.parseColor("#f0f0f0")));
        uVarA.setOnClickListener(new b());
        linearLayout2.addView(new View(yclh4J3zF), new LinearLayout.LayoutParams(0, g4.h.r(10.0f), 1.0f));
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, yclh4J3zF.t0(R.string.cancel), 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(42.0f));
        layoutParams2.rightMargin = g4.h.r(12.0f);
        linearLayout2.addView(textViewC, layoutParams2);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#0938F7"), 5.0f), g4.h.b(Color.parseColor("#1A94E6"), 5.0f)));
        textViewC.setOnClickListener(new c(yclh4J3zF, fVar));
        TextView textViewC2 = g4.d.c(yclh4J3zF, 16, -1, yclh4J3zF.t0(R.string.ok), 17);
        linearLayout2.addView(textViewC2, new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(42.0f)));
        textViewC2.setBackground(g4.h.d(g4.h.b(Color.parseColor("#1A1AE6"), 5.0f), g4.h.b(Color.parseColor("#1A94E6"), 5.0f)));
        textViewC2.setOnClickListener(new d());
        b();
    }

    void a(int i6, int i7) {
        View view = new View(this.f8409b);
        view.setBackground(g4.h.c(-65536, 8.0f, -16777216, 1.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(g4.h.r(16.0f), g4.h.r(16.0f));
        layoutParams.leftMargin = i6 - (layoutParams.width / 2);
        layoutParams.topMargin = i7 - (layoutParams.height / 2);
        this.f8414g.addView(view, layoutParams);
    }

    void b() {
        if (System.currentTimeMillis() - f8407i < 5000) {
            this.f8409b.q("请不要频繁刷新");
            return;
        }
        f8407i = System.currentTimeMillis();
        this.f8409b.J0();
        com.secret.prettyhezi.j.t(MainApplication.f6868r.n(15).a() + "/api/captcha", com.secret.prettyhezi.f.e(new b0()), null, 2, new e(this.f8409b));
    }

    void c() {
        if (System.currentTimeMillis() - f8408j < 5000) {
            this.f8409b.q("请不要频繁刷新");
            return;
        }
        f8408j = System.currentTimeMillis();
        this.f8409b.j(this);
        this.f8410c.b(this.f8412e, this.f8415h);
    }
}
