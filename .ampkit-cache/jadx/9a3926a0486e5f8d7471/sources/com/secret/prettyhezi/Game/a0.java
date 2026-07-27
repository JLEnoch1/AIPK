package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class a0 extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f6633n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f6634o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f6635p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f6636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f6637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String f6638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f6639t;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6640d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6640d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            a0 a0Var = a0.this;
            if (a0Var.f6639t) {
                this.f6640d.finish();
            } else {
                this.f6640d.O0(Pg9LpZuWU.class, a0Var.f6637r);
            }
        }
    }

    public a0(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f6639t = false;
        this.f8158b = g4.h.r(40.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        setOrientation(0);
        setGravity(16);
        this.f6632m = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#666666"));
        this.f6633n = g4.d.c(yclh4J3zF, 12, Color.parseColor("#ff0000"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6634o = g4.d.c(yclh4J3zF, 12, Color.parseColor("#666666"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6635p = g4.d.c(yclh4J3zF, 12, Color.parseColor("#666666"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6636q = g4.d.c(yclh4J3zF, 12, Color.parseColor("#ffff00"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        addView(this.f6632m, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(this.f6633n, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(this.f6634o, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(this.f6635p, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(this.f6636q, new LinearLayout.LayoutParams(0, -2, 1.0f));
        setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        setOnClickListener(new a(yclh4J3zF));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        String str;
        TextView textView;
        String str2;
        c0 c0Var = (c0) nVar;
        this.f6637r = c0Var.id;
        String str3 = c0Var.order_no;
        this.f6638s = str3;
        this.f6632m.setText(str3);
        TextView textView2 = this.f6634o;
        if (c0Var.sy_share == 0) {
            str = "-";
        } else {
            str = HttpUrl.FRAGMENT_ENCODE_SET + c0Var.sy_share;
        }
        textView2.setText(str);
        if (c0Var.result == 0) {
            this.f6636q.setText("立即夺宝");
            this.f6636q.setTextColor(Color.parseColor("#ff0000"));
            this.f6633n.setText("-");
            this.f6639t = true;
        } else {
            this.f6636q.setText("查看详情");
            this.f6636q.setTextColor(Color.parseColor("#333333"));
            this.f6633n.setText(c0Var.lucky_number);
            this.f6639t = false;
        }
        int i6 = c0Var.result;
        if (i6 == 0) {
            textView = this.f6635p;
            str2 = "进行中";
        } else {
            if (i6 == 1) {
                this.f6635p.setText("已抢完");
                if (c0Var.lucky_number.equals("0")) {
                    this.f6633n.setText("-");
                    return;
                }
                return;
            }
            textView = this.f6635p;
            str2 = "已开奖";
        }
        textView.setText(str2);
    }
}
