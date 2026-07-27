package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.umeng.analytics.pro.bt;
import defpackage.b90;
import defpackage.gm1;
import defpackage.hf3;
import defpackage.hm1;
import defpackage.iq;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.tl2;
import defpackage.x7;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkBreadcrumbsIntegration implements gm1, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final iq f22411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f22412c;
    private final Object d = new Object();
    private volatile boolean e;
    private SentryOptions f;
    volatile c g;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ lf1 f22413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SentryOptions f22414b;

        a(lf1 lf1Var, SentryOptions sentryOptions) {
            this.f22413a = lf1Var;
            this.f22414b = sentryOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkBreadcrumbsIntegration.this.e) {
                return;
            }
            synchronized (NetworkBreadcrumbsIntegration.this.d) {
                NetworkBreadcrumbsIntegration.this.g = new c(this.f22413a, NetworkBreadcrumbsIntegration.this.f22411b, this.f22414b.getDateProvider());
                if (x7.i(NetworkBreadcrumbsIntegration.this.f22410a, NetworkBreadcrumbsIntegration.this.f22412c, NetworkBreadcrumbsIntegration.this.f22411b, NetworkBreadcrumbsIntegration.this.g)) {
                    NetworkBreadcrumbsIntegration.this.f22412c.c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                    hm1.a("NetworkBreadcrumbs");
                } else {
                    NetworkBreadcrumbsIntegration.this.f22412c.c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
                }
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f22416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f22417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f22418c;
        private long d;
        final boolean e;
        final String f;

        @RequiresApi(api = 21)
        @SuppressLint({"NewApi", "ObsoleteSdkInt"})
        b(NetworkCapabilities networkCapabilities, iq iqVar, long j) {
            tl2.c(networkCapabilities, "NetworkCapabilities is required");
            tl2.c(iqVar, "BuildInfoProvider is required");
            this.f22416a = networkCapabilities.getLinkDownstreamBandwidthKbps();
            this.f22417b = networkCapabilities.getLinkUpstreamBandwidthKbps();
            int signalStrength = iqVar.d() >= 29 ? networkCapabilities.getSignalStrength() : 0;
            this.f22418c = signalStrength > -100 ? signalStrength : 0;
            this.e = networkCapabilities.hasTransport(4);
            String strG = x7.g(networkCapabilities, iqVar);
            this.f = strG == null ? "" : strG;
            this.d = j;
        }

        boolean a(b bVar) {
            int iAbs = Math.abs(this.f22418c - bVar.f22418c);
            int iAbs2 = Math.abs(this.f22416a - bVar.f22416a);
            int iAbs3 = Math.abs(this.f22417b - bVar.f22417b);
            boolean z = b90.k((double) Math.abs(this.d - bVar.d)) < 5000.0d;
            return this.e == bVar.e && this.f.equals(bVar.f) && (z || iAbs <= 5) && (z || (((double) iAbs2) > Math.max(1000.0d, ((double) Math.abs(this.f22416a)) * 0.1d) ? 1 : (((double) iAbs2) == Math.max(1000.0d, ((double) Math.abs(this.f22416a)) * 0.1d) ? 0 : -1)) <= 0) && (z || (((double) iAbs3) > Math.max(1000.0d, ((double) Math.abs(this.f22417b)) * 0.1d) ? 1 : (((double) iAbs3) == Math.max(1000.0d, ((double) Math.abs(this.f22417b)) * 0.1d) ? 0 : -1)) <= 0);
        }
    }

    @RequiresApi(api = 21)
    @SuppressLint({"ObsoleteSdkInt"})
    static final class c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final lf1 f22419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final iq f22420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Network f22421c = null;
        NetworkCapabilities d = null;
        long e = 0;
        final hf3 f;

        c(lf1 lf1Var, iq iqVar, hf3 hf3Var) {
            this.f22419a = (lf1) tl2.c(lf1Var, "Hub is required");
            this.f22420b = (iq) tl2.c(iqVar, "BuildInfoProvider is required");
            this.f = (hf3) tl2.c(hf3Var, "SentryDateProvider is required");
        }

        private io.sentry.c a(String str) {
            io.sentry.c cVar = new io.sentry.c();
            cVar.q("system");
            cVar.m("network.event");
            cVar.n(com.umeng.ccg.a.z, str);
            cVar.o(SentryLevel.INFO);
            return cVar;
        }

        private b b(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2, long j, long j2) {
            if (networkCapabilities == null) {
                return new b(networkCapabilities2, this.f22420b, j2);
            }
            b bVar = new b(networkCapabilities, this.f22420b, j);
            b bVar2 = new b(networkCapabilities2, this.f22420b, j2);
            if (bVar.a(bVar2)) {
                return null;
            }
            return bVar2;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            if (network.equals(this.f22421c)) {
                return;
            }
            this.f22419a.r(a("NETWORK_AVAILABLE"));
            this.f22421c = network;
            this.d = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            if (network.equals(this.f22421c)) {
                long jG = this.f.now().g();
                b bVarB = b(this.d, networkCapabilities, this.e, jG);
                if (bVarB == null) {
                    return;
                }
                this.d = networkCapabilities;
                this.e = jG;
                io.sentry.c cVarA = a("NETWORK_CAPABILITIES_CHANGED");
                cVarA.n("download_bandwidth", Integer.valueOf(bVarB.f22416a));
                cVarA.n("upload_bandwidth", Integer.valueOf(bVarB.f22417b));
                cVarA.n("vpn_active", Boolean.valueOf(bVarB.e));
                cVarA.n(bt.T, bVarB.f);
                int i = bVarB.f22418c;
                if (i != 0) {
                    cVarA.n("signal_strength", Integer.valueOf(i));
                }
                jd1 jd1Var = new jd1();
                jd1Var.k("android:networkCapabilities", bVarB);
                this.f22419a.t(cVarA, jd1Var);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            if (network.equals(this.f22421c)) {
                this.f22419a.r(a("NETWORK_LOST"));
                this.f22421c = null;
                this.d = null;
            }
        }
    }

    public NetworkBreadcrumbsIntegration(Context context, iq iqVar, mf1 mf1Var) {
        this.f22410a = (Context) tl2.c(p.h(context), "Context is required");
        this.f22411b = (iq) tl2.c(iqVar, "BuildInfoProvider is required");
        this.f22412c = (mf1) tl2.c(mf1Var, "ILogger is required");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        synchronized (this.d) {
            if (this.g != null) {
                x7.j(this.f22410a, this.f22412c, this.f22411b, this.g);
                this.f22412c.c(SentryLevel.DEBUG, "NetworkBreadcrumbsIntegration removed.", new Object[0]);
            }
            this.g = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.e = true;
        try {
            ((SentryOptions) tl2.c(this.f, "Options is required")).getExecutorService().submit(new Runnable() { // from class: fe2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20784a.w();
                }
            });
        } catch (Throwable th) {
            this.f22412c.b(SentryLevel.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
        }
    }

    @Override // defpackage.gm1
    @SuppressLint({"NewApi"})
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        mf1 mf1Var = this.f22412c;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        mf1Var.c(sentryLevel, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        this.f = sentryOptions;
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            if (this.f22411b.d() < 24) {
                this.f22412c.c(sentryLevel, "NetworkCallbacks need Android N+.", new Object[0]);
                return;
            }
            try {
                sentryOptions.getExecutorService().submit(new a(lf1Var, sentryOptions));
            } catch (Throwable th) {
                this.f22412c.b(SentryLevel.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
            }
        }
    }
}
