package com.secret.prettyhezi.User;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class U1JcP extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7814s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.secret.prettyhezi.controls.d f7815t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f7816u;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            U1JcP.this.T0();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            U1JcP.this.U0();
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g, com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            super.a(iOException);
            U1JcP.this.l0();
        }

        @Override // com.secret.prettyhezi.t.g, com.secret.prettyhezi.j.e
        public void b(int i6) {
            super.b(i6);
            U1JcP.this.l0();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code != 200) {
                f(pVar.err);
                return;
            }
            MainApplication.f6868r.A(pVar.data);
            ZIgnJ.N.f8280r.j();
            if (U1JcP.this.isFinishing() || U1JcP.this.isDestroyed()) {
                return;
            }
            U1JcP.this.T0();
        }
    }

    class d implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String[] f7823d;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                U1JcP.this.finish();
            }
        }

        d(x xVar, String str, String str2, String[] strArr) {
            this.f7820a = xVar;
            this.f7821b = str;
            this.f7822c = str2;
            this.f7823d = strArr;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (U1JcP.this.j(this.f7820a)) {
                Paint paint = new Paint();
                paint.setColor(Color.parseColor("#000000"));
                paint.setTextSize(48.0f);
                paint.setAntiAlias(true);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(480, 400, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawText(this.f7821b, 100.0f, 80.0f, paint);
                canvas.drawText(this.f7822c, 100.0f, 160.0f, paint);
                paint.setTextSize(30.0f);
                paint.setColor(Color.parseColor("#0000ff"));
                paint.setTextSize(60.0f);
                canvas.drawText("BeautyBox", 100.0f, 330.0f, paint);
                U1JcP.this.l(bitmapCreateBitmap, "你的照片已保存");
                U1JcP.this.f7813r.postDelayed(new a(), U1JcP.this.q0(this.f7823d) ? 1000L : 5000L);
            }
        }
    }

    void T0() {
        V0(g4.f.a().f(), g4.f.a().g());
    }

    void U0() {
        String strTrim = this.f7815t.getText().toString().trim();
        J0();
        v.A(strTrim, new c(this));
    }

    void V0(String str, String str2) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        TextView textViewC = g4.d.c(this, 16, -16777216, str, 17);
        TextView textViewC2 = g4.d.c(this, 16, -16777216, str2, 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, g4.h.r(40.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, g4.h.r(40.0f));
        linearLayout.addView(textViewC, layoutParams);
        linearLayout.addView(textViewC2, layoutParams2);
        TextView textViewC3 = g4.d.c(this, 20, -16776961, "BeautyBox", 17);
        linearLayout.addView(textViewC3, new LinearLayout.LayoutParams(-2, g4.h.r(60.0f)));
        textViewC3.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout2.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC4 = g4.d.c(this, 14, Color.parseColor("#333333"), "请注意保存好你的账号密码照片，点击确认，将会保存你的账号密码图片到相册", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = g4.h.r(20.0f);
        linearLayout2.addView(textViewC4, layoutParams3);
        x xVar = new x(this);
        xVar.e(linearLayout2);
        xVar.d(new String[]{t0(R.string.ok)}, new d(xVar, str, str2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}));
        y(xVar, null, false);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7813r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(Color.parseColor("#aaaaaa"));
        O(this.f7813r, t0(R.string.NickName), "跳过", new a()).removeViewAt(0);
        LinearLayout linearLayoutE = e(this.f7813r);
        this.f7814s = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        this.f7814s.setBackgroundColor(Color.parseColor("#aaaaaa"));
        this.f7814s.setGravity(1);
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7815t = dVar;
        dVar.setMaxLength(10);
        this.f7815t.f8426c.setText(MainApplication.f6868r.r().nickname);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(48.0f));
        int iR = g4.h.r(20.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.f7814s.addView(this.f7815t, layoutParams);
        TextView textViewV = V(this.f7814s, t0(R.string.Save), 0, 40);
        this.f7816u = textViewV;
        textViewV.setOnClickListener(new b());
    }
}
