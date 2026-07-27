package com.secret.prettyhezi.Video;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.t1;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.x;
import com.secret.prettyhezi.T8qahoxN;
import com.secret.prettyhezi.User.NbNhY;
import com.secret.prettyhezi.Video.a;
import com.secret.prettyhezi.WV6yEmE;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.z;
import java.util.Timer;
import java.util.TimerTask;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okhttp3.internal.ws.RealWebSocket;
import r2.b;
import r2.c;
import w1.m;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public class DDnZkFhT extends QxCkV {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static long f7865t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    static OkHttpClient f7866u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static ArrayMap f7867v0 = new ArrayMap(2);
    t1 A;
    TextureView C;
    RelativeLayout D;
    public View E;
    TextView G;
    public ProgressBar J;
    public View K;
    public TextView L;
    public SeekBar M;
    public TextView N;
    public TextView O;
    ImageView P;
    View Q;
    TextView R;
    public TextView T;
    public LinearLayout U;
    LinearLayout V;
    ImageView W;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    int f7874g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    int f7875h0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    TextView f7880m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f7881n0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected Timer f7884q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected u f7886r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String f7887s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f7890u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f7891v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public FrameLayout f7893x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    RelativeLayout f7895z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f7885r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f7889t = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f7892w = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f7894y = false;
    com.secret.prettyhezi.Video.a B = null;
    RelativeLayout F = null;
    TextView H = null;
    TextView I = null;
    h1 S = new h1(1.0f, 1.0f);
    f4.d X = null;
    long Y = 0;
    LinearLayout Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    TextView f7868a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    int f7869b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    boolean f7870c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f7871d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    boolean f7872e0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f7873f0 = -1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    s2.l f7876i0 = new d();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f7877j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    j1.a f7878k0 = new e();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f7879l0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    Runnable f7882o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f7883p0 = false;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    boolean f7888s0 = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f7896a;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Video.DDnZkFhT$a$a, reason: collision with other inner class name */
        class C0120a extends Yclh4J3zF.s {
            C0120a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                DDnZkFhT.this.finish();
                DDnZkFhT.this.N0(NbNhY.class);
            }
        }

        a(long j6) {
            this.f7896a = j6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DDnZkFhT.this.isDestroyed() || DDnZkFhT.this.isFinishing() || DDnZkFhT.this.K.getVisibility() != 0) {
                return;
            }
            long j6 = this.f7896a;
            if (j6 - DDnZkFhT.f7865t0 > 3600) {
                DDnZkFhT.f7865t0 = j6;
                DDnZkFhT.this.C("网络太卡，试试视频加速服务？", new C0120a(), true);
            }
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WV6yEmE f7899d;

        b(WV6yEmE wV6yEmE) {
            this.f7899d = wV6yEmE;
        }

        @Override // g4.e
        public void a(View view) {
            DDnZkFhT.this.a1(true);
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            if (dDnZkFhT.f7871d0) {
                dDnZkFhT.I(dDnZkFhT.t0(R.string.VideoDownloadedHint));
            } else if (MainApplication.f6868r.l().c(DDnZkFhT.this)) {
                MainApplication.f6868r.l().b(DDnZkFhT.this.f7890u, this.f7899d.N);
                DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
                dDnZkFhT2.I(dDnZkFhT2.t0(R.string.DownloadingHint));
                DDnZkFhT.this.finish();
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            if (dDnZkFhT.f7872e0) {
                dDnZkFhT.I(dDnZkFhT.t0(R.string.SavedToAlbum));
                return;
            }
            String str = dDnZkFhT.f7887s.startsWith(dDnZkFhT.getFilesDir().getAbsolutePath()) ? DDnZkFhT.this.f7887s : DDnZkFhT.this.f7889t;
            Log.e("tvExportToAlbum", str);
            f4.c.b(str);
            DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
            dDnZkFhT2.f7872e0 = true;
            dDnZkFhT2.I.setText(dDnZkFhT2.t0(R.string.SavedToAlbum));
        }
    }

    class d implements s2.l {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DDnZkFhT.this.e1();
            }
        }

        d() {
        }

        @Override // s2.l
        public void M(int i6, int i7) {
        }

        @Override // s2.l
        public void c(int i6, int i7, int i8, float f6) {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            dDnZkFhT.f7874g0 = i6;
            dDnZkFhT.f7875h0 = i7;
            int width = dDnZkFhT.f7893x.getWidth();
            int height = DDnZkFhT.this.f7893x.getHeight();
            if (width == 0 || height == 0) {
                width = DDnZkFhT.this.o().x;
                height = DDnZkFhT.this.o().y;
            }
            float f7 = i6;
            float f8 = i7;
            float fMin = Math.min(width / f7, height / f8);
            int i9 = (int) (f7 * fMin);
            int i10 = (int) (f8 * fMin);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i9, i10);
            layoutParams.leftMargin = (width - i9) / 2;
            layoutParams.topMargin = (height - i10) / 2;
            DDnZkFhT.this.C.setLayoutParams(layoutParams);
            if (height > width) {
                DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
                if (dDnZkFhT2.f7875h0 < dDnZkFhT2.f7874g0) {
                    dDnZkFhT2.runOnUiThread(new a());
                }
            }
        }

        @Override // s2.l
        public void t() {
        }
    }

    class e implements j1.a {

        class a implements com.secret.prettyhezi.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f7905a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.google.android.exoplayer2.t f7906b;

            a(x xVar, com.google.android.exoplayer2.t tVar) {
                this.f7905a = xVar;
                this.f7906b = tVar;
            }

            @Override // com.secret.prettyhezi.e
            public void a(int i6) {
                this.f7905a.c(null);
                DDnZkFhT.this.r1(this.f7905a, this.f7906b, i6 == 0);
            }
        }

        e() {
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void C(y1 y1Var, int i6) {
            i1.n(this, y1Var, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void E(int i6) {
            i1.h(this, i6);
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
        public void f(boolean z5, int i6) {
            DDnZkFhT dDnZkFhT;
            int i7;
            if (z5 && i6 < 3) {
                DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
                if (dDnZkFhT2.f7879l0 != 3) {
                    dDnZkFhT2.K.setVisibility(0);
                    DDnZkFhT.this.W0();
                    DDnZkFhT.this.z1();
                    return;
                }
                return;
            }
            if (i6 == 3) {
                DDnZkFhT.this.K.setVisibility(4);
                DDnZkFhT dDnZkFhT3 = DDnZkFhT.this;
                if (dDnZkFhT3.f7879l0 != 0) {
                    return;
                }
                if (dDnZkFhT3.X == null) {
                    dDnZkFhT3.X = new f4.d(dDnZkFhT3);
                    ((FrameLayout) DDnZkFhT.this.findViewById(R.id.surface_container)).setOnTouchListener(DDnZkFhT.this.X);
                }
                dDnZkFhT = DDnZkFhT.this;
                i7 = 1;
            } else {
                if (i6 != 4) {
                    return;
                }
                dDnZkFhT = DDnZkFhT.this;
                i7 = 2;
            }
            dDnZkFhT.T0(i7);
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
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            if (!dDnZkFhT.f7877j0) {
                dDnZkFhT.f7877j0 = true;
                String str = (String) DDnZkFhT.f7867v0.get(dDnZkFhT.f7887s);
                if (str.startsWith("type")) {
                    x xVarN = MainApplication.f6868r.n(Integer.parseInt(str.substring(4, str.indexOf(47))));
                    if (xVarN != null && xVarN.f7330b.size() > 1) {
                        DDnZkFhT.this.J0();
                        xVarN.c(new a(xVarN, tVar));
                        xVarN.d();
                        return;
                    }
                }
            }
            MainApplication.f6868r.v(0, (String) DDnZkFhT.f7867v0.get(DDnZkFhT.this.f7887s));
            DDnZkFhT.this.n1();
            DDnZkFhT.this.v1(tVar);
            DDnZkFhT.this.T0(3);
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

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f7908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f7909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.android.exoplayer2.t f7910c;

        f(boolean z5, x xVar, com.google.android.exoplayer2.t tVar) {
            this.f7908a = z5;
            this.f7909b = xVar;
            this.f7910c = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            DDnZkFhT.this.k0();
            if (!this.f7908a || this.f7909b.f7332d.IsSameHost(DDnZkFhT.this.f7887s)) {
                DDnZkFhT.this.n1();
                DDnZkFhT.this.v1(this.f7910c);
                DDnZkFhT.this.T0(3);
                return;
            }
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            dDnZkFhT.f7892w = dDnZkFhT.f1();
            String str = (String) DDnZkFhT.f7867v0.get(DDnZkFhT.this.f7887s);
            DDnZkFhT.f7867v0.remove(DDnZkFhT.this.f7887s);
            t1 t1Var = DDnZkFhT.this.A;
            if (t1Var != null) {
                t1Var.i0();
                DDnZkFhT.this.A = null;
            }
            String strS = MainApplication.f6868r.s(str);
            DDnZkFhT.f7867v0.put(strS, str);
            DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
            dDnZkFhT2.f7887s = strS;
            dDnZkFhT2.k1();
        }
    }

    class g implements Runnable {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                DDnZkFhT.this.finish();
            }
        }

        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DDnZkFhT.this.E("视频还没下载完，无法继续播放", new a(), true);
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        public void a(View view) {
            t1 t1Var = DDnZkFhT.this.A;
            if (t1Var != null) {
                t1Var.k0();
                DDnZkFhT.this.T0(0);
            }
        }
    }

    class i extends g4.e {

        class a extends AsyncTask {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String doInBackground(String... strArr) {
                return g4.h.L(strArr[0]);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(String str) {
                super.onPostExecute(str);
                DDnZkFhT dDnZkFhT = DDnZkFhT.this;
                com.secret.prettyhezi.controls.r.e(dDnZkFhT.f7881n0, dDnZkFhT.f7890u, dDnZkFhT.f7891v, dDnZkFhT.f7887s, str);
            }
        }

        i() {
        }

        @Override // g4.e
        protected void a(View view) {
            g4.h.j().J0();
            new a().execute(DDnZkFhT.this.f7887s);
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            if (dDnZkFhT.f7882o0 != null) {
                dDnZkFhT.i1();
            }
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f7918a;

        k(long j6) {
            this.f7918a = j6;
        }

        @Override // java.lang.Runnable
        public void run() {
            DDnZkFhT.this.L.setText("加载中(" + DDnZkFhT.this.h1(this.f7918a / 8) + ")...");
        }
    }

    class l extends g4.e {
        l() {
        }

        @Override // g4.e
        public void a(View view) {
            long jK = DDnZkFhT.this.A.k();
            DDnZkFhT.this.finish();
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            RgO4o3I0L.A1(dDnZkFhT, dDnZkFhT.f7887s, dDnZkFhT.f7890u, dDnZkFhT.f7891v, jK);
        }
    }

    class m implements r2.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7922c;

        m(String str, String str2) {
            this.f7921b = str;
            this.f7922c = str2;
        }

        private String b(Uri uri) {
            return g4.h.S(uri.toString().replace(this.f7921b, this.f7922c));
        }

        @Override // r2.i
        public String a(q2.o oVar) {
            String str = oVar.f13030i;
            return str != null ? str : b(oVar.f13022a);
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            int i6 = dDnZkFhT.f7869b0 - 1;
            dDnZkFhT.f7869b0 = i6;
            if (i6 > 0) {
                dDnZkFhT.f7868a0.setText(HttpUrl.FRAGMENT_ENCODE_SET + DDnZkFhT.this.f7869b0);
                DDnZkFhT.this.b1();
                return;
            }
            dDnZkFhT.D.removeView(dDnZkFhT.Z);
            t1 t1Var = DDnZkFhT.this.A;
            if (t1Var != null) {
                t1Var.p0(true);
                RelativeLayout relativeLayout = DDnZkFhT.this.F;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
            }
            DDnZkFhT.this.Y0();
            DDnZkFhT.this.D.removeViewAt(0);
            if (com.secret.AD.c.b(8)) {
                DDnZkFhT.this.D.addView(new com.secret.AD.e(DDnZkFhT.this, 8), 0, new RelativeLayout.LayoutParams(-1, -1));
            }
        }
    }

    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            DDnZkFhT.this.finish();
        }
    }

    class p extends g4.e {
        p() {
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
        @Override // g4.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(View view) {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            int i6 = dDnZkFhT.f7879l0;
            if (i6 != 1) {
                if (i6 == 2) {
                    dDnZkFhT.A.m(0L);
                    DDnZkFhT.this.S = new h1(1.0f, 1.0f);
                    DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
                    dDnZkFhT2.A.q0(dDnZkFhT2.S);
                    DDnZkFhT.this.A.p0(true);
                    DDnZkFhT.this.T0(1);
                    DDnZkFhT.this.i1();
                    return;
                }
                return;
            }
            if (dDnZkFhT.A.Z()) {
                DDnZkFhT dDnZkFhT3 = DDnZkFhT.this;
                if (dDnZkFhT3.S.f3906a == 1.0f) {
                    dDnZkFhT3.A.p0(false);
                    DDnZkFhT.this.Q.setVisibility(4);
                    DDnZkFhT.this.y1();
                    DDnZkFhT.this.f7882o0 = null;
                    if (com.secret.AD.c.b(8) && DDnZkFhT.this.D.getChildCount() == 0) {
                        DDnZkFhT.this.D.addView(new com.secret.AD.e(DDnZkFhT.this, 8), 0, new RelativeLayout.LayoutParams(-1, -1));
                    }
                } else {
                    DDnZkFhT dDnZkFhT4 = DDnZkFhT.this;
                    if (dDnZkFhT4.S.f3906a > 1.0f) {
                        dDnZkFhT4.R.setVisibility(8);
                        DDnZkFhT.this.S = new h1(1.0f, 1.0f);
                        DDnZkFhT dDnZkFhT5 = DDnZkFhT.this;
                        dDnZkFhT5.A.q0(dDnZkFhT5.S);
                        DDnZkFhT dDnZkFhT6 = DDnZkFhT.this;
                        dDnZkFhT6.A.q0(dDnZkFhT6.S);
                    } else {
                        dDnZkFhT4.A.p0(true);
                    }
                    DDnZkFhT.this.i1();
                }
            }
            DDnZkFhT.this.Y0();
        }
    }

    class q extends g4.e {
        q() {
        }

        @Override // g4.e
        public void a(View view) {
            if (DDnZkFhT.this.A.Z()) {
                DDnZkFhT.this.P.setImageResource(R.drawable.jz_click_play_selector);
                DDnZkFhT dDnZkFhT = DDnZkFhT.this;
                float f6 = dDnZkFhT.S.f3906a + 0.5f;
                if (f6 > 3.0f) {
                    f6 = 1.5f;
                }
                dDnZkFhT.S = new h1(f6, 1.0f);
                DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
                dDnZkFhT2.A.q0(dDnZkFhT2.S);
                if (f6 > 1.0f) {
                    DDnZkFhT.this.R.setVisibility(0);
                    DDnZkFhT.this.R.setText(g4.h.A(f6) + "X");
                }
            }
        }
    }

    class r implements SeekBar.OnSeekBarChangeListener {
        r() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            if (z5) {
                DDnZkFhT.this.N.setText(f4.d.h((((long) i6) * DDnZkFhT.this.g1()) / 100));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            Log.i("DDnZkFhT", "bottomProgress onStartTrackingTouch [" + hashCode() + "] ");
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            dDnZkFhT.f7883p0 = true;
            dDnZkFhT.f7882o0 = null;
            for (ViewParent parent = dDnZkFhT.M.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.i("DDnZkFhT", "bottomProgress onStopTrackingTouch [" + hashCode() + "] ");
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            dDnZkFhT.f7883p0 = false;
            for (ViewParent parent = dDnZkFhT.M.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            if (DDnZkFhT.this.f7879l0 != 1) {
                return;
            }
            long progress = (((long) seekBar.getProgress()) * DDnZkFhT.this.g1()) / 100;
            DDnZkFhT.this.f7873f0 = seekBar.getProgress();
            DDnZkFhT dDnZkFhT2 = DDnZkFhT.this;
            dDnZkFhT2.J.setProgress(dDnZkFhT2.f7873f0);
            DDnZkFhT.this.u1(progress);
            DDnZkFhT.this.i1();
            Log.i("DDnZkFhT", "seekTo " + progress + " [" + hashCode() + "] ");
        }
    }

    class s extends g4.e {
        s() {
        }

        @Override // g4.e
        public void a(View view) {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            T8qahoxN.T0(dDnZkFhT, dDnZkFhT.f7891v, dDnZkFhT.f7890u);
        }
    }

    class t extends AsyncTask {
        t() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(String... strArr) {
            return Integer.valueOf(com.secret.prettyhezi.j.h(strArr[0]));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            super.onPostExecute(num);
            DDnZkFhT.this.f7881n0 = num.intValue();
            DDnZkFhT.this.f7880m0.setText("视频播放失败:" + DDnZkFhT.this.f7881n0);
        }
    }

    public class u extends TimerTask {
        public u() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            long jF1 = DDnZkFhT.this.f1();
            long jG1 = DDnZkFhT.this.g1();
            int i6 = (int) ((100 * jF1) / (jG1 == 0 ? 1L : jG1));
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            if (dDnZkFhT.f7883p0) {
                return;
            }
            dDnZkFhT.s1(i6, jF1, jG1);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            DDnZkFhT dDnZkFhT = DDnZkFhT.this;
            if (dDnZkFhT.f7879l0 == 1) {
                dDnZkFhT.f7893x.post(new Runnable() { // from class: f4.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f10100a.b();
                    }
                });
            }
        }
    }

    public static void U0(Yclh4J3zF yclh4J3zF, String str, int i6, long j6, long j7) {
        if (d1(yclh4J3zF, str, i6, j6) && !str.startsWith(MainApplication.f6868r.getFilesDir().getAbsolutePath())) {
            yclh4J3zF.z(yclh4J3zF.t0(R.string.DownloadingHint));
            return;
        }
        Intent intent = new Intent();
        intent.setClass(yclh4J3zF, DDnZkFhT.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putLong("id", j6);
        bundle.putLong("pos", j7);
        bundle.putInt("type", i6);
        intent.putExtras(bundle);
        yclh4J3zF.startActivity(intent);
    }

    static OkHttpClient V0() {
        if (f7866u0 == null) {
            f7866u0 = com.secret.prettyhezi.j.l(2000, 4000, true);
        }
        return f7866u0;
    }

    public static boolean d1(Yclh4J3zF yclh4J3zF, String str, int i6, long j6) {
        return MainApplication.f6868r.l().e(i6, false, j6) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void T0(int i6) {
        this.f7879l0 = i6;
        y1();
        Y0();
        Z0();
        int i7 = 0;
        LinearLayout linearLayout = this.U;
        if (i6 == 3) {
            linearLayout.setVisibility(0);
            if (this.f7894y) {
                runOnUiThread(new g());
            }
        } else {
            linearLayout.setVisibility(4);
        }
        this.K.setVisibility(i6 == 0 ? 0 : 4);
        z1();
        if (i6 == 0) {
            this.V.setVisibility(4);
            this.J.setVisibility(4);
            this.J.setProgress(0);
            this.P.setVisibility(4);
            this.Q.setVisibility(8);
            t1();
        } else if (i6 == 1) {
            this.J.setVisibility(0);
            this.K.setVisibility(4);
            x1();
        } else if (i6 == 2) {
            i1();
            this.J.setProgress(100);
            this.P.setVisibility(0);
            this.T.setVisibility(0);
            this.Q.setVisibility(8);
            Z0();
        } else if (i6 == 3) {
        }
        View view = this.E;
        if (i6 != 3 && i6 != 2) {
            i7 = 8;
        }
        view.setVisibility(i7);
    }

    void W0() {
        if (MainApplication.f6868r.r() == null || !MainApplication.f6868r.k().sys.proxy || f7865t0 > 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        com.secret.prettyhezi.User.a aVar = MainApplication.f6868r.f6885n;
        if (aVar == null || aVar.isExpired()) {
            long j6 = this.f7885r;
            if (j6 == 0) {
                this.f7885r = jCurrentTimeMillis;
            } else if (jCurrentTimeMillis - j6 < 120000) {
                this.f7895z.postDelayed(new a(jCurrentTimeMillis), 2000L);
            }
        }
    }

    public void X0() {
        Timer timer = this.f7884q0;
        if (timer != null) {
            timer.cancel();
            this.f7884q0 = null;
        }
        u uVar = this.f7886r0;
        if (uVar != null) {
            uVar.cancel();
            this.f7886r0 = null;
        }
    }

    void Y0() {
        t1 t1Var = this.A;
        this.D.setVisibility(t1Var == null || !t1Var.Z() ? 0 : 8);
    }

    void Z0() {
        a1(false);
    }

    void a1(boolean z5) {
        TextView textView;
        if (this.F == null || this.f7889t == null) {
            return;
        }
        t1 t1Var = this.A;
        this.F.setVisibility(t1Var != null && this.f7869b0 == 0 && (!t1Var.Z() || this.f7879l0 == 2) ? 0 : 8);
        if (this.f7870c0 || o1()) {
            this.f7870c0 = true;
            if (z5 && (textView = this.H) != null && !this.f7871d0) {
                this.f7871d0 = true;
                textView.setText(t0(R.string.Downloaded));
                MainApplication.f6868r.l().a(this.f7890u, ((WV6yEmE) y0()).N, this.f7889t);
            }
        }
        TextView textView2 = this.I;
        if (textView2 != null) {
            textView2.setVisibility(this.f7870c0 ? 0 : 8);
        }
    }

    void b1() {
        this.D.postDelayed(new n(), 990L);
    }

    TextView c1(String str) {
        TextView textViewB = g4.d.b(this, 14.0f, -1, str);
        textViewB.setGravity(17);
        textViewB.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
        return textViewB;
    }

    public void e1() {
        this.W.setVisibility(0);
        this.W.setOnClickListener(new l());
    }

    public long f1() {
        t1 t1Var = this.A;
        if (t1Var != null) {
            return t1Var.k();
        }
        return 0L;
    }

    public long g1() {
        long j6 = this.Y;
        if (j6 > 0) {
            return j6;
        }
        t1 t1Var = this.A;
        if (t1Var != null) {
            this.Y = t1Var.Y();
        }
        return this.Y;
    }

    String h1(long j6) {
        if (j6 > 1048576) {
            return g4.h.A(j6 / 1048576.0d) + "M/秒";
        }
        if (j6 > RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (j6 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) + "K/秒";
        }
        return j6 + "B/秒";
    }

    public void i1() {
        t1 t1Var = this.A;
        if (t1Var != null && (t1Var.Z() || this.f7888s0)) {
            this.V.setVisibility(4);
            this.J.setVisibility(0);
            this.P.setVisibility(4);
        }
        this.Q.setVisibility(8);
        this.E.setVisibility(8);
        this.F.setVisibility(8);
        this.f7882o0 = null;
    }

    void j1() {
        this.F = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, g4.h.r(32.0f));
        layoutParams.bottomMargin = g4.h.r(45.0f);
        int iR = g4.h.r(6.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        layoutParams.addRule(12, -1);
        this.f7895z.addView(this.F, layoutParams);
        if (this.f7891v <= 0 || this.f7890u <= 0) {
            return;
        }
        this.G = c1(t0(R.string.collect));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(58.0f), g4.h.r(30.0f));
        this.G.setOnClickListener(new s());
        this.F.addView(this.G, layoutParams2);
        if (y0() instanceof WV6yEmE) {
            WV6yEmE wV6yEmE = (WV6yEmE) y0();
            if (wV6yEmE.A1()) {
                this.H = c1(t0(this.f7871d0 ? R.string.Downloaded : R.string.Download));
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(g4.h.r(66.0f), g4.h.r(30.0f));
                layoutParams3.addRule(14, -1);
                this.H.setOnClickListener(new b(wV6yEmE));
                this.F.addView(this.H, layoutParams3);
            }
        }
        if (this.f7887s.endsWith(".mp4")) {
            this.I = c1(t0(R.string.SaveToAlbum));
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(g4.h.r(100.0f), g4.h.r(30.0f));
            layoutParams4.addRule(11, -1);
            this.I.setOnClickListener(new c());
            this.F.addView(this.I, layoutParams4);
            this.I.setVisibility(this.f7870c0 ? 0 : 8);
        }
    }

    void k1() {
        com.secret.prettyhezi.Video.a aVarA = new a.b(this).e(1L).a();
        this.B = aVarA;
        aVarA.i(this);
        boolean z5 = true;
        t1 t1VarU = new t1.b(this, new com.google.android.exoplayer2.s(this)).v(this.B).w(new q.a().b(new q2.p(true, DnsOverHttps.MAX_RESPONSE_SIZE)).c(10000, 40000, 2500, 6000).d(true).a()).u();
        this.A = t1VarU;
        t1VarU.t0(this.C);
        if (this.f7887s.startsWith(getFilesDir().getAbsolutePath())) {
            this.A.n((this.f7887s.contains(".m3u8") ? new w0.b().g(Uri.parse(this.f7887s)).d("application/x-mpegURL") : new w0.b().g(Uri.parse(this.f7887s))).a());
        } else {
            r2.s sVarA = f4.b.a(this);
            String str = (String) f7867v0.get(this.f7887s);
            String strSubstring = str.substring(0, str.indexOf(47));
            c.C0211c c0211cE = new c.C0211c().d(sVarA).g(new b1.b(V0(), "ExoplayerVideo")).f(new b.C0210b().c(sVarA).b(1048576).d(Long.MAX_VALUE)).e(new m(g4.h.K(this.f7887s), strSubstring));
            this.A.n0(this.f7887s.contains(".m3u8") ? new HlsMediaSource.Factory(c0211cE).e(Uri.parse(this.f7887s)) : new m.d(c0211cE).e(Uri.parse(this.f7887s)));
        }
        this.A.U(this.f7876i0);
        this.A.S(this.f7878k0);
        this.A.f0();
        long j6 = this.f7892w;
        if (j6 > 0) {
            this.A.m(j6);
        }
        t1 t1Var = this.A;
        if (!this.f7877j0 && com.secret.AD.c.b(7)) {
            z5 = false;
        }
        t1Var.p0(z5);
    }

    void l1() {
        p1();
        m1();
        this.f7893x = (FrameLayout) findViewById(R.id.surface_container);
        TextureView textureView = new TextureView(this);
        this.C = textureView;
        this.f7893x.addView(textureView, new FrameLayout.LayoutParams(-1, -1));
        k1();
    }

    void m1() {
        this.D = (RelativeLayout) findViewById(R.id.ad_container);
        if (com.secret.AD.c.b(7)) {
            com.secret.AD.e eVar = new com.secret.AD.e(this, 7);
            this.D.addView(eVar, new RelativeLayout.LayoutParams(-1, -1));
            int i6 = eVar.f6021c.loading;
            this.f7869b0 = i6;
            if (i6 < 2) {
                this.f7869b0 = 5;
            }
            LinearLayout linearLayout = new LinearLayout(this);
            this.Z = linearLayout;
            linearLayout.setOrientation(0);
            this.Z.setGravity(17);
            TextView textViewB = g4.d.b(this, 16.0f, -1, "广告");
            TextView textViewB2 = g4.d.b(this, 16.0f, -1, "秒");
            this.f7868a0 = g4.d.b(this, 16.0f, -65536, HttpUrl.FRAGMENT_ENCODE_SET + this.f7869b0);
            this.Z.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
            this.Z.addView(this.f7868a0, new LinearLayout.LayoutParams(-2, -2));
            this.Z.addView(textViewB2, new LinearLayout.LayoutParams(-2, -2));
            this.Z.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
            this.Z.setBackgroundColor(Color.parseColor("#aa000000"));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(11, -1);
            this.D.addView(this.Z, layoutParams);
            b1();
        } else {
            this.D.setVisibility(8);
        }
        this.K = findViewById(R.id.loading);
        this.L = (TextView) findViewById(R.id.loading_speed);
        this.V = (LinearLayout) findViewById(R.id.layout_bottom_seek);
        this.N = (TextView) findViewById(R.id.current);
        this.O = (TextView) findViewById(R.id.total);
        this.J = (ProgressBar) findViewById(R.id.bottom_progress);
        this.M = (SeekBar) findViewById(R.id.bottom_seek_progress);
        this.P = (ImageView) findViewById(R.id.start);
        View viewFindViewById = findViewById(R.id.play_forward);
        this.Q = viewFindViewById;
        viewFindViewById.setBackground(g4.h.d(g4.h.b(Color.parseColor("#55000000"), 22.5f), g4.h.b(Color.parseColor("#22000000"), 22.5f)));
        TextView textView = (TextView) findViewById(R.id.play_forward_text);
        this.R = textView;
        textView.setBackground(g4.h.b(Color.parseColor("#66888888"), 5.0f));
        this.R.setVisibility(8);
        this.T = (TextView) findViewById(R.id.replay_text);
        this.W = (ImageView) findViewById(R.id.fullscreen);
        com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(new z(this, R.drawable.ic_back), 32, 32);
        this.E = uVarA;
        uVarA.setBackground(g4.h.d(g4.h.b(Color.parseColor("#aaffffff"), 18.0f), g4.h.b(Color.parseColor("#88ffffff"), 18.0f)));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(36.0f), g4.h.r(36.0f));
        int iR = g4.h.r(6.0f);
        layoutParams2.topMargin = iR;
        layoutParams2.leftMargin = iR;
        this.f7895z.addView(this.E, layoutParams2);
        this.E.setOnClickListener(new o());
        this.E.setVisibility(8);
        this.P.setOnClickListener(new p());
        this.Q.setOnClickListener(new q());
        this.U = (LinearLayout) findViewById(R.id.retry_layout);
        j1();
        this.M.setOnSeekBarChangeListener(new r());
        this.W.setVisibility(8);
        T0(0);
    }

    void n1() {
        if (this.U.getChildCount() == 0) {
            this.f7880m0 = g4.d.c(this, 12, -1, "视频播放失败:0", 17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.bottomMargin = g4.h.r(20.0f);
            this.U.addView(this.f7880m0, layoutParams);
            TextView textViewC = g4.d.c(this, 14, -1, t0(R.string.click_to_restart), 17);
            textViewC.setBackground(g4.h.d(g4.h.c(-16777216, 5.0f, -1, 1.0f), g4.h.c(Color.parseColor("#333333"), 5.0f, -1, 1.0f)));
            textViewC.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
            textViewC.setOnClickListener(new h());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, g4.h.r(40.0f));
            layoutParams2.bottomMargin = g4.h.r(40.0f);
            this.U.addView(textViewC, layoutParams2);
            if (this.f7890u <= 0 || this.f7891v <= 0 || !this.f7887s.startsWith("http")) {
                return;
            }
            TextView textViewC2 = g4.d.c(this, 14, -1, "提交反馈", 17);
            textViewC2.setBackground(g4.h.d(g4.h.c(-16777216, 5.0f, -1, 1.0f), g4.h.c(Color.parseColor("#333333"), 5.0f, -1, 1.0f)));
            textViewC2.setOnClickListener(new i());
            this.U.addView(textViewC2, new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(40.0f)));
        }
    }

    public boolean o1() {
        String str = this.f7889t;
        if (str == null) {
            return false;
        }
        return f4.b.c(str, this);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z0();
        getWindow().setFlags(128, 128);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7887s = extras.getString("url");
            this.f7890u = extras.getInt("type");
            this.f7891v = extras.getLong("id");
            if (extras.containsKey("pos")) {
                this.f7892w = extras.getLong("pos");
            }
        }
        this.f7894y = d1(this, this.f7887s, this.f7890u, this.f7891v);
        setContentView(R.layout.video_layout_std);
        this.f7895z = (RelativeLayout) findViewById(R.id.video_root);
        l1();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        X0();
        f7867v0.remove(this.f7887s);
        t1 t1Var = this.A;
        if (t1Var != null) {
            t1Var.i0();
            this.A = null;
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        t1 t1Var = this.A;
        if (t1Var != null && t1Var.Z()) {
            this.A.p0(false);
            this.f7888s0 = true;
        }
        Z0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        t1 t1Var;
        super.onResume();
        if (this.f7888s0 && (t1Var = this.A) != null) {
            t1Var.p0(true);
        }
        this.f7888s0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void p1() {
        String strGetDownloadedPath;
        String strS = MainApplication.f6868r.s(this.f7887s);
        f7867v0.put(strS, this.f7887s);
        this.f7887s = strS;
        if (!strS.startsWith(getFilesDir().getAbsolutePath())) {
            com.secret.prettyhezi.Cache.g gVarE = MainApplication.f6868r.l().e(this.f7890u, true, this.f7891v);
            strGetDownloadedPath = gVarE != null ? gVarE.GetDownloadedPath() : null;
            if (strGetDownloadedPath == null) {
                this.f7887s = strGetDownloadedPath;
                this.f7871d0 = true;
                this.f7870c0 = true;
                return;
            } else {
                if (this.f7870c0 || this.f7887s.startsWith(getFilesDir().getAbsolutePath()) || !this.f7887s.endsWith(".mp4")) {
                    return;
                }
                String str = (String) f7867v0.get(this.f7887s);
                this.f7889t = str;
                this.f7889t = g4.h.S(str);
                this.f7870c0 = o1();
                return;
            }
        }
        this.f7871d0 = true;
        this.f7870c0 = true;
        if (strGetDownloadedPath == null) {
        }
    }

    public void q1() {
        y1();
        Z0();
        this.V.setVisibility(0);
        this.J.setVisibility(4);
        this.P.setVisibility(0);
        this.Q.setVisibility(0);
        if (this.f7879l0 == 1) {
            j jVar = new j();
            this.f7882o0 = jVar;
            this.f7893x.postDelayed(jVar, 2000L);
        }
        this.E.setVisibility(0);
        this.F.setVisibility(0);
    }

    void r1(x xVar, com.google.android.exoplayer2.t tVar, boolean z5) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        runOnUiThread(new f(z5, xVar, tVar));
    }

    public void s1(int i6, long j6, long j7) {
        if (!this.X.f10104b) {
            int i7 = this.f7873f0;
            if (i7 != -1) {
                if (i7 > i6) {
                    return;
                } else {
                    this.f7873f0 = -1;
                }
            } else if (i6 != 0) {
                this.M.setProgress(i6);
                this.J.setProgress(i6);
            }
        }
        if (j6 != 0) {
            this.N.setText(f4.d.h(j6));
        }
        this.O.setText(f4.d.h(j7));
    }

    public void t1() {
        this.M.setProgress(0);
        this.M.setSecondaryProgress(0);
        this.N.setText(f4.d.h(0L));
        this.O.setText(f4.d.h(0L));
    }

    public void u1(long j6) {
        if (this.A == null || j6 >= g1()) {
            return;
        }
        this.f7885r = 0L;
        this.A.m(j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void v1(com.google.android.exoplayer2.t tVar) {
        int i6;
        int i7 = tVar.type;
        if (i7 == 0) {
            i6 = 404;
        } else if (i7 == 3) {
            i6 = 502;
        } else {
            if (i7 != 5) {
                this.f7881n0 = 0;
                this.f7880m0.setText("视频播放失败:" + this.f7881n0);
                if (this.f7887s.startsWith("http")) {
                    return;
                }
                new t().execute(this.f7887s);
                return;
            }
            i6 = 408;
        }
        this.f7881n0 = i6;
        this.f7880m0.setText("视频播放失败:" + this.f7881n0);
        if (this.f7887s.startsWith("http")) {
        }
    }

    public boolean w1() {
        return this.D.getVisibility() == 0;
    }

    public void x1() {
        Log.i("DDnZkFhT", "startProgressTimer:  [" + hashCode() + "] ");
        X0();
        this.f7884q0 = new Timer();
        u uVar = new u();
        this.f7886r0 = uVar;
        this.f7884q0.schedule(uVar, 0L, 300L);
    }

    public void y1() {
        ImageView imageView;
        int i6 = this.f7879l0;
        int i7 = R.drawable.jz_click_play_selector;
        if (i6 != 1) {
            if (i6 == 3) {
                return;
            }
            if (i6 == 2) {
                imageView = this.P;
                i7 = R.drawable.jz_click_replay_selector;
            } else {
                imageView = this.P;
            }
            imageView.setImageResource(i7);
            return;
        }
        t1 t1Var = this.A;
        if (t1Var != null) {
            boolean z5 = t1Var.Z() && this.S.f3906a == 1.0f;
            ImageView imageView2 = this.P;
            if (z5) {
                i7 = R.drawable.jz_click_pause_selector;
            }
            imageView2.setImageResource(i7);
        }
        this.T.setVisibility(4);
    }

    public void z1() {
        if (this.B == null || this.K.getVisibility() != 0) {
            return;
        }
        long jE = this.B.e();
        if (jE > 1) {
            runOnUiThread(new k(jE));
        }
    }
}
