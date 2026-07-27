package com.bytedance.sdk.openadsdk.core.multipro.aidl.j;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.w;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends j {
    private static Map<String, RemoteCallbackList<w>> j = Collections.synchronizedMap(new HashMap());
    private static volatile ae xt;

    private synchronized void cw(String str, String str2, Bundle bundle) {
        RemoteCallbackList<w> remoteCallbackListRemove;
        RemoteCallbackList<w> remoteCallbackListRemove2;
        try {
            if (j != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackListRemove = j.remove(str);
                    remoteCallbackListRemove2 = j.remove(rh.j(str));
                } else {
                    remoteCallbackListRemove = j.get(str);
                    remoteCallbackListRemove2 = null;
                }
                if (remoteCallbackListRemove != null) {
                    int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            w wVar = (w) remoteCallbackListRemove.getBroadcastItem(i);
                            if (wVar != null) {
                                if ("onAdShow".equals(str2)) {
                                    wVar.xt();
                                } else if ("onAdClose".equals(str2)) {
                                    wVar.r();
                                } else if ("onVideoComplete".equals(str2)) {
                                    wVar.up();
                                } else if ("onVideoError".equals(str2)) {
                                    wVar.m();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    wVar.cw();
                                } else if ("onRewardVerify".equals(str2)) {
                                    j(wVar, bundle);
                                } else if ("onRewardArrived".equals(str2)) {
                                    xt(wVar, bundle);
                                } else if ("onSkippedVideo".equals(str2)) {
                                    wVar.ae();
                                } else if ("recycleRes".equals(str2)) {
                                    wVar.j();
                                }
                            }
                        } catch (Throwable th) {
                            vl.cw("MultiProcess", "reward1 '" + str2 + "'  throws Exception :", th);
                        }
                    }
                    remoteCallbackListRemove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove.kill();
                    }
                }
                if (remoteCallbackListRemove2 != null) {
                    int iBeginBroadcast2 = remoteCallbackListRemove2.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast2; i2++) {
                        try {
                            w wVar2 = (w) remoteCallbackListRemove2.getBroadcastItem(i2);
                            if (wVar2 != null && "recycleRes".equals(str2)) {
                                wVar2.j();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    remoteCallbackListRemove2.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove2.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            vl.cw("MultiProcess", "reward2 '" + str2 + "'  throws Exception :", th2);
        }
    }

    public static ae xt() {
        if (xt == null) {
            synchronized (ae.class) {
                if (xt == null) {
                    xt = new ae();
                }
            }
        }
        return xt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public synchronized void j(String str, w wVar) throws RemoteException {
        RemoteCallbackList<w> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(wVar);
        j.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j, com.bytedance.sdk.openadsdk.core.av
    public void j(String str, String str2, Bundle bundle) throws RemoteException {
        cw(str, str2, bundle);
    }

    private void j(w wVar, Bundle bundle) throws RemoteException {
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i = bundle.getInt("callback_extra_key_reward_amount");
        String string = bundle.getString("callback_extra_key_reward_name");
        int i2 = bundle.getInt("callback_extra_key_error_code");
        String string2 = bundle.getString("callback_extra_key_error_msg");
        wVar.j(z, i, string != null ? string : "", i2, string2 != null ? string2 : "");
    }

    private void xt(w wVar, Bundle bundle) throws RemoteException {
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i = bundle.getInt("callback_extra_key_reward_type");
        wVar.j(z, i, uf.j(i, bundle));
    }
}
