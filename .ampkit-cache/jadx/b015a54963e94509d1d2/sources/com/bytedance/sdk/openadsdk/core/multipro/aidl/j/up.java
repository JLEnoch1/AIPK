package com.bytedance.sdk.openadsdk.core.multipro.aidl.j;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.az;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class up extends j {
    private static Map<String, RemoteCallbackList<az>> j = Collections.synchronizedMap(new HashMap());
    private static volatile up xt;

    private synchronized void cw(String str, String str2) {
        try {
            if (j != null) {
                RemoteCallbackList<az> remoteCallbackListRemove = "recycleRes".equals(str2) ? j.remove(str) : j.get(str);
                if (remoteCallbackListRemove != null) {
                    int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            az azVar = (az) remoteCallbackListRemove.getBroadcastItem(i);
                            if (azVar != null) {
                                if ("onAdShow".equals(str2)) {
                                    azVar.xt();
                                } else if ("onAdClose".equals(str2)) {
                                    azVar.r();
                                } else if ("onVideoComplete".equals(str2)) {
                                    azVar.up();
                                } else if ("onSkippedVideo".equals(str2)) {
                                    azVar.m();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    azVar.cw();
                                } else if ("recycleRes".equals(str2)) {
                                    azVar.j();
                                }
                            }
                        } catch (Throwable th) {
                            vl.cw("MultiProcess", "fullScreen2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remoteCallbackListRemove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            vl.cw("MultiProcess", "fullScreen1 method " + str2 + " throws Exception :", th2);
        }
    }

    public static up xt() {
        if (xt == null) {
            synchronized (up.class) {
                if (xt == null) {
                    xt = new up();
                }
            }
        }
        return xt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public synchronized void j(String str, az azVar) throws RemoteException {
        RemoteCallbackList<az> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(azVar);
        j.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, String str2) throws RemoteException {
        cw(str, str2);
    }
}
