package com.bytedance.sdk.openadsdk.core.multipro.aidl.j;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.core.jy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    public static HashMap<String, RemoteCallbackList<jy>> j = new HashMap<>();
    private static volatile cw xt;

    public static cw xt() {
        if (xt == null) {
            synchronized (cw.class) {
                if (xt == null) {
                    xt = new cw();
                }
            }
        }
        return xt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, jy jyVar) throws RemoteException {
        if (jyVar == null) {
            return;
        }
        RemoteCallbackList<jy> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(jyVar);
        j.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, int i) throws RemoteException {
        RemoteCallbackList<jy> remoteCallbackListRemove = j.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            jy jyVar = (jy) remoteCallbackListRemove.getBroadcastItem(i2);
            if (jyVar != null) {
                if (i == 1) {
                    jyVar.j();
                } else if (i == 2) {
                    jyVar.xt();
                } else if (i != 3) {
                    jyVar.cw();
                } else {
                    jyVar.cw();
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }
}
