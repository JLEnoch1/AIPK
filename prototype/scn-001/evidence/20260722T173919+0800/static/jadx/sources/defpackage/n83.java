package defpackage;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n83 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24519c = new a(null);
    private static final Handler d = new Handler(Looper.getMainLooper());
    private static final ExecutorService e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel.Result f24520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24521b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final ExecutorService a() {
            return n83.e;
        }
    }

    static {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(8);
        pn1.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(8)");
        e = executorServiceNewFixedThreadPool;
    }

    public n83(MethodChannel.Result result) {
        this.f24520a = result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(MethodChannel.Result result, Object obj) {
        if (result != null) {
            result.success(obj);
        }
    }

    public final void c(final Object obj) {
        if (this.f24521b) {
            return;
        }
        this.f24521b = true;
        final MethodChannel.Result result = this.f24520a;
        this.f24520a = null;
        d.post(new Runnable() { // from class: k83
            @Override // java.lang.Runnable
            public final void run() {
                n83.d(result, obj);
            }
        });
    }
}
