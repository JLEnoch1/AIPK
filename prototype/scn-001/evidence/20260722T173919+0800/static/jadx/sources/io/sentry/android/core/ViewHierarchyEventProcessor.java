package io.sentry.android.core;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.aa4;
import defpackage.ca4;
import defpackage.da4;
import defpackage.e90;
import defpackage.fx;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.lh3;
import defpackage.m60;
import defpackage.mf1;
import defpackage.od1;
import defpackage.of1;
import defpackage.tl2;
import defpackage.xp0;
import defpackage.yp0;
import defpackage.z7;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.g1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ViewHierarchyEventProcessor implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryAndroidOptions f22439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e90 f22440b = new e90(z7.b(), 2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f22439a = (SentryAndroidOptions) tl2.c(sentryAndroidOptions, "SentryAndroidOptions is required");
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            hm1.a("ViewHierarchy");
        }
    }

    private static void c(View view, da4 da4Var, List<ca4> list) {
        if (view instanceof ViewGroup) {
            Iterator<ca4> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().a(da4Var, view)) {
                    return;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    da4 da4VarI = i(childAt);
                    arrayList.add(da4VarI);
                    c(childAt, da4VarI, list);
                }
            }
            da4Var.m(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(AtomicReference atomicReference, View view, List list, CountDownLatch countDownLatch, mf1 mf1Var) {
        try {
            atomicReference.set(h(view, list));
            countDownLatch.countDown();
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
        }
    }

    public static aa4 f(Activity activity, final List<ca4> list, of1 of1Var, final mf1 mf1Var) {
        if (activity == null) {
            mf1Var.c(SentryLevel.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            mf1Var.c(SentryLevel.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        final View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            mf1Var.c(SentryLevel.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        try {
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
        }
        if (of1Var.a()) {
            return h(viewPeekDecorView, list);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicReference atomicReference = new AtomicReference(null);
        activity.runOnUiThread(new Runnable() { // from class: ba4
            @Override // java.lang.Runnable
            public final void run() {
                ViewHierarchyEventProcessor.e(atomicReference, viewPeekDecorView, list, countDownLatch, mf1Var);
            }
        });
        if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
            return (aa4) atomicReference.get();
        }
        return null;
    }

    public static aa4 h(View view, List<ca4> list) {
        ArrayList arrayList = new ArrayList(1);
        aa4 aa4Var = new aa4("android_view_system", arrayList);
        da4 da4VarI = i(view);
        arrayList.add(da4VarI);
        c(view, da4VarI, list);
        return aa4Var;
    }

    private static da4 i(View view) {
        da4 da4Var = new da4();
        da4Var.p(fx.a(view));
        try {
            da4Var.o(io.sentry.android.core.internal.gestures.c.b(view));
        } catch (Throwable unused) {
        }
        da4Var.t(Double.valueOf(view.getX()));
        da4Var.u(Double.valueOf(view.getY()));
        da4Var.s(Double.valueOf(view.getWidth()));
        da4Var.n(Double.valueOf(view.getHeight()));
        da4Var.l(Double.valueOf(view.getAlpha()));
        int visibility = view.getVisibility();
        if (visibility == 0) {
            da4Var.r(MapBundleKey.MapObjKey.OBJ_SL_VISI);
        } else if (visibility == 4) {
            da4Var.r("invisible");
        } else if (visibility == 8) {
            da4Var.r("gone");
        }
        return da4Var;
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        aa4 aa4VarF;
        if (!g1Var.y0()) {
            return g1Var;
        }
        if (!this.f22439a.isAttachViewHierarchy()) {
            this.f22439a.getLogger().c(SentryLevel.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
            return g1Var;
        }
        if (od1.i(jd1Var)) {
            return g1Var;
        }
        boolean zA = this.f22440b.a();
        this.f22439a.getBeforeViewHierarchyCaptureCallback();
        if (!zA && (aa4VarF = f(m60.b().getActivity(), this.f22439a.getViewHierarchyExporters(), this.f22439a.getMainThreadChecker(), this.f22439a.getLogger())) != null) {
            jd1Var.o(io.sentry.a.c(aa4VarF));
        }
        return g1Var;
    }

    @Override // defpackage.yp0
    public lh3 d(lh3 lh3Var, jd1 jd1Var) {
        return lh3Var;
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }
}
