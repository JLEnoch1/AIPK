package com.baidu.platform.comapi.util;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class NetworkCallbackImpl extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        if (network == null) {
            return;
        }
        super.onAvailable(network);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCapabilitiesChanged(android.net.Network r6, android.net.NetworkCapabilities r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L55
            if (r7 != 0) goto L5
            goto L55
        L5:
            super.onCapabilitiesChanged(r6, r7)
            r6 = 16
            boolean r6 = r7.hasCapability(r6)
            if (r6 == 0) goto L4c
            r6 = 1
            boolean r6 = r7.hasTransport(r6)
            r0 = 0
            boolean r0 = r7.hasTransport(r0)
            r1 = 3
            boolean r1 = r7.hasTransport(r1)
            r2 = 6
            boolean r2 = r7.hasTransport(r2)
            r3 = 4
            boolean r3 = r7.hasTransport(r3)
            r4 = 5
            boolean r7 = r7.hasTransport(r4)
            if (r6 == 0) goto L33
            java.lang.String r6 = "WIFI"
            goto L4e
        L33:
            if (r0 == 0) goto L38
            java.lang.String r6 = "CELLULAR"
            goto L4e
        L38:
            if (r1 == 0) goto L3d
            java.lang.String r6 = "ETHERNET"
            goto L4e
        L3d:
            if (r2 == 0) goto L42
            java.lang.String r6 = "LoWPAN"
            goto L4e
        L42:
            if (r3 == 0) goto L47
            java.lang.String r6 = "VPN"
            goto L4e
        L47:
            if (r7 == 0) goto L4c
            java.lang.String r6 = "WifiAware"
            goto L4e
        L4c:
            java.lang.String r6 = "mobile"
        L4e:
            com.baidu.platform.comapi.util.SysOSUtil r7 = com.baidu.platform.comapi.util.SysOSUtil.getInstance()
            r7.updateNetType(r6)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.util.NetworkCallbackImpl.onCapabilitiesChanged(android.net.Network, android.net.NetworkCapabilities):void");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        if (network == null) {
            return;
        }
        super.onLost(network);
        SysOSUtil.getInstance().updateNetType(UtilityImpl.NET_TYPE_MOBILE);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        super.onUnavailable();
        SysOSUtil.getInstance().updateNetType(UtilityImpl.NET_TYPE_MOBILE);
    }
}
