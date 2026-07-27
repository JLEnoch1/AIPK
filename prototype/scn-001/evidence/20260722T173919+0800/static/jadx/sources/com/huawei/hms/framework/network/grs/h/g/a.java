package com.huawei.hms.framework.network.grs.h.g;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.SecureX509TrustManager;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static HostnameVerifier a() {
        return new StrictHostnameVerifier();
    }

    public static SSLSocketFactory a(Context context) {
        try {
            return new SecureSSLSocketFactory(new SecureX509TrustManager(context.getAssets().open(GrsApp.getInstance().getBrand(HXBridgeUtil.SPLIT_MARK) + "grs_sp.bks"), ""));
        } catch (IOException | KeyManagementException | NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }
}
