package com.mob.commons.cc;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class n implements t<n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f13389a;

    private ConnectivityManager.NetworkCallback a() {
        return new ConnectivityManager.NetworkCallback() { // from class: com.mob.commons.cc.n.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                n.this.f13389a.a(com.mob.commons.a.l.a("011UelPf?geeeOe;ejJheTggBhg"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(network);
                n.this.f13389a.a(com.mob.commons.a.l.a("0069el0fYgfelgjTj"), arrayList);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    public void a(m mVar) {
        this.f13389a = mVar;
    }

    @Override // com.mob.commons.cc.t
    public boolean a(n nVar, Class<n> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if ("setHandler".equals(str) && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof m)) {
            nVar.a((m) obj);
        } else {
            if (!com.mob.commons.a.l.a("019!ej4fDejLjZfh%gjMghelekfifeGehh;ggZedLfi").equals(str) || objArr.length != 0) {
                return false;
            }
            objArr2[0] = nVar.a();
        }
        return true;
    }
}
