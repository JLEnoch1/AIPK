package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class fc5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static fc5 f20770b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f20771a;

    public static fc5 a() {
        if (f20770b == null) {
            synchronized (fc5.class) {
                if (f20770b == null) {
                    f20770b = new fc5();
                }
            }
        }
        return f20770b;
    }

    public ExecutorService b() {
        if (this.f20771a == null) {
            synchronized (fc5.class) {
                if (this.f20771a == null) {
                    this.f20771a = Executors.newSingleThreadExecutor();
                }
            }
        }
        return this.f20771a;
    }
}
