package io.sentry;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.tl2;
import java.net.URI;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22662c;
    private final String d;
    private final URI e;

    g(String str) throws IllegalArgumentException {
        try {
            tl2.c(str, "The DSN is required.");
            URI uriNormalize = new URI(str).normalize();
            String scheme = uriNormalize.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                throw new IllegalArgumentException("Invalid DSN scheme: " + scheme);
            }
            String userInfo = uriNormalize.getUserInfo();
            if (userInfo == null || userInfo.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            String[] strArrSplit = userInfo.split(Constants.COLON_SEPARATOR, -1);
            String str2 = strArrSplit[0];
            this.d = str2;
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            this.f22662c = strArrSplit.length > 1 ? strArrSplit[1] : null;
            String path = uriNormalize.getPath();
            path = path.endsWith(HXBridgeUtil.SPLIT_MARK) ? path.substring(0, path.length() - 1) : path;
            int iLastIndexOf = path.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1;
            String strSubstring = path.substring(0, iLastIndexOf);
            if (!strSubstring.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                strSubstring = strSubstring + HXBridgeUtil.SPLIT_MARK;
            }
            this.f22661b = strSubstring;
            String strSubstring2 = path.substring(iLastIndexOf);
            this.f22660a = strSubstring2;
            if (strSubstring2.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            this.e = new URI(scheme, null, uriNormalize.getHost(), uriNormalize.getPort(), strSubstring + "api/" + strSubstring2, null, null);
        } catch (Throwable th) {
            throw new IllegalArgumentException(th);
        }
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.f22662c;
    }

    URI c() {
        return this.e;
    }
}
