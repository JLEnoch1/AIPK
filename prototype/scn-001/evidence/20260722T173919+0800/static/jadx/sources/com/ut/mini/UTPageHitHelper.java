package com.ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.mtl.log.d.i;
import com.taobao.accs.common.Constants;
import com.ut.mini.base.UTMIVariables;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public class UTPageHitHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UTPageHitHelper f18963a = new UTPageHitHelper();
    private boolean P = false;
    private Map<String, String> z = new HashMap();
    private Map<String, UTPageEventObject> A = new HashMap();
    private String al = null;
    private Map<String, String> B = new HashMap();
    private String am = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Queue<UTPageEventObject> f158a = new LinkedList();
    private Map<Object, String> C = new HashMap();

    public static class UTPageEventObject {
        private Map<String, String> z = new HashMap();
        private long A = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f18964a = null;
        private String an = null;
        private String ao = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private UTPageStatus f159a = null;
        private boolean Q = false;
        private boolean R = false;
        private boolean S = false;
        private String ap = null;

        public String getCacheKey() {
            return this.ap;
        }

        public String getPageName() {
            return this.an;
        }

        public Map<String, String> getPageProperties() {
            return this.z;
        }

        public UTPageStatus getPageStatus() {
            return this.f159a;
        }

        public long getPageStayTimstamp() {
            return this.A;
        }

        public Uri getPageUrl() {
            return this.f18964a;
        }

        public String getRefPage() {
            return this.ao;
        }

        public boolean isH5Called() {
            return this.S;
        }

        public boolean isPageAppearCalled() {
            return this.Q;
        }

        public boolean isSkipPage() {
            return this.R;
        }

        public void resetPropertiesWithoutSkipFlagAndH5Flag() {
            this.z = new HashMap();
            this.A = 0L;
            this.f18964a = null;
            this.an = null;
            this.ao = null;
            UTPageStatus uTPageStatus = this.f159a;
            if (uTPageStatus == null || uTPageStatus != UTPageStatus.UT_H5_IN_WebView) {
                this.f159a = null;
            }
            this.Q = false;
            this.S = false;
        }

        public void setCacheKey(String str) {
            this.ap = str;
        }

        public void setH5Called() {
            this.S = true;
        }

        public void setPageAppearCalled() {
            this.Q = true;
        }

        public void setPageName(String str) {
            this.an = str;
        }

        public void setPageProperties(Map<String, String> map) {
            this.z = map;
        }

        public void setPageStatus(UTPageStatus uTPageStatus) {
            this.f159a = uTPageStatus;
        }

        public void setPageStayTimstamp(long j) {
            this.A = j;
        }

        public void setPageUrl(Uri uri) {
            this.f18964a = uri;
        }

        public void setRefPage(String str) {
            this.ao = str;
        }

        public void setToSkipPage() {
            this.R = true;
        }
    }

    private synchronized void b(UTPageEventObject uTPageEventObject) {
        if (this.A.containsKey(uTPageEventObject.getCacheKey())) {
            this.A.remove(uTPageEventObject.getCacheKey());
        }
    }

    public static UTPageHitHelper getInstance() {
        return f18963a;
    }

    synchronized void a(UTPageEventObject uTPageEventObject) {
        uTPageEventObject.resetPropertiesWithoutSkipFlagAndH5Flag();
        if (!this.f158a.contains(uTPageEventObject)) {
            this.f158a.add(uTPageEventObject);
        }
        if (this.f158a.size() > 200) {
            for (int i = 0; i < 100; i++) {
                UTPageEventObject uTPageEventObjectPoll = this.f158a.poll();
                if (uTPageEventObjectPoll != null && this.A.containsKey(uTPageEventObjectPoll.getCacheKey())) {
                    this.A.remove(uTPageEventObjectPoll.getCacheKey());
                }
            }
        }
    }

    synchronized Map<String, String> c() {
        Map<String, String> map = this.B;
        if (map == null || map.size() <= 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.putAll(this.B);
        this.B.clear();
        return map2;
    }

    public String getCurrentPageName() {
        return this.am;
    }

    @Deprecated
    public synchronized void pageAppear(Object obj) {
        a(obj, null, false);
    }

    void pageAppearByAuto(Activity activity) {
        if (this.P) {
            return;
        }
        pageAppear(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4 A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:52:0x00b4, B:54:0x00c5, B:58:0x00de, B:60:0x00e4, B:62:0x00ec, B:67:0x00fd, B:68:0x0107, B:70:0x0113, B:71:0x0118, B:73:0x0122, B:74:0x0129, B:76:0x012f, B:57:0x00db), top: B:101:0x00b4, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0113 A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:52:0x00b4, B:54:0x00c5, B:58:0x00de, B:60:0x00e4, B:62:0x00ec, B:67:0x00fd, B:68:0x0107, B:70:0x0113, B:71:0x0118, B:73:0x0122, B:74:0x0129, B:76:0x012f, B:57:0x00db), top: B:101:0x00b4, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0122 A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:52:0x00b4, B:54:0x00c5, B:58:0x00de, B:60:0x00e4, B:62:0x00ec, B:67:0x00fd, B:68:0x0107, B:70:0x0113, B:71:0x0118, B:73:0x0122, B:74:0x0129, B:76:0x012f, B:57:0x00db), top: B:101:0x00b4, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012f A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #0 {all -> 0x0133, blocks: (B:52:0x00b4, B:54:0x00c5, B:58:0x00de, B:60:0x00e4, B:62:0x00ec, B:67:0x00fd, B:68:0x0107, B:70:0x0113, B:71:0x0118, B:73:0x0122, B:74:0x0129, B:76:0x012f, B:57:0x00db), top: B:101:0x00b4, outer: #2, inners: #1 }] */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void pageDisAppear(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ut.mini.UTPageHitHelper.pageDisAppear(java.lang.Object):void");
    }

    void pageDisAppearByAuto(Activity activity) {
        if (this.P) {
            return;
        }
        pageDisAppear(activity);
    }

    synchronized void skipPage(Object obj) {
        if (obj == null) {
            return;
        }
        a(obj).setToSkipPage();
    }

    @Deprecated
    public synchronized void turnOffAutoPageTrack() {
        this.P = true;
    }

    synchronized void updateNextPageProperties(Map<String, String> map) {
        if (map != null) {
            HashMap map2 = new HashMap();
            map2.putAll(map);
            this.B = map2;
        }
    }

    synchronized void updatePageName(Object obj, String str) {
        if (obj != null) {
            if (!TextUtils.isEmpty(str)) {
                a(obj).setPageName(str);
                this.am = str;
            }
        }
    }

    @Deprecated
    public synchronized void updatePageProperties(Map<String, String> map) {
        if (map != null) {
            this.z.putAll(map);
        }
    }

    synchronized void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        if (obj == null || uTPageStatus == null) {
            return;
        }
        a(obj).setPageStatus(uTPageStatus);
    }

    synchronized void updatePageUrl(Object obj, Uri uri) {
        if (obj == null || uri == null) {
            return;
        }
        Log.i("url", "url" + uri.toString());
        a(obj).setPageUrl(uri);
    }

    synchronized void pageAppear(Object obj, String str) {
        a(obj, str, false);
    }

    synchronized void updatePageProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            if (map.size() != 0) {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                UTPageEventObject uTPageEventObjectA = a(obj);
                Map<String, String> pageProperties = uTPageEventObjectA.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObjectA.setPageProperties(map2);
                } else {
                    HashMap map3 = new HashMap();
                    map3.putAll(pageProperties);
                    map3.putAll(map2);
                    uTPageEventObjectA.setPageProperties(map3);
                }
                return;
            }
        }
        i.a("updatePageProperties", "failed to update project, parameters should not be null and the map should not be empty");
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private synchronized void m141b(Object obj) {
        String strM140a = m140a(obj);
        if (this.A.containsKey(strM140a)) {
            this.A.remove(strM140a);
        }
    }

    private static String b(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        return simpleName.toLowerCase().endsWith("activity") ? simpleName.substring(0, simpleName.length() - 8) : simpleName;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m140a(Object obj) {
        String simpleName;
        if (obj instanceof String) {
            simpleName = (String) obj;
        } else {
            simpleName = obj.getClass().getSimpleName();
        }
        return simpleName + obj.hashCode();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized boolean m143a(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObjectA = a(obj);
            if (uTPageEventObjectA.getPageStatus() != null) {
                if (uTPageEventObjectA.getPageStatus() == UTPageStatus.UT_H5_IN_WebView) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized void m142a(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObjectA = a(obj);
            if (uTPageEventObjectA.getPageStatus() != null) {
                uTPageEventObjectA.setH5Called();
            }
        }
    }

    private synchronized UTPageEventObject a(Object obj) {
        String strM140a = m140a(obj);
        if (this.A.containsKey(strM140a)) {
            return this.A.get(strM140a);
        }
        UTPageEventObject uTPageEventObject = new UTPageEventObject();
        this.A.put(strM140a, uTPageEventObject);
        uTPageEventObject.setCacheKey(strM140a);
        return uTPageEventObject;
    }

    private synchronized void a(String str, UTPageEventObject uTPageEventObject) {
        this.A.put(str, uTPageEventObject);
    }

    synchronized void a(Object obj, String str, boolean z) {
        if (obj != null) {
            String strM140a = m140a(obj);
            if (strM140a != null && strM140a.equals(this.al)) {
                return;
            }
            if (this.al != null) {
                i.a("lost 2001", "Last page requires leave(" + this.al + ").");
            }
            UTPageEventObject uTPageEventObjectA = a(obj);
            if (!z && uTPageEventObjectA.isSkipPage()) {
                i.a("skip page[pageAppear]", "page name:" + obj.getClass().getSimpleName());
                return;
            }
            String h5Url = UTMIVariables.getInstance().getH5Url();
            if (h5Url != null) {
                try {
                    this.z.put("spm", Uri.parse(h5Url).getQueryParameter("spm"));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                UTMIVariables.getInstance().setH5Url(null);
            }
            String strB = b(obj);
            if (TextUtils.isEmpty(str)) {
                str = strB;
            }
            if (!TextUtils.isEmpty(uTPageEventObjectA.getPageName())) {
                str = uTPageEventObjectA.getPageName();
            }
            this.am = str;
            uTPageEventObjectA.setPageName(str);
            uTPageEventObjectA.setPageStayTimstamp(SystemClock.elapsedRealtime());
            uTPageEventObjectA.setRefPage(UTMIVariables.getInstance().getRefPage());
            uTPageEventObjectA.setPageAppearCalled();
            if (this.B != null) {
                Map<String, String> pageProperties = uTPageEventObjectA.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObjectA.setPageProperties(this.B);
                } else {
                    HashMap map = new HashMap();
                    map.putAll(pageProperties);
                    map.putAll(this.B);
                    uTPageEventObjectA.setPageProperties(map);
                }
            }
            this.B = null;
            this.al = m140a(obj);
            b(uTPageEventObjectA);
            a(m140a(obj), uTPageEventObjectA);
        } else {
            i.a("pageAppear", "The page object should not be null");
        }
    }

    private static String a(Uri uri) {
        List<String> queryParameters;
        if (uri == null || (queryParameters = uri.getQueryParameters(Constants.KEY_TTID)) == null) {
            return null;
        }
        for (String str : queryParameters) {
            if (!str.contains("@") && !str.contains("%40")) {
                return str;
            }
        }
        return null;
    }
}
