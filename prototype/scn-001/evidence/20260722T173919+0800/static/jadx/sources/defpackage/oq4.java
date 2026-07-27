package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class oq4 extends zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24909c;
    private String d;
    private int e;
    private String f;
    private int g = -2;
    private String h;

    public void a(int i) {
        this.e = i;
    }

    public void b(String str) {
        this.f24907a = str;
    }

    public void c(int i) {
        this.g = i;
    }

    public void d(String str) {
        this.f24908b = str;
    }

    public int e() {
        return this.e;
    }

    public void f(String str) {
        this.f = str;
    }

    public String g() {
        return this.f;
    }

    @Override // defpackage.zk
    public int getType() {
        return 4105;
    }

    public void h(String str) {
        this.h = str;
    }

    public int i() {
        return this.g;
    }

    public String toString() {
        return "CallBackResult{, mRegisterID='" + this.f24909c + "', mSdkVersion='" + this.d + "', mCommand=" + this.e + "', mContent='" + this.f + "', mAppPackage=" + this.h + "', mResponseCode=" + this.g + '}';
    }
}
