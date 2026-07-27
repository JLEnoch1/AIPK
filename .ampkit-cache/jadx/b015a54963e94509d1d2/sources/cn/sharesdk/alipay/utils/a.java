package cn.sharesdk.alipay.utils;

import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.authorize.WebAuthorizeActivity;
import cn.sharesdk.framework.f;
import cn.sharesdk.framework.network.SSDKNetworkHelper;
import com.mob.tools.network.KVPair;
import com.mob.tools.utils.Data;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f2588c;
    private static SSDKNetworkHelper d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2589b;
    private Platform e;
    private int f;
    private String g;
    private String h;
    private String i;

    private a(Platform platform) {
        super(platform);
        this.e = platform;
        this.f = platform.getId();
    }

    public static synchronized a a(Platform platform, int i) {
        if (f2588c == null) {
            f2588c = new a(platform);
        }
        d = SSDKNetworkHelper.getInstance();
        return f2588c;
    }

    private String c() {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(new Long(System.currentTimeMillis()).longValue()));
        this.i = str;
        return str;
    }

    public boolean a() {
        return true;
    }

    public String getAuthorizeUrl() {
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        try {
            arrayList.add(new KVPair<>("app_id", this.g));
            arrayList.add(new KVPair<>("charset", "utf-8"));
            arrayList.add(new KVPair<>("method", "alipay.system.oauth.token"));
            arrayList.add(new KVPair<>("sign_type", "RSA2"));
            arrayList.add(new KVPair<>("timestamp", c()));
            arrayList.add(new KVPair<>("version", "1.0"));
            this.f2589b = "https://openapi.alipay.com/gateway.do?" + a(arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.f2589b;
    }

    public cn.sharesdk.framework.authorize.b getAuthorizeWebviewClient(WebAuthorizeActivity webAuthorizeActivity) {
        return new e(webAuthorizeActivity);
    }

    public String getRedirectUri() {
        return this.h;
    }

    public void a(String str, String str2) {
        this.g = str;
        this.h = str2;
    }

    private String a(ArrayList<KVPair<String>> arrayList) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (KVPair<String> kVPair : arrayList) {
            String strUrlEncode = Data.urlEncode(kVPair.name, "utf-8");
            String str = kVPair.value;
            String strUrlEncode2 = str != null ? Data.urlEncode(str, "utf-8") : "";
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(strUrlEncode);
            sb.append('=');
            sb.append(strUrlEncode2);
        }
        return sb.toString();
    }
}
