package com.bytedance.sdk.openadsdk.core.tj;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.sdk.component.xt.j.g;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes3.dex */
public class gq {
    private static final Set<String> ae;
    private static final Set<String> g;
    public static final Set<String> j;
    private static final Set<String> m;
    private static boolean oq;
    private static final Map<String, String> qv;
    private static final Set<String> tl;
    private static final Set<String> up;
    private static volatile boolean vl;
    private int xt;
    private static final Set<String> cw = new HashSet();
    private static final Set<String> r = new CopyOnWriteArraySet();

    static {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        up = copyOnWriteArraySet;
        m = new CopyOnWriteArraySet();
        ae = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        tl = copyOnWriteArraySet2;
        g = new CopyOnWriteArraySet();
        oq = false;
        qv = new HashMap();
        j = new CopyOnWriteArraySet();
        vl = false;
        copyOnWriteArraySet2.addAll(Arrays.asList(".*thefatherofsalmon\\.com.*@3", ".*qallzmx\\.quicklyopen\\.com.*@3", ".*fastappjump-drcn\\.hispace\\.hicloud\\.com.*@3", ".*fastappjump-drcn\\.hispace\\.dbankcloud\\.cn.*@3"));
        copyOnWriteArraySet.addAll(Arrays.asList("^hap://app", "^hwfastapp://", ".*thefatherofsalmon\\.com.*", ".*qallzmx\\.quicklyopen\\.com.*", ".*fastappjump-drcn\\.hispace\\.hicloud\\.com.*", ".*fastappjump-drcn\\.hispace\\.dbankcloud\\.cn.*"));
    }

    public gq(JSONObject jSONObject) {
        this.xt = jSONObject.optInt("block_auto_open");
    }

    public static void xt(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("turn_up_white_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                r.clear();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        r.add(strOptString);
                    }
                }
            }
        } catch (Exception unused) {
        }
        try {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("turn_up_black_list_1");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                up.clear();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        up.add(strOptString2);
                    }
                }
            }
        } catch (Exception unused2) {
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("turn_up_black_list_2");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                m.clear();
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    String strOptString3 = jSONArrayOptJSONArray3.optString(i3);
                    if (!TextUtils.isEmpty(strOptString3)) {
                        m.add(strOptString3);
                    }
                }
            }
        } catch (Exception unused3) {
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("url_report_rule_list");
                if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                    ae.clear();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                        String strOptString4 = jSONArrayOptJSONArray4.optString(i4);
                        if (!TextUtils.isEmpty(strOptString4)) {
                            ae.add(strOptString4);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("net_url_block_list");
                if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                    tl.clear();
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                        String strOptString5 = jSONArrayOptJSONArray5.optString(i5);
                        if (!TextUtils.isEmpty(strOptString5)) {
                            tl.add(strOptString5);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject.optJSONArray("dialog_black_list");
                if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
                    g.clear();
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray6.length(); i6++) {
                        String strOptString6 = jSONArrayOptJSONArray6.optString(i6);
                        if (!TextUtils.isEmpty(strOptString6)) {
                            g.add(strOptString6);
                        }
                    }
                }
            } catch (Exception unused4) {
            }
        }
        oq = true;
    }

    public void j(JSONObject jSONObject) {
        try {
            jSONObject.put("block_auto_open", this.xt);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static void j(com.bytedance.sdk.component.r.j.xt xtVar) {
        xtVar.j("turn_up_white_list", r);
        xtVar.j("turn_up_black_list_1", up);
        xtVar.j("turn_up_black_list_2", m);
        xtVar.j("url_report_rule_list", ae);
        xtVar.j("net_url_block_list", tl);
        xtVar.j("_turn_up_is_get_list", oq);
        xtVar.j("dialog_black_list", g);
    }

    public static int j(n nVar) {
        gq gqVarJm;
        if (nVar == null || (gqVarJm = nVar.jm()) == null) {
            return 0;
        }
        return gqVarJm.xt;
    }

    public static boolean j(WebView webView, AtomicInteger atomicInteger, com.bytedance.sdk.openadsdk.core.rn rnVar, String str, boolean z, boolean z2) {
        if (!str.startsWith("bytedance") && !str.startsWith("nativeapp") && !str.startsWith("bds")) {
            if (!com.bytedance.sdk.openadsdk.core.rn.uf.j(str, atomicInteger) && j(webView, atomicInteger, str, true)) {
                return true;
            }
            if (rnVar == null || !TextUtils.isEmpty(xt(str, cw)) || !TextUtils.isEmpty(xt(str, r))) {
                return false;
            }
            String strXt = xt(str, ae);
            if (!TextUtils.isEmpty(strXt)) {
                xt(rnVar.tl(), str, strXt);
            }
            String strJ = j(str, rnVar.up(z2), z, z2);
            if (!TextUtils.isEmpty(strJ) && oq) {
                j(rnVar.tl(), str, strJ);
            }
            if (!TextUtils.isEmpty(strJ)) {
                return true;
            }
        }
        return false;
    }

    private static boolean j(WebView webView, AtomicInteger atomicInteger, String str, boolean z) {
        if (TextUtils.isEmpty(str) || webView == null) {
            return false;
        }
        final String[] strArr = {""};
        try {
            final String path = Uri.parse(str).getPath();
            Map<String, String> map = qv;
            if (map.containsKey(path)) {
                return j(atomicInteger, map.get(path), str, webView, z);
            }
            if (!vl) {
                for (String str2 : com.bytedance.sdk.openadsdk.core.rn.h.j("cloud_path_check_res").xt("cloud_path_check_res", new HashSet())) {
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        qv.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
                Map<String, String> map2 = qv;
                if (map2.containsKey(path)) {
                    return j(atomicInteger, map2.get(path), str, webView, z);
                }
            }
            com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
            upVarXt.j(Uri.parse("https://scc.bytedance.com/scc_sdk/url_scan_v4").buildUpon().appendQueryParameter("aid", "1181").appendQueryParameter("device_platform", "android").appendQueryParameter("device_id", com.bytedance.sdk.openadsdk.core.kt.cw()).appendQueryParameter("scc_mode", ResIdentify.RES_TYPE_RAW).appendQueryParameter("scc_from", "App").toString());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(com.umeng.ccg.a.j, "common");
            jSONObject.put("url", str);
            jSONObject.put("extra", "");
            upVarXt.j(jSONObject);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.1
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                    try {
                        strArr[0] = new JSONObject(xtVar.r()).optJSONObject("data").optString("label");
                        if (TextUtils.isEmpty(strArr[0])) {
                            return;
                        }
                        if (gq.qv.size() > 1000) {
                            Iterator it = gq.qv.entrySet().iterator();
                            for (int i = 0; i < 200; i++) {
                                it.next();
                                it.remove();
                            }
                        }
                        gq.qv.put(path, strArr[0]);
                        if (!gq.vl) {
                            boolean unused = gq.vl = true;
                            com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.rn.h.j("cloud_path_check_res");
                                    xtVarJ.j();
                                    HashSet hashSet = new HashSet();
                                    for (Map.Entry entry : gq.qv.entrySet()) {
                                        hashSet.add(((String) entry.getKey()) + Constants.ACCEPT_TIME_SEPARATOR_SP + ((String) entry.getValue()));
                                    }
                                    xtVarJ.j("cloud_path_check_res", hashSet);
                                    boolean unused2 = gq.vl = false;
                                }
                            }, 1800000L);
                        }
                    } catch (Throwable unused2) {
                    }
                    countDownLatch.countDown();
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
            return j(atomicInteger, strArr[0], str, webView, z);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void xt(com.bytedance.sdk.component.r.j.xt xtVar) {
        Set<String> set = r;
        set.addAll(xtVar.xt("turn_up_white_list", set));
        Set<String> set2 = up;
        set2.addAll(xtVar.xt("turn_up_black_list_1", set2));
        Set<String> set3 = m;
        set3.addAll(xtVar.xt("turn_up_black_list_2", set3));
        Set<String> set4 = ae;
        set4.addAll(xtVar.xt("url_report_rule_list", set4));
        Set<String> set5 = tl;
        set5.addAll(xtVar.xt("net_url_block_list", set5));
        oq = xtVar.xt("_turn_up_is_get_list", false);
        Set<String> set6 = g;
        set6.addAll(xtVar.xt("dialog_black_list", set6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String xt(String str, Set<String> set) {
        if (str == null) {
            return null;
        }
        try {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2) && Pattern.compile(str2).matcher(str).find()) {
                    return str2;
                }
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("JumpModel", e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean j(java.util.concurrent.atomic.AtomicInteger r1, java.lang.String r2, java.lang.String r3, android.webkit.WebView r4, boolean r5) {
        /*
            r3 = 0
            if (r4 != 0) goto L4
            return r3
        L4:
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 == 0) goto Lb
            return r3
        Lb:
            if (r1 != 0) goto Le
            return r3
        Le:
            int r5 = r1.get()
            r0 = 1
            if (r5 != r0) goto L16
            return r0
        L16:
            int r5 = r2.hashCode()
            switch(r5) {
                case -284840886: goto L3c;
                case 3181155: goto L32;
                case 93818879: goto L28;
                case 113101865: goto L1e;
                default: goto L1d;
            }
        L1d:
            goto L46
        L1e:
            java.lang.String r5 = "white"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L46
            r2 = 3
            goto L47
        L28:
            java.lang.String r5 = "black"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L46
            r2 = 0
            goto L47
        L32:
            java.lang.String r5 = "gray"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L46
            r2 = 2
            goto L47
        L3c:
            java.lang.String r5 = "unknown"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L46
            r2 = 1
            goto L47
        L46:
            r2 = -1
        L47:
            if (r2 == 0) goto L4a
            return r3
        L4a:
            r1.set(r0)
            android.content.Context r1 = r4.getContext()
            r2 = 0
            com.bytedance.sdk.openadsdk.core.rn.m.j(r1, r2, r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.tj.gq.j(java.util.concurrent.atomic.AtomicInteger, java.lang.String, java.lang.String, android.webkit.WebView, boolean):boolean");
    }

    public static void xt(final n nVar, final String str, final String str2) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.4
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("aid", nVar.so());
                jSONObject2.put("cid", nVar.fs());
                jSONObject2.put("req_id", nVar.ej());
                jSONObject2.put("customer_id", com.bytedance.sdk.openadsdk.core.rn.uf.qv(nVar));
                jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, jSONObject2.toString());
                jSONObject.putOpt("pattern", str2);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_url_report_rule").tl(nVar.os()).xt(jSONObject.toString());
            }
        }, "stats_url_report_rule");
    }

    public static com.bytedance.sdk.component.xt.j.g xt() {
        return new com.bytedance.sdk.component.xt.j.g() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.5
            @Override // com.bytedance.sdk.component.xt.j.g
            public com.bytedance.sdk.component.xt.j.av j(g.j jVar) throws IOException {
                String str;
                com.bytedance.sdk.component.xt.j.av avVarJ = jVar.j(jVar.j());
                String str2 = "";
                final String strJ = avVarJ.j("csj-location-record", "");
                final String strJ2 = avVarJ.j("csj-source-from", "");
                final String strJ3 = avVarJ.j("csj-extra-info", "");
                if (avVarJ.cw() == 8848) {
                    final String strUp = avVarJ.up();
                    com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.5.1
                        @Override // com.bytedance.sdk.openadsdk.vl.j.j
                        public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("url", strUp);
                            jSONObject.putOpt("sourceFrom", strJ2);
                            jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, strJ3);
                            return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_net_block_url").xt(jSONObject.toString());
                        }
                    }, "stats_net_block_url");
                }
                int i = 0;
                try {
                    String[] strArrJ = gq.j(strJ);
                    if (strArrJ == null || strArrJ.length <= 1) {
                        str = "";
                    } else {
                        String str3 = strArrJ[0];
                        try {
                            str = strArrJ[strArrJ.length - 1];
                            str2 = str3;
                        } catch (Exception unused) {
                            str = "";
                            str2 = str3;
                        }
                    }
                    try {
                        i = Integer.parseInt(strJ2);
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    str = "";
                }
                final String str4 = str2;
                final String str5 = str;
                if (TextUtils.isEmpty(strJ) || i == 0 || !TextUtils.isEmpty(gq.xt(str4, gq.r))) {
                    return avVarJ;
                }
                com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.5.2
                    @Override // com.bytedance.sdk.openadsdk.vl.j.j
                    public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("url", strJ);
                        jSONObject.putOpt("sourceFrom", strJ2);
                        jSONObject.putOpt("sourceUrl", str4);
                        jSONObject.putOpt("destUrl", str5);
                        jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, strJ3);
                        return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_net_locations_url").xt(jSONObject.toString());
                    }
                }, "stats_net_locations_url");
                return avVarJ;
            }
        };
    }

    public static boolean j(WebView webView, AtomicInteger atomicInteger, com.bytedance.sdk.openadsdk.core.rn rnVar, WebResourceRequest webResourceRequest, boolean z, boolean z2) {
        Uri url;
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
            return false;
        }
        return j(webView, atomicInteger, rnVar, url.toString(), z, z2);
    }

    public static boolean j(final com.bytedance.sdk.openadsdk.core.rn rnVar, final int i, final String str) {
        final String strXt = xt(str, g);
        boolean z = (oq && TextUtils.isEmpty(strXt)) ? false : true;
        final boolean z2 = z;
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("url", str);
                    jSONObject.putOpt("type", Integer.valueOf(i));
                    jSONObject.putOpt("is_block", Boolean.valueOf(z2));
                    jSONObject.putOpt("is_get_setting", Boolean.valueOf(gq.oq));
                    jSONObject.putOpt("pattern", strXt);
                    jSONObject.putOpt("customer_id", com.bytedance.sdk.openadsdk.core.rn.uf.qv(rnVar.tl()));
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_dialog_report_rule").tl(rnVar.tl().os()).xt(jSONObject.toString());
                } catch (Throwable unused) {
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt();
                }
            }
        }, "stats_dialog_report_rule");
        return z;
    }

    private static String j(String str, int i, boolean z, boolean z2) {
        boolean z3 = (!z2 || str.startsWith("http://") || str.startsWith("https://")) ? false : true;
        if (i == 1) {
            if (oq) {
                return xt(str, m);
            }
            return null;
        }
        if (i == 2) {
            if (!oq) {
                if (z) {
                    return "local://no-setting";
                }
                return null;
            }
            if (z3) {
                return "local://short-internal";
            }
            String strXt = xt(str, up);
            if (!TextUtils.isEmpty(strXt)) {
                return strXt;
            }
            String strXt2 = xt(str, m);
            if (TextUtils.isEmpty(strXt2)) {
                return null;
            }
            return strXt2;
        }
        if (i != 3) {
            return null;
        }
        if (z || !oq) {
            return "local://preload-setting:" + oq;
        }
        if (z3) {
            return "local://short-internal";
        }
        String strXt3 = xt(str, up);
        if (!TextUtils.isEmpty(strXt3)) {
            return strXt3;
        }
        String strXt4 = xt(str, m);
        if (TextUtils.isEmpty(strXt4)) {
            return null;
        }
        return strXt4;
    }

    public static void j(final n nVar, final String str, final String str2) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.gq.3
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("aid", nVar.so());
                jSONObject2.put("cid", nVar.fs());
                jSONObject2.put("req_id", nVar.ej());
                jSONObject2.put("customer_id", com.bytedance.sdk.openadsdk.core.rn.uf.qv(nVar));
                jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, jSONObject2.toString());
                jSONObject.putOpt("pattern", str2);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_block_report").tl(nVar.os()).xt(jSONObject.toString());
            }
        }, "stats_block_report");
    }

    public static Set<String> j() {
        return tl;
    }

    public static String[] j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.substring(1, str.length() - 1).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }
}
