package com.netease.nimlib.network;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.annotation.NonNull;
import com.netease.nimlib.network.NetworkBroadcastReceiver;
import com.netease.nimlib.network.a.a;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f15841b;
    private ConnectivityManager.NetworkCallback d;
    private NetworkBroadcastReceiver e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15840a = "NetworkListenerHelper";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CopyOnWriteArrayList<com.netease.nimlib.network.a> f15842c = null;

    @SuppressLint({"NewApi"})
    private class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.netease.nimlib.network.a.a f15844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.netease.nimlib.network.a.a f15845c;
        private Network d;
        private boolean e;

        private a() {
            com.netease.nimlib.network.a.a aVar = com.netease.nimlib.network.a.a.NONE;
            this.f15844b = aVar;
            this.f15845c = aVar;
            this.d = null;
            this.e = false;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            super.onAvailable(network);
            com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onAvailable#network=" + network + ", netWorkState=" + this.f15844b);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            this.d = network;
            super.onCapabilitiesChanged(network, networkCapabilities);
            this.f15845c = this.f15844b;
            if (networkCapabilities.hasTransport(1)) {
                this.f15844b = com.netease.nimlib.network.a.a.WIFI;
            } else if (networkCapabilities.hasTransport(0)) {
                this.f15844b = com.netease.nimlib.network.a.a.MOBILE;
            } else {
                this.f15844b = com.netease.nimlib.network.a.a.UNKNOWN;
            }
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            boolean zHasCapability2 = networkCapabilities.hasCapability(12);
            com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onCapabilitiesChanged#network=" + network + ",netWorkState=" + this.f15844b + ", validated=" + zHasCapability + ", internet=" + zHasCapability2);
            boolean z = zHasCapability || zHasCapability2;
            com.netease.nimlib.network.a.a aVar = this.f15844b;
            if (aVar != com.netease.nimlib.network.a.a.MOBILE) {
                zHasCapability = z;
            }
            if (zHasCapability) {
                if (this.e && this.f15845c == aVar) {
                    com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onCapabilitiesChanged，isCurrentConnected=true and lastNetworkStatus == currentNetworkStatus，return");
                } else {
                    this.e = true;
                    e.this.a(true, aVar);
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(@NonNull Network network, @NonNull LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
            com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onLinkPropertiesChanged#network=" + network + ", linkProperties=" + linkProperties);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            super.onLost(network);
            com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onLost#network=" + network + ", netWorkState=" + this.f15844b);
            if (!this.e) {
                com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onLost，isCurrentConnected=false，return");
            } else {
                this.e = false;
                e.this.a(false, this.f15844b);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "onUnavailable#network=" + this.d + ", netWorkState=" + this.f15844b);
            this.d = null;
            this.f15845c = this.f15844b;
            this.f15844b = com.netease.nimlib.network.a.a.NONE;
        }
    }

    public e(Context context) {
        this.f15841b = context.getApplicationContext();
    }

    @SuppressLint({"MissingPermission"})
    public void a() {
        try {
            if (Build.VERSION.SDK_INT < 24) {
                if (this.e == null) {
                    this.e = new NetworkBroadcastReceiver();
                }
                this.f15841b.registerReceiver(this.e, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
                this.e.a(new NetworkBroadcastReceiver.a() { // from class: f35
                    @Override // com.netease.nimlib.network.NetworkBroadcastReceiver.a
                    public final void onNetworkBroadcastCallback(boolean z, a aVar) {
                        this.f20693a.a(z, aVar);
                    }
                });
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f15841b.getSystemService("connectivity");
            if (connectivityManager != null) {
                if (this.d == null) {
                    this.d = new a();
                }
                connectivityManager.registerDefaultNetworkCallback(this.d);
            } else {
                com.netease.nimlib.log.c.b.a.f("NetworkListenerHelper", "registerNetworkListener#return#connectivityManager=" + connectivityManager);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "registerNetworkListener exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, com.netease.nimlib.network.a.a aVar) {
        com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "notifyAllListeners isConnected=" + z + ",networkStatus=" + aVar);
        if (com.netease.nimlib.o.f.d((Collection) this.f15842c)) {
            try {
                for (com.netease.nimlib.network.a aVar2 : this.f15842c) {
                    if (aVar2 != null) {
                        aVar2.onNetworkChanged(z, aVar);
                    }
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("NetworkListenerHelper", "notifyAllListeners exception", th);
            }
        }
    }

    public synchronized void a(com.netease.nimlib.network.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f15842c == null) {
            this.f15842c = new CopyOnWriteArrayList<>();
        }
        if (!this.f15842c.contains(aVar)) {
            this.f15842c.add(aVar);
        }
    }
}
