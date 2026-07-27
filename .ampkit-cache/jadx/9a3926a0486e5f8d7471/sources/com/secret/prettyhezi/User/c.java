package com.secret.prettyhezi.User;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Registration.l;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class c extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f7828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f7829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f7830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    com.secret.prettyhezi.User.b f7831p;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            c.this.q();
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DGrteWQ f7833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7834b;

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                MainApplication.f6868r.r().bindstatus = !b.this.f7834b ? 1 : 0;
                MainApplication.f6868r.x();
                b.this.f7833a.V0();
            }
        }

        b(DGrteWQ dGrteWQ, boolean z5) {
            this.f7833a = dGrteWQ;
            this.f7834b = z5;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f7833a.J0();
            StringBuilder sb = new StringBuilder();
            sb.append(v.f7323a);
            sb.append(this.f7834b ? "user/cert/bound/json" : c.this.f7831p.isMe ? "user/cert/unbound/json" : "cert/json");
            com.secret.prettyhezi.j.r(sb.toString(), c.this.f7831p.isMe ? new v.f() : new l("b"), true, new t.e((Yclh4J3zF) c.this.getContext(), new a()));
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.User.c$c, reason: collision with other inner class name */
    class C0119c implements a.g {
        C0119c() {
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            c.this.p(true);
        }
    }

    class d implements a.g {
        d() {
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            c.this.p(false);
        }
    }

    class e implements a.g {
        e() {
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            c.this.p(false);
        }
    }

    public c(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setOrientation(0);
        setGravity(16);
        setPadding(g4.h.r(12.0f), g4.h.r(4.0f), g4.h.r(12.0f), g4.h.r(4.0f));
        TextView textViewA = g4.d.a(yclh4J3zF, 13.0f, -16777216);
        this.f7828m = textViewA;
        addView(textViewA, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f7829n = g4.d.a(yclh4J3zF, 11.0f, Color.parseColor("#333333"));
        addView(this.f7829n, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, "移除", 17);
        this.f7830o = textViewC;
        textViewC.setOnClickListener(new a());
        this.f7830o.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(36.0f));
        layoutParams.leftMargin = g4.h.r(12.0f);
        addView(this.f7830o, layoutParams);
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        com.secret.prettyhezi.User.b bVar = (com.secret.prettyhezi.User.b) nVar;
        this.f7831p = bVar;
        this.f7828m.setText(bVar.company);
        long j6 = this.f7831p.logined_at;
        boolean z5 = false;
        TextView textView = this.f7829n;
        if (j6 > 0) {
            textView.setText("上次登录：\n" + g4.h.y(this.f7831p.logined_at));
            this.f7829n.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f7830o;
        com.secret.prettyhezi.User.b bVar2 = this.f7831p;
        textView2.setVisibility((bVar2.isMe || bVar2.bind) ? 0 : 4);
        com.secret.prettyhezi.User.b bVar3 = this.f7831p;
        if (!bVar3.isMe) {
            this.f7830o.setText(bVar3.bind ? "解除绑定" : HttpUrl.FRAGMENT_ENCODE_SET);
            return;
        }
        if (!bVar3.bind && DGrteWQ.f7658v != null) {
            z5 = true;
        }
        this.f7830o.setEnabled(!z5);
        this.f7830o.setText(this.f7831p.bind ? "解除绑定" : z5 ? "本机" : "绑定本机");
    }

    void p(boolean z5) {
        StringBuilder sb;
        String str;
        DGrteWQ dGrteWQ = (DGrteWQ) getContext();
        if (dGrteWQ.U0(false)) {
            if (z5) {
                sb = new StringBuilder();
                sb.append("绑定本账号与设备 ");
                sb.append(this.f7831p.company);
                str = " ?";
            } else {
                sb = new StringBuilder();
                sb.append("解除本账号与设备 ");
                sb.append(this.f7831p.company);
                str = " 的绑定？";
            }
            sb.append(str);
            dGrteWQ.C(sb.toString(), new b(dGrteWQ, z5), true);
        }
    }

    void q() {
        DGrteWQ dGrteWQ;
        a.g eVar;
        if (((DGrteWQ) getContext()).U0(false)) {
            com.secret.prettyhezi.User.b bVar = this.f7831p;
            if (!bVar.isMe) {
                dGrteWQ = (DGrteWQ) getContext();
                eVar = new e();
            } else if (bVar.bind) {
                com.secret.prettyhezi.Device.a.b((DGrteWQ) getContext(), new d());
                return;
            } else {
                dGrteWQ = (DGrteWQ) getContext();
                eVar = new C0119c();
            }
            com.secret.prettyhezi.Device.a.d(dGrteWQ, eVar);
        }
    }
}
