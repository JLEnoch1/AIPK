package defpackage;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class o83 {
    public static final a d = new a(null);
    public static final Handler e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel.Result f24763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MethodCall f24764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24765c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public o83(MethodChannel.Result result, MethodCall methodCall) {
        this.f24763a = result;
        this.f24764b = methodCall;
        e.hasMessages(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(MethodChannel.Result result) {
        if (result != null) {
            result.notImplemented();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(MethodChannel.Result result, Object obj) {
        if (result != null) {
            try {
                result.success(obj);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static /* synthetic */ void l(o83 o83Var, String str, String str2, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        o83Var.k(str, str2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(MethodChannel.Result result, String str, String str2, Object obj) {
        pn1.f(str, "$code");
        if (result != null) {
            result.error(str, str2, obj);
        }
    }

    public final MethodCall d() {
        return this.f24764b;
    }

    public final MethodChannel.Result e() {
        return this.f24763a;
    }

    public final boolean f() {
        return this.f24765c;
    }

    public final void g() {
        if (this.f24765c) {
            return;
        }
        this.f24765c = true;
        final MethodChannel.Result result = this.f24763a;
        this.f24763a = null;
        e.post(new Runnable() { // from class: l83
            @Override // java.lang.Runnable
            public final void run() {
                o83.h(result);
            }
        });
    }

    public final void i(final Object obj) {
        if (this.f24765c) {
            return;
        }
        this.f24765c = true;
        final MethodChannel.Result result = this.f24763a;
        this.f24763a = null;
        e.post(new Runnable() { // from class: j83
            @Override // java.lang.Runnable
            public final void run() {
                o83.j(result, obj);
            }
        });
    }

    public final void k(final String str, final String str2, final Object obj) {
        pn1.f(str, "code");
        if (this.f24765c) {
            return;
        }
        this.f24765c = true;
        final MethodChannel.Result result = this.f24763a;
        this.f24763a = null;
        e.post(new Runnable() { // from class: m83
            @Override // java.lang.Runnable
            public final void run() {
                o83.m(result, str, str2, obj);
            }
        });
    }

    public final void setResult(MethodChannel.Result result) {
        this.f24763a = result;
    }

    public /* synthetic */ o83(MethodChannel.Result result, MethodCall methodCall, int i, ce0 ce0Var) {
        this(result, (i & 2) != 0 ? null : methodCall);
    }
}
