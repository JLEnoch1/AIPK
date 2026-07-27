package xyz.adscope.common.network.cookie;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.Serializable;
import java.net.HttpCookie;

/* JADX INFO: loaded from: classes6.dex */
public class Cookie implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28120c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private String h;
    private long i;
    private String j;
    private String k;
    private boolean l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f28118a = -1;
    private int m = 1;

    public static boolean isExpired(Cookie cookie) {
        long j = cookie.i;
        return j != -1 && j < System.currentTimeMillis();
    }

    public static Cookie toCookie(String str, HttpCookie httpCookie) {
        Cookie cookie = new Cookie();
        cookie.setUrl(str);
        cookie.setName(httpCookie.getName());
        cookie.setValue(httpCookie.getValue());
        cookie.setComment(httpCookie.getComment());
        cookie.setCommentURL(httpCookie.getCommentURL());
        cookie.setDiscard(httpCookie.getDiscard());
        cookie.setDomain(httpCookie.getDomain());
        long maxAge = httpCookie.getMaxAge();
        if (maxAge > 0) {
            long jCurrentTimeMillis = (maxAge * 1000) + System.currentTimeMillis();
            if (jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = System.currentTimeMillis() + 3153600000000L;
            }
            cookie.setExpiry(jCurrentTimeMillis);
        } else if (maxAge < 0) {
            cookie.setExpiry(-1L);
        } else {
            cookie.setExpiry(0L);
        }
        String path = httpCookie.getPath();
        if (!TextUtils.isEmpty(path) && path.length() > 1 && path.endsWith(HXBridgeUtil.SPLIT_MARK)) {
            path = path.substring(0, path.length() - 1);
        }
        cookie.setPath(path);
        cookie.setPortList(httpCookie.getPortlist());
        cookie.setSecure(httpCookie.getSecure());
        cookie.setVersion(httpCookie.getVersion());
        return cookie;
    }

    public static HttpCookie toHttpCookie(Cookie cookie) {
        HttpCookie httpCookie = new HttpCookie(cookie.f28120c, cookie.d);
        httpCookie.setComment(cookie.e);
        httpCookie.setCommentURL(cookie.f);
        httpCookie.setDiscard(cookie.g);
        httpCookie.setDomain(cookie.h);
        long j = cookie.i;
        if (j == 0) {
            httpCookie.setMaxAge(0L);
        } else if (j < 0) {
            httpCookie.setMaxAge(-1L);
        } else {
            long jCurrentTimeMillis = j - System.currentTimeMillis();
            httpCookie.setMaxAge((jCurrentTimeMillis > 0 ? jCurrentTimeMillis : 0L) / 1000);
        }
        httpCookie.setPath(cookie.j);
        httpCookie.setPortlist(cookie.k);
        httpCookie.setSecure(cookie.l);
        httpCookie.setVersion(cookie.m);
        return httpCookie;
    }

    public String getComment() {
        return this.e;
    }

    public String getCommentURL() {
        return this.f;
    }

    public String getDomain() {
        return this.h;
    }

    public long getExpiry() {
        return this.i;
    }

    public long getId() {
        return this.f28118a;
    }

    public String getName() {
        return this.f28120c;
    }

    public String getPath() {
        return this.j;
    }

    public String getPortList() {
        return this.k;
    }

    public String getUrl() {
        return this.f28119b;
    }

    public String getValue() {
        return this.d;
    }

    public int getVersion() {
        return this.m;
    }

    public boolean isDiscard() {
        return this.g;
    }

    public boolean isSecure() {
        return this.l;
    }

    public void setComment(String str) {
        this.e = str;
    }

    public void setCommentURL(String str) {
        this.f = str;
    }

    public void setDiscard(boolean z) {
        this.g = z;
    }

    public void setDomain(String str) {
        this.h = str;
    }

    public void setExpiry(long j) {
        this.i = j;
    }

    public void setId(long j) {
        this.f28118a = j;
    }

    public void setName(String str) {
        this.f28120c = str;
    }

    public void setPath(String str) {
        this.j = str;
    }

    public void setPortList(String str) {
        this.k = str;
    }

    public void setSecure(boolean z) {
        this.l = z;
    }

    public void setUrl(String str) {
        this.f28119b = str;
    }

    public void setValue(String str) {
        this.d = str;
    }

    public void setVersion(int i) {
        this.m = i;
    }
}
