package com.bytedance.sdk.openadsdk.core.multipro.aidl.j;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.core.ws;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class r extends j {
    private static HashMap<String, RemoteCallbackList<ws>> j = new HashMap<>();
    private static volatile r xt;

    public static r xt() {
        if (xt == null) {
            synchronized (r.class) {
                if (xt == null) {
                    xt = new r();
                }
            }
        }
        return xt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, ws wsVar) throws RemoteException {
        if (wsVar == null) {
            return;
        }
        RemoteCallbackList<ws> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(wsVar);
        j.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void xt(String str, String str2) throws RemoteException {
        RemoteCallbackList<ws> remoteCallbackListRemove = j.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            ws wsVar = (ws) remoteCallbackListRemove.getBroadcastItem(i);
            if (wsVar != null) {
                if (str2 == null) {
                    wsVar.j();
                } else {
                    wsVar.j(str2);
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }
}
