package com.netease.nimlib.push.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.netease.nimlib.o.p;
import com.netease.nimlib.push.b.b;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0569a f15936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f15937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15938c;
    private String d;
    private BroadcastReceiver e = new BroadcastReceiver() { // from class: com.netease.nimlib.push.b.a.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(intent.getAction())) {
                NetworkInfo networkInfoD = p.d(context);
                boolean z = networkInfoD != null && networkInfoD.isAvailable();
                String typeName = z ? networkInfoD.getTypeName() : null;
                com.netease.nimlib.log.c.b.a.d("ConnectivityWatcher", "receive CONNECTIVITY_ACTION,isConnected = " + (networkInfoD != null && networkInfoD.isConnected()) + ",available = " + z + ",typeName = " + typeName);
                if (a.this.f15938c != z) {
                    a.this.f15938c = z;
                    a.this.d = typeName;
                    a.this.a(z);
                } else {
                    if (!a.this.f15938c || typeName.equals(a.this.d)) {
                        return;
                    }
                    a.this.d = typeName;
                    a.this.a(b.a.NETWORK_CHANGE);
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.netease.nimlib.push.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0569a {
        void onNetworkEvent(b.a aVar);
    }

    public a(Context context, InterfaceC0569a interfaceC0569a) {
        this.f15937b = context;
        this.f15936a = interfaceC0569a;
    }

    public void c() {
        if (((ConnectivityManager) this.f15937b.getSystemService("connectivity")) != null) {
            NetworkInfo networkInfoD = p.d(this.f15937b);
            boolean z = networkInfoD != null && networkInfoD.isAvailable();
            this.f15938c = z;
            this.d = z ? networkInfoD.getTypeName() : null;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
        try {
            this.f15937b.registerReceiver(this.e, intentFilter);
            com.netease.nimlib.log.c.b.a.d("ConnectivityWatcher", "registerReceiver");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.b("ConnectivityWatcher", "registerReceiver error", th);
        }
    }

    public void d() {
        try {
            this.f15937b.unregisterReceiver(this.e);
            com.netease.nimlib.log.c.b.a.d("ConnectivityWatcher", "unregisterReceiver");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.b("ConnectivityWatcher", "unregisterReceiver error", th);
        }
    }

    public boolean b() {
        return p.n(this.f15937b);
    }

    public boolean a() {
        return this.f15938c || p.n(this.f15937b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (z) {
            a(b.a.NETWORK_AVAILABLE);
        } else {
            a(b.a.NETWORK_UNAVAILABLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b.a aVar) {
        InterfaceC0569a interfaceC0569a = this.f15936a;
        if (interfaceC0569a != null) {
            interfaceC0569a.onNetworkEvent(aVar);
        }
        if (this.f15938c) {
            com.netease.nimlib.log.c.b.a.O("network type changed to: " + this.d);
        }
    }
}
