package io.sentry.android.replay;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.ViewCompat;
import defpackage.c31;
import defpackage.e31;
import defpackage.gd3;
import defpackage.gr0;
import defpackage.k14;
import defpackage.kg4;
import defpackage.ov3;
import defpackage.pn1;
import defpackage.ra4;
import defpackage.ut1;
import defpackage.w02;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ScreenshotRecorder;
import io.sentry.android.replay.viewhierarchy.b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.b;
import kotlin.collections.n;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public final class ScreenshotRecorder implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f22543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f22544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w02 f22545c;
    private final ScheduledExecutorService d;
    private final gd3 e;
    private WeakReference<View> f;
    private final ut1 g;
    private final ut1 h;
    private final Bitmap i;
    private final ut1 j;
    private final ut1 k;
    private final AtomicBoolean l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;

    public ScreenshotRecorder(a aVar, SentryOptions sentryOptions, w02 w02Var, ScheduledExecutorService scheduledExecutorService, gd3 gd3Var) {
        pn1.f(aVar, "config");
        pn1.f(sentryOptions, "options");
        pn1.f(w02Var, "mainLooperHandler");
        pn1.f(scheduledExecutorService, "recorder");
        this.f22543a = aVar;
        this.f22544b = sentryOptions;
        this.f22545c = w02Var;
        this.d = scheduledExecutorService;
        this.e = gd3Var;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = b.b(lazyThreadSafetyMode, new c31<Paint>() { // from class: io.sentry.android.replay.ScreenshotRecorder$maskingPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Paint invoke() {
                return new Paint();
            }
        });
        this.h = b.b(lazyThreadSafetyMode, new c31<Bitmap>() { // from class: io.sentry.android.replay.ScreenshotRecorder$singlePixelBitmap$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Bitmap invoke() {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
                pn1.e(bitmapCreateBitmap, "createBitmap(\n          ….Config.RGB_565\n        )");
                return bitmapCreateBitmap;
            }
        });
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(aVar.d(), aVar.c(), Bitmap.Config.RGB_565);
        pn1.e(bitmapCreateBitmap, "createBitmap(\n        co…tmap.Config.RGB_565\n    )");
        this.i = bitmapCreateBitmap;
        this.j = b.b(lazyThreadSafetyMode, new c31<Canvas>() { // from class: io.sentry.android.replay.ScreenshotRecorder$singlePixelBitmapCanvas$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Canvas invoke() {
                return new Canvas(this.this$0.r());
            }
        });
        this.k = b.b(lazyThreadSafetyMode, new c31<Matrix>() { // from class: io.sentry.android.replay.ScreenshotRecorder$prescaledMatrix$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Matrix invoke() {
                Matrix matrix = new Matrix();
                ScreenshotRecorder screenshotRecorder = this.this$0;
                matrix.preScale(screenshotRecorder.o().e(), screenshotRecorder.o().f());
                return matrix;
            }
        });
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(true);
        this.n = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final ScreenshotRecorder screenshotRecorder, Window window, final View view) {
        pn1.f(screenshotRecorder, "this$0");
        try {
            screenshotRecorder.l.set(false);
            PixelCopy.request(window, screenshotRecorder.i, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ed3
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    ScreenshotRecorder.k(this.f20459a, view, i);
                }
            }, screenshotRecorder.f22545c.a());
        } catch (Throwable th) {
            screenshotRecorder.f22544b.getLogger().b(SentryLevel.WARNING, "Failed to capture replay recording", th);
            screenshotRecorder.n.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(final ScreenshotRecorder screenshotRecorder, View view, int i) {
        pn1.f(screenshotRecorder, "this$0");
        if (i != 0) {
            screenshotRecorder.f22544b.getLogger().c(SentryLevel.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i));
            screenshotRecorder.n.set(false);
        } else if (screenshotRecorder.l.get()) {
            screenshotRecorder.f22544b.getLogger().c(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
            screenshotRecorder.n.set(false);
        } else {
            final io.sentry.android.replay.viewhierarchy.b bVarA = io.sentry.android.replay.viewhierarchy.b.m.a(view, null, 0, screenshotRecorder.f22544b);
            ra4.h(view, bVarA, screenshotRecorder.f22544b);
            gr0.h(screenshotRecorder.d, screenshotRecorder.f22544b, "screenshot_recorder.mask", new Runnable() { // from class: fd3
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRecorder.l(this.f20774a, bVarA);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(final ScreenshotRecorder screenshotRecorder, io.sentry.android.replay.viewhierarchy.b bVar) {
        pn1.f(screenshotRecorder, "this$0");
        pn1.f(bVar, "$viewHierarchy");
        final Canvas canvas = new Canvas(screenshotRecorder.i);
        canvas.setMatrix(screenshotRecorder.q());
        bVar.m(new e31<io.sentry.android.replay.viewhierarchy.b, Boolean>() { // from class: io.sentry.android.replay.ScreenshotRecorder$capture$1$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final Boolean invoke(io.sentry.android.replay.viewhierarchy.b bVar2) {
                Pair pairA;
                Integer numN;
                pn1.f(bVar2, "node");
                if (bVar2.f() && bVar2.h() > 0 && bVar2.e() > 0) {
                    if (bVar2.g() == null) {
                        return Boolean.FALSE;
                    }
                    if (bVar2 instanceof b.c) {
                        List listE = n.e(bVar2.g());
                        ScreenshotRecorder screenshotRecorder2 = this.this$0;
                        pairA = k14.a(listE, Integer.valueOf(screenshotRecorder2.n(screenshotRecorder2.i, bVar2.g())));
                    } else {
                        boolean z = bVar2 instanceof b.e;
                        int iIntValue = ViewCompat.MEASURED_STATE_MASK;
                        if (z) {
                            b.e eVar = (b.e) bVar2;
                            ov3 ov3VarO = eVar.o();
                            if ((ov3VarO != null && (numN = ov3VarO.e()) != null) || (numN = eVar.n()) != null) {
                                iIntValue = numN.intValue();
                            }
                            pairA = k14.a(ra4.c(eVar.o(), bVar2.g(), eVar.p(), eVar.q()), Integer.valueOf(iIntValue));
                        } else {
                            pairA = k14.a(n.e(bVar2.g()), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
                        }
                    }
                    List list = (List) pairA.component1();
                    this.this$0.p().setColor(((Number) pairA.component2()).intValue());
                    Canvas canvas2 = canvas;
                    ScreenshotRecorder screenshotRecorder3 = this.this$0;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        canvas2.drawRoundRect(new RectF((Rect) it.next()), 10.0f, 10.0f, screenshotRecorder3.p());
                    }
                }
                return Boolean.TRUE;
            }
        });
        gd3 gd3Var = screenshotRecorder.e;
        if (gd3Var != null) {
            gd3Var.g(screenshotRecorder.i);
        }
        screenshotRecorder.n.set(true);
        screenshotRecorder.l.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int n(Bitmap bitmap, Rect rect) {
        Rect rect2 = new Rect(rect);
        RectF rectF = new RectF(rect2);
        q().mapRect(rectF);
        rectF.round(rect2);
        s().drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
        return r().getPixel(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Paint p() {
        return (Paint) this.g.getValue();
    }

    private final Matrix q() {
        return (Matrix) this.k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap r() {
        return (Bitmap) this.h.getValue();
    }

    private final Canvas s() {
        return (Canvas) this.j.getValue();
    }

    public final void h(View view) {
        pn1.f(view, "root");
        WeakReference<View> weakReference = this.f;
        v(weakReference != null ? weakReference.get() : null);
        WeakReference<View> weakReference2 = this.f;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f = new WeakReference<>(view);
        ra4.a(view, this);
        this.l.set(true);
    }

    public final void i() {
        if (!this.m.get()) {
            this.f22544b.getLogger().c(SentryLevel.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
            return;
        }
        if (!this.l.get() && this.n.get()) {
            this.f22544b.getLogger().c(SentryLevel.DEBUG, "Content hasn't changed, repeating last known frame", new Object[0]);
            gd3 gd3Var = this.e;
            if (gd3Var != null) {
                gd3Var.g(this.i);
                return;
            }
            return;
        }
        WeakReference<View> weakReference = this.f;
        final View view = weakReference != null ? weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            this.f22544b.getLogger().c(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        final Window windowA = kg4.a(view);
        if (windowA == null) {
            this.f22544b.getLogger().c(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
        } else {
            this.f22545c.b(new Runnable() { // from class: dd3
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRecorder.j(this.f20098a, windowA, view);
                }
            });
        }
    }

    public final void m() {
        WeakReference<View> weakReference = this.f;
        v(weakReference != null ? weakReference.get() : null);
        WeakReference<View> weakReference2 = this.f;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.i.recycle();
        this.m.set(false);
    }

    public final a o() {
        return this.f22543a;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        WeakReference<View> weakReference = this.f;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            this.f22544b.getLogger().c(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
        } else {
            this.l.set(true);
        }
    }

    public final void t() {
        this.m.set(false);
        WeakReference<View> weakReference = this.f;
        v(weakReference != null ? weakReference.get() : null);
    }

    public final void u() {
        View view;
        WeakReference<View> weakReference = this.f;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ra4.a(view, this);
        }
        this.m.set(true);
    }

    public final void v(View view) {
        if (view != null) {
            ra4.f(view, this);
        }
    }
}
