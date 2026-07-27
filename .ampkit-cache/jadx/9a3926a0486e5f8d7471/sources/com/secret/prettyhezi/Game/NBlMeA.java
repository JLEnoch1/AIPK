package com.secret.prettyhezi.Game;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import c.abc;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.PullToRefresh.f;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class NBlMeA extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6346r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.controls.PullToRefresh.i f6347s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f6348t;

    class a extends f.h {
        a() {
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.f.h
        public void a(com.secret.prettyhezi.controls.PullToRefresh.f fVar) {
            super.a(fVar);
            String str = NBlMeA.this.f6348t;
            if (str == null || str.isEmpty()) {
                return;
            }
            NBlMeA nBlMeA = NBlMeA.this;
            nBlMeA.V0(nBlMeA.f6348t);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBlMeA.this.T0();
        }
    }

    class c implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f6351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f6352b;

        c(com.secret.prettyhezi.controls.x xVar, EditText editText) {
            this.f6351a = xVar;
            this.f6352b = editText;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            Object tag = this.f6351a.getTag();
            if (tag == null) {
                return;
            }
            this.f6351a.setTag(null);
            ((AlertDialog) tag).dismiss();
            if (i6 != 1) {
                NBlMeA.this.finish();
                return;
            }
            String strTrim = this.f6352b.getText().toString().trim();
            if (strTrim.length() > 0) {
                NBlMeA nBlMeA = NBlMeA.this;
                nBlMeA.f6348t = strTrim;
                nBlMeA.f6347s.p(true, 0L);
            }
        }
    }

    class d extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6354b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Yclh4J3zF yclh4J3zF, String str) {
            super(yclh4J3zF);
            this.f6354b = str;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            r0 r0Var = (r0) com.secret.prettyhezi.f.d(str, r0.class);
            NBlMeA.this.f6347s.z();
            if (r0Var.code != 200) {
                NBlMeA.this.finish();
                return;
            }
            NBlMeA.this.U0(r0Var);
            NBlMeA.this.f6348t = this.f6354b;
        }
    }

    static class e implements Serializable {
        String password;

        e(String str) {
            this.password = str;
        }
    }

    void T0() {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), 0);
        EditText editText = new EditText(this);
        editText.setTextSize(16.0f);
        editText.setTextColor(-16777216);
        editText.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        editText.setGravity(16);
        editText.setBackground(g4.h.c(Color.parseColor("#f2f2f2"), 4.0f, Color.parseColor("#888888"), 1.0f));
        editText.setHint("password");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(40.0f));
        layoutParams.topMargin = g4.h.r(10.0f);
        layoutParams.bottomMargin = g4.h.r(4.0f);
        linearLayout.addView(editText, layoutParams);
        xVar.e(linearLayout);
        xVar.d(new String[]{t0(R.string.cancel), t0(R.string.ok)}, new c(xVar, editText));
        y(xVar, null, false);
    }

    void U0(r0 r0Var) {
        this.f6346r.removeAllViews();
        int i6 = 0;
        r0 r0Var2 = r0Var;
        int i7 = 0;
        while (true) {
            q0[] q0VarArr = r0Var2.data.items;
            if (i7 >= q0VarArr.length) {
                return;
            }
            q0 q0Var = q0VarArr[i7];
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setBackground(g4.h.b(-1, 5.0f));
            linearLayout.setPadding(g4.h.r(8.0f), i6, g4.h.r(8.0f), i6);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int iR = g4.h.r(5.0f);
            layoutParams.topMargin = iR;
            layoutParams.rightMargin = iR;
            layoutParams.leftMargin = iR;
            this.f6346r.addView(linearLayout, layoutParams);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(i6);
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(25.0f)));
            linearLayout2.setGravity(16);
            linearLayout2.addView(g4.d.b(this, 14.0f, -16777216, q0Var.f6720a), new LinearLayout.LayoutParams(i6, -2, 1.0f));
            linearLayout2.addView(g4.d.b(this, 14.0f, -16777216, q0Var.f6721b + HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(i6, -2, 1.0f));
            linearLayout2.addView(g4.d.b(this, 14.0f, -16777216, q0Var.f6722c + HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(i6, -2, 1.0f));
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(i6);
            linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, g4.h.r(22.0f)));
            linearLayout3.setGravity(16);
            linearLayout3.addView(g4.d.b(this, 14.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(i6, -2, 1.0f));
            linearLayout3.addView(g4.d.b(this, 14.0f, -16777216, q0Var.f6723d + HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout3.addView(g4.d.b(this, 14.0f, -16777216, q0Var.f6724e + HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(0);
            linearLayout.addView(linearLayout4, new LinearLayout.LayoutParams(-1, g4.h.r(25.0f)));
            linearLayout4.setGravity(16);
            linearLayout4.addView(g4.d.b(this, 14.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(0, -2, 1.0f));
            int i8 = -65536;
            linearLayout4.addView(g4.d.b(this, 14.0f, q0Var.f6725f > 0 ? -65536 : -16711936, q0Var.f6725f + HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (q0Var.f6726g.startsWith("-")) {
                i8 = -16711936;
            }
            linearLayout4.addView(g4.d.b(this, 14.0f, i8, q0Var.f6726g), new LinearLayout.LayoutParams(0, -2, 1.0f));
            i7++;
            r0Var2 = r0Var;
            i6 = 0;
        }
    }

    void V0(String str) {
        com.secret.prettyhezi.j.t(j.a() + abc.amu("u1"), com.secret.prettyhezi.f.e(new e(str)), j.f6687a.token.token, 3, new d(this, str));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        N(linearLayoutD0, "信息");
        linearLayoutD0.setBackgroundColor(-1);
        W(linearLayoutD0, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6346r = linearLayout;
        linearLayout.setOrientation(1);
        com.secret.prettyhezi.controls.PullToRefresh.i iVar = new com.secret.prettyhezi.controls.PullToRefresh.i(this);
        this.f6347s = iVar;
        iVar.setScrollBarSize(0);
        linearLayoutD0.addView(this.f6347s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.f6347s.setOnRefreshListener(new a());
        ((ScrollView) this.f6347s.getRefreshableView()).addView(this.f6346r, new LinearLayout.LayoutParams(-1, -2));
        this.f6346r.setGravity(1);
        this.f6346r.setPadding(0, 0, 0, g4.h.r(20.0f));
        this.f6346r.setBackgroundColor(Color.parseColor("#f0f0f0"));
        this.f6346r.postDelayed(new b(), 100L);
    }
}
