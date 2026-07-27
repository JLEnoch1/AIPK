package com.bytedance.pangle.servermanager;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.cw;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.up;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.os.IInterface j(java.lang.String r4, final java.lang.String r5) {
        /*
            boolean r0 = com.bytedance.pangle.Zeus.hasInit()
            if (r0 == 0) goto L8f
            java.util.HashMap r0 = com.bytedance.pangle.Zeus.getServerManagerHashMap()
            java.lang.Object r0 = r0.get(r5)
            android.content.pm.ProviderInfo r0 = (android.content.pm.ProviderInfo) r0
            if (r0 == 0) goto L7f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "content://"
            r1.<init>(r2)
            java.lang.String r0 = r0.authority
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.os.IBinder r0 = j(r0, r4)
            if (r0 == 0) goto L7d
            boolean r1 = r0.isBinderAlive()
            if (r1 == 0) goto L7d
            com.bytedance.pangle.servermanager.xt$1 r1 = new com.bytedance.pangle.servermanager.xt$1     // Catch: android.os.RemoteException -> L75
            r1.<init>()     // Catch: android.os.RemoteException -> L75
            r2 = 0
            r0.linkToDeath(r1, r2)     // Catch: android.os.RemoteException -> L75
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = com.bytedance.pangle.servermanager.xt.r     // Catch: android.os.RemoteException -> L75
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: android.os.RemoteException -> L75
            r1.put(r5, r3)     // Catch: android.os.RemoteException -> L75
            int r5 = r4.hashCode()     // Catch: android.os.RemoteException -> L75
            r1 = -807062458(0xffffffffcfe53446, float:-7.6908165E9)
            r3 = 1
            if (r5 == r1) goto L5c
            r1 = 1984153269(0x7643c6b5, float:9.927033E32)
            if (r5 == r1) goto L52
            goto L65
        L52:
            java.lang.String r5 = "service"
            boolean r4 = r4.equals(r5)     // Catch: android.os.RemoteException -> L75
            if (r4 == 0) goto L65
            r2 = 1
            goto L66
        L5c:
            java.lang.String r5 = "package"
            boolean r4 = r4.equals(r5)     // Catch: android.os.RemoteException -> L75
            if (r4 == 0) goto L65
            goto L66
        L65:
            r2 = -1
        L66:
            if (r2 == 0) goto L70
            if (r2 == r3) goto L6b
            goto L7d
        L6b:
            com.bytedance.pangle.up r4 = com.bytedance.pangle.up.j.j(r0)     // Catch: android.os.RemoteException -> L75
            return r4
        L70:
            com.bytedance.pangle.cw r4 = com.bytedance.pangle.cw.j.j(r0)     // Catch: android.os.RemoteException -> L75
            return r4
        L75:
            r4 = move-exception
            java.lang.String r5 = "Zeus/server_pangle"
            java.lang.String r0 = "generateServerManager failed."
            com.bytedance.pangle.log.ZeusLogger.errReport(r5, r0, r4)
        L7d:
            r4 = 0
            return r4
        L7f:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "宿主中没有找对对应进程的serverManager "
            java.lang.String r5 = r0.concat(r5)
            r4.<init>(r5)
            throw r4
        L8f:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "generateServerManager 请先初始化Zeus, processName:"
            java.lang.String r5 = r0.concat(r5)
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.servermanager.xt.j(java.lang.String, java.lang.String):android.os.IInterface");
    }
}
