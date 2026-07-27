package io.sentry.android.replay;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import androidx.compose.runtime.internal.StabilityInferred;
import com.umeng.analytics.pro.f;
import defpackage.ce0;
import defpackage.k14;
import defpackage.pn1;
import defpackage.q12;
import io.sentry.SentryReplayOptions;
import kotlin.Pair;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class a {
    public static final C0691a g = new C0691a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f22561c;
    private final float d;
    private final int e;
    private final int f;

    /* JADX INFO: renamed from: io.sentry.android.replay.a$a, reason: collision with other inner class name */
    public static final class C0691a {
        private C0691a() {
        }

        public /* synthetic */ C0691a(ce0 ce0Var) {
            this();
        }

        private final int a(int i) {
            int i2 = i % 16;
            return i2 <= 8 ? i - i2 : i + (16 - i2);
        }

        public final a b(Context context, SentryReplayOptions sentryReplayOptions) {
            Rect rect;
            pn1.f(context, f.X);
            pn1.f(sentryReplayOptions, "sessionReplay");
            Object systemService = context.getSystemService("window");
            pn1.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            if (Build.VERSION.SDK_INT >= 30) {
                rect = windowManager.getCurrentWindowMetrics().getBounds();
            } else {
                Point point = new Point();
                windowManager.getDefaultDisplay().getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            pn1.e(rect, "if (VERSION.SDK_INT >= V…enBounds.y)\n            }");
            Pair pairA = k14.a(Integer.valueOf(a(q12.b((rect.height() / context.getResources().getDisplayMetrics().density) * sentryReplayOptions.h().sizeScale))), Integer.valueOf(a(q12.b((rect.width() / context.getResources().getDisplayMetrics().density) * sentryReplayOptions.h().sizeScale))));
            int iIntValue = ((Number) pairA.component1()).intValue();
            int iIntValue2 = ((Number) pairA.component2()).intValue();
            return new a(iIntValue2, iIntValue, iIntValue2 / rect.width(), iIntValue / rect.height(), sentryReplayOptions.d(), sentryReplayOptions.h().bitRate);
        }
    }

    public a(int i, int i2, float f, float f2, int i3, int i4) {
        this.f22559a = i;
        this.f22560b = i2;
        this.f22561c = f;
        this.d = f2;
        this.e = i3;
        this.f = i4;
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.e;
    }

    public final int c() {
        return this.f22560b;
    }

    public final int d() {
        return this.f22559a;
    }

    public final float e() {
        return this.f22561c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f22559a == aVar.f22559a && this.f22560b == aVar.f22560b && Float.compare(this.f22561c, aVar.f22561c) == 0 && Float.compare(this.d, aVar.d) == 0 && this.e == aVar.e && this.f == aVar.f;
    }

    public final float f() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((this.f22559a * 31) + this.f22560b) * 31) + Float.floatToIntBits(this.f22561c)) * 31) + Float.floatToIntBits(this.d)) * 31) + this.e) * 31) + this.f;
    }

    public String toString() {
        return "ScreenshotRecorderConfig(recordingWidth=" + this.f22559a + ", recordingHeight=" + this.f22560b + ", scaleFactorX=" + this.f22561c + ", scaleFactorY=" + this.d + ", frameRate=" + this.e + ", bitRate=" + this.f + ')';
    }
}
