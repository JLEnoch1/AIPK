package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class aj4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1299c = new String();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f1300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f1301b = f1299c;

    public aj4(Object obj) {
        this.f1300a = obj;
    }

    protected abstract String a(Object obj);

    public String toString() {
        String strA = this.f1301b;
        String str = f1299c;
        if (strA == str) {
            synchronized (this) {
                strA = this.f1301b;
                if (strA == str) {
                    strA = a(this.f1300a);
                    this.f1301b = strA;
                    this.f1300a = null;
                }
            }
        }
        return strA;
    }
}
