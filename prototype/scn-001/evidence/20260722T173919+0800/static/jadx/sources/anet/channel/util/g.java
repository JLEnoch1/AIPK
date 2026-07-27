package anet.channel.util;

import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f1759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f1760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1761c;
    private final String d;

    public g(String str, int i, String str2, String str3) {
        this.f1760b = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i));
        this.f1761c = str2;
        this.d = str3;
    }

    public static g a() {
        return f1759a;
    }

    public Proxy b() {
        return this.f1760b;
    }

    public String c() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f1761c);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.d);
        String strEncodeToString = Base64.encodeToString(sb.toString().getBytes(), 0);
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("Basic ");
        sb2.append(strEncodeToString);
        return sb2.toString();
    }
}
