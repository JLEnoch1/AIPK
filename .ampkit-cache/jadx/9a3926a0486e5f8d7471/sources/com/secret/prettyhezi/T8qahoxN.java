package com.secret.prettyhezi;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.u;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.View.o;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class T8qahoxN extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f7343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f7344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7345t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    RelativeLayout f7346u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f7347v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f7348w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    u.a f7349x;

    class a implements o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f7351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7352c;

        a(Yclh4J3zF yclh4J3zF, long j6, int i6) {
            this.f7350a = yclh4J3zF;
            this.f7351b = j6;
            this.f7352c = i6;
        }

        @Override // com.secret.prettyhezi.View.o.c
        public void a() {
            Intent intent = new Intent(this.f7350a, (Class<?>) T8qahoxN.class);
            Bundle bundle = new Bundle();
            bundle.putLong("id", this.f7351b);
            bundle.putInt("type", this.f7352c);
            intent.putExtras(bundle);
            this.f7350a.startActivity(intent);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            T8qahoxN.this.N0(UQ71C.class);
        }
    }

    class c extends t.g {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.Server.u f7355a;

            a(com.secret.prettyhezi.Server.u uVar) {
                this.f7355a = uVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                T8qahoxN.this.k0();
                com.secret.prettyhezi.Server.u uVar = this.f7355a;
                if (uVar.code == 200) {
                    T8qahoxN.this.V0(uVar.data);
                } else {
                    c.this.f(uVar.err);
                }
            }
        }

        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            T8qahoxN.this.f7348w.post(new a((com.secret.prettyhezi.Server.u) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.u.class)));
        }
    }

    class d extends Yclh4J3zF.s {
        d() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            T8qahoxN.this.finish();
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            T8qahoxN.this.finish();
        }
    }

    class e extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f7358d;

        e(long j6) {
            this.f7358d = j6;
        }

        @Override // g4.e
        public void a(View view) {
            T8qahoxN.this.U0(this.f7358d);
        }
    }

    class f implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f7360a;

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                T8qahoxN.this.finish();
            }
        }

        f(long j6) {
            this.f7360a = j6;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            T8qahoxN.this.J0();
            T8qahoxN t8qahoxN = T8qahoxN.this;
            com.secret.prettyhezi.Server.v.p(t8qahoxN.f7343r, t8qahoxN.f7344s, this.f7360a, new t.e(t8qahoxN, new a()));
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF, long j6, int i6) {
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null) {
            yclh4J3zF.N0(CfTs9fWO.class);
        } else if (a0VarR.integral.all < 0.0d) {
            yclh4J3zF.E(yclh4J3zF.t0(R.string.CollectScoreNegativeHint), null, true);
        } else {
            com.secret.prettyhezi.View.o.a(2, new a(yclh4J3zF, j6, i6));
        }
    }

    void U0(long j6) {
        com.secret.prettyhezi.Device.a.b(this, new f(j6));
    }

    void V0(u.a aVar) {
        this.f7349x = aVar;
        this.f7347v.removeAllViews();
        this.f7348w.removeAllViews();
        int color = Color.parseColor("#f4a536");
        int iR = g4.h.r(15.0f);
        int[] iArr = this.f7349x.inbox;
        if (iArr == null || iArr.length < 2) {
            W(this.f7347v, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        } else {
            E(t0(R.string.already_collected), new d(), false);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setGravity(16);
            linearLayout.setPadding(iR, 0, 0, g4.h.r(6.0f));
            linearLayout.setBackgroundColor(color);
            this.f7347v.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
            String str = "已采集到盒子：";
            for (int i6 = 0; i6 < this.f7349x.inbox.length; i6++) {
                int i7 = 0;
                while (true) {
                    u.b[] bVarArr = this.f7349x.items;
                    if (i7 >= bVarArr.length) {
                        break;
                    }
                    if (bVarArr[i7].id == r5.inbox[i6]) {
                        str = str + this.f7349x.items[i7].name + " ";
                        break;
                    }
                    i7++;
                }
            }
            TextView textViewB = g4.d.b(this, 14.0f, color, "!");
            textViewB.setGravity(17);
            textViewB.setPadding(0, 0, 0, 0);
            textViewB.setBackground(g4.h.b(-1, g4.h.r(10.0f)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(20.0f), g4.h.r(20.0f));
            layoutParams.rightMargin = g4.h.r(12.0f);
            linearLayout.addView(textViewB, layoutParams);
            TextView textViewB2 = g4.d.b(this, 14.0f, -1, str);
            textViewB2.setPadding(0, 0, 0, 0);
            textViewB2.setSingleLine();
            linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        u.b[] bVarArr2 = this.f7349x.items;
        if (bVarArr2 == null || bVarArr2.length <= 0) {
            TextView textViewB3 = g4.d.b(this, 16.0f, -16777216, "请先创建盒子");
            textViewB3.setGravity(17);
            this.f7348w.addView(textViewB3, new LinearLayout.LayoutParams(-1, g4.h.r(400.0f)));
            return;
        }
        int i8 = 0;
        while (true) {
            u.b[] bVarArr3 = this.f7349x.items;
            if (i8 >= bVarArr3.length) {
                return;
            }
            TextView textViewB4 = g4.d.b(this, 16.0f, -16777216, bVarArr3[i8].name);
            textViewB4.setPadding(iR, 0, 0, 0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
            textViewB4.setGravity(19);
            this.f7348w.addView(textViewB4, layoutParams2);
            textViewB4.setBackground(g4.h.i(0, Color.parseColor("#aaaaaa"), Color.parseColor("#e49730")));
            u.a aVar2 = this.f7349x;
            long j6 = aVar2.items[i8].id;
            int[] iArr2 = aVar2.inbox;
            if (iArr2 != null && iArr2.length > 0) {
                int i9 = 0;
                while (true) {
                    if (i9 >= this.f7349x.inbox.length) {
                        break;
                    }
                    if (j6 == r5[i9]) {
                        textViewB4.setSelected(true);
                        break;
                    }
                    i9++;
                }
            }
            if (!textViewB4.isSelected()) {
                textViewB4.setOnClickListener(new e(j6));
            }
            i8++;
        }
    }

    void W0() {
        J0();
        com.secret.prettyhezi.Server.v.x(this.f7343r, this.f7344s, new c(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7343r = extras.getLong("id");
            this.f7344s = extras.getInt("type");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7345t = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        this.f7346u = N(this.f7345t, t0(R.string.select_box));
        com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(new z(this, R.drawable.ic_addbox), 24, 24);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
        layoutParams.addRule(15, -1);
        layoutParams.addRule(11, -1);
        layoutParams.rightMargin = g4.h.r(6.0f);
        uVarA.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#aaaaaa"), 21.0f)));
        this.f7346u.addView(uVarA, layoutParams);
        uVarA.setOnClickListener(new b());
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7347v = linearLayout;
        this.f7345t.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        ScrollView scrollView = new ScrollView(this);
        this.f7345t.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f7348w = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f7348w.setPadding(0, 0, 0, g4.h.r(30.0f));
        scrollView.addView(this.f7348w, new ViewGroup.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        W0();
    }
}
