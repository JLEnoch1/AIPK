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
import com.secret.prettyhezi.TT1Mz2uDC;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class UytRUHE extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f7826r;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            UytRUHE.this.X0();
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF) {
        if (U0()) {
            yclh4J3zF.N0(UytRUHE.class);
        }
    }

    public static boolean U0() {
        long jD = g4.f.a().d("keyLastShowAccountAndPassword", 0);
        return jD == 0 || ((System.currentTimeMillis() / 1000) / 60) - jD > 4320;
    }

    public static void V0() {
        g4.f.a().o("keyLastShowAccountAndPassword", (int) ((System.currentTimeMillis() / 1000) / 60));
    }

    LinearLayout W0(String str) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(g4.d.b(this, 14.0f, -16777216, str), new LinearLayout.LayoutParams(g4.h.r(100.0f), -2));
        return linearLayout;
    }

    void X0() {
        String str = t0(R.string.Account) + ":" + g4.f.a().f();
        String str2 = t0(R.string.Password) + ":" + g4.f.a().g();
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#000000"));
        paint.setTextSize(48.0f);
        paint.setAntiAlias(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(480, (Math.max(str.length(), str2.length()) * 30) + 240), 400, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawText(str, 80.0f, 80.0f, paint);
        canvas.drawText(str2, 80.0f, 160.0f, paint);
        paint.setColor(Color.parseColor("#0000ff"));
        paint.setTextSize(50.0f);
        canvas.drawText("BeautyBox", 80.0f, 330.0f, paint);
        l(bitmapCreateBitmap, "你的账号已保存相册");
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        V0();
        LinearLayout linearLayoutD0 = D0();
        N(linearLayoutD0, t0(R.string.AccountAndPassword));
        linearLayoutD0.setGravity(1);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayoutD0.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        String strF = g4.f.a().f();
        String strG = g4.f.a().g();
        LinearLayout linearLayoutW0 = W0(t0(R.string.Account) + ":");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = g4.h.r(20.0f);
        linearLayout.addView(linearLayoutW0, layoutParams);
        linearLayoutW0.addView(g4.d.b(this, 14.0f, -16777216, strF), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayoutW02 = W0(t0(R.string.Password) + ":");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = g4.h.r(20.0f);
        linearLayout.addView(linearLayoutW02, layoutParams2);
        linearLayoutW02.addView(g4.d.b(this, 14.0f, -16777216, strG), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewV = V(linearLayoutD0, t0(R.string.CaptureScreenAndSave), 30, 50);
        this.f7826r = textViewV;
        textViewV.setOnClickListener(new a());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (g4.f.a().c().length() <= 0 || System.currentTimeMillis() - MainApplication.f6868r.f6886o <= 10000) {
            return;
        }
        TT1Mz2uDC.S0(this, false);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected boolean u0() {
        return false;
    }
}
