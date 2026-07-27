package com.secret.prettyhezi.Game;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class s extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f6727y = Color.parseColor("#333333");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    LinearLayout f6729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f6730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f6731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f6732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f6733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f6735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f6736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.controls.u f6737v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f6738w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f6739x;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6740d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6740d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent(this.f6740d, (Class<?>) StIlU2J.class);
            Bundle bundle = new Bundle();
            bundle.putLong("id", s.this.f6738w);
            bundle.putString("extra", s.this.f6739x);
            intent.putExtras(bundle);
            this.f6740d.startActivity(intent);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6742d;

        b(Yclh4J3zF yclh4J3zF) {
            this.f6742d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            String[] strArrSplit = ((r) ((com.secret.prettyhezi.View.u) s.this).f8165i).vote_content.split("\\|");
            if (strArrSplit.length == 4) {
                this.f6742d.F(strArrSplit[0], (("\n下注：" + strArrSplit[1]) + "\n注数：" + strArrSplit[2]) + "      倍数：" + strArrSplit[3], null, true);
            }
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r f6744d;

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                s.this.r();
            }
        }

        c(r rVar) {
            this.f6744d = rVar;
        }

        @Override // g4.e
        protected void a(View view) {
            g4.h.j().C("撤销 " + this.f6744d.number_no + " 期的下注？", new a(), true);
        }
    }

    class d extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Qn2zNO7xW f6747b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Yclh4J3zF yclh4J3zF, Qn2zNO7xW qn2zNO7xW) {
            super(yclh4J3zF);
            this.f6747b = qn2zNO7xW;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.z zVar = (com.secret.prettyhezi.Server.z) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.z.class);
            if (zVar.code != 200) {
                f(zVar.err);
                this.f6747b.W0();
                return;
            }
            s.this.f6736u.setVisibility(8);
            s.this.f6735t.setText("已撤");
            s.this.f6735t.setVisibility(0);
            s.this.f6735t.setTextColor(Color.parseColor("#f00000"));
            r rVar = (r) ((com.secret.prettyhezi.View.u) s.this).f8165i;
            rVar.cancel = -1;
            rVar.is_cancel = 0;
            this.f6747b.X0();
        }
    }

    public s(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f6736u = null;
        this.f8158b = g4.h.r(32.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        setOrientation(0);
        setGravity(16);
        int i6 = f6727y;
        this.f6728m = g4.d.a(yclh4J3zF, 10.0f, i6);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        this.f6729n = linearLayout;
        linearLayout.setGravity(16);
        this.f6729n.setOrientation(0);
        this.f6730o = g4.d.a(yclh4J3zF, 10.0f, i6);
        com.secret.prettyhezi.controls.z zVar = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.ic_dropdown);
        this.f6731p = zVar;
        zVar.setAlpha(0.8f);
        this.f6732q = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#ffcc33"));
        this.f6733r = g4.d.a(yclh4J3zF, 10.0f, i6);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        this.f6734s = linearLayout2;
        linearLayout2.setOrientation(0);
        this.f6735t = g4.d.a(yclh4J3zF, 12.0f, i6);
        this.f6729n.addView(this.f6730o, new LinearLayout.LayoutParams(-2, -2));
        this.f6729n.addView(this.f6731p, new LinearLayout.LayoutParams(g4.h.r(16.0f), g4.h.r(16.0f)));
        addView(this.f6728m, new LinearLayout.LayoutParams(0, -2, 4.0f));
        addView(this.f6729n, new LinearLayout.LayoutParams(0, -1, 3.0f));
        addView(this.f6732q, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(this.f6733r, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(this.f6734s, new LinearLayout.LayoutParams(0, -2, 3.0f));
        this.f6734s.addView(this.f6735t, new LinearLayout.LayoutParams(-2, -2));
        this.f6737v = com.secret.prettyhezi.controls.u.a(new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.ic_right_arrow), 7, 13);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.leftMargin = g4.h.r(6.0f);
        addView(this.f6737v, layoutParams);
        setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        setOnClickListener(new a(yclh4J3zF));
        this.f6729n.setOnClickListener(new b(yclh4J3zF));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    @Override // com.secret.prettyhezi.View.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(com.secret.prettyhezi.Server.n nVar) {
        boolean z5;
        TextView textView;
        int color;
        r rVar = (r) nVar;
        this.f6738w = rVar.number_id;
        String str = rVar.number_no;
        this.f6739x = str;
        this.f6728m.setText(str);
        if (rVar.vote_content.indexOf(124) > 0) {
            String[] strArrSplit = rVar.vote_content.split("\\|");
            if (strArrSplit.length == 4) {
                this.f6731p.setVisibility(0);
                this.f6729n.setEnabled(true);
                this.f6730o.setText(strArrSplit[0]);
                z5 = false;
            } else {
                z5 = true;
            }
        }
        if (z5) {
            this.f6731p.setVisibility(8);
            this.f6729n.setEnabled(false);
            this.f6730o.setText(rVar.vote_content);
        }
        this.f6732q.setText(rVar.vote_integral + HttpUrl.FRAGMENT_ENCODE_SET);
        String str2 = rVar.open_award;
        if (str2.isEmpty()) {
            str2 = "--";
        } else if (rVar.award_result.length() == 3) {
            str2 = str2 + "(" + rVar.award_result + ")";
        }
        this.f6733r.setText(str2);
        this.f6735t.setText(rVar.bonus + HttpUrl.FRAGMENT_ENCODE_SET);
        if (rVar.bonus > 0) {
            textView = this.f6735t;
            color = Color.parseColor("#ffcc00");
        } else {
            textView = this.f6735t;
            color = f6727y;
        }
        textView.setTextColor(color);
        if (rVar.bonus_state == 1) {
            setEnabled(true);
            this.f6737v.setVisibility(0);
        } else {
            setEnabled(false);
            this.f6737v.setVisibility(4);
            this.f6735t.setText("--");
        }
        if (rVar.cancel == -1) {
            this.f6735t.setText("已撤");
            this.f6735t.setTextColor(Color.parseColor("#f00000"));
        }
        if (rVar.is_cancel != 1) {
            TextView textView2 = this.f6736u;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            this.f6735t.setVisibility(0);
            return;
        }
        TextView textView3 = this.f6736u;
        if (textView3 == null) {
            TextView textViewB = g4.d.b(g4.h.j(), 14.0f, -1, "撤单");
            this.f6736u = textViewB;
            textViewB.setGravity(17);
            this.f6736u.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
            this.f6734s.addView(this.f6736u, new LinearLayout.LayoutParams(g4.h.r(60.0f), -1));
            this.f6736u.setOnClickListener(new c(rVar));
        } else {
            textView3.setVisibility(0);
        }
        this.f6735t.setVisibility(8);
    }

    void r() {
        Qn2zNO7xW qn2zNO7xW = (Qn2zNO7xW) g4.h.j();
        qn2zNO7xW.J0();
        com.secret.prettyhezi.j.q(j.a() + "order/cancel/json?ids=" + ((r) this.f8165i).id, j.f6687a.token.token, 3, new d(qn2zNO7xW, qn2zNO7xW));
    }
}
