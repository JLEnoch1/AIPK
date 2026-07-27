package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class kh0 {
    private static kh0 d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f23363c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f23361a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f23362b = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kh0.d();
            Iterator it = kh0.this.f23361a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).release();
            }
            kh0.this.f23361a.clear();
        }
    }

    public interface b {
        void release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d() {
        kz2.i(Looper.getMainLooper().getThread() == Thread.currentThread());
    }

    public static synchronized kh0 e() {
        if (d == null) {
            d = new kh0();
        }
        return d;
    }

    public void c(b bVar) {
        d();
        this.f23361a.remove(bVar);
    }

    public void f(b bVar) {
        d();
        if (this.f23361a.add(bVar) && this.f23361a.size() == 1) {
            this.f23362b.post(this.f23363c);
        }
    }
}
