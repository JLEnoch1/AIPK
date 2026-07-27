package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class s70 extends zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26101c = "";
    private String d;
    private String e;
    private String f;
    private int g;

    public String a() {
        return this.f26100b;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.f26099a;
    }

    public String d() {
        return this.f26101c;
    }

    public void e(String str) {
        this.f26100b = str;
    }

    public void f(String str) {
        this.e = str;
    }

    public void g(String str) {
        this.f = str;
    }

    @Override // defpackage.zk
    public int getType() {
        return 4103;
    }

    public void h(String str) {
        this.f26099a = str;
    }

    public void i(int i) {
        this.g = i;
    }

    public void j(String str) {
        this.f26101c = str;
    }

    public void k(String str) {
        this.d = str;
    }

    public String toString() {
        return "DataMessage{mMessageID='" + this.f26099a + "'mAppPackage='" + this.f26100b + "', mTaskID='" + this.f26101c + "'mTitle='" + this.d + "'mNotifyID='" + this.g + "', mContent='" + this.e + "', mDescription='" + this.f + "'}";
    }
}
