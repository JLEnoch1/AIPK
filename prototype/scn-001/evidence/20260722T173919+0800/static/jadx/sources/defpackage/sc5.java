package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.ss.android.socialbase.downloader.ae.up;
import com.ss.android.socialbase.downloader.downloader.g;
import com.ss.android.socialbase.downloader.downloader.kt;
import com.ss.android.socialbase.downloader.downloader.oq;
import com.ss.android.socialbase.downloader.notification.j;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.az;
import com.ss.android.socialbase.downloader.r.l;
import com.ss.android.socialbase.downloader.r.mi;
import com.ss.android.socialbase.downloader.r.tj;
import com.ss.android.socialbase.downloader.r.wq;
import com.ss.android.socialbase.downloader.r.ws;
import com.ss.android.socialbase.downloader.xt.ae;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class sc5 {
    private boolean A;
    private int C;
    private boolean D;
    private String E;
    private boolean G;
    private boolean H;
    private boolean I;
    private int L;
    private l N;
    private az O;
    private tj P;
    private mi Q;
    private boolean R;
    private wq S;
    private boolean T;
    private JSONObject U;
    private String V;
    private int X;
    private long Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f26149a;
    private boolean a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f26150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26151c;
    private String c0;
    private List<String> d;
    private String e;
    private String e0;
    private String f;
    private int[] f0;
    private String g;
    private List<up> h;
    private a m;
    private a n;
    private String o;
    private boolean q;
    private g r;
    private oq s;
    private kt t;
    private j u;
    private boolean v;
    private boolean w;
    private String x;
    private String y;
    private long z;
    private boolean i = true;
    private boolean j = false;
    private boolean k = true;
    private boolean l = false;
    private String p = "application/vnd.android.package-archive";
    private int B = 5;
    private boolean F = true;
    private ae J = ae.ENQUEUE_NONE;
    private int K = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
    private boolean M = true;
    private List<ws> W = new ArrayList();
    private boolean b0 = true;
    private boolean d0 = true;

    public sc5(@NonNull Context context, @NonNull String str) {
        this.f26150b = context.getApplicationContext();
        this.f26151c = str;
    }

    public String A() {
        return this.c0;
    }

    public sc5 A0(int i) {
        this.L = i;
        return this;
    }

    public boolean B() {
        return this.v;
    }

    public sc5 B0(String str) {
        this.o = str;
        return this;
    }

    public String C() {
        return this.f26151c;
    }

    public sc5 C0(boolean z) {
        this.v = z;
        return this;
    }

    public sc5 D(long j) {
        this.z = j;
        return this;
    }

    public boolean D0() {
        return this.i;
    }

    public sc5 E(a aVar) {
        this.m = aVar;
        return this;
    }

    public int E0() {
        return this.B;
    }

    public sc5 F(mi miVar) {
        this.Q = miVar;
        return this;
    }

    public String F0() {
        return this.p;
    }

    public sc5 G(tj tjVar) {
        this.P = tjVar;
        return this;
    }

    public sc5 G0(boolean z) {
        this.I = z;
        return this;
    }

    public sc5 H(ws wsVar) {
        synchronized (this.W) {
            if (wsVar != null) {
                if (!this.W.contains(wsVar)) {
                    this.W.add(wsVar);
                    return this;
                }
            }
            return this;
        }
    }

    public boolean H0() {
        return this.w;
    }

    public sc5 I(ae aeVar) {
        this.J = aeVar;
        return this;
    }

    public boolean I0() {
        return this.M;
    }

    public sc5 J(String str) {
        this.e = str;
        return this;
    }

    public j J0() {
        return this.u;
    }

    public sc5 K(List<up> list) {
        this.h = list;
        return this;
    }

    public sc5 K0(boolean z) {
        this.A = z;
        return this;
    }

    public sc5 L(JSONObject jSONObject) {
        this.U = jSONObject;
        return this;
    }

    public int L0() {
        return this.C;
    }

    public sc5 M(boolean z) {
        this.i = z;
        return this;
    }

    public boolean M0() {
        return this.a0;
    }

    public void N(int i) {
        this.Z = i;
    }

    public String N0() {
        return this.e;
    }

    public sc5 O(boolean z) {
        this.M = z;
        return this;
    }

    public sc5 O0(int i) {
        this.B = i;
        return this;
    }

    public boolean P() {
        return this.q;
    }

    public sc5 P0(String str) {
        this.f = str;
        return this;
    }

    public boolean Q() {
        return this.b0;
    }

    public sc5 Q0(List<String> list) {
        this.d = list;
        return this;
    }

    public JSONObject R() {
        return this.U;
    }

    public sc5 R0(boolean z) {
        this.j = z;
        return this;
    }

    public String S() {
        return this.x;
    }

    public String S0() {
        return this.e0;
    }

    public boolean T() {
        return this.G;
    }

    public List<ws> T0() {
        return this.W;
    }

    public int U() {
        return this.L;
    }

    public mi U0() {
        return this.Q;
    }

    public sc5 V(int i) {
        this.X = i;
        return this;
    }

    public sc5 W(String str) {
        this.p = str;
        return this;
    }

    public sc5 X(boolean z) {
        this.w = z;
        return this;
    }

    public boolean Y() {
        return this.j;
    }

    public int Z() {
        return this.Z;
    }

    public boolean a() {
        return this.F;
    }

    public l a0() {
        return this.N;
    }

    public sc5 b(String str) {
        this.x = str;
        return this;
    }

    public az b0() {
        return this.O;
    }

    public sc5 c(boolean z) {
        this.D = z;
        return this;
    }

    public tj c0() {
        return this.P;
    }

    public boolean d() {
        return this.k;
    }

    public a d0() {
        return this.n;
    }

    public g e() {
        return this.r;
    }

    public sc5 e0(String str) {
        this.e0 = str;
        return this;
    }

    public sc5 f(boolean z) {
        this.b0 = z;
        return this;
    }

    public sc5 f0(boolean z) {
        this.G = z;
        return this;
    }

    public oq g() {
        return this.s;
    }

    public kt g0() {
        return this.t;
    }

    public Activity getActivity() {
        return this.f26149a;
    }

    public Context getContext() {
        return this.f26150b;
    }

    public sc5 h(boolean z) {
        this.a0 = z;
        return this;
    }

    public long h0() {
        return this.Y;
    }

    public boolean i() {
        return this.T;
    }

    public boolean i0() {
        return this.d0;
    }

    public boolean j() {
        return this.A;
    }

    public String j0() {
        return this.o;
    }

    public boolean k() {
        return this.D;
    }

    public sc5 k0(String str) {
        this.V = str;
        return this;
    }

    public String l() {
        return this.g;
    }

    public sc5 l0(boolean z) {
        this.H = z;
        return this;
    }

    public sc5 m(int i) {
        this.C = i;
        return this;
    }

    public List<up> m0() {
        return this.h;
    }

    public sc5 n(@NonNull String str) {
        this.g = str;
        return this;
    }

    public sc5 n0(int i) {
        this.K = i;
        return this;
    }

    public sc5 o(boolean z) {
        this.l = z;
        return this;
    }

    public sc5 o0(String str) {
        this.c0 = str;
        return this;
    }

    public int p() {
        return this.X;
    }

    public sc5 p0(boolean z) {
        this.q = z;
        return this;
    }

    public ae q() {
        return this.J;
    }

    public tc5 q0() {
        return null;
    }

    public long r() {
        return this.z;
    }

    public boolean r0() {
        return this.I;
    }

    public String s() {
        return this.V;
    }

    public List<String> s0() {
        return this.d;
    }

    public a t() {
        return this.m;
    }

    public String t0() {
        return this.E;
    }

    public sc5 u(String str) {
        this.E = str;
        return this;
    }

    public int[] u0() {
        return this.f0;
    }

    public sc5 v(boolean z) {
        this.F = z;
        return this;
    }

    public String v0() {
        return this.y;
    }

    public boolean w() {
        return this.H;
    }

    public sc5 w0(String str) {
        this.y = str;
        return this;
    }

    public String x() {
        return this.f;
    }

    public sc5 x0(boolean z) {
        this.R = z;
        return this;
    }

    public int y() {
        return this.K;
    }

    public boolean y0() {
        return this.l;
    }

    public wq z() {
        return this.S;
    }

    public boolean z0() {
        return this.R;
    }
}
