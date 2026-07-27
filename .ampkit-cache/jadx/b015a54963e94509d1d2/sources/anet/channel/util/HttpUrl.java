package anet.channel.util;

import android.text.TextUtils;
import anet.channel.strategy.StrategyCenter;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class HttpUrl {
    private String host;
    private volatile boolean isSchemeLocked;
    private String path;
    private int port;
    private String scheme;
    private String simpleUrl;
    private String url;

    private HttpUrl() {
        this.isSchemeLocked = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        if (r2 <= 65535) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpUrl parse(String str) {
        int i;
        int i2;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        HttpUrl httpUrl = new HttpUrl();
        httpUrl.url = strTrim;
        int i3 = 0;
        if (strTrim.startsWith("//")) {
            httpUrl.scheme = null;
            i = 0;
        } else {
            if (!strTrim.regionMatches(true, 0, "https:", 0, 6)) {
                if (strTrim.regionMatches(true, 0, "http:", 0, 5)) {
                    httpUrl.scheme = "http";
                    i = 5;
                }
                return null;
            }
            httpUrl.scheme = "https";
            i = 6;
        }
        int length = strTrim.length();
        int i4 = i + 2;
        int i5 = i4;
        boolean z = false;
        while (i5 < length) {
            char cCharAt = strTrim.charAt(i5);
            if (cCharAt == '[') {
                z = true;
            } else if (cCharAt == ']') {
                z = false;
            } else if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#' || (cCharAt == ':' && !z)) {
                httpUrl.host = strTrim.substring(i4, i5);
                break;
            }
            i5++;
        }
        if (i5 == length) {
            httpUrl.host = strTrim.substring(i4);
        }
        int i6 = 0;
        while (i5 < length) {
            char cCharAt2 = strTrim.charAt(i5);
            if (cCharAt2 == ':' && i6 == 0) {
                i6 = i5 + 1;
            } else if (cCharAt2 == '/' || cCharAt2 == '#' || cCharAt2 == '?') {
                i2 = i5;
                break;
            }
            i5++;
        }
        i2 = length;
        if (i6 != 0) {
            try {
                int i7 = Integer.parseInt(strTrim.substring(i6, i2));
                httpUrl.port = i7;
                if (i7 > 0) {
                }
            } catch (NumberFormatException unused) {
            }
            return null;
        }
        while (i5 < length) {
            char cCharAt3 = strTrim.charAt(i5);
            if (cCharAt3 == '/' && i3 == 0) {
                i3 = i5;
            } else if (cCharAt3 == '?' || cCharAt3 == '#') {
                int i8 = i3 != 0 ? i5 : length;
                if (i3 == 0) {
                    httpUrl.path = strTrim.substring(i3, i8);
                } else {
                    httpUrl.path = null;
                }
                if (httpUrl.scheme == null) {
                    int i9 = httpUrl.port;
                    if (i9 == 80) {
                        httpUrl.scheme = "http";
                    } else if (i9 == 443) {
                        httpUrl.scheme = "https";
                    } else {
                        httpUrl.scheme = StrategyCenter.getInstance().getSchemeByHost(httpUrl.host, null);
                    }
                }
                if (!TextUtils.isEmpty(httpUrl.scheme) && !TextUtils.isEmpty(httpUrl.host)) {
                    StringBuilder sb = new StringBuilder(httpUrl.scheme);
                    sb.append(HttpConstant.SCHEME_SPLIT);
                    sb.append(httpUrl.host);
                    if (httpUrl.containsNonDefaultPort()) {
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(httpUrl.port);
                    }
                    str2 = httpUrl.path;
                    if (str2 == null) {
                        sb.append(str2);
                    } else if (i5 != length) {
                        sb.append(HXBridgeUtil.SPLIT_MARK);
                    }
                    httpUrl.simpleUrl = sb.toString();
                    sb.append(strTrim.substring(i5));
                    httpUrl.url = sb.toString();
                    return httpUrl;
                }
                return null;
            }
            i5++;
        }
        if (i3 == 0) {
        }
        if (httpUrl.scheme == null) {
        }
        if (!TextUtils.isEmpty(httpUrl.scheme)) {
            StringBuilder sb2 = new StringBuilder(httpUrl.scheme);
            sb2.append(HttpConstant.SCHEME_SPLIT);
            sb2.append(httpUrl.host);
            if (httpUrl.containsNonDefaultPort()) {
            }
            str2 = httpUrl.path;
            if (str2 == null) {
            }
            httpUrl.simpleUrl = sb2.toString();
            sb2.append(strTrim.substring(i5));
            httpUrl.url = sb2.toString();
            return httpUrl;
        }
        return null;
    }

    public boolean containsNonDefaultPort() {
        return this.port != 0 && (("http".equals(this.scheme) && this.port != 80) || ("https".equals(this.scheme) && this.port != 443));
    }

    public void downgradeSchemeAndLock() {
        this.isSchemeLocked = true;
        if ("http".equals(this.scheme)) {
            return;
        }
        this.scheme = "http";
        String str = this.url;
        this.url = StringUtils.concatString("http", Constants.COLON_SEPARATOR, str.substring(str.indexOf("//")));
    }

    public int getPort() {
        return this.port;
    }

    public String host() {
        return this.host;
    }

    public boolean isSchemeLocked() {
        return this.isSchemeLocked;
    }

    public void lockScheme() {
        this.isSchemeLocked = true;
    }

    public String path() {
        return this.path;
    }

    public void replaceIpAndPort(String str, int i) {
        if (str != null) {
            int iIndexOf = this.url.indexOf("//") + 2;
            while (iIndexOf < this.url.length() && this.url.charAt(iIndexOf) != '/') {
                iIndexOf++;
            }
            boolean zB = anet.channel.strategy.utils.c.b(str);
            StringBuilder sb = new StringBuilder(this.url.length() + str.length());
            sb.append(this.scheme);
            sb.append(HttpConstant.SCHEME_SPLIT);
            if (zB) {
                sb.append('[');
            }
            sb.append(str);
            if (zB) {
                sb.append(']');
            }
            if (i != 0) {
                sb.append(':');
                sb.append(i);
            } else if (this.port != 0) {
                sb.append(':');
                sb.append(this.port);
            }
            sb.append(this.url.substring(iIndexOf));
            this.url = sb.toString();
        }
    }

    public String scheme() {
        return this.scheme;
    }

    public void setScheme(String str) {
        if (this.isSchemeLocked || str.equalsIgnoreCase(this.scheme)) {
            return;
        }
        this.scheme = str;
        String str2 = this.url;
        String strConcatString = StringUtils.concatString(str, Constants.COLON_SEPARATOR, str2.substring(str2.indexOf("//")));
        this.url = strConcatString;
        this.simpleUrl = StringUtils.concatString(str, Constants.COLON_SEPARATOR, this.simpleUrl.substring(strConcatString.indexOf("//")));
    }

    public String simpleUrlString() {
        return this.simpleUrl;
    }

    public String toString() {
        return this.url;
    }

    public URL toURL() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public String urlString() {
        return this.url;
    }

    public HttpUrl(HttpUrl httpUrl) {
        this.isSchemeLocked = false;
        this.scheme = httpUrl.scheme;
        this.host = httpUrl.host;
        this.path = httpUrl.path;
        this.url = httpUrl.url;
        this.simpleUrl = httpUrl.simpleUrl;
        this.isSchemeLocked = httpUrl.isSchemeLocked;
    }
}
