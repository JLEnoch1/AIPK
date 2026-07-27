package xyz.adscope.common.network.cookie;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import xyz.adscope.common.network.cookie.db.CookieDao;
import xyz.adscope.common.network.cookie.db.Field;
import xyz.adscope.common.network.cookie.db.Where;

/* JADX INFO: loaded from: classes6.dex */
public class DBCookieStore implements CookieStore, Field {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Lock f28122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CookieDao f28123b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f28124a;

        public DBCookieStore build() {
            return new DBCookieStore(this);
        }

        private Builder(Context context) {
            this.f28124a = context;
        }
    }

    private void a() {
        List<Cookie> list;
        int iCount = this.f28123b.count();
        if (iCount <= 888 || (list = this.f28123b.getList(null, null, Integer.toString(iCount - 888), null)) == null) {
            return;
        }
        this.f28123b.delete(list);
    }

    public static Builder newBuilder(Context context) {
        return new Builder(context);
    }

    @Override // xyz.adscope.common.network.cookie.CookieStore
    public void add(URI uri, HttpCookie httpCookie) {
        this.f28122a.lock();
        if (uri != null && httpCookie != null) {
            try {
                this.f28123b.replace(Cookie.toCookie(a(uri).toString(), httpCookie));
                a();
            } finally {
                this.f28122a.unlock();
            }
        }
    }

    @Override // xyz.adscope.common.network.cookie.CookieStore
    public void clear() {
        this.f28122a.lock();
        try {
            this.f28123b.deleteAll();
        } finally {
            this.f28122a.unlock();
        }
    }

    @Override // xyz.adscope.common.network.cookie.CookieStore
    public List<HttpCookie> get(URI uri) {
        this.f28122a.lock();
        try {
            URI uriA = a(uri);
            Where.Builder builderNewBuilder = Where.newBuilder();
            String host = uriA.getHost();
            if (!TextUtils.isEmpty(host)) {
                Where.Builder builderNewBuilder2 = Where.newBuilder();
                Where.Options options = Where.Options.EQUAL;
                Where.Builder builderOr = builderNewBuilder2.add(Field.DOMAIN, options, host).or(Field.DOMAIN, options, "." + host);
                int iIndexOf = host.indexOf(".");
                int iLastIndexOf = host.lastIndexOf(".");
                if (iIndexOf > 0) {
                    if (iLastIndexOf > iIndexOf) {
                        String strSubstring = host.substring(iIndexOf, host.length());
                        if (!TextUtils.isEmpty(strSubstring)) {
                            builderOr.or(Field.DOMAIN, options, strSubstring);
                        }
                    }
                    int i = iIndexOf + 1;
                    if (iLastIndexOf > i) {
                        String strSubstring2 = host.substring(i, host.length());
                        if (!TextUtils.isEmpty(strSubstring2)) {
                            builderOr.or(Field.DOMAIN, options, strSubstring2);
                        }
                    }
                }
                builderNewBuilder.set(builderOr.build().toString());
            }
            String path = uriA.getPath();
            if (!TextUtils.isEmpty(path)) {
                Where.Builder builderNewBuilder3 = Where.newBuilder();
                Where.Options options2 = Where.Options.EQUAL;
                Where.Builder builderOrNull = builderNewBuilder3.add(Field.PATH, options2, path).or(Field.PATH, options2, HXBridgeUtil.SPLIT_MARK).orNull(Field.PATH);
                int iLastIndexOf2 = path.lastIndexOf(HXBridgeUtil.SPLIT_MARK);
                while (iLastIndexOf2 > 0) {
                    path = path.substring(0, iLastIndexOf2);
                    builderOrNull.or(Field.PATH, Where.Options.EQUAL, path);
                    iLastIndexOf2 = path.lastIndexOf(HXBridgeUtil.SPLIT_MARK);
                }
                builderOrNull.bracket();
                builderNewBuilder.and(builderOrNull.build());
            }
            builderNewBuilder.or(Field.URL, Where.Options.EQUAL, uriA.toString());
            List<Cookie> list = this.f28123b.getList(builderNewBuilder.build().toString(), null, null, null);
            ArrayList arrayList = new ArrayList();
            for (Cookie cookie : list) {
                if (!Cookie.isExpired(cookie)) {
                    arrayList.add(Cookie.toHttpCookie(cookie));
                }
            }
            return arrayList;
        } finally {
            this.f28122a.unlock();
        }
    }

    @Override // xyz.adscope.common.network.cookie.CookieStore
    public void remove(HttpCookie httpCookie) {
        this.f28122a.lock();
        try {
            Where.Builder builderNewBuilder = Where.newBuilder();
            Where.Options options = Where.Options.EQUAL;
            Where.Builder builderAdd = builderNewBuilder.add(Field.NAME, options, httpCookie.getName());
            String domain = httpCookie.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                builderAdd.and(Field.DOMAIN, options, domain);
            }
            String path = httpCookie.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.length() > 1 && path.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                    path = path.substring(0, path.length() - 1);
                }
                builderAdd.and(Field.PATH, options, path);
            }
            this.f28123b.delete(builderAdd.build().toString());
        } finally {
            this.f28122a.unlock();
        }
    }

    private DBCookieStore(Builder builder) {
        this.f28122a = new ReentrantLock();
        this.f28123b = new CookieDao(builder.f28124a);
        Where.Builder builderNewBuilder = Where.newBuilder();
        Where.Options options = Where.Options.EQUAL;
        this.f28123b.delete(builderNewBuilder.add(Field.EXPIRY, options, -1).or(Field.EXPIRY, options, 0).build().toString());
    }

    private static URI a(URI uri) {
        try {
            return new URI("http", uri.getHost(), uri.getPath(), null, null);
        } catch (URISyntaxException unused) {
            return uri;
        }
    }
}
