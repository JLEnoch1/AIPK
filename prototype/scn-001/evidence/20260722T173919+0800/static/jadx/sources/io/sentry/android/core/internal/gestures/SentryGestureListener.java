package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.beizi.fusion.widget.ScrollClickView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.lg1;
import defpackage.qz3;
import defpackage.sy3;
import defpackage.uz3;
import defpackage.xc3;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.e0;
import io.sentry.internal.gestures.UiElement;
import io.sentry.o;
import io.sentry.protocol.TransactionNameSource;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.VisibleForTesting;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class SentryGestureListener implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Activity> f22477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf1 f22478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryAndroidOptions f22479c;
    private UiElement d = null;
    private lg1 e = null;
    private GestureType f = GestureType.Unknown;
    private final b g = new b(null);

    private enum GestureType {
        Click,
        Scroll,
        Swipe,
        Unknown
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22480a;

        static {
            int[] iArr = new int[GestureType.values().length];
            f22480a = iArr;
            try {
                iArr[GestureType.Click.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22480a[GestureType.Scroll.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22480a[GestureType.Swipe.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22480a[GestureType.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public SentryGestureListener(Activity activity, lf1 lf1Var, SentryAndroidOptions sentryAndroidOptions) {
        this.f22477a = new WeakReference<>(activity);
        this.f22478b = lf1Var;
        this.f22479c = sentryAndroidOptions;
    }

    private void e(UiElement uiElement, GestureType gestureType, Map<String, Object> map, MotionEvent motionEvent) {
        if (this.f22479c.isEnableUserInteractionBreadcrumbs()) {
            String strJ = j(gestureType);
            jd1 jd1Var = new jd1();
            jd1Var.k("android:motionEvent", motionEvent);
            jd1Var.k("android:view", uiElement.e());
            this.f22478b.t(io.sentry.c.s(strJ, uiElement.c(), uiElement.a(), uiElement.d(), map), jd1Var);
        }
    }

    private View h(String str) {
        Activity activity = this.f22477a.get();
        if (activity == null) {
            this.f22479c.getLogger().c(SentryLevel.DEBUG, "Activity is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            this.f22479c.getLogger().c(SentryLevel.DEBUG, "Window is null in " + str + ". No breadcrumb captured.", new Object[0]);
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            return decorView;
        }
        this.f22479c.getLogger().c(SentryLevel.DEBUG, "DecorView is null in " + str + ". No breadcrumb captured.", new Object[0]);
        return null;
    }

    private String i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    private static String j(GestureType gestureType) {
        int i = a.f22480a[gestureType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? "unknown" : "swipe" : "scroll" : AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(o oVar, lg1 lg1Var, lg1 lg1Var2) {
        if (lg1Var2 == null) {
            oVar.D(lg1Var);
        } else {
            this.f22479c.getLogger().c(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", lg1Var.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(o oVar, lg1 lg1Var) {
        if (lg1Var == this.e) {
            oVar.u();
        }
    }

    private void p(UiElement uiElement, GestureType gestureType) {
        boolean z = (gestureType == GestureType.Click) || !(gestureType == this.f && uiElement.equals(this.d));
        if (!this.f22479c.isTracingEnabled() || !this.f22479c.isEnableUserInteractionTracing()) {
            if (z) {
                sy3.h(this.f22478b);
                this.d = uiElement;
                this.f = gestureType;
                return;
            }
            return;
        }
        Activity activity = this.f22477a.get();
        if (activity == null) {
            this.f22479c.getLogger().c(SentryLevel.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String identifier = uiElement.getIdentifier();
        lg1 lg1Var = this.e;
        if (lg1Var != null) {
            if (!z && !lg1Var.isFinished()) {
                this.f22479c.getLogger().c(SentryLevel.DEBUG, "The view with id: " + identifier + " already has an ongoing transaction assigned. Rescheduling finish", new Object[0]);
                if (this.f22479c.getIdleTimeout() != null) {
                    this.e.m();
                    return;
                }
                return;
            }
            q(SpanStatus.OK);
        }
        String str = i(activity) + "." + identifier;
        String str2 = "ui.action." + j(gestureType);
        uz3 uz3Var = new uz3();
        uz3Var.r(true);
        uz3Var.n(30000L);
        uz3Var.o(this.f22479c.getIdleTimeout());
        uz3Var.d(true);
        final lg1 lg1VarY = this.f22478b.y(new qz3(str, TransactionNameSource.COMPONENT, str2), uz3Var);
        lg1VarY.n().m("auto.ui.gesture_listener." + uiElement.b());
        this.f22478b.x(new xc3() { // from class: jg3
            @Override // defpackage.xc3
            public final void a(o oVar) {
                this.f23076a.m(lg1VarY, oVar);
            }
        });
        this.e = lg1VarY;
        this.d = uiElement;
        this.f = gestureType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m(final o oVar, final lg1 lg1Var) {
        oVar.H(new e0.c() { // from class: kg3
            @Override // io.sentry.e0.c
            public final void a(lg1 lg1Var2) {
                this.f23355a.k(oVar, lg1Var, lg1Var2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void n(final o oVar) {
        oVar.H(new e0.c() { // from class: lg3
            @Override // io.sentry.e0.c
            public final void a(lg1 lg1Var) {
                this.f23909a.l(oVar, lg1Var);
            }
        });
    }

    public void o(MotionEvent motionEvent) {
        View viewH = h("onUp");
        UiElement uiElement = this.g.f22482b;
        if (viewH == null || uiElement == null) {
            return;
        }
        if (this.g.f22481a == GestureType.Unknown) {
            this.f22479c.getLogger().c(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
            return;
        }
        e(uiElement, this.g.f22481a, Collections.singletonMap(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, this.g.i(motionEvent)), motionEvent);
        p(uiElement, this.g.f22481a);
        this.g.j();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        this.g.j();
        this.g.f22483c = motionEvent.getX();
        this.g.d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.g.f22481a = GestureType.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        View viewH = h("onScroll");
        if (viewH != null && motionEvent != null && this.g.f22481a == GestureType.Unknown) {
            UiElement uiElementA = c.a(this.f22479c, viewH, motionEvent.getX(), motionEvent.getY(), UiElement.Type.SCROLLABLE);
            if (uiElementA == null) {
                this.f22479c.getLogger().c(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            this.f22479c.getLogger().c(SentryLevel.DEBUG, "Scroll target found: " + uiElementA.getIdentifier(), new Object[0]);
            this.g.k(uiElementA);
            this.g.f22481a = GestureType.Scroll;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        View viewH = h("onSingleTapUp");
        if (viewH != null && motionEvent != null) {
            UiElement uiElementA = c.a(this.f22479c, viewH, motionEvent.getX(), motionEvent.getY(), UiElement.Type.CLICKABLE);
            if (uiElementA == null) {
                this.f22479c.getLogger().c(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            GestureType gestureType = GestureType.Click;
            e(uiElementA, gestureType, Collections.emptyMap(), motionEvent);
            p(uiElementA, gestureType);
        }
        return false;
    }

    void q(SpanStatus spanStatus) {
        lg1 lg1Var = this.e;
        if (lg1Var != null) {
            if (lg1Var.getStatus() == null) {
                this.e.j(spanStatus);
            } else {
                this.e.finish();
            }
        }
        this.f22478b.x(new xc3() { // from class: ig3
            @Override // defpackage.xc3
            public final void a(o oVar) {
                this.f22222a.n(oVar);
            }
        });
        this.e = null;
        if (this.d != null) {
            this.d = null;
        }
        this.f = GestureType.Unknown;
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private GestureType f22481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UiElement f22482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f22483c;
        private float d;

        private b() {
            this.f22481a = GestureType.Unknown;
            this.f22483c = 0.0f;
            this.d = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String i(MotionEvent motionEvent) {
            float x = motionEvent.getX() - this.f22483c;
            float y = motionEvent.getY() - this.d;
            return Math.abs(x) > Math.abs(y) ? x > 0.0f ? ScrollClickView.DIR_RIGHT : ScrollClickView.DIR_LEFT : y > 0.0f ? ScrollClickView.DIR_DOWN : "up";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            this.f22482b = null;
            this.f22481a = GestureType.Unknown;
            this.f22483c = 0.0f;
            this.d = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(UiElement uiElement) {
            this.f22482b = uiElement;
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }
}
