package com.bytedance.pangle.servermanager;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.cw;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.service.client.ServiceManagerNative;
import com.bytedance.pangle.up;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static cw m;
    private static final Object j = new Object();
    private static final Object xt = new Object();
    private static final Object cw = new Object();
    private static final Map<String, Boolean> r = new ConcurrentHashMap();
    private static final Map<String, up> up = new ConcurrentHashMap();

    public static up j(String str) {
        Boolean bool = r.get(str);
        if (bool == null || !bool.booleanValue()) {
            up.remove(str);
        }
        Map<String, up> map = up;
        if (map.get(str) == null) {
            synchronized (xt) {
                up upVar = (up) j("service", str);
                if (upVar == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getServiceManager failed!!!");
                    return null;
                }
                map.put(str, upVar);
            }
        }
        return map.get(str);
    }

    public static cw j() {
        Boolean bool = r.get("main");
        if (bool == null || !bool.booleanValue()) {
            m = null;
        }
        if (m == null) {
            synchronized (cw) {
                cw cwVar = (cw) j("package", "main");
                if (cwVar == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getPackageManager failed!!!");
                    return null;
                }
                m = cwVar;
            }
        }
        return m;
    }

    private static IBinder j(Uri uri, String str) {
        Bundle bundleCall = Zeus.getAppApplication().getContentResolver().call(uri, "query_binder", str, (Bundle) null);
        if (bundleCall != null) {
            bundleCall.setClassLoader(AbsServerManager.class.getClassLoader());
            j jVar = (j) bundleCall.getParcelable("binder");
            if (jVar != null) {
                return jVar.j();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static IInterface j(String str, final String str2) {
        if (Zeus.hasInit()) {
            ProviderInfo providerInfo = Zeus.getServerManagerHashMap().get(str2);
            if (providerInfo != null) {
                final IBinder iBinderJ = j(Uri.parse("content://" + providerInfo.authority), str);
                if (iBinderJ == null || !iBinderJ.isBinderAlive()) {
                    return null;
                }
                try {
                    byte b2 = 0;
                    iBinderJ.linkToDeath(new IBinder.DeathRecipient() { // from class: com.bytedance.pangle.servermanager.xt.1
                        @Override // android.os.IBinder.DeathRecipient
                        public void binderDied() {
                            xt.r.put(str2, Boolean.FALSE);
                            ZeusLogger.w(ZeusLogger.TAG_SERVER, "generateServerManager binderDied.");
                            HashMap<ServiceConnection, HashSet<ComponentName>> map = ServiceManagerNative.getInstance().process2ConnAndService.get(iBinderJ);
                            if (map != null) {
                                for (ServiceConnection serviceConnection : map.keySet()) {
                                    Iterator<ComponentName> it = map.get(serviceConnection).iterator();
                                    while (it.hasNext()) {
                                        serviceConnection.onServiceDisconnected(it.next());
                                    }
                                }
                            }
                        }
                    }, 0);
                    r.put(str2, Boolean.TRUE);
                    int iHashCode = str.hashCode();
                    if (iHashCode != -807062458) {
                        b2 = (iHashCode == 1984153269 && str.equals("service")) ? (byte) 1 : (byte) -1;
                    } else if (str.equals("package")) {
                    }
                    if (b2 == 0) {
                        return cw.j.j(iBinderJ);
                    }
                    if (b2 != 1) {
                        return null;
                    }
                    return up.j.j(iBinderJ);
                } catch (RemoteException e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "generateServerManager failed.", e);
                    return null;
                }
            }
            throw new RuntimeException("宿主中没有找对对应进程的serverManager ".concat(String.valueOf(str2)));
        }
        throw new RuntimeException("generateServerManager 请先初始化Zeus, processName:".concat(String.valueOf(str2)));
    }
}
