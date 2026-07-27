package com.secret.prettyhezi.share;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.View.a0;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class LtslwoLiN extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9005r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f9006s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ScrollView f9007t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f9008u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    a0[] f9009v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f9010w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f9011x = -1;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f9012d;

        a(int i6) {
            this.f9012d = i6;
        }

        @Override // g4.e
        protected void a(View view) {
            LtslwoLiN.this.V0(this.f9012d);
        }
    }

    class b extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9014b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f9014b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            c[] cVarArr;
            e eVar = (e) com.secret.prettyhezi.f.d(str, e.class);
            if (eVar.code != 200) {
                f(eVar.err);
                return;
            }
            d dVar = eVar.data;
            if (dVar == null || (cVarArr = dVar.items) == null || cVarArr.length <= 0) {
                LtslwoLiN.this.X0();
            } else {
                LtslwoLiN.this.W0(cVarArr, this.f9014b);
            }
        }
    }

    static class c implements Serializable {
        public long effective;
        public long score;
        public long today;
        public long total;

        c() {
        }
    }

    static class d implements Serializable {
        public c[] items;
        public int pages;
        public int total;

        d() {
        }
    }

    static class e extends w {
        public d data;

        e() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(6.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f9005r.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "日期");
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, "总人数");
        this.f9010w = g4.d.b(this, 14.0f, -16777216, "有效人数");
        TextView textViewB3 = g4.d.b(this, 14.0f, -16777216, "奖励积分");
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 2.0f));
        linearLayout.addView(this.f9010w, new LinearLayout.LayoutParams(0, -2, 2.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 3.0f));
    }

    void U0() {
        LinearLayout linearLayout = new LinearLayout(this);
        int i6 = 0;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(14, -1);
        this.f9006s.addView(linearLayout, layoutParams);
        a0[] a0VarArr = new a0[2];
        this.f9009v = a0VarArr;
        a0VarArr[0] = new a0(this, "邀请码记录");
        this.f9009v[1] = new a0(this, "注册码记录");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(106.0f), -1);
        linearLayout.addView(this.f9009v[0], layoutParams2);
        linearLayout.addView(this.f9009v[1], layoutParams2);
        while (true) {
            a0[] a0VarArr2 = this.f9009v;
            if (i6 >= a0VarArr2.length) {
                return;
            }
            a0VarArr2[i6].setOnClickListener(new a(i6));
            i6++;
        }
    }

    void V0(int i6) {
        if (this.f9011x == i6) {
            this.f9007t.scrollTo(0, 0);
            return;
        }
        this.f9011x = i6;
        this.f9010w.setVisibility(i6 == 0 ? 0 : 8);
        int i7 = 0;
        while (true) {
            a0[] a0VarArr = this.f9009v;
            boolean z5 = true;
            if (i7 >= a0VarArr.length) {
                break;
            }
            a0 a0Var = a0VarArr[i7];
            if (i7 != i6) {
                z5 = false;
            }
            a0Var.b(z5);
            i7++;
        }
        this.f9008u.removeAllViews();
        H0();
        com.secret.prettyhezi.j.o(v.f7323a + (i6 == 1 ? "user/invite/show/json" : "user/share/show/json"), true, new b(this, i6));
    }

    void W0(c[] cVarArr, int i6) {
        for (c cVar : cVarArr) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(6.0f), 0);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setBackgroundColor(Color.parseColor("#f0f0f0"));
            this.f9008u.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(32.0f)));
            TextView textViewB = g4.d.b(this, 14.0f, -16777216, g4.h.u(cVar.today));
            TextView textViewB2 = g4.d.b(this, 12.0f, -16777216, cVar.total + HttpUrl.FRAGMENT_ENCODE_SET);
            TextView textViewB3 = g4.d.b(this, 12.0f, -16777216, cVar.score + HttpUrl.FRAGMENT_ENCODE_SET);
            linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 3.0f));
            linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 2.0f));
            linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 3.0f));
            if (i6 == 0) {
                linearLayout.addView(g4.d.b(this, 12.0f, -16777216, cVar.effective + HttpUrl.FRAGMENT_ENCODE_SET), 2, new LinearLayout.LayoutParams(0, -2, 2.0f));
            }
            W(this.f9008u, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        }
    }

    void X0() {
        this.f9008u.addView(g4.d.c(this, 18, -16777216, t0(R.string.no_data), 17), new LinearLayout.LayoutParams(-1, g4.h.r(120.0f)));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f9005r = linearLayoutC0;
        this.f9006s = M(linearLayoutC0);
        U0();
        T0();
        ScrollView scrollView = new ScrollView(this);
        this.f9007t = scrollView;
        scrollView.setScrollBarSize(0);
        this.f9007t.setVerticalScrollBarEnabled(false);
        this.f9005r.addView(this.f9007t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9008u = linearLayout;
        linearLayout.setOrientation(1);
        this.f9007t.addView(this.f9008u, new LinearLayout.LayoutParams(-1, -2));
        V0(0);
    }
}
