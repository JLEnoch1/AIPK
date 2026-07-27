package anet.channel.monitor;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f1622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f1623c = 40.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f1621a = false;
    private boolean d = true;

    public int a() {
        return 0;
    }

    public boolean a(double d) {
        return d < 40.0d;
    }

    protected final boolean b() {
        if (!this.d) {
            return false;
        }
        if (System.currentTimeMillis() - this.f1622b <= a() * 1000) {
            return true;
        }
        this.d = false;
        return false;
    }
}
