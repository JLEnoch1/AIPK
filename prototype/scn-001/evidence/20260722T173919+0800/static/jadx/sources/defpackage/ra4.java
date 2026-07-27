package defpackage;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import io.sentry.SentryOptions;
import io.sentry.android.replay.viewhierarchy.a;
import io.sentry.android.replay.viewhierarchy.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.n;

/* JADX INFO: loaded from: classes5.dex */
public final class ra4 {
    public static final void a(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        pn1.f(onDrawListener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnDrawListener(onDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    public static final int b(TextView textView) {
        pn1.f(textView, "<this>");
        try {
            return textView.getTotalPaddingTop();
        } catch (NullPointerException unused) {
            return textView.getExtendedPaddingTop();
        }
    }

    public static final List<Rect> c(ov3 ov3Var, Rect rect, int i, int i2) {
        pn1.f(rect, "globalRect");
        if (ov3Var == null) {
            return n.e(rect);
        }
        ArrayList arrayList = new ArrayList();
        int iD = ov3Var.d();
        for (int i3 = 0; i3 < iD; i3++) {
            int iB = (int) ov3Var.b(i3, ov3Var.c(i3));
            int iG = ov3Var.g(i3);
            int iF = ov3Var.f(i3);
            int iB2 = (int) ov3Var.b(i3, (iF - iG) + (iG > 0 ? 1 : 0));
            if (iB2 == 0 && iF > 0) {
                iB2 = ((int) ov3Var.b(i3, iF - 1)) + 1;
            }
            int iA = ov3Var.a(i3);
            int iH = ov3Var.h(i3);
            Rect rect2 = new Rect();
            int i4 = rect.left + i + iB;
            rect2.left = i4;
            rect2.right = i4 + (iB2 - iB);
            int i5 = rect.top + i2 + iA;
            rect2.top = i5;
            rect2.bottom = i5 + (iH - iA);
            arrayList.add(rect2);
        }
        return arrayList;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    @TargetApi(21)
    public static final boolean d(Drawable drawable) {
        if (drawable instanceof InsetDrawable ? true : drawable instanceof ColorDrawable ? true : drawable instanceof VectorDrawable ? true : drawable instanceof GradientDrawable) {
            return false;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return true;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        return bitmap != null && !bitmap.isRecycled() && bitmap.getHeight() > 10 && bitmap.getWidth() > 10;
    }

    public static final Pair<Boolean, Rect> e(View view) {
        pn1.f(view, "<this>");
        if (!view.isAttachedToWindow()) {
            return k14.a(Boolean.FALSE, null);
        }
        if (view.getWindowVisibility() != 0) {
            return k14.a(Boolean.FALSE, null);
        }
        Object parent = view;
        while (parent instanceof View) {
            float transitionAlpha = Build.VERSION.SDK_INT >= 29 ? ((View) parent).getTransitionAlpha() : 1.0f;
            View view2 = (View) parent;
            if (view2.getAlpha() <= 0.0f || transitionAlpha <= 0.0f || view2.getVisibility() != 0) {
                return k14.a(Boolean.FALSE, null);
            }
            parent = view2.getParent();
        }
        Rect rect = new Rect();
        return k14.a(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
    }

    public static final void f(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        pn1.f(onDrawListener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    public static final int g(int i) {
        return i | ViewCompat.MEASURED_STATE_MASK;
    }

    public static final void h(View view, b bVar, SentryOptions sentryOptions) {
        pn1.f(view, "<this>");
        pn1.f(bVar, "parentNode");
        pn1.f(sentryOptions, "options");
        if ((view instanceof ViewGroup) && !a.f22602a.b(view, bVar, sentryOptions)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    b bVarA = b.m.a(childAt, bVar, viewGroup.indexOfChild(childAt), sentryOptions);
                    arrayList.add(bVarA);
                    h(childAt, bVarA, sentryOptions);
                }
            }
            bVar.k(arrayList);
        }
    }
}
