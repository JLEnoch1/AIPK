package com.secret.prettyhezi;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Point;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.controls.o;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class TT1Mz2uDC extends Yclh4J3zF {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7364r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7365s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f7366t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f7367u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f7368v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.secret.prettyhezi.controls.o f7369w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7363q = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f7370x = HttpUrl.FRAGMENT_ENCODE_SET;

    class a implements o.b {

        /* JADX INFO: renamed from: com.secret.prettyhezi.TT1Mz2uDC$a$a, reason: collision with other inner class name */
        class RunnableC0111a implements Runnable {
            RunnableC0111a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TT1Mz2uDC.this.finish();
            }
        }

        a() {
        }

        @Override // com.secret.prettyhezi.controls.o.b
        public void a(String str) {
            TT1Mz2uDC tT1Mz2uDC;
            TextView textView;
            int i6;
            TT1Mz2uDC tT1Mz2uDC2 = TT1Mz2uDC.this;
            if (!tT1Mz2uDC2.f7363q) {
                if (!g4.h.M(str).equals(g4.f.a().c())) {
                    TT1Mz2uDC.this.f7367u.setVisibility(0);
                    TT1Mz2uDC.this.f7369w.c(true);
                    return;
                } else {
                    MainApplication.f6868r.f6886o = System.currentTimeMillis();
                    TT1Mz2uDC.this.finish();
                    return;
                }
            }
            if (tT1Mz2uDC2.f7370x.length() > 0) {
                if (TT1Mz2uDC.this.f7370x.equals(str)) {
                    TT1Mz2uDC tT1Mz2uDC3 = TT1Mz2uDC.this;
                    tT1Mz2uDC3.I(tT1Mz2uDC3.t0(R.string.SetupSuccess));
                    g4.f.a().n(g4.h.M(str));
                    TT1Mz2uDC.this.f7364r.setEnabled(false);
                    TT1Mz2uDC.this.f7365s.postDelayed(new RunnableC0111a(), 200L);
                    return;
                }
                TT1Mz2uDC.this.f7369w.c(true);
                TT1Mz2uDC.this.f7367u.setVisibility(0);
                tT1Mz2uDC = TT1Mz2uDC.this;
                textView = tT1Mz2uDC.f7367u;
                i6 = R.string.UnMatchPattern;
            } else {
                if (str.length() >= 4) {
                    TT1Mz2uDC tT1Mz2uDC4 = TT1Mz2uDC.this;
                    tT1Mz2uDC4.f7370x = str;
                    tT1Mz2uDC4.f7366t.setText(tT1Mz2uDC4.t0(R.string.DrawPatternAgain));
                    TT1Mz2uDC.this.f7368v.setVisibility(0);
                    TT1Mz2uDC.this.f7369w.b();
                    return;
                }
                TT1Mz2uDC.this.f7369w.c(true);
                TT1Mz2uDC.this.f7367u.setVisibility(0);
                tT1Mz2uDC = TT1Mz2uDC.this;
                textView = tT1Mz2uDC.f7367u;
                i6 = R.string.Atleast4Points;
            }
            textView.setText(tT1Mz2uDC.t0(i6));
        }

        @Override // com.secret.prettyhezi.controls.o.b
        public void b() {
            TT1Mz2uDC.this.f7367u.setVisibility(8);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            TT1Mz2uDC tT1Mz2uDC = TT1Mz2uDC.this;
            tT1Mz2uDC.f7366t.setText(tT1Mz2uDC.t0(R.string.DrawUnlockPattern));
            TT1Mz2uDC tT1Mz2uDC2 = TT1Mz2uDC.this;
            tT1Mz2uDC2.f7370x = HttpUrl.FRAGMENT_ENCODE_SET;
            tT1Mz2uDC2.f7368v.setVisibility(8);
            TT1Mz2uDC.this.f7369w.b();
            TT1Mz2uDC.this.f7369w.c(false);
        }
    }

    public static void S0(Context context, boolean z5) {
        Intent intent = new Intent();
        intent.setClass(context, TT1Mz2uDC.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSet", z5);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7363q = extras.getBoolean("isSet");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7364r = linearLayoutD0;
        if (this.f7363q) {
            N(linearLayoutD0, t0(R.string.ScreenLockSetup));
        }
        this.f7364r.setBackgroundColor(-1);
        this.f7364r.setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7365s = linearLayout;
        linearLayout.setOrientation(1);
        this.f7365s.setGravity(1);
        this.f7364r.addView(this.f7365s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        Point pointO = o();
        int iR = g4.h.r(20.0f);
        int iR2 = g4.h.r(270.0f);
        int iR3 = g4.h.r(270.0f);
        int i6 = (iR * 2) + iR2;
        int i7 = pointO.x;
        if (i6 > i7) {
            iR = (i7 - iR2) / 2;
        }
        this.f7365s.setPadding(0, iR, 0, iR);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        LinearLayout linearLayout2 = new LinearLayout(this);
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.f7365s.addView(relativeLayout, new LinearLayout.LayoutParams(-2, 0, 1.0f));
        this.f7365s.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        this.f7365s.addView(linearLayout3, new LinearLayout.LayoutParams(-2, 0, 1.0f));
        TextView textViewB = g4.d.b(this, 16.0f, Color.parseColor("#333333"), t0(this.f7363q ? R.string.DrawUnlockPattern : R.string.ConfirmYourPattern));
        this.f7366t = textViewB;
        textViewB.setId(101);
        TextView textViewB2 = g4.d.b(this, 14.0f, Color.parseColor("#aa000000"), t0(this.f7363q ? R.string.UnMatchPattern : R.string.WrongPattern));
        this.f7367u = textViewB2;
        textViewB2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        relativeLayout.addView(this.f7366t, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14, -1);
        layoutParams2.topMargin = g4.h.r(7.0f);
        layoutParams2.addRule(3, this.f7366t.getId());
        relativeLayout.addView(this.f7367u, layoutParams2);
        com.secret.prettyhezi.controls.o oVar = new com.secret.prettyhezi.controls.o(this);
        this.f7369w = oVar;
        oVar.e(R.drawable.gesture_normal_green, R.drawable.gesture_normal_red, R.drawable.gesture_pressed_green, R.drawable.gesture_pressed_red, g4.h.r(60.0f));
        this.f7369w.d(Color.parseColor("#10caa5"), Color.parseColor("#ff3333"), g4.h.s(2.0f));
        this.f7369w.setPadding(iR, iR, iR, iR);
        this.f7369w.a();
        int i8 = iR * 2;
        linearLayout2.addView(this.f7369w, new LinearLayout.LayoutParams(iR2 + i8, iR3 + i8));
        this.f7369w.setCallBack(new a());
        linearLayout3.setGravity(17);
        if (this.f7363q) {
            TextView textViewB3 = g4.d.b(this, 14.0f, Color.parseColor("#0000aa"), t0(R.string.ResetPattern));
            this.f7368v = textViewB3;
            textViewB3.setOnClickListener(new b());
            this.f7368v.setVisibility(8);
        } else {
            this.f7368v = g4.d.b(this, 14.0f, Color.parseColor("#0000aa"), t0(R.string.ForgetPatternHint));
        }
        int iR4 = g4.h.r(10.0f);
        this.f7368v.setPadding(iR4, iR4, iR4, iR4);
        linearLayout3.addView(this.f7368v);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 != 4 || keyEvent.getAction() != 0) {
            return super.onKeyDown(i6, keyEvent);
        }
        if (this.f7363q) {
            return super.onKeyDown(i6, keyEvent);
        }
        return true;
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected boolean u0() {
        return this.f7363q;
    }
}
