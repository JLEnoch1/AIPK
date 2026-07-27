package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public final class h93 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static h93 f21781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final RootTelemetryConfiguration f21782c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private RootTelemetryConfiguration f21783a;

    private h93() {
    }

    @NonNull
    public static synchronized h93 b() {
        if (f21781b == null) {
            f21781b = new h93();
        }
        return f21781b;
    }

    @Nullable
    public RootTelemetryConfiguration a() {
        return this.f21783a;
    }

    @VisibleForTesting
    public final synchronized void c(@Nullable RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f21783a = f21782c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f21783a;
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.E() < rootTelemetryConfiguration.E()) {
            this.f21783a = rootTelemetryConfiguration;
        }
    }
}
