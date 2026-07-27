package com.secret.prettyhezi.Payment;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.e;
import g4.h;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class HRIkwzDBN extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f7050s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7051t;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (HRIkwzDBN.this.isDestroyed() || HRIkwzDBN.this.isFinishing()) {
                return;
            }
            c cVar = (c) f.d(str, c.class);
            if (cVar.code != 200) {
                t.d(HRIkwzDBN.this, cVar.err);
            } else {
                d.f7055a = cVar.data;
                HRIkwzDBN.this.V0();
            }
        }
    }

    class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7053d;

        b(int i6) {
            this.f7053d = i6;
        }

        @Override // g4.e
        protected void a(View view) {
            HRIkwzDBN.this.P0(AxluG.class, 0L, this.f7053d);
        }
    }

    void T0(int i6, int i7) {
        String str;
        String str2;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(h.r(10.0f), h.r(15.0f), h.r(8.0f), h.r(15.0f));
        linearLayout.setGravity(16);
        linearLayout.setBackground(h.f(0, Color.parseColor("#f0f0f0")));
        z zVar = new z(this, d.c(i6));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(24.0f), h.r(24.0f));
        layoutParams.rightMargin = h.r(6.0f);
        linearLayout.addView(zVar, layoutParams);
        TextView textViewB = g4.d.b(this, 20.0f, -16777216, d.b(i6));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.rightMargin = h.r(6.0f);
        linearLayout.addView(textViewB, layoutParams2);
        if (i7 == 0) {
            str = "(未设置)";
            str2 = "添加";
        } else if (i7 == 1) {
            str = "(已停用)";
            str2 = "启用";
        } else if (i7 == 2) {
            str = "(已设置)";
            str2 = "修改";
        } else {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
            str2 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        linearLayout.addView(g4.d.b(this, 14.0f, i7 == 2 ? -16711936 : -65536, str), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewB2 = g4.d.b(this, 14.0f, Color.parseColor("#333333"), str2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.rightMargin = h.r(6.0f);
        linearLayout.addView(textViewB2, layoutParams3);
        linearLayout.addView(new z(this, R.drawable.ic_right_arrow), new LinearLayout.LayoutParams(h.r(7.0f), h.r(14.0f)));
        this.f7051t.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOnClickListener(new b(i6));
    }

    void U0() {
        H0();
        j.m(v.f7323a + "user/payment/json?ac=list", new a(this));
    }

    void V0() {
        X(this.f7051t, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
        T0(1, d.d(1));
        X(this.f7051t, Color.parseColor("#cccccc"), 0.5f, 8, 0, 0);
        T0(2, d.d(2));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7049r = linearLayoutD0;
        this.f7050s = N(linearLayoutD0, "收款方式设置");
        LinearLayout linearLayoutE = e(this.f7049r);
        this.f7051t = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7051t.setBackgroundColor(-1);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f7051t.removeAllViews();
        U0();
    }
}
