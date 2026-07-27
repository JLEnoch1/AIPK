package com.secret.prettyhezi.User.Ticket;

import android.graphics.Color;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.User.Ticket.f;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class c extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    com.secret.prettyhezi.User.Ticket.b f7800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f7801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f7802o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f7803p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f7804q;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            c.this.p();
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7806a;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                f fVar = (f) com.secret.prettyhezi.f.d(str, f.class);
                if (fVar.code != 200) {
                    f(fVar.err);
                    return;
                }
                a0 a0VarR = MainApplication.f6868r.r();
                f.a aVar = fVar.data;
                a0VarR.integral = aVar.integral;
                a0VarR.expire = aVar.expire;
                a0VarR.permission = aVar.permission;
                MainApplication.f6868r.x();
                b.this.f7806a.I("已使用，祝你观看愉快");
                for (ViewParent parent = c.this.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent instanceof e) {
                        ((e) parent).p(true, 1L);
                        return;
                    }
                }
            }
        }

        b(Yclh4J3zF yclh4J3zF) {
            this.f7806a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            j.o(v.f7323a + "user/card/edit/json?id=" + c.this.f7800m.id, true, new a(this.f7806a));
        }
    }

    public c(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setBackground(h.f(-1, Color.parseColor("#f0f0f0")));
        setOrientation(0);
        setGravity(16);
        setPadding(h.r(12.0f), h.r(4.0f), h.r(12.0f), 0);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View viewC = g4.d.c(yclh4J3zF, 18, -1, "使用", 17);
        viewC.setOnClickListener(new a());
        viewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(80.0f), h.r(40.0f));
        layoutParams.leftMargin = h.r(12.0f);
        addView(viewC, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(32.0f)));
        LinearLayout linearLayout3 = new LinearLayout(yclh4J3zF);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, h.r(24.0f)));
        TextView textViewA = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f7801n = textViewA;
        textViewA.setSingleLine();
        TextView textViewC = g4.d.c(yclh4J3zF, 16, Color.parseColor("#ff0000"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f7802o = textViewC;
        textViewC.setBackground(h.c(-1, 4.0f, -16777216, 1.0f));
        linearLayout2.addView(this.f7801n, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(this.f7802o, new LinearLayout.LayoutParams(h.r(60.0f), h.r(28.0f)));
        this.f7803p = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f7804q = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#888888"));
        linearLayout3.addView(this.f7803p, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(this.f7804q, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        com.secret.prettyhezi.User.Ticket.b bVar = (com.secret.prettyhezi.User.Ticket.b) nVar;
        this.f7800m = bVar;
        this.f7801n.setText(bVar.GetName());
        this.f7802o.setText(this.f7800m.value + "天");
        this.f7803p.setText(this.f7800m.GetSource());
        this.f7804q.setText(h.y(this.f7800m.created_at));
    }

    void p() {
        String str = "使用此券可以兑换" + this.f7800m.value + "天上传普通区，精华区以及热门视频的权限";
        Yclh4J3zF yclh4J3zF = (Yclh4J3zF) getContext();
        yclh4J3zF.C(str, new b(yclh4J3zF), true);
    }
}
