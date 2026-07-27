package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class h0 extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f6672n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f6673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f6674p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f6675q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f6676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f6677s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f6678t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f6679u;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6680d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6680d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            h0 h0Var = h0.this;
            if (h0Var.f6679u) {
                this.f6680d.A("此夺宝已被系统撤销，金币已返还");
            } else {
                this.f6680d.O0(Pg9LpZuWU.class, h0Var.f6677s);
            }
        }
    }

    public h0(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f6676r = false;
        this.f6679u = false;
        this.f8158b = g4.h.r(70.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        setOrientation(0);
        setGravity(16);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f6671m = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f6672n = g4.d.a(yclh4J3zF, 16.0f, -65536);
        this.f6673o = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#888888"));
        this.f6674p = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#888888"));
        this.f6675q = g4.d.a(yclh4J3zF, 14.0f, -65536);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(this.f6671m, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(this.f6672n, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(yclh4J3zF);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(4.0f);
        linearLayout.addView(linearLayout3, layoutParams);
        LinearLayout linearLayout4 = new LinearLayout(yclh4J3zF);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView(this.f6673o, new LinearLayout.LayoutParams(-2, -2));
        linearLayout4.addView(this.f6674p, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(this.f6675q, new LinearLayout.LayoutParams(-2, -2));
        View zVar = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.ic_right_arrow);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(7.0f), g4.h.r(13.0f));
        layoutParams2.leftMargin = g4.h.r(12.0f);
        addView(zVar, layoutParams2);
        setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        setOnClickListener(new a(yclh4J3zF));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        TextView textView;
        int color;
        g0 g0Var = (g0) nVar;
        this.f6677s = g0Var.loot_id;
        String str = g0Var.title;
        this.f6678t = str;
        this.f6671m.setText(str);
        this.f6672n.setText(g0Var.num + "注");
        this.f6673o.setText("订单编号:" + g0Var.project_no);
        this.f6674p.setText(g4.h.w(g0Var.created_at_hm / 1000));
        int i6 = g0Var.bonus_state;
        if (i6 == 0) {
            this.f6675q.setText("未开奖");
            this.f6675q.setTextColor(-16777216);
            this.f6676r = true;
        } else if (i6 > 0) {
            this.f6676r = false;
            if (g0Var.bonus > 0) {
                this.f6675q.setText("已中奖");
                textView = this.f6675q;
                color = -65536;
            } else {
                this.f6675q.setText("未中奖");
                textView = this.f6675q;
                color = Color.parseColor("#666666");
            }
            textView.setTextColor(color);
        } else {
            this.f6675q.setText("已撤销");
            this.f6675q.setTextColor(Color.parseColor("#333333"));
            this.f6676r = false;
        }
        this.f6679u = g0Var.bonus_state < 0;
    }
}
