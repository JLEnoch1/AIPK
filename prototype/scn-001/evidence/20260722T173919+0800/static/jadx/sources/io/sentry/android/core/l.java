package io.sentry.android.core;

import defpackage.qg1;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes5.dex */
final class l implements qg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22490a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22491a;

        static {
            int[] iArr = new int[IConnectionStatusProvider.ConnectionStatus.values().length];
            f22491a = iArr;
            try {
                iArr[IConnectionStatusProvider.ConnectionStatus.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22491a[IConnectionStatusProvider.ConnectionStatus.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22491a[IConnectionStatusProvider.ConnectionStatus.NO_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    l(SentryOptions sentryOptions) {
        this.f22490a = sentryOptions;
    }

    boolean a(IConnectionStatusProvider.ConnectionStatus connectionStatus) {
        int i = a.f22491a[connectionStatus.ordinal()];
        return i == 1 || i == 2 || i == 3;
    }

    @Override // defpackage.qg1
    public boolean isConnected() {
        return a(this.f22490a.getConnectionStatusProvider().b());
    }
}
