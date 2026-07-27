package e5;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f9757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f5.d f9758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f9759e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f9765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9766l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private n f9769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f9770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f9772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9773s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f9760f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f9761g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9762h = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f5.e f9767m = f5.e.NONE;

    public void A(f5.e eVar) {
        this.f9767m = eVar;
    }

    public void B(List list) {
        this.f9772r = list;
    }

    public void C(int i6) {
        this.f9764j = i6;
    }

    public void D(String str) {
        this.f9765k = str;
    }

    public void E(int i6) {
        this.f9763i = i6;
    }

    public void F(boolean z5) {
        this.f9771q = z5;
    }

    public void G(byte[] bArr) {
        this.f9757c = bArr;
    }

    public void H(long j6) {
        this.f9759e = j6;
    }

    public void I(long j6) {
        this.f9762h = j6;
    }

    public void J(int i6) {
        this.f9756b = i6;
    }

    public void K(n nVar) {
        this.f9769o = nVar;
    }

    public a c() {
        return this.f9770p;
    }

    public long d() {
        return this.f9761g;
    }

    public f5.d e() {
        return this.f9758d;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            return j().equals(((b) obj).j());
        }
        return false;
    }

    public long f() {
        return this.f9760f;
    }

    public f5.e g() {
        return this.f9767m;
    }

    public List h() {
        return this.f9772r;
    }

    public int i() {
        return this.f9764j;
    }

    public String j() {
        return this.f9765k;
    }

    public int k() {
        return this.f9763i;
    }

    public byte[] l() {
        return this.f9757c;
    }

    public long m() {
        return this.f9759e;
    }

    public long n() {
        return this.f9762h;
    }

    public int o() {
        return this.f9756b;
    }

    public n p() {
        return this.f9769o;
    }

    public boolean q() {
        return this.f9768n;
    }

    public boolean r() {
        return this.f9766l;
    }

    public boolean s() {
        return this.f9771q;
    }

    public void t(a aVar) {
        this.f9770p = aVar;
    }

    public void u(long j6) {
        this.f9761g = j6;
    }

    public void v(f5.d dVar) {
        this.f9758d = dVar;
    }

    public void w(long j6) {
        this.f9760f = j6;
    }

    public void x(boolean z5) {
        this.f9768n = z5;
    }

    public void y(boolean z5) {
        this.f9773s = z5;
    }

    public void z(boolean z5) {
        this.f9766l = z5;
    }
}
