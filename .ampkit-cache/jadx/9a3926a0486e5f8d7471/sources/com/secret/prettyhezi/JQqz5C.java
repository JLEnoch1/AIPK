package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class JQqz5C extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6832r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f6833s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    EditText f6834t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f6835u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f6836v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f6837w;

    class a extends e0 {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strTrim = JQqz5C.this.f6834t.getText().toString().trim();
            JQqz5C.this.f6835u.setText(strTrim.length() + "/500");
            JQqz5C.this.f6836v.setEnabled(strTrim.length() > 2);
        }
    }

    class b extends g4.e {

        class a implements t.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.JQqz5C$b$a$a, reason: collision with other inner class name */
            class RunnableC0086a implements Runnable {
                RunnableC0086a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    JQqz5C.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                JQqz5C.this.f6832r.postDelayed(new RunnableC0086a(), 500L);
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            JQqz5C.this.J0();
            j.t(com.secret.prettyhezi.Server.v.f7324b + com.secret.prettyhezi.Server.v.f7326d, f.e(new c(JQqz5C.this.f6834t.getText().toString().trim())), null, 4, new t.e(JQqz5C.this, new a()));
        }
    }

    static class c implements Serializable {
        public String content;
        public String device = Settings.Secure.getString(g4.h.j().getContentResolver(), "android_id");
        public String os_version = g4.h.m();
        public String company = Build.MANUFACTURER + "(" + Build.MODEL + ")";
        public String appVersion = MainApplication.i();
        public long userid = MainApplication.f();

        public c(String str) {
            this.content = str;
        }
    }

    class d extends LinearLayout {

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ JQqz5C f6843d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.Server.q f6844e;

            a(JQqz5C jQqz5C, com.secret.prettyhezi.Server.q qVar) {
                this.f6843d = jQqz5C;
                this.f6844e = qVar;
            }

            @Override // g4.e
            public void a(View view) {
                JQqz5C.this.O0(N7hXgY.class, this.f6844e.id);
            }
        }

        public d(com.secret.prettyhezi.Server.q qVar) {
            super(JQqz5C.this);
            setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(10.0f));
            addView(g4.d.b(JQqz5C.this, 16.0f, Color.parseColor("#333333"), qVar.name), new LinearLayout.LayoutParams(-1, -2));
            setBackground(g4.h.f(0, Color.parseColor("#aaaaaa")));
            setOnClickListener(new a(JQqz5C.this, qVar));
        }
    }

    public static TextView T0(Yclh4J3zF yclh4J3zF) {
        TextView textViewA = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#666666"));
        textViewA.setText("系统全自动运行，多研究，不违规就不会有什么问题，遇到bug或者建议可以提，不定期会过来看看的。");
        return textViewA;
    }

    void U0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6837w = linearLayout;
        linearLayout.setOrientation(1);
        this.f6837w.setBackgroundColor(Color.parseColor("#f0f0f0"));
        com.secret.prettyhezi.Server.r rVar = com.secret.prettyhezi.Server.r.notices;
        if (rVar != null) {
            com.secret.prettyhezi.Server.q[] qVarArr = rVar.data.items;
            if (qVarArr.length == 0) {
                return;
            }
            for (com.secret.prettyhezi.Server.q qVar : qVarArr) {
                this.f6837w.addView(new d(qVar), new LinearLayout.LayoutParams(-1, -2));
                X(this.f6837w, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
            }
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g4.f.a().o(com.secret.prettyhezi.Server.r.keyCheckedNoticeVersion, com.secret.prettyhezi.Server.r.GetNoticeVersion());
        LinearLayout linearLayoutD0 = D0();
        this.f6832r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        this.f6832r.setGravity(5);
        this.f6833s = N(this.f6832r, t0(R.string.BulletinBoard));
        W(this.f6832r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        U0();
        ScrollView scrollView = new ScrollView(this);
        scrollView.setScrollBarSize(0);
        this.f6832r.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        scrollView.setBackgroundColor(Color.parseColor("#f0f0f0"));
        scrollView.addView(this.f6837w, new FrameLayout.LayoutParams(-1, -2));
        W(this.f6832r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        EditText editText = new EditText(this);
        this.f6834t = editText;
        editText.setBackground(g4.h.b(Color.parseColor("#f2f2f2"), 4.0f));
        this.f6834t.setTextColor(-16777216);
        this.f6834t.setTextSize(16.0f);
        this.f6834t.setHintTextColor(-7829368);
        this.f6834t.setGravity(51);
        this.f6834t.setHint("Please give us your feedback and suggestions, we are sorry that we can't reply, but we will pay attention, thank you!");
        this.f6834t.setPadding(g4.h.r(12.0f), g4.h.r(14.0f), g4.h.r(12.0f), g4.h.r(0.0f));
        com.secret.prettyhezi.controls.j.a(this.f6834t, 200, 15);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(160.0f));
        layoutParams.topMargin = g4.h.r(20.0f);
        int iR = g4.h.r(20.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        this.f6832r.addView(this.f6834t, layoutParams);
        TextView textViewC = g4.d.c(this, 14, Color.parseColor("#888888"), "0/500", 21);
        this.f6835u = textViewC;
        textViewC.setPadding(0, 0, g4.h.r(12.0f), 0);
        this.f6835u.setBackgroundColor(-1);
        new LinearLayout.LayoutParams(-1, g4.h.r(30.0f)).bottomMargin = g4.h.r(20.0f);
        this.f6834t.addTextChangedListener(new a());
        TextView textViewT0 = T0(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(4.0f);
        int iR2 = g4.h.r(20.0f);
        layoutParams2.rightMargin = iR2;
        layoutParams2.leftMargin = iR2;
        this.f6832r.addView(textViewT0, layoutParams2);
        TextView textViewC2 = g4.d.c(this, 16, Color.parseColor("#000000"), t0(R.string.Submit), 17);
        this.f6836v = textViewC2;
        textViewC2.setTextColor(g4.h.q(Color.parseColor("#333333"), -16777216, -7829368, -7829368));
        this.f6836v.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#f0f0f0"), 4.0f)));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(70.0f), g4.h.r(42.0f));
        layoutParams3.topMargin = g4.h.r(8.0f);
        layoutParams3.rightMargin = g4.h.r(20.0f);
        layoutParams3.bottomMargin = g4.h.r(20.0f);
        this.f6832r.addView(this.f6836v, layoutParams3);
        this.f6836v.setEnabled(false);
        this.f6836v.setOnClickListener(new b());
    }
}
