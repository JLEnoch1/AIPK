package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class Qn2zNO7xW extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f6534r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f6535s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ScrollView f6536t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RelativeLayout f6537u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f6538v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f6539w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f6540x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    r[] f6541y;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Qn2zNO7xW.this.f6536t.scrollTo(0, 0);
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Qn2zNO7xW.this.U0();
            }
        }

        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            g4.h.j().C("撤销所有可以撤销的期号？", new a(), true);
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            e eVar = (e) com.secret.prettyhezi.f.d(str, e.class);
            if (eVar.code != 200) {
                Qn2zNO7xW.this.x0(eVar);
                return;
            }
            r[] rVarArr = eVar.data;
            if (rVarArr == null || rVarArr.length <= 0) {
                return;
            }
            Qn2zNO7xW.this.f6539w.removeAllViews();
            Qn2zNO7xW.this.V0(eVar.data);
        }
    }

    class d extends t.g {
        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.z zVar = (com.secret.prettyhezi.Server.z) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.z.class);
            if (zVar.code == 200) {
                Qn2zNO7xW.this.f6538v.setVisibility(8);
            } else {
                f(zVar.err);
            }
            Qn2zNO7xW.this.W0();
        }
    }

    static class e extends com.secret.prettyhezi.Server.w {
        public r[] data;

        e() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f6535s.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(32.0f)));
        ZEVY6ZI.W0(this, linearLayout, "金币");
    }

    public void U0() {
        J0();
        com.secret.prettyhezi.j.q(j.a() + "order/cancel/json?ids=" + Uri.encode(this.f6540x), j.f6687a.token.token, 3, new d(this));
    }

    void V0(r[] rVarArr) {
        this.f6541y = rVarArr;
        for (r rVar : rVarArr) {
            s sVar = new s(this);
            sVar.b(rVar);
            this.f6539w.addView(sVar, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
            W(this.f6539w, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        }
        X0();
    }

    void W0() {
        J0();
        com.secret.prettyhezi.j.q(j.a() + "order/record/zh/view/json?order_id=" + this.f6534r, j.f6687a.token.token, 3, new c(this));
    }

    void X0() {
        this.f6540x = HttpUrl.FRAGMENT_ENCODE_SET;
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            r[] rVarArr = this.f6541y;
            if (i6 >= rVarArr.length) {
                break;
            }
            r rVar = rVarArr[i6];
            if (rVar.is_cancel > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f6540x);
                sb.append(this.f6540x.isEmpty() ? HttpUrl.FRAGMENT_ENCODE_SET : ",");
                sb.append(rVar.id);
                this.f6540x = sb.toString();
                z5 = true;
            }
            i6++;
        }
        this.f6538v.setVisibility(z5 ? 0 : 8);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6534r = extras.getLong("id");
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6535s = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, "追单详情");
        this.f6537u = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        TextView textViewB = g4.d.b(this, 14.0f, -1, "撤单所有");
        this.f6538v = textViewB;
        textViewB.setGravity(17);
        this.f6538v.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(90.0f), g4.h.r(36.0f));
        layoutParams.rightMargin = g4.h.r(12.0f);
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        this.f6537u.addView(this.f6538v, layoutParams);
        this.f6538v.setOnClickListener(new b());
        this.f6538v.setVisibility(8);
        T0();
        X(this.f6535s, Color.parseColor("#888888"), 0.5f, 0, 0, 0);
        ScrollView scrollView = new ScrollView(this);
        this.f6536t = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.f6535s.addView(this.f6536t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6539w = linearLayout;
        linearLayout.setOrientation(1);
        this.f6536t.addView(this.f6539w, new ViewGroup.LayoutParams(-1, -2));
        W0();
    }
}
