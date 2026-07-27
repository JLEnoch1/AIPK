package com.secret.prettyhezi.View;

import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.t1;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import com.secret.prettyhezi.BbNzcWfxR;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.dnsoverhttps.DnsOverHttps;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public class c extends RelativeLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static OkHttpClient f7990p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f7991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    t1 f7992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f7993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f7994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f7995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f7996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f7997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f7998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    TextView f7999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f8000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    SeekBar f8001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f8002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    long f8003n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f8004o;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            c.this.f();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            c.this.g();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.View.c$c, reason: collision with other inner class name */
    class C0122c implements SeekBar.OnSeekBarChangeListener {
        C0122c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            c cVar = c.this;
            if (cVar.f8003n <= 0) {
                cVar.f8003n = cVar.f7992c.Y();
            }
            c.this.f7992c.m((((long) seekBar.getProgress()) * c.this.f8003n) / 100);
        }
    }

    class d implements j1.a {
        d() {
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void C(y1 y1Var, int i6) {
            i1.n(this, y1Var, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public void E(int i6) {
            if (i6 == 4) {
                c.this.d();
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void F(boolean z5, int i6) {
            i1.f(this, z5, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void P(boolean z5) {
            i1.a(this, z5);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void V(boolean z5) {
            i1.c(this, z5);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void d(h1 h1Var) {
            i1.g(this, h1Var);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void e(int i6) {
            i1.i(this, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void f(boolean z5, int i6) {
            i1.k(this, z5, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void g(y0 y0Var, o2.k kVar) {
            i1.p(this, y0Var, kVar);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void h(boolean z5) {
            i1.d(this, z5);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void i(int i6) {
            i1.l(this, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void p(y1 y1Var, Object obj, int i6) {
            i1.o(this, y1Var, obj, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public void r(com.google.android.exoplayer2.t tVar) {
            c.this.e(tVar);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void s(boolean z5) {
            i1.b(this, z5);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void u() {
            i1.m(this);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void w(w0 w0Var, int i6) {
            i1.e(this, w0Var, i6);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.i();
        }
    }

    public c(Yclh4J3zF yclh4J3zF, long j6) {
        super(yclh4J3zF);
        this.f7992c = null;
        this.f7993d = false;
        this.f8003n = 0L;
        this.f8004o = false;
        this.f7991b = yclh4J3zF;
        this.f8002m = j6;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(50.0f), g4.h.r(50.0f));
        layoutParams.addRule(13, -1);
        this.f7994e = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.play_normal);
        this.f7995f = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.pause_normal);
        addView(this.f7994e, layoutParams);
        addView(this.f7995f, layoutParams);
        this.f7995f.setVisibility(8);
        this.f7995f.setOnClickListener(new a());
        this.f7994e.setOnClickListener(new b());
        this.f7999j = g4.d.c(yclh4J3zF, 14, -1, HttpUrl.FRAGMENT_ENCODE_SET, 5);
        this.f8000k = g4.d.c(yclh4J3zF, 14, -1, HttpUrl.FRAGMENT_ENCODE_SET, 3);
        this.f7998i = g4.d.c(yclh4J3zF, 18, -1, HttpUrl.FRAGMENT_ENCODE_SET, 1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(10.0f);
        addView(this.f7998i, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), -2);
        layoutParams3.bottomMargin = g4.h.r(10.0f);
        layoutParams3.addRule(12, -1);
        addView(this.f7999j, layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), -2);
        layoutParams4.bottomMargin = g4.h.r(10.0f);
        layoutParams4.addRule(12, -1);
        layoutParams4.addRule(11, -1);
        addView(this.f8000k, layoutParams4);
        c();
    }

    static OkHttpClient a() {
        if (f7990p == null) {
            f7990p = com.secret.prettyhezi.j.l(2000, 4000, true);
        }
        return f7990p;
    }

    public void b(String str, boolean z5) {
        this.f7993d = z5;
        this.f8003n = 0L;
        this.f7996g = str;
        this.f7997h = MainApplication.f6868r.s(str);
        h();
        Yclh4J3zF yclh4J3zF = this.f7991b;
        this.f7992c = new t1.b(yclh4J3zF, new com.google.android.exoplayer2.s(yclh4J3zF)).w(new q.a().b(new q2.p(true, DnsOverHttps.MAX_RESPONSE_SIZE)).c(10000, 40000, 2500, 6000).d(true).a()).u();
        w1.m mVar = new w1.m(Uri.parse(this.f7997h), new b1.b(a(), "ExoplayerDemo"), new c1.g(), null, null);
        this.f7992c.n0(mVar);
        this.f7992c.g0(mVar);
        this.f7992c.S(new d());
        this.f7998i.setVisibility(z5 ? 0 : 8);
    }

    void c() {
        this.f8001l = new SeekBar(this.f7991b);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        int iR = g4.h.r(40.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        addView(this.f8001l, layoutParams);
        this.f8001l.setThumb(this.f7991b.getResources().getDrawable(R.drawable.jz_bottom_seek_thumb));
        this.f8001l.setProgressDrawable(this.f7991b.getResources().getDrawable(R.drawable.jz_bottom_seek_progress));
        this.f8001l.setPadding(g4.h.r(12.0f), g4.h.r(8.0f), g4.h.r(12.0f), g4.h.r(10.0f));
        this.f8001l.setMax(100);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f8001l.setMinHeight(g4.h.r(1.0f));
            this.f8001l.setMaxHeight(g4.h.r(1.0f));
        }
        this.f8001l.setOnSeekBarChangeListener(new C0122c());
    }

    void d() {
        this.f7992c.p0(false);
        this.f7992c.m(0L);
        this.f7994e.setVisibility(0);
        this.f7995f.setVisibility(8);
        this.f8001l.setProgress(1);
    }

    void e(com.google.android.exoplayer2.t tVar) {
        MainApplication.f6868r.v(0, this.f7996g);
        w wVar = new w(this.f7991b, 7, this.f8002m, this.f7997h);
        wVar.a();
        addView(wVar, new RelativeLayout.LayoutParams(-1, -1));
    }

    public void f() {
        t1 t1Var = this.f7992c;
        if (t1Var != null) {
            t1Var.p0(false);
        }
        this.f7994e.setVisibility(0);
        this.f7995f.setVisibility(8);
    }

    public void g() {
        this.f7992c.p0(true);
        this.f7994e.setVisibility(8);
        this.f7995f.setVisibility(0);
        j();
        if (this.f7993d) {
            Yclh4J3zF yclh4J3zF = this.f7991b;
            if (yclh4J3zF instanceof BbNzcWfxR) {
                ((BbNzcWfxR) yclh4J3zF).A1();
            }
        }
    }

    public void h() {
        if (this.f7992c != null) {
            f();
            this.f7992c.i0();
            this.f7992c = null;
        }
    }

    void i() {
        this.f8004o = false;
        t1 t1Var = this.f7992c;
        if (t1Var == null) {
            return;
        }
        if (this.f8003n <= 0) {
            long jY = t1Var.Y();
            this.f8003n = jY;
            if (jY < 0) {
                this.f8003n = 0L;
            }
        }
        long jK = this.f7992c.k();
        long j6 = this.f8003n;
        if (j6 > 0) {
            long j7 = (j6 - jK) / 1000;
            TextView textView = this.f7998i;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f7993d ? "试听还剩：" : HttpUrl.FRAGMENT_ENCODE_SET);
            sb.append(j7);
            sb.append("秒");
            textView.setText(sb.toString());
            if (this.f7993d) {
                this.f7998i.setText("试听" + (this.f8003n / 1000) + "秒");
            }
        }
        this.f7999j.setText(HttpUrl.FRAGMENT_ENCODE_SET + (jK / 1000));
        this.f8000k.setText(HttpUrl.FRAGMENT_ENCODE_SET + ((this.f8003n - jK) / 1000));
        long j8 = jK * 100;
        long j9 = this.f8003n;
        if (j9 <= 0) {
            j9 = 1;
        }
        this.f8001l.setProgress((int) (j8 / j9));
        postDelayed(new e(), 1000L);
        this.f8004o = true;
    }

    void j() {
        if (this.f8004o) {
            return;
        }
        i();
    }
}
