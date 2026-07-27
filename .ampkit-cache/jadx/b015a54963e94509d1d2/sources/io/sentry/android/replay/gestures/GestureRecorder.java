package io.sentry.android.replay.gestures;

import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e31;
import defpackage.ey3;
import defpackage.k34;
import defpackage.kg4;
import defpackage.pn1;
import defpackage.wx0;
import defpackage.ym2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.t;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class GestureRecorder implements ym2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ey3 f22595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<WeakReference<View>> f22596c;
    private final Object d;

    public static final class a extends wx0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SentryOptions f22597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ey3 f22598c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SentryOptions sentryOptions, ey3 ey3Var, Window.Callback callback) {
            super(callback);
            pn1.f(sentryOptions, "options");
            this.f22597b = sentryOptions;
            this.f22598c = ey3Var;
        }

        @Override // defpackage.wx0, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (motionEvent != null) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                pn1.e(motionEventObtainNoHistory, "obtainNoHistory(event)");
                try {
                    ey3 ey3Var = this.f22598c;
                    if (ey3Var != null) {
                        ey3Var.onTouchEvent(motionEventObtainNoHistory);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    public GestureRecorder(SentryOptions sentryOptions, ey3 ey3Var) {
        pn1.f(sentryOptions, "options");
        pn1.f(ey3Var, "touchRecorderCallback");
        this.f22594a = sentryOptions;
        this.f22595b = ey3Var;
        this.f22596c = new ArrayList<>();
        this.d = new Object();
    }

    private final void a(View view) {
        Window windowA = kg4.a(view);
        if (windowA == null) {
            this.f22594a.getLogger().c(SentryLevel.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        Window.Callback callback = windowA.getCallback();
        if (callback instanceof a) {
            return;
        }
        windowA.setCallback(new a(this.f22594a, this.f22595b, callback));
    }

    private final void d(View view) {
        Window windowA = kg4.a(view);
        if (windowA == null) {
            this.f22594a.getLogger().c(SentryLevel.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = windowA.getCallback();
        if (callback instanceof a) {
            windowA.setCallback(((a) callback).f27581a);
        }
    }

    @Override // defpackage.ym2
    public void b(final View view, boolean z) {
        pn1.f(view, "root");
        synchronized (this.d) {
            if (z) {
                this.f22596c.add(new WeakReference<>(view));
                a(view);
                k34 k34Var = k34.f23233a;
            } else {
                d(view);
                t.B(this.f22596c, new e31<WeakReference<View>, Boolean>() { // from class: io.sentry.android.replay.gestures.GestureRecorder$onRootViewsChanged$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Boolean invoke(WeakReference<View> weakReference) {
                        pn1.f(weakReference, "it");
                        return Boolean.valueOf(pn1.a(weakReference.get(), view));
                    }
                });
            }
        }
    }

    public final void c() {
        synchronized (this.d) {
            Iterator<T> it = this.f22596c.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    pn1.e(view, "get()");
                    d(view);
                }
            }
            this.f22596c.clear();
            k34 k34Var = k34.f23233a;
        }
    }
}
