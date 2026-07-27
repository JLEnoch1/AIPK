package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.LGskX9UQH;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Server.e0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Upload.j;
import com.secret.prettyhezi.Video.DDnZkFhT;
import com.secret.prettyhezi.Video.RgO4o3I0L;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class XZRSIRnHS extends Yclh4J3zF {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f7532q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7533r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7534s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    j.a f7535t;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0 f7536d;

        a(d0 d0Var) {
            this.f7536d = d0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            d0 d0Var = this.f7536d;
            e0 e0Var = d0Var.f7301me;
            if (e0Var != null) {
                XZRSIRnHS.this.a1(e0Var);
                return;
            }
            XZRSIRnHS xZRSIRnHS = XZRSIRnHS.this;
            if (xZRSIRnHS.f7532q == 2) {
                xZRSIRnHS.E(xZRSIRnHS.t0(R.string.NoPlayHotResource), new Yclh4J3zF.s(), false);
            } else {
                LGskX9UQH.S0(xZRSIRnHS, d0Var.ps, 0);
            }
        }
    }

    class b extends Yclh4J3zF.s {
        b() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            j.a aVar = XZRSIRnHS.this.f7535t;
            if (aVar != null) {
                aVar.b();
            }
            XZRSIRnHS.this.finish();
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        protected void a(View view) {
            XZRSIRnHS.this.W0();
        }
    }

    class d extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                XZRSIRnHS.this.Y0();
            }
        }

        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            XZRSIRnHS xZRSIRnHS = XZRSIRnHS.this;
            xZRSIRnHS.D("举报将会扣除20积分作为保证金，举报被通过，返还保证金并奖励10积分，举报不通过，不会返还保证金", new String[]{xZRSIRnHS.t0(R.string.cancel), XZRSIRnHS.this.t0(R.string.report)}, new a(), false);
        }
    }

    class e implements t.f {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MainApplication.f6868r.r().integral.all -= 20.0d;
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
                XZRSIRnHS.this.finish();
            }
        }

        e() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            XZRSIRnHS.this.f7533r.postDelayed(new a(), 1000L);
        }
    }

    static class f implements Serializable {
        long[] ids;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f7544t;

        f(int i6, long j6, long j7) {
            this.f7544t = i6;
            this.ids = new long[]{j6, j7};
        }
    }

    void S0() {
        V(this.f7534s, "视频内容不重复", 30, 30).setOnClickListener(new c());
        V(this.f7534s, "举报重复视频", 40, 30).setOnClickListener(new d());
    }

    void T0() {
        LinearLayout linearLayoutU0 = U0();
        linearLayoutU0.setGravity(17);
        int iR = (o().x - g4.h.r(10.0f)) / 2;
        j.a aVar = this.f7535t;
        com.secret.prettyhezi.Server.l lVar = aVar.f7617a.co;
        int i6 = (lVar.f7318h * iR) / lVar.f7320w;
        com.secret.prettyhezi.Server.l lVar2 = aVar.f7618b.co;
        int iMax = Math.max(i6, (lVar2.f7318h * iR) / lVar2.f7320w);
        linearLayoutU0.addView(X0(this.f7535t.f7617a, iR, iMax), 0, new LinearLayout.LayoutParams(0, iMax, 1.0f));
        linearLayoutU0.addView(X0(this.f7535t.f7618b, iR, iMax), new LinearLayout.LayoutParams(0, iMax, 1.0f));
    }

    LinearLayout U0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7534s.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#888888"));
        linearLayout.addView(view, new LinearLayout.LayoutParams(g4.h.r(1.5f), -1));
        return linearLayout;
    }

    void V0() {
        String strZ0 = Z0(this.f7535t.f7617a);
        String strZ02 = Z0(this.f7535t.f7618b);
        if (strZ0.isEmpty() && strZ02.isEmpty()) {
            return;
        }
        LinearLayout linearLayoutU0 = U0();
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, strZ0);
        textViewB.setPadding(g4.h.r(6.0f), g4.h.r(8.0f), g4.h.r(6.0f), g4.h.r(8.0f));
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, strZ02);
        textViewB2.setPadding(g4.h.r(6.0f), g4.h.r(8.0f), g4.h.r(6.0f), g4.h.r(8.0f));
        linearLayoutU0.addView(textViewB, 0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutU0.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
    }

    void W0() {
        C("取消举报此视频?", new b(), false);
    }

    RelativeLayout X0(d0 d0Var, int i6, int i7) {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        com.secret.prettyhezi.controls.q qVar = new com.secret.prettyhezi.controls.q(this, d0Var.co.f7319p, i6, i7);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        relativeLayout.addView(qVar, layoutParams);
        z zVar = new z(this, R.drawable.play_normal);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams2.addRule(13, -1);
        relativeLayout.addView(zVar, layoutParams2);
        a aVar = new a(d0Var);
        zVar.setOnClickListener(aVar);
        qVar.setOnClickListener(aVar);
        return relativeLayout;
    }

    void Y0() {
        String str = v.f7323a + "repeatedly/new/json";
        int i6 = this.f7532q;
        j.a aVar = this.f7535t;
        com.secret.prettyhezi.j.r(str, new f(i6, aVar.f7617a.id, aVar.f7618b.id), true, new t.e(this, new e()));
    }

    String Z0(d0 d0Var) {
        String str;
        String str2 = d0Var.na;
        String str3 = (str2 == null || str2.isEmpty() || ((str = d0Var.mt) != null && str.contains(d0Var.na))) ? HttpUrl.FRAGMENT_ENCODE_SET : d0Var.na;
        String str4 = d0Var.mt;
        if (str4 == null || str4.isEmpty()) {
            return str3;
        }
        if (str3.isEmpty()) {
            return d0Var.mt;
        }
        return str3 + "\\n" + d0Var.mt;
    }

    public void a1(e0 e0Var) {
        if (!g4.f.a().b("keyVideoAutoLandscape") || e0Var.f7320w <= e0Var.f7318h) {
            DDnZkFhT.U0(this, e0Var.f7319p, this.f7532q, 0L, 0L);
        } else {
            RgO4o3I0L.A1(this, e0Var.f7319p, this.f7532q, 0L, 0L);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        j.a aVar;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i6 = extras.getInt("type");
            this.f7532q = i6;
            if (i6 == 2) {
                aVar = j.f7615a;
            } else if (i6 == 5) {
                aVar = j.f7616b;
            }
            this.f7535t = aVar;
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7533r = linearLayoutD0;
        N(linearLayoutD0, "举报重复视频");
        LinearLayout linearLayoutE = e(this.f7533r);
        this.f7534s = linearLayoutE;
        linearLayoutE.setPadding(0, g4.h.r(12.0f), 0, g4.h.r(30.0f));
        T0();
        V0();
        S0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.Yclh4J3zF
    public void w0() {
        W0();
    }
}
