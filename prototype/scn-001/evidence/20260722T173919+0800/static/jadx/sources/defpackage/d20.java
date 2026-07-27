package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class d20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final px f19999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20000b;

    public d20() {
        this(px.f25364a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f20000b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z = false;
        while (!this.f20000b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z;
        z = this.f20000b;
        this.f20000b = false;
        return z;
    }

    public synchronized boolean d() {
        return this.f20000b;
    }

    public synchronized boolean e() {
        if (this.f20000b) {
            return false;
        }
        this.f20000b = true;
        notifyAll();
        return true;
    }

    public d20(px pxVar) {
        this.f19999a = pxVar;
    }
}
