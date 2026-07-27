package e5;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i extends b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9789t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9790u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9791v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f9792w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f9793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f9794y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f9795z;

    public i() {
        b(b5.c.CENTRAL_DIRECTORY);
    }

    private long L(i iVar) {
        return iVar.p() != null ? iVar.p().e() : iVar.P();
    }

    public int M() {
        return this.f9791v;
    }

    public byte[] N() {
        return this.f9793x;
    }

    public String O() {
        return this.f9795z;
    }

    public long P() {
        return this.f9794y;
    }

    public int Q() {
        return this.f9789t;
    }

    public void R(int i6) {
        this.f9791v = i6;
    }

    public void S(byte[] bArr) {
        this.f9793x = bArr;
    }

    public void T(String str) {
        this.f9795z = str;
    }

    public void U(int i6) {
        this.f9790u = i6;
    }

    public void V(byte[] bArr) {
        this.f9792w = bArr;
    }

    public void W(long j6) {
        this.f9794y = j6;
    }

    public void X(int i6) {
        this.f9789t = i6;
    }

    @Override // e5.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && L(this) == L((i) obj);
    }

    public int hashCode() {
        return Objects.hash(j(), Long.valueOf(L(this)));
    }

    public String toString() {
        return j();
    }
}
