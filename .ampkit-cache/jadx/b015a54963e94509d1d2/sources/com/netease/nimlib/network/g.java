package com.netease.nimlib.network;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.netease.nimlib.network.a.a;
import com.netease.nimlib.o.p;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f15847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.network.a f15848c;
    private boolean d;
    private boolean e;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f15849a = new g();
    }

    public static g a() {
        return a.f15849a;
    }

    private boolean c(@Nullable Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(String.format("content://%s/integer/%s/%s", context.getPackageName() + ".ipc.provider.preference", "PARAMS", "KEY_AB_REAL_REACHABILITY")), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(0);
                cursorQuery.close();
                if (i != 0) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkPushManager", "isABRealReachabilityOpen exception", th);
        }
        com.netease.nimlib.log.c.b.a.d("NetworkPushManager", "isABRealReachabilityOpen result = " + z);
        return z;
    }

    public void b(boolean z) {
        this.d = z;
    }

    private g() {
        this.f15846a = false;
        this.d = false;
        this.e = false;
    }

    public void a(Context context) {
        if (this.f15846a) {
            return;
        }
        this.f15846a = true;
        this.d = p.c(context);
        this.e = c(context);
        e eVar = new e(context);
        this.f15847b = eVar;
        eVar.a();
        com.netease.nimlib.network.a aVar = new com.netease.nimlib.network.a() { // from class: u55
            @Override // com.netease.nimlib.network.a
            public final void onNetworkChanged(boolean z, a aVar2) {
                this.f26711a.a(z, aVar2);
            }
        };
        this.f15848c = aVar;
        this.f15847b.a(aVar);
    }

    public boolean b(Context context) {
        return !this.e ? p.c(context) : this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, com.netease.nimlib.network.a.a aVar) {
        com.netease.nimlib.log.c.b.a.d("NetworkPushManager", "onNetworkChanged isConnected = " + z + ",networkStatus = " + aVar);
        this.d = z;
        if (z) {
            com.netease.nimlib.push.net.lbs.c.a().h();
        }
    }

    public void a(boolean z) {
        this.e = z;
    }
}
