package com.bytedance.sdk.openadsdk.core.multipro.aidl.j;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.mi;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    private static Map<String, RemoteCallbackList<mi>> j = Collections.synchronizedMap(new HashMap());
    private static volatile xt xt;

    public static xt xt() {
        if (xt == null) {
            synchronized (xt.class) {
                if (xt == null) {
                    xt = new xt();
                }
            }
        }
        return xt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, mi miVar) throws RemoteException {
        RemoteCallbackList<mi> remoteCallbackList = j.get(str);
        if (remoteCallbackList == null) {
            remoteCallbackList = new RemoteCallbackList<>();
        }
        remoteCallbackList.register(miVar);
        j.put(str, remoteCallbackList);
        vl.r("DMLibManager", "aidl registerTTAppDownloadListener, materialMd5:".concat(String.valueOf(str)));
        vl.r("DMLibManager", "aidl registerTTAppDownloadListener, mListenerMap size:" + j.size());
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, String str2, long j2, long j3, String str3, String str4) throws RemoteException {
        xt(str, str2, j2, j3, str3, str4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void xt(String str, mi miVar) throws RemoteException {
        Map<String, RemoteCallbackList<mi>> map = j;
        if (map == null) {
            vl.r("DMLibManager", "aidl unregisterTTAppDownloadListener mListenerMap = null, materialMd5:".concat(String.valueOf(str)));
            return;
        }
        RemoteCallbackList<mi> remoteCallbackListRemove = map.remove(str);
        if (remoteCallbackListRemove == null) {
            vl.r("DMLibManager", "aidl unregisterTTAppDownloadListener cbs = null, materialMd5:".concat(String.valueOf(str)));
            return;
        }
        j(remoteCallbackListRemove);
        vl.r("DMLibManager", "aidl unregisterTTAppDownloadListener, materialMd5:".concat(String.valueOf(str)));
        vl.r("DMLibManager", "aidl unregisterTTAppDownloadListener, mListenerMap size:" + j.size());
    }

    private void j(RemoteCallbackList<mi> remoteCallbackList) {
        if (remoteCallbackList != null) {
            try {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        mi miVar = (mi) remoteCallbackList.getBroadcastItem(i);
                        if (miVar != null) {
                            ((com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.m) miVar).cw();
                        }
                    } catch (Throwable th) {
                        vl.cw("MultiProcess", "recycleRes1 throw Exception : ", th);
                    }
                }
                remoteCallbackList.finishBroadcast();
                remoteCallbackList.kill();
            } catch (Throwable th2) {
                vl.cw("MultiProcess", "recycleRes2 throw Exception : ", th2);
            }
        }
    }

    private synchronized void xt(String str, String str2, long j2, long j3, String str3, String str4) {
        try {
            if (j == null) {
                return;
            }
            if ("recycleRes".equals(str2)) {
                j(j.remove(str));
                vl.r("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, materialMd5:".concat(String.valueOf(str)));
                vl.r("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, mListenerMap sizee:" + j.size());
                return;
            }
            RemoteCallbackList<mi> remoteCallbackList = j.get(str);
            if (remoteCallbackList != null) {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        mi miVar = (mi) remoteCallbackList.getBroadcastItem(i);
                        if (miVar != null) {
                            if ("onIdle".equals(str2)) {
                                miVar.j();
                            } else if ("onDownloadActive".equals(str2)) {
                                miVar.j(j2, j3, str3, str4);
                            } else if ("onDownloadPaused".equals(str2)) {
                                miVar.xt(j2, j3, str3, str4);
                            } else if ("onDownloadFailed".equals(str2)) {
                                miVar.cw(j2, j3, str3, str4);
                            } else if ("onDownloadFinished".equals(str2)) {
                                try {
                                    miVar.j(j2, str3, str4);
                                } catch (Throwable th) {
                                    th = th;
                                    vl.cw("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess1: " + str2 + " throws Exception :", th);
                                }
                            } else if ("onInstalled".equals(str2)) {
                                miVar.j(str3, str4);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th3) {
            vl.cw("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess2: " + str2 + " throws Exception :", th3);
        }
    }
}
