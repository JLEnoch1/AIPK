package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class EtG7tLLR extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f6316r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f6317s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LinearLayout f6318t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6319u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f6320v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f6321w = g4.h.r(100.0f);

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            v vVar = (v) com.secret.prettyhezi.f.d(str, v.class);
            if (vVar.code != 200) {
                EtG7tLLR.this.x0(vVar);
                return;
            }
            j0[] j0VarArr = vVar.data;
            if (j0VarArr == null || j0VarArr.length <= 0) {
                return;
            }
            long j6 = 0;
            int i6 = 0;
            while (true) {
                j0[] j0VarArr2 = vVar.data;
                if (i6 >= j0VarArr2.length) {
                    break;
                }
                EtG7tLLR.this.U0(j0VarArr2[i6]);
                j6 += Long.parseLong(vVar.data[i6].time_char);
                i6++;
            }
            EtG7tLLR etG7tLLR = EtG7tLLR.this;
            LinearLayout linearLayout = new LinearLayout(etG7tLLR);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            EtG7tLLR.this.f6318t.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
            TextView textViewC = g4.d.c(etG7tLLR, 12, Color.parseColor("#333333"), "总和:", 5);
            textViewC.setPadding(0, 0, g4.h.r(4.0f), 0);
            linearLayout.addView(textViewC, new LinearLayout.LayoutParams(0, -2, 3.8f));
            linearLayout.addView(g4.d.b(etG7tLLR, 12.0f, -65536, HttpUrl.FRAGMENT_ENCODE_SET + j6), new LinearLayout.LayoutParams(0, -2, 1.0f));
            EtG7tLLR etG7tLLR2 = EtG7tLLR.this;
            etG7tLLR2.R(etG7tLLR2.f6318t, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
            if (vVar.data.length >= 50) {
                EtG7tLLR.this.V0();
            }
        }
    }

    class b implements View.OnScrollChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScrollView f6323a;

        b(ScrollView scrollView) {
            this.f6323a = scrollView;
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i6, int i7, int i8, int i9) {
            EtG7tLLR etG7tLLR = EtG7tLLR.this;
            if (etG7tLLR.f6319u < 0 || etG7tLLR.f6320v || i7 <= i9) {
                return;
            }
            int height = i7 + this.f6323a.getHeight();
            int height2 = EtG7tLLR.this.f6318t.getHeight();
            EtG7tLLR etG7tLLR2 = EtG7tLLR.this;
            if (height > height2 - etG7tLLR2.f6321w) {
                etG7tLLR2.W0();
            }
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            d.a aVar;
            int i6 = 0;
            EtG7tLLR.this.f6320v = false;
            d dVar = (d) com.secret.prettyhezi.f.d(str, d.class);
            if (dVar.code != 200) {
                f(dVar.err);
                return;
            }
            d.a aVar2 = dVar.data;
            if (aVar2 == null || aVar2.items.length <= 0) {
                EtG7tLLR.this.f6319u = -1;
                return;
            }
            EtG7tLLR.this.f6319u++;
            while (true) {
                aVar = dVar.data;
                j0[] j0VarArr = aVar.items;
                if (i6 >= j0VarArr.length) {
                    break;
                }
                EtG7tLLR.this.U0(j0VarArr[i6]);
                i6++;
            }
            int i7 = aVar.pages;
            EtG7tLLR etG7tLLR = EtG7tLLR.this;
            if (i7 < etG7tLLR.f6319u) {
                etG7tLLR.f6319u = -1;
            }
            if (Build.VERSION.SDK_INT >= 23 || etG7tLLR.f6319u <= 0) {
                return;
            }
            etG7tLLR.W0();
        }
    }

    static class d extends com.secret.prettyhezi.Server.w {
        public a data;

        public static class a implements Serializable {
            public j0[] items;
            public int pages;
            public int total;
        }

        d() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        linearLayout.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), g4.h.r(0.0f));
        this.f6317s.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
        TextView textViewB = g4.d.b(this, 11.0f, Color.parseColor("#333333"), "昵称");
        TextView textViewB2 = g4.d.b(this, 11.0f, Color.parseColor("#333333"), "数量");
        TextView textViewB3 = g4.d.b(this, 11.0f, Color.parseColor("#333333"), "号码");
        TextView textViewB4 = g4.d.b(this, 11.0f, Color.parseColor("#333333"), "中奖");
        TextView textViewB5 = g4.d.b(this, 11.0f, Color.parseColor("#333333"), "下注时间");
        TextView textViewB6 = g4.d.b(this, 11.0f, Color.parseColor("#333333"), "时间值");
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.8f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 0.7f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 2.4f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 0.7f));
        linearLayout.addView(textViewB5, new LinearLayout.LayoutParams(0, -2, 2.2f));
        linearLayout.addView(textViewB6, new LinearLayout.LayoutParams(0, -2, 1.4f));
    }

    void U0(j0 j0Var) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f6318t.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
        TextView textViewB = g4.d.b(this, 10.0f, Color.parseColor("#333333"), j0Var.username);
        TextView textViewB2 = g4.d.b(this, 10.0f, Color.parseColor("#333333"), j0Var.num + HttpUrl.FRAGMENT_ENCODE_SET);
        String str = j0Var.first_number;
        if (j0Var.num > 1) {
            int i6 = Integer.parseInt(str);
            str = (str + " - ") + ((i6 + j0Var.num) - 1);
        }
        TextView textViewB3 = g4.d.b(this, 9.0f, Color.parseColor("#333333"), str);
        TextView textViewB4 = g4.d.b(this, 10.0f, Color.parseColor(j0Var.is_win > 0 ? "#f00000" : "#333333"), j0Var.is_win > 0 ? "是" : "-");
        long j6 = j0Var.created_at_hm;
        TextView textViewB5 = g4.d.b(this, 9.0f, Color.parseColor("#333333"), g4.h.x(j6 / 1000) + "." + String.format("%03d", Long.valueOf(j6 % 1000)));
        TextView textViewB6 = g4.d.b(this, 10.0f, Color.parseColor("#333333"), j0Var.time_char);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.8f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 0.7f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 2.4f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 0.7f));
        linearLayout.addView(textViewB5, new LinearLayout.LayoutParams(0, -2, 2.2f));
        linearLayout.addView(textViewB6, new LinearLayout.LayoutParams(0, -2, 1.4f));
        R(this.f6318t, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
    }

    void V0() {
        this.f6319u = 1;
        TextView textViewC = g4.d.c(this, 12, Color.parseColor("#505050"), "其他下注记录：", 16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(36.0f));
        layoutParams.topMargin = g4.h.r(30.0f);
        this.f6318t.addView(textViewC, layoutParams);
        X(this.f6318t, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
        if (Build.VERSION.SDK_INT < 23) {
            W0();
        } else {
            ScrollView scrollView = (ScrollView) this.f6318t.getParent();
            scrollView.setOnScrollChangeListener(new b(scrollView));
        }
    }

    void W0() {
        this.f6320v = true;
        com.secret.prettyhezi.j.q(j.a() + "loot/orders/record/json?lootid=" + this.f6316r + "&page=" + this.f6319u, j.f6687a.token.token, 3, new c(this));
    }

    void X0() {
        J0();
        com.secret.prettyhezi.j.q(j.a() + "loot/orders/limitnums/json?lootid=" + this.f6316r, j.f6687a.token.token, 3, new a(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6316r = extras.getLong("id");
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6317s = linearLayoutC0;
        N(linearLayoutC0, "夺宝下注详情");
        T0();
        LinearLayout linearLayoutE = e(this.f6317s);
        this.f6318t = linearLayoutE;
        linearLayoutE.setBackgroundColor(-1);
        this.f6318t.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), g4.h.r(30.0f));
        X0();
    }
}
