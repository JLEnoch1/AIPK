package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class ox0 implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f25069a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<View> f25070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f25071c;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnDrawListener(ox0.this);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    private ox0(View view, Runnable runnable) {
        this.f25070b = new AtomicReference<>(view);
        this.f25071c = runnable;
    }

    private static boolean c(View view) {
        return view.getViewTreeObserver().isAlive() && view.isAttachedToWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        view.getViewTreeObserver().removeOnDrawListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Window window, Window.Callback callback, Runnable runnable, iq iqVar) {
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView != null) {
            window.setCallback(callback);
            g(viewPeekDecorView, runnable, iqVar);
        }
    }

    public static void f(Activity activity, final Runnable runnable, final iq iqVar) {
        final Window window = activity.getWindow();
        if (window != null) {
            View viewPeekDecorView = window.peekDecorView();
            if (viewPeekDecorView != null) {
                g(viewPeekDecorView, runnable, iqVar);
            } else {
                final Window.Callback callback = window.getCallback();
                window.setCallback(new be4(callback != null ? callback : new mf2(), new Runnable() { // from class: mx0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ox0.e(window, callback, runnable, iqVar);
                    }
                }));
            }
        }
    }

    public static void g(View view, Runnable runnable, iq iqVar) {
        ox0 ox0Var = new ox0(view, runnable);
        if (iqVar.d() >= 26 || c(view)) {
            view.getViewTreeObserver().addOnDrawListener(ox0Var);
        } else {
            view.addOnAttachStateChangeListener(ox0Var.new a());
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View andSet = this.f25070b.getAndSet(null);
        if (andSet == null) {
            return;
        }
        andSet.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: nx0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f24677a.d(andSet);
            }
        });
        this.f25069a.postAtFrontOfQueue(this.f25071c);
    }
}
