package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.android.core.p;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class x7 implements IConnectionStatusProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f27663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f27664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final iq f27665c;
    private final Map<IConnectionStatusProvider.a, ConnectivityManager.NetworkCallback> d = new HashMap();

    class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IConnectionStatusProvider.a f27666a;

        a(IConnectionStatusProvider.a aVar) {
            this.f27666a = aVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            this.f27666a.b(x7.this.b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(@NonNull Network network, int i) {
            this.f27666a.b(x7.this.b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            this.f27666a.b(x7.this.b());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            this.f27666a.b(x7.this.b());
        }
    }

    public x7(Context context, mf1 mf1Var, iq iqVar) {
        this.f27663a = p.h(context);
        this.f27664b = mf1Var;
        this.f27665c = iqVar;
    }

    private static IConnectionStatusProvider.ConnectionStatus e(Context context, ConnectivityManager connectivityManager, mf1 mf1Var) {
        if (!ms2.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            mf1Var.c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return IConnectionStatusProvider.ConnectionStatus.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? IConnectionStatusProvider.ConnectionStatus.CONNECTED : IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
            }
            mf1Var.c(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return IConnectionStatusProvider.ConnectionStatus.DISCONNECTED;
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.WARNING, "Could not retrieve Connection Status", th);
            return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
        }
    }

    @SuppressLint({"ObsoleteSdkInt", "MissingPermission", "NewApi"})
    public static String f(Context context, mf1 mf1Var, iq iqVar) {
        boolean zHasTransport;
        boolean zHasTransport2;
        ConnectivityManager connectivityManagerH = h(context, mf1Var);
        if (connectivityManagerH == null) {
            return null;
        }
        boolean z = false;
        if (!ms2.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            mf1Var.c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return null;
        }
        try {
            zHasTransport = true;
            if (iqVar.d() >= 23) {
                Network activeNetwork = connectivityManagerH.getActiveNetwork();
                if (activeNetwork == null) {
                    mf1Var.c(SentryLevel.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities = connectivityManagerH.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    mf1Var.c(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                zHasTransport2 = networkCapabilities.hasTransport(1);
                zHasTransport = networkCapabilities.hasTransport(0);
                z = zHasTransport3;
            } else {
                NetworkInfo activeNetworkInfo = connectivityManagerH.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    mf1Var.c(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
                    return null;
                }
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        zHasTransport2 = true;
                    } else if (type != 9) {
                        zHasTransport2 = false;
                    } else {
                        zHasTransport2 = false;
                        z = true;
                    }
                    zHasTransport = false;
                } else {
                    zHasTransport2 = false;
                }
            }
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Failed to retrieve network info", th);
        }
        if (z) {
            return "ethernet";
        }
        if (zHasTransport2) {
            return "wifi";
        }
        if (zHasTransport) {
            return "cellular";
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public static String g(NetworkCapabilities networkCapabilities, iq iqVar) {
        if (iqVar.d() < 21) {
            return null;
        }
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        return null;
    }

    private static ConnectivityManager h(Context context, mf1 mf1Var) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            mf1Var.c(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
        }
        return connectivityManager;
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public static boolean i(Context context, mf1 mf1Var, iq iqVar, ConnectivityManager.NetworkCallback networkCallback) {
        if (iqVar.d() < 24) {
            mf1Var.c(SentryLevel.DEBUG, "NetworkCallbacks need Android N+.", new Object[0]);
            return false;
        }
        ConnectivityManager connectivityManagerH = h(context, mf1Var);
        if (connectivityManagerH == null) {
            return false;
        }
        if (!ms2.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            mf1Var.c(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        try {
            connectivityManagerH.registerDefaultNetworkCallback(networkCallback);
            return true;
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.WARNING, "registerDefaultNetworkCallback failed", th);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    public static void j(Context context, mf1 mf1Var, iq iqVar, ConnectivityManager.NetworkCallback networkCallback) {
        ConnectivityManager connectivityManagerH;
        if (iqVar.d() >= 21 && (connectivityManagerH = h(context, mf1Var)) != null) {
            try {
                connectivityManagerH.unregisterNetworkCallback(networkCallback);
            } catch (Throwable th) {
                mf1Var.b(SentryLevel.WARNING, "unregisterNetworkCallback failed", th);
            }
        }
    }

    @Override // io.sentry.IConnectionStatusProvider
    public String a() {
        return f(this.f27663a, this.f27664b, this.f27665c);
    }

    @Override // io.sentry.IConnectionStatusProvider
    public IConnectionStatusProvider.ConnectionStatus b() {
        ConnectivityManager connectivityManagerH = h(this.f27663a, this.f27664b);
        return connectivityManagerH == null ? IConnectionStatusProvider.ConnectionStatus.UNKNOWN : e(this.f27663a, connectivityManagerH, this.f27664b);
    }

    @Override // io.sentry.IConnectionStatusProvider
    @SuppressLint({"NewApi"})
    public boolean c(IConnectionStatusProvider.a aVar) {
        if (this.f27665c.d() < 21) {
            this.f27664b.c(SentryLevel.DEBUG, "addConnectionStatusObserver requires Android 5+.", new Object[0]);
            return false;
        }
        a aVar2 = new a(aVar);
        this.d.put(aVar, aVar2);
        return i(this.f27663a, this.f27664b, this.f27665c, aVar2);
    }

    @Override // io.sentry.IConnectionStatusProvider
    public void d(IConnectionStatusProvider.a aVar) {
        ConnectivityManager.NetworkCallback networkCallbackRemove = this.d.remove(aVar);
        if (networkCallbackRemove != null) {
            j(this.f27663a, this.f27664b, this.f27665c, networkCallbackRemove);
        }
    }
}
