package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Window;
import androidx.core.view.GestureDetectorCompat;
import defpackage.ud4;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class a extends ud4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Window.Callback f22484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryGestureListener f22485c;
    private final GestureDetectorCompat d;
    private final SentryOptions e;
    private final b f;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.a$a, reason: collision with other inner class name */
    class C0689a implements b {
        C0689a() {
        }

        @Override // io.sentry.android.core.internal.gestures.a.b
        public /* synthetic */ MotionEvent a(MotionEvent motionEvent) {
            return io.sentry.android.core.internal.gestures.b.a(this, motionEvent);
        }
    }

    interface b {
        MotionEvent a(MotionEvent motionEvent);
    }

    public a(Window.Callback callback, Context context, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions) {
        this(callback, new GestureDetectorCompat(context, sentryGestureListener), sentryGestureListener, sentryOptions, new C0689a());
    }

    private void b(MotionEvent motionEvent) {
        this.d.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            this.f22485c.o(motionEvent);
        }
    }

    public Window.Callback a() {
        return this.f22484b;
    }

    public void c() {
        this.f22485c.q(SpanStatus.CANCELLED);
    }

    @Override // defpackage.ud4, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            try {
                b(this.f.a(motionEvent));
            } finally {
                try {
                } finally {
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    a(Window.Callback callback, GestureDetectorCompat gestureDetectorCompat, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions, b bVar) {
        super(callback);
        this.f22484b = callback;
        this.f22485c = sentryGestureListener;
        this.e = sentryOptions;
        this.d = gestureDetectorCompat;
        this.f = bVar;
    }
}
