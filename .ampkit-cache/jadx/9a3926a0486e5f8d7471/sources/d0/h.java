package d0;

/* JADX INFO: loaded from: classes.dex */
public class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9320c;

    public h(int i6) {
        super(i6);
        this.f9320c = new Object();
    }

    @Override // d0.g, d0.f
    public boolean a(Object obj) {
        boolean zA;
        synchronized (this.f9320c) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // d0.g, d0.f
    public Object b() {
        Object objB;
        synchronized (this.f9320c) {
            objB = super.b();
        }
        return objB;
    }
}
