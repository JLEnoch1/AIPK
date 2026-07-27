package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class ha4<T extends View, Z> extends hl<Z> {
    private static boolean f;
    private static int g = R.id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f21800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f21801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private View.OnAttachStateChangeListener f21802c;
    private boolean d;
    private boolean e;

    @VisibleForTesting
    static final class a {

        @Nullable
        @VisibleForTesting
        static Integer e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f21803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<mm3> f21804b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f21805c;

        @Nullable
        private ViewTreeObserverOnPreDrawListenerC0682a d;

        /* JADX INFO: renamed from: ha4$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0682a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f21806a;

            ViewTreeObserverOnPreDrawListenerC0682a(@NonNull a aVar) {
                this.f21806a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f21806a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(@NonNull View view) {
            this.f21803a = view;
        }

        private static int c(@NonNull Context context) {
            if (e == null) {
                Display defaultDisplay = ((WindowManager) pz2.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return e.intValue();
        }

        private int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f21805c && this.f21803a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f21803a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f21803a.getContext());
        }

        private int f() {
            int paddingTop = this.f21803a.getPaddingTop() + this.f21803a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f21803a.getLayoutParams();
            return e(this.f21803a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f21803a.getPaddingLeft() + this.f21803a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f21803a.getLayoutParams();
            return e(this.f21803a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        private boolean i(int i, int i2) {
            return h(i) && h(i2);
        }

        private void j(int i, int i2) {
            Iterator it = new ArrayList(this.f21804b).iterator();
            while (it.hasNext()) {
                ((mm3) it.next()).d(i, i2);
            }
        }

        void a() {
            if (this.f21804b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f21803a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.f21804b.clear();
        }

        void d(@NonNull mm3 mm3Var) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                mm3Var.d(iG, iF);
                return;
            }
            if (!this.f21804b.contains(mm3Var)) {
                this.f21804b.add(mm3Var);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.f21803a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0682a viewTreeObserverOnPreDrawListenerC0682a = new ViewTreeObserverOnPreDrawListenerC0682a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0682a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0682a);
            }
        }

        void k(@NonNull mm3 mm3Var) {
            this.f21804b.remove(mm3Var);
        }
    }

    public ha4(@NonNull T t) {
        this.f21800a = (T) pz2.d(t);
        this.f21801b = new a(t);
    }

    @Nullable
    private Object a() {
        return this.f21800a.getTag(g);
    }

    private void b() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f21802c;
        if (onAttachStateChangeListener == null || this.e) {
            return;
        }
        this.f21800a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = true;
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f21802c;
        if (onAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.f21800a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = false;
    }

    private void d(@Nullable Object obj) {
        f = true;
        this.f21800a.setTag(g, obj);
    }

    @Override // defpackage.is3
    @Nullable
    public n63 g() {
        Object objA = a();
        if (objA == null) {
            return null;
        }
        if (objA instanceof n63) {
            return (n63) objA;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // defpackage.is3
    @CallSuper
    public void h(@NonNull mm3 mm3Var) {
        this.f21801b.d(mm3Var);
    }

    @Override // defpackage.hl, defpackage.is3
    @CallSuper
    public void j(@Nullable Drawable drawable) {
        super.j(drawable);
        b();
    }

    @Override // defpackage.hl, defpackage.is3
    @CallSuper
    public void k(@Nullable Drawable drawable) {
        super.k(drawable);
        this.f21801b.b();
        if (this.d) {
            return;
        }
        c();
    }

    @Override // defpackage.is3
    public void l(@Nullable n63 n63Var) {
        d(n63Var);
    }

    @Override // defpackage.is3
    @CallSuper
    public void m(@NonNull mm3 mm3Var) {
        this.f21801b.k(mm3Var);
    }

    public String toString() {
        return "Target for: " + this.f21800a;
    }
}
