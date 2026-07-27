package defpackage;

import androidx.annotation.NonNull;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class hx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue f22019a = new ReferenceQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f22020b = Collections.synchronizedSet(new HashSet());

    public interface a {
        void clean();
    }

    private hx() {
    }

    @NonNull
    public static hx a() {
        hx hxVar = new hx();
        hxVar.b(hxVar, new Runnable() { // from class: mp5
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = hxVar.f22019a;
        final Set set = hxVar.f22020b;
        Thread thread = new Thread(new Runnable() { // from class: kt5
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((ay5) referenceQueue2.remove()).clean();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return hxVar;
    }

    @NonNull
    public a b(@NonNull Object obj, @NonNull Runnable runnable) {
        ay5 ay5Var = new ay5(obj, this.f22019a, this.f22020b, runnable, null);
        this.f22020b.add(ay5Var);
        return ay5Var;
    }
}
