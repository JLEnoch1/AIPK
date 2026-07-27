package defpackage;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
final class fp0 implements y13 {
    fp0() {
    }

    private String g(String str) {
        return "SENTRY_" + str.replace(".", HXBridgeUtil.UNDERLINE_STR).replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, HXBridgeUtil.UNDERLINE_STR).toUpperCase(Locale.ROOT);
    }

    @Override // defpackage.y13
    public Map<String, String> a(String str) {
        String strF;
        String str2 = g(str) + HXBridgeUtil.UNDERLINE_STR;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith(str2) && (strF = kq3.f(entry.getValue(), "\"")) != null) {
                concurrentHashMap.put(key.substring(str2.length()).toLowerCase(Locale.ROOT), strF);
            }
        }
        return concurrentHashMap;
    }

    @Override // defpackage.y13
    public /* synthetic */ Long b(String str) {
        return x13.d(this, str);
    }

    @Override // defpackage.y13
    public /* synthetic */ Double c(String str) {
        return x13.b(this, str);
    }

    @Override // defpackage.y13
    public /* synthetic */ String d(String str, String str2) {
        return x13.e(this, str, str2);
    }

    @Override // defpackage.y13
    public /* synthetic */ List e(String str) {
        return x13.c(this, str);
    }

    @Override // defpackage.y13
    public /* synthetic */ Boolean f(String str) {
        return x13.a(this, str);
    }

    @Override // defpackage.y13
    public String getProperty(String str) {
        return kq3.f(System.getenv(g(str)), "\"");
    }
}
