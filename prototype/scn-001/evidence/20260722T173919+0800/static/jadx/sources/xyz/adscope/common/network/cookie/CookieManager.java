package xyz.adscope.common.network.cookie;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CookieManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CookieStore f28121a;

    private static class CookiePathComparator implements Comparator<HttpCookie> {
        private CookiePathComparator() {
        }

        @Override // java.util.Comparator
        public int compare(HttpCookie httpCookie, HttpCookie httpCookie2) {
            if (httpCookie == httpCookie2) {
                return 0;
            }
            if (httpCookie == null) {
                return -1;
            }
            if (httpCookie2 == null) {
                return 1;
            }
            if (!httpCookie.getName().equals(httpCookie2.getName())) {
                return 0;
            }
            String strB = CookieManager.b(httpCookie.getPath());
            String strB2 = CookieManager.b(httpCookie2.getPath());
            if (strB.startsWith(strB2)) {
                return -1;
            }
            return strB2.startsWith(strB) ? 1 : 0;
        }
    }

    public CookieManager(CookieStore cookieStore) {
        this.f28121a = cookieStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        if (str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
            return str;
        }
        return str + HXBridgeUtil.SPLIT_MARK;
    }

    public void add(URI uri, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            for (HttpCookie httpCookie : HttpCookie.parse(it.next())) {
                if (httpCookie.getPath() == null) {
                    httpCookie.setPath(b(uri.getPath()));
                } else if (!a(uri, httpCookie)) {
                }
                if (httpCookie.getDomain() == null) {
                    httpCookie.setDomain(uri.getHost());
                }
                String portlist = httpCookie.getPortlist();
                int iA = a(uri);
                if (TextUtils.isEmpty(portlist) || a(portlist, iA)) {
                    this.f28121a.add(uri, httpCookie);
                }
            }
        }
    }

    public List<String> get(URI uri) {
        boolean zEqualsIgnoreCase = "https".equalsIgnoreCase(uri.getScheme());
        ArrayList arrayList = new ArrayList();
        for (HttpCookie httpCookie : this.f28121a.get(uri)) {
            if (a(uri, httpCookie) && (zEqualsIgnoreCase || !httpCookie.getSecure())) {
                String portlist = httpCookie.getPortlist();
                int iA = a(uri);
                if (TextUtils.isEmpty(portlist) || a(portlist, iA)) {
                    arrayList.add(httpCookie);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(a(arrayList));
        return arrayList2;
    }

    private static int a(URI uri) {
        int port = uri.getPort();
        if (port != -1) {
            return port;
        }
        if ("https".equals(uri.getScheme())) {
            return Constants.PORT;
        }
        return 80;
    }

    private static boolean a(String str, int i) {
        if (str.contains(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
            String string = Integer.toString(i);
            for (String str2 : strArrSplit) {
                if (str2.equals(string)) {
                    return true;
                }
            }
            return false;
        }
        return str.equalsIgnoreCase(Integer.toString(i));
    }

    private static boolean a(URI uri, HttpCookie httpCookie) {
        return b(uri.getPath()).startsWith(b(httpCookie.getPath()));
    }

    private String a(List<HttpCookie> list) {
        Collections.sort(list, new CookiePathComparator());
        StringBuilder sb = new StringBuilder();
        int version = 1;
        for (HttpCookie httpCookie : list) {
            if (httpCookie.getVersion() < version) {
                version = httpCookie.getVersion();
            }
        }
        if (version == 1) {
            sb.append("$Version=\"1\"; ");
        }
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                sb.append("; ");
            }
            sb.append(list.get(i).toString());
        }
        return sb.toString();
    }
}
