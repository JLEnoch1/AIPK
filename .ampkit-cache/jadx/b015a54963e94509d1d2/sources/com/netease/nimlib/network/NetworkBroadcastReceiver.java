package com.netease.nimlib.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.netease.nimlib.o.p;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15829a = "NetworkBroadcastReceiver";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f15830b;

    public interface a {
        void onNetworkBroadcastCallback(boolean z, com.netease.nimlib.network.a.a aVar);
    }

    public void a(a aVar) {
        this.f15830b = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            com.netease.nimlib.log.c.b.a.f("NetworkBroadcastReceiver", "onReceive#intent=" + intent);
            return;
        }
        com.netease.nimlib.log.c.b.a.d("NetworkBroadcastReceiver", "onReceive#action=" + intent.getAction());
        if (TextUtils.equals(intent.getAction(), ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION)) {
            boolean zN = p.n(context);
            com.netease.nimlib.network.a.a aVarM = p.m(context);
            com.netease.nimlib.log.c.b.a.d("NetworkBroadcastReceiver", "onReceive#isOnline=" + zN + ", networkStatus=" + aVarM);
            a aVar = this.f15830b;
            if (aVar != null) {
                aVar.onNetworkBroadcastCallback(zN, aVarM);
            }
        }
    }
}
