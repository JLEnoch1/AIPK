package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class v83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27006c;

    public v83() {
        a();
    }

    public void a() {
        this.f27004a = false;
        this.f27005b = 4;
        c();
    }

    public void b() {
        this.f27006c++;
    }

    public void c() {
        this.f27006c = 0;
    }

    public void d(boolean z) {
        this.f27004a = z;
    }

    public boolean e() {
        return this.f27004a && this.f27006c < this.f27005b;
    }
}
