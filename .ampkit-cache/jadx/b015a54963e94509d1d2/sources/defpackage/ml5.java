package defpackage;

import defpackage.jz4;
import defpackage.ll5;
import defpackage.ma5;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ml5 implements na5 {
    private int A;
    private String B;
    private boolean C;
    private String D;
    private boolean E;
    private boolean F;
    private boolean G;
    private String H;
    private String I;
    private boolean J;
    protected boolean K;
    protected boolean L;
    private boolean M;
    public final AtomicBoolean N;
    public final AtomicBoolean O;
    public final AtomicBoolean P;
    private int Q;
    private int R;
    private long S;
    private long T;
    private boolean U;
    private boolean V;
    private long W;
    private long X;
    private String Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f24267a;
    private boolean a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24268b;
    private boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24269c;
    private long c0;
    private int d;
    private transient boolean d0;
    private String e;
    private boolean e0;
    private String f;
    private boolean f0;
    private String g;
    private boolean g0;
    private String h;
    private boolean h0;
    private int i;
    private boolean i0;
    private int j;
    private boolean j0;
    private int k;
    private String k0;
    private int l;
    private long l0;
    private String m;
    private String n;
    private String o;
    private boolean p;
    private long q;
    private JSONObject r;
    private int s;
    private boolean t;
    private int u;
    private int v;
    private long w;
    private long x;
    private long y;
    private int z;

    private ml5() {
        this.d = 1;
        this.p = true;
        this.t = false;
        this.u = 0;
        this.v = 0;
        this.C = false;
        this.E = false;
        this.F = true;
        this.G = true;
        this.K = true;
        this.L = true;
        this.N = new AtomicBoolean(false);
        this.O = new AtomicBoolean(false);
        this.P = new AtomicBoolean(false);
        this.R = 1;
        this.U = true;
        this.c0 = -1L;
    }

    public static ml5 V0(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ml5 ml5Var = new ml5();
        try {
            ml5Var.q0(cl5.a(jSONObject, "mId"));
            ml5Var.H0(cl5.a(jSONObject, "mExtValue"));
            ml5Var.q(jSONObject.optString("mLogExtra"));
            ml5Var.G0(jSONObject.optInt("mDownloadStatus"));
            ml5Var.Y0(jSONObject.optString("mPackageName"));
            boolean z = true;
            ml5Var.M(jSONObject.optBoolean("mIsAd", true));
            ml5Var.V(cl5.a(jSONObject, "mTimeStamp"));
            ml5Var.U(jSONObject.optInt("mVersionCode"));
            ml5Var.r0(jSONObject.optString("mVersionName"));
            ml5Var.b(jSONObject.optInt("mDownloadId"));
            ml5Var.Z0(jSONObject.optBoolean("mIsV3Event"));
            ml5Var.B0(jSONObject.optInt("mScene"));
            ml5Var.W(jSONObject.optString("mEventTag"));
            ml5Var.d(jSONObject.optString("mEventRefer"));
            ml5Var.D0(jSONObject.optString("mDownloadUrl"));
            ml5Var.r(jSONObject.optBoolean("mEnableBackDialog"));
            ml5Var.N.set(jSONObject.optBoolean("hasSendInstallFinish"));
            ml5Var.O.set(jSONObject.optBoolean("hasSendDownloadFailedFinally"));
            ml5Var.P.set(jSONObject.optBoolean("hasDoRebootMarketInstallFinishCheck"));
            ml5Var.p0(jSONObject.optInt("mLastFailedErrCode"));
            ml5Var.K(jSONObject.optString("mLastFailedErrMsg"));
            ml5Var.A(jSONObject.optString("mOpenUrl"));
            ml5Var.c0(jSONObject.optInt("mLinkMode"));
            ml5Var.l0(jSONObject.optInt("mDownloadMode"));
            ml5Var.K0(jSONObject.optInt("mModelType"));
            ml5Var.e0(jSONObject.optString("mAppName"));
            ml5Var.n0(jSONObject.optString("mAppIcon"));
            ml5Var.I(jSONObject.optInt("mDownloadFailedTimes", 0));
            ml5Var.J(cl5.a(jSONObject, "mRecentDownloadResumeTime"));
            ml5Var.W0(jSONObject.optInt("mClickPauseTimes"));
            ml5Var.X0(cl5.a(jSONObject, "mJumpInstallTime"));
            ml5Var.p(cl5.a(jSONObject, "mCancelInstallTime"));
            ml5Var.o(jSONObject.optInt("mLastFailedResumeCount"));
            ml5Var.M0(jSONObject.optString("downloadFinishReason"));
            ml5Var.z(jSONObject.optLong("clickDownloadSize"));
            ml5Var.C0(jSONObject.optLong("clickDownloadTime"));
            ml5Var.E0(jSONObject.optBoolean("mIsUpdateDownload"));
            ml5Var.N(jSONObject.optString("mOriginMimeType"));
            ml5Var.B(jSONObject.optBoolean("mIsPatchApplyHandled"));
            ml5Var.X(jSONObject.optBoolean("installAfterCleanSpace"));
            ml5Var.y(jSONObject.optInt("funnelType", 1));
            ml5Var.I0(jSONObject.optString("webUrl"));
            ml5Var.i(jSONObject.optBoolean("enableShowComplianceDialog", true));
            ml5Var.H(jSONObject.optBoolean("isAutoDownloadOnCardShow"));
            ml5Var.O0(jSONObject.optInt("enable_new_activity", 1) == 1);
            ml5Var.Y(jSONObject.optInt("enable_pause", 1) == 1);
            ml5Var.R(jSONObject.optInt("enable_ah", 1) == 1);
            if (jSONObject.optInt("enable_am", 1) != 1) {
                z = false;
            }
            ml5Var.A0(z);
            ml5Var.L(jSONObject.optJSONObject("mExtras"));
            ml5Var.u(jSONObject.optBoolean("intent_jump_browser_success"));
            ml5Var.R0(jSONObject.optString("task_key"));
            ml5Var.d0(jSONObject.optLong("market_install_finish_check_start_timestamp"));
            ml5Var.m0(jSONObject.optLong("download_pause_timestamp", 0L));
            ml5Var.L0(jSONObject.optLong("download_finish_timestamp", 0L));
        } catch (Exception e) {
            ij5.w().j(e, "NativeDownloadModel fromJson");
        }
        return ml5Var;
    }

    public void A(String str) {
        this.g = str;
    }

    public void A0(boolean z) {
        this.L = z;
    }

    public void B(boolean z) {
        this.E = z;
    }

    public void B0(int i) {
        this.Q = i;
    }

    public String C() {
        return this.B;
    }

    public void C0(long j) {
        this.S = j;
    }

    public boolean D() {
        return this.t;
    }

    public void D0(String str) {
        this.f = str;
    }

    public int E() {
        return this.z;
    }

    public void E0(boolean z) {
        this.C = z;
    }

    public boolean F() {
        return this.a0;
    }

    public int F0() {
        return this.l;
    }

    public boolean G() {
        return this.b0;
    }

    public void G0(int i) {
        this.d = i;
    }

    public void H(boolean z) {
        this.V = z;
    }

    public void H0(long j) {
        this.f24268b = j;
    }

    public void I(int i) {
        this.u = i;
    }

    public void I0(String str) {
        this.h = str;
    }

    public void J(long j) {
        this.w = j;
    }

    public void J0(boolean z) {
        this.a0 = z;
    }

    public void K(String str) {
        this.B = str;
    }

    public void K0(int i) {
        this.i = i;
    }

    public void L(JSONObject jSONObject) {
        this.r = jSONObject;
    }

    public void L0(long j) {
        this.X = j;
    }

    public void M(boolean z) {
        this.p = z;
    }

    public void M0(String str) {
        this.Y = str;
    }

    public void N(String str) {
        this.D = str;
    }

    public void N0(boolean z) {
        this.g0 = z;
    }

    public void O(boolean z) {
        this.f0 = z;
    }

    public void O0(boolean z) {
        this.F = z;
    }

    public boolean P() {
        return this.g0;
    }

    public ma5 P0() {
        return new ma5.a().h(this.t).e(this.j).o(this.k).n(this.U).m(this.K).d(this.L).i();
    }

    public boolean Q() {
        return this.j0;
    }

    public long Q0() {
        return this.q;
    }

    public void R(boolean z) {
        this.K = z;
    }

    public void R0(String str) {
        this.k0 = str;
    }

    public long S() {
        long j = this.w;
        return j == 0 ? this.q : j;
    }

    public void S0(boolean z) {
        this.h0 = z;
    }

    public int T() {
        return this.A;
    }

    public int T0() {
        return this.u;
    }

    public void U(int i) {
        this.l = i;
    }

    public boolean U0() {
        return this.e0;
    }

    public void V(long j) {
        if (j > 0) {
            this.q = j;
        }
    }

    public void W(String str) {
        this.H = str;
    }

    public void W0(int i) {
        this.v = i;
    }

    public void X(boolean z) {
        this.M = z;
    }

    public void X0(long j) {
        this.x = j;
    }

    public void Y(boolean z) {
        this.G = z;
    }

    public void Y0(String str) {
        this.e = str;
    }

    public long Z() {
        return this.c0;
    }

    public void Z0(boolean z) {
        this.J = z;
    }

    public synchronized void a() {
        this.v++;
    }

    public String a0() {
        return this.n;
    }

    public boolean a1() {
        return this.E;
    }

    @Override // defpackage.na5
    public JSONObject ae() {
        return this.r;
    }

    @Override // defpackage.na5
    public JSONObject av() {
        return null;
    }

    @Override // defpackage.na5
    public Object az() {
        return null;
    }

    public void b(int i) {
        this.s = i;
    }

    public String b0() {
        return this.Y;
    }

    public boolean b1() {
        return this.M;
    }

    public void c(long j) {
        this.c0 = j;
    }

    public void c0(int i) {
        this.j = i;
    }

    public boolean c1() {
        return this.i0;
    }

    @Override // defpackage.na5
    public boolean cw() {
        return this.p;
    }

    public void d(String str) {
        this.I = str;
    }

    public void d0(long j) {
        this.l0 = j;
    }

    public void e(boolean z) {
        this.b0 = z;
    }

    public void e0(String str) {
        this.n = str;
    }

    @Override // defpackage.na5
    public al5 f() {
        return j0();
    }

    public void f0(boolean z) {
        this.d0 = z;
    }

    @Override // defpackage.na5
    public String g() {
        return this.I;
    }

    public long g0() {
        return this.x;
    }

    public String h() {
        return this.k0;
    }

    public jz4 h0() {
        return new jz4.a().I(this.f24267a).y(this.f24268b).J(this.f24269c).e(this.e).p(this.r).r(this.p).H(this.l).x(this.m).D(this.f).i(this.i).B(this.D).a(this.n).z(this.o).G(this.k0).q(new dl5(this.g, this.h, null)).s();
    }

    public void i(boolean z) {
        this.U = z;
    }

    public boolean i0() {
        return this.C;
    }

    @Override // defpackage.na5
    public String j() {
        return this.f;
    }

    public ll5 j0() {
        return new ll5.a().g(this.H).l(this.I).c(this.J).j();
    }

    @Override // defpackage.na5
    public boolean jy() {
        return this.J;
    }

    public long k() {
        return this.S;
    }

    public String k0() {
        return this.D;
    }

    @Override // defpackage.na5
    public int kt() {
        return -1;
    }

    public int l() {
        return this.Q;
    }

    public void l0(int i) {
        this.k = i;
    }

    @Override // defpackage.na5
    public String m() {
        return this.g;
    }

    public void m0(long j) {
        this.W = j;
    }

    @Override // defpackage.na5
    public int mi() {
        return this.s;
    }

    public synchronized void n() {
        this.u++;
    }

    public void n0(String str) {
        this.o = str;
    }

    public void o(int i) {
        this.z = i;
    }

    public void o0(boolean z) {
        this.e0 = z;
    }

    @Override // defpackage.na5
    public String oq() {
        return this.H;
    }

    public void p(long j) {
        this.y = j;
    }

    public void p0(int i) {
        this.A = i;
    }

    public void q(String str) {
        this.f24269c = str;
    }

    public void q0(long j) {
        this.f24267a = j;
    }

    @Override // defpackage.na5
    public JSONObject qv() {
        return null;
    }

    @Override // defpackage.na5
    public String r() {
        return this.f24269c;
    }

    public void r0(String str) {
        this.m = str;
    }

    public long s() {
        return this.T;
    }

    public void s0(boolean z) {
        this.Z = z;
    }

    public String t() {
        return this.m;
    }

    public int t0() {
        return this.j;
    }

    @Override // defpackage.na5
    public dz4 tj() {
        return h0();
    }

    @Override // defpackage.na5
    public int tl() {
        return this.R;
    }

    public void u(boolean z) {
        this.j0 = z;
    }

    public int u0() {
        return this.d;
    }

    @Override // defpackage.na5
    public String up() {
        return this.e;
    }

    @Override // defpackage.na5
    public w95 v() {
        return P0();
    }

    public long v0() {
        return this.l0;
    }

    @Override // defpackage.na5
    public long vl() {
        return this.f24268b;
    }

    @Override // defpackage.na5
    public JSONObject w() {
        return null;
    }

    public boolean w0() {
        return this.h0;
    }

    @Override // defpackage.na5
    public List<String> ws() {
        return null;
    }

    public boolean x() {
        return this.f0;
    }

    public int x0() {
        return this.v;
    }

    @Override // defpackage.na5
    public long xt() {
        return this.f24267a;
    }

    public void y(int i) {
        this.R = i;
    }

    public boolean y0() {
        return this.d0;
    }

    public void z(long j) {
        this.T = j;
    }

    public JSONObject z0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mId", this.f24267a);
            jSONObject.put("mExtValue", this.f24268b);
            jSONObject.put("mLogExtra", this.f24269c);
            jSONObject.put("mDownloadStatus", this.d);
            jSONObject.put("mPackageName", this.e);
            jSONObject.put("mIsAd", this.p);
            jSONObject.put("mTimeStamp", this.q);
            jSONObject.put("mExtras", this.r);
            jSONObject.put("mVersionCode", this.l);
            jSONObject.put("mVersionName", this.m);
            jSONObject.put("mDownloadId", this.s);
            jSONObject.put("mIsV3Event", this.J);
            jSONObject.put("mScene", this.Q);
            jSONObject.put("mEventTag", this.H);
            jSONObject.put("mEventRefer", this.I);
            jSONObject.put("mDownloadUrl", this.f);
            jSONObject.put("mEnableBackDialog", this.t);
            jSONObject.put("hasSendInstallFinish", this.N.get());
            jSONObject.put("hasSendDownloadFailedFinally", this.O.get());
            jSONObject.put("hasDoRebootMarketInstallFinishCheck", this.P.get());
            jSONObject.put("mLastFailedErrCode", this.A);
            jSONObject.put("mLastFailedErrMsg", this.B);
            jSONObject.put("mOpenUrl", this.g);
            jSONObject.put("mLinkMode", this.j);
            jSONObject.put("mDownloadMode", this.k);
            jSONObject.put("mModelType", this.i);
            jSONObject.put("mAppName", this.n);
            jSONObject.put("mAppIcon", this.o);
            jSONObject.put("mDownloadFailedTimes", this.u);
            long j = this.w;
            if (j == 0) {
                j = this.q;
            }
            jSONObject.put("mRecentDownloadResumeTime", j);
            jSONObject.put("mClickPauseTimes", this.v);
            jSONObject.put("mJumpInstallTime", this.x);
            jSONObject.put("mCancelInstallTime", this.y);
            jSONObject.put("mLastFailedResumeCount", this.z);
            jSONObject.put("mIsUpdateDownload", this.C);
            jSONObject.put("mOriginMimeType", this.D);
            jSONObject.put("mIsPatchApplyHandled", this.E);
            jSONObject.put("downloadFinishReason", this.Y);
            jSONObject.put("clickDownloadTime", this.S);
            jSONObject.put("clickDownloadSize", this.T);
            jSONObject.put("installAfterCleanSpace", this.M);
            jSONObject.put("funnelType", this.R);
            jSONObject.put("webUrl", this.h);
            jSONObject.put("enableShowComplianceDialog", this.U);
            jSONObject.put("isAutoDownloadOnCardShow", this.V);
            int i = 1;
            jSONObject.put("enable_new_activity", this.F ? 1 : 0);
            jSONObject.put("enable_pause", this.G ? 1 : 0);
            jSONObject.put("enable_ah", this.K ? 1 : 0);
            if (!this.L) {
                i = 0;
            }
            jSONObject.put("enable_am", i);
            jSONObject.putOpt("intent_jump_browser_success", Boolean.valueOf(this.j0));
            jSONObject.put("task_key", this.k0);
            jSONObject.putOpt("market_install_finish_check_start_timestamp", Long.valueOf(this.l0));
            jSONObject.putOpt("download_pause_timestamp", Long.valueOf(this.W));
            jSONObject.putOpt("download_finish_timestamp", Long.valueOf(this.X));
        } catch (Exception e) {
            ij5.w().j(e, "NativeDownloadModel toJson");
        }
        return jSONObject;
    }

    @Override // defpackage.na5
    public boolean i() {
        return this.F;
    }

    public void j(boolean z) {
        this.i0 = z;
    }

    public void r(boolean z) {
        this.t = z;
    }

    public ml5(dz4 dz4Var, al5 al5Var, w95 w95Var) {
        this(dz4Var, al5Var, w95Var, 0);
    }

    public ml5(dz4 dz4Var, al5 al5Var, w95 w95Var, int i) {
        this.d = 1;
        this.p = true;
        this.t = false;
        this.u = 0;
        this.v = 0;
        this.C = false;
        this.E = false;
        this.F = true;
        this.G = true;
        this.K = true;
        this.L = true;
        this.N = new AtomicBoolean(false);
        this.O = new AtomicBoolean(false);
        this.P = new AtomicBoolean(false);
        this.R = 1;
        this.U = true;
        this.c0 = -1L;
        this.f24267a = dz4Var.r();
        this.f24268b = dz4Var.ae();
        this.f24269c = dz4Var.ch();
        this.e = dz4Var.s();
        this.r = dz4Var.h();
        this.p = dz4Var.x();
        this.l = dz4Var.f();
        this.m = dz4Var.v();
        this.f = dz4Var.j();
        if (dz4Var.l() != null) {
            this.g = dz4Var.l().f();
            this.h = dz4Var.l().b();
        }
        this.i = dz4Var.la();
        this.n = dz4Var.tl();
        this.o = dz4Var.a();
        this.D = dz4Var.g();
        this.H = al5Var.xt();
        this.I = al5Var.j();
        this.J = al5Var.jy();
        this.t = w95Var.cw();
        this.j = w95Var.j();
        this.k = w95Var.xt();
        this.U = w95Var.vl();
        this.V = w95Var.jy();
        this.F = w95Var.ws();
        this.K = w95Var.az();
        this.L = w95Var.av();
        this.s = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.q = jCurrentTimeMillis;
        this.w = jCurrentTimeMillis;
        this.E = dz4Var.uf();
        if (dz4Var instanceof jz4) {
            this.k0 = ((jz4) dz4Var).k();
        }
    }
}
