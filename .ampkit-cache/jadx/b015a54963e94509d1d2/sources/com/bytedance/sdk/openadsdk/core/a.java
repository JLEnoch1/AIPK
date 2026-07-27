package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.baidu.mapapi.SDKInitializer;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.gx;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.b;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.wf;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.tools.LogAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.bd;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes3.dex */
public class a implements s<com.bytedance.sdk.openadsdk.core.jy.j> {
    private static final AtomicInteger xt = new AtomicInteger(0);
    private AtomicLong cw = new AtomicLong(0);
    private final Context j;

    public static class cw {
        public final b cw;
        public final int j;
        public final String xt;

        private cw(int i, String str, b bVar) {
            this.j = i;
            this.xt = str;
            this.cw = bVar;
        }

        public static cw j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            b bVar = new b();
            if (jSONObjectOptJSONObject != null) {
                try {
                    bVar.j(jSONObjectOptJSONObject.optBoolean("is_open"));
                    bVar.j(jSONObjectOptJSONObject.optString("req_id"));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
            return new cw(iOptInt, strOptString, bVar);
        }
    }

    public static class j {
        final String ae;
        final long cw;
        final String g;
        final int j;
        final int m;
        final ArrayList<Integer> oq;
        final int r;
        public final com.bytedance.sdk.openadsdk.core.tj.j tl;
        final String up;
        final long xt;

        private j(String str, int i, int i2, String str2, int i3, String str3, com.bytedance.sdk.openadsdk.core.tj.j jVar, long j, long j2, ArrayList<Integer> arrayList) {
            this.j = i;
            this.r = i2;
            this.up = str2;
            this.ae = str3;
            this.tl = jVar;
            this.g = str;
            this.m = i3;
            this.xt = j;
            this.cw = j2;
            this.oq = arrayList;
        }

        public static j j(JSONObject jSONObject) {
            return j(jSONObject, null, null);
        }

        public static j j(JSONObject jSONObject, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar) {
            Object obj;
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString(IBaseDBOperator.ORDER_BY_DESC);
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt(MediationConstant.KEY_REASON);
            Pair<com.bytedance.sdk.openadsdk.core.tj.j, ArrayList<Integer>> pairJ = com.bytedance.sdk.openadsdk.core.j.j(jSONObject, xtVar, ndVar, jOptLong2);
            if (pairJ != null && (obj = pairJ.first) != null) {
                ((com.bytedance.sdk.openadsdk.core.tj.j) obj).j(jSONObject.optLong("request_after"));
            }
            return pairJ == null ? new j(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new j(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.tj.j) pairJ.first, jOptLong, jOptLong2, (ArrayList) pairJ.second);
        }
    }

    public static class r {
        public final wf cw;
        public final int j;
        public final boolean xt;

        private r(int i, boolean z, wf wfVar) {
            this.j = i;
            this.xt = z;
            this.cw = wfVar;
        }

        public static r j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            wf wfVar = new wf();
            if (jSONObjectOptJSONObject != null) {
                try {
                    wfVar.j(jSONObjectOptJSONObject.optInt(MediationConstant.KEY_REASON));
                    wfVar.xt(jSONObjectOptJSONObject.optInt("corp_type"));
                    wfVar.cw(jSONObjectOptJSONObject.optInt(MediationConstant.REWARD_AMOUNT));
                    wfVar.j(jSONObjectOptJSONObject.optString(MediationConstant.REWARD_NAME));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
            return new r(iOptInt, zOptBoolean, wfVar);
        }
    }

    public static class xt {
        public final int j;
        public final boolean xt;

        private xt(int i, boolean z) {
            this.j = i;
            this.xt = z;
        }

        public static xt j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new xt(jSONObject.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE), jSONObject.optBoolean("result"));
        }
    }

    a(Context context) {
        this.j = context;
    }

    private boolean cw(String str) {
        if (com.bytedance.sdk.openadsdk.core.ws.cw.cw()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.ws.cw.xt(str)) {
            return false;
        }
        String strR = com.bytedance.sdk.openadsdk.core.ws.cw.r();
        if (!TextUtils.isEmpty(strR)) {
            com.bytedance.sdk.openadsdk.core.kt.ws.j(strR, System.currentTimeMillis(), true);
        }
        return true;
    }

    private boolean xt(int i) {
        return i == 3 || i == 4;
    }

    private boolean xt(String str) {
        if (com.bytedance.sdk.openadsdk.core.ws.cw.j()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.ws.cw.j(str)) {
            return false;
        }
        String strXt = com.bytedance.sdk.openadsdk.core.ws.cw.xt();
        if (!TextUtils.isEmpty(strXt)) {
            com.bytedance.sdk.openadsdk.core.kt.ws.j(strXt, System.currentTimeMillis(), false);
        }
        return true;
    }

    public void r(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, s.xt xtVar2) {
        xt(xtVar, ndVar, i, xtVar2, "/api/ad/union/sdk/get_ads/", 5);
    }

    public void up(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar, final int i, s.xt xtVar2) {
        final com.bytedance.sdk.openadsdk.core.j.j jVar = new com.bytedance.sdk.openadsdk.core.j.j(xtVar2);
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("bid_p_f") { // from class: com.bytedance.sdk.openadsdk.core.a.22
            @Override // java.lang.Runnable
            public void run() {
                a.this.j(xtVar, ndVar, i, jVar, "/api/ad/union/server_bidding/pre_fetch/", 1);
            }
        });
    }

    private boolean r(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        return xtVar != null && xtVar.ae() == 320 && xtVar.m() == 640;
    }

    private void r(String str) {
        com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
        cwVarCw.j(str);
        cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.18
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void cw(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar, final int i, s.xt xtVar2) {
        final com.bytedance.sdk.openadsdk.core.j.j jVar = new com.bytedance.sdk.openadsdk.core.j.j(xtVar2);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("bid_g_m") { // from class: com.bytedance.sdk.openadsdk.core.a.23
                @Override // java.lang.Runnable
                public void run() {
                    a.this.j(xtVar, ndVar, i, jVar, "/api/ad/union/server_bidding/get_materials/", 3);
                }
            });
        } else {
            j(xtVar, ndVar, i, jVar, "/api/ad/union/server_bidding/get_materials/", 3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void xt(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar, final int i, s.xt xtVar2) {
        final com.bytedance.sdk.openadsdk.core.j.j jVar = new com.bytedance.sdk.openadsdk.core.j.j(xtVar2);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("bid_pre") { // from class: com.bytedance.sdk.openadsdk.core.a.11
                @Override // java.lang.Runnable
                public void run() {
                    a.this.j(xtVar, ndVar, i, jVar, "/api/ad/union/server_bidding/pre_cache/", 2);
                }
            });
        } else {
            j(xtVar, ndVar, i, jVar, "/api/ad/union/server_bidding/pre_cache/", 2);
        }
    }

    private static String cw(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        String strA = oq.i().a();
        String strM = oq.i().m();
        oq.i().xt((String) null);
        String strF = xtVar != null ? xtVar.f() : null;
        if (TextUtils.isEmpty(strA)) {
            return j(strF, strM);
        }
        try {
            if (!TextUtils.isEmpty(strA) && strA.contains("game_adapter_did")) {
                strA = j(new JSONArray(strA)).toString();
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        if (TextUtils.isEmpty(strF)) {
            return j(strA, strM);
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(strF);
            int length = jSONArray.length();
            boolean z = false;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("name", null);
                    if (TextUtils.equals("is_shake_ads", strOptString)) {
                        if (TextUtils.equals(strM, "0")) {
                            jSONObject.put("value", "0");
                            oq.i().xt("0");
                        } else {
                            oq.i().xt(jSONObject.optString("value"));
                        }
                        z = true;
                    }
                    hashSet.add(strOptString);
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(strA);
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    if (jSONObject2 != null) {
                        String strOptString2 = jSONObject2.optString("name", null);
                        if (!hashSet.contains(strOptString2)) {
                            if (TextUtils.equals("is_shake_ads", strOptString2)) {
                                if (TextUtils.equals(strM, "0")) {
                                    jSONObject2.put("value", "0");
                                    oq.i().xt("0");
                                } else {
                                    oq.i().xt(jSONObject2.optString("value"));
                                }
                                z = true;
                            }
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                if (!z) {
                    jSONArray = xt(jSONArray, strM);
                }
                return j(j(jSONArray), strM).toString();
            } catch (Throwable unused) {
                return j(strF, strM);
            }
        } catch (Throwable unused2) {
            return j(strA, strM);
        }
    }

    private void xt(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar, final int i, final s.xt xtVar2, String str, final int i2) {
        final com.bytedance.sdk.openadsdk.core.tj.xt xtVar3 = new com.bytedance.sdk.openadsdk.core.tj.xt();
        xtVar3.j(xtVar);
        try {
            if (j(xtVar, xtVar3, xtVar2, i2 == 5, ndVar, i)) {
                return;
            }
            com.bytedance.sdk.component.g.xt.up upVarJ = j(xtVar, ndVar, i, xtVar2, str, i2, xtVar3);
            if (upVarJ == null) {
                xtVar3.j(-15);
                xtVar2.j(-15, g.j(-15), xtVar3);
            } else {
                upVarJ.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.19
                    @Override // com.bytedance.sdk.component.g.j.j
                    public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar4) {
                        a.this.j(rVar, xtVar4, xtVar3, xtVar2, xtVar, ndVar, i, i2);
                    }

                    @Override // com.bytedance.sdk.component.g.j.j
                    public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                        a.this.j(rVar, iOException, xtVar3, xtVar2);
                    }
                });
                com.bytedance.sdk.openadsdk.core.r.j().cw();
                j();
            }
        } catch (Throwable th) {
            j(th, xtVar3, xtVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x029c A[Catch: all -> 0x036e, TryCatch #2 {all -> 0x036e, blocks: (B:4:0x0017, B:7:0x0022, B:11:0x0031, B:13:0x0037, B:16:0x0043, B:17:0x0048, B:18:0x004c, B:22:0x0054, B:24:0x0058, B:26:0x005d, B:28:0x0065, B:53:0x00da, B:57:0x0108, B:74:0x01a8, B:76:0x01b1, B:78:0x01bb, B:80:0x01c1, B:83:0x01ca, B:85:0x01d0, B:86:0x01d9, B:88:0x01e3, B:89:0x01f0, B:92:0x01fe, B:95:0x0216, B:96:0x021f, B:98:0x023b, B:101:0x0268, B:103:0x026c, B:105:0x0274, B:107:0x029c, B:108:0x02a1, B:112:0x02c3, B:115:0x02ea, B:116:0x02fa, B:118:0x0305, B:120:0x032c, B:123:0x0334, B:125:0x0349, B:127:0x034d, B:124:0x033c, B:129:0x0359, B:133:0x0362, B:93:0x0205, B:32:0x007a, B:34:0x007e, B:8:0x0027), top: B:143:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0305 A[Catch: all -> 0x036e, TryCatch #2 {all -> 0x036e, blocks: (B:4:0x0017, B:7:0x0022, B:11:0x0031, B:13:0x0037, B:16:0x0043, B:17:0x0048, B:18:0x004c, B:22:0x0054, B:24:0x0058, B:26:0x005d, B:28:0x0065, B:53:0x00da, B:57:0x0108, B:74:0x01a8, B:76:0x01b1, B:78:0x01bb, B:80:0x01c1, B:83:0x01ca, B:85:0x01d0, B:86:0x01d9, B:88:0x01e3, B:89:0x01f0, B:92:0x01fe, B:95:0x0216, B:96:0x021f, B:98:0x023b, B:101:0x0268, B:103:0x026c, B:105:0x0274, B:107:0x029c, B:108:0x02a1, B:112:0x02c3, B:115:0x02ea, B:116:0x02fa, B:118:0x0305, B:120:0x032c, B:123:0x0334, B:125:0x0349, B:127:0x034d, B:124:0x033c, B:129:0x0359, B:133:0x0362, B:93:0x0205, B:32:0x007a, B:34:0x007e, B:8:0x0027), top: B:143:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[Catch: all -> 0x036e, TRY_ENTER, TryCatch #2 {all -> 0x036e, blocks: (B:4:0x0017, B:7:0x0022, B:11:0x0031, B:13:0x0037, B:16:0x0043, B:17:0x0048, B:18:0x004c, B:22:0x0054, B:24:0x0058, B:26:0x005d, B:28:0x0065, B:53:0x00da, B:57:0x0108, B:74:0x01a8, B:76:0x01b1, B:78:0x01bb, B:80:0x01c1, B:83:0x01ca, B:85:0x01d0, B:86:0x01d9, B:88:0x01e3, B:89:0x01f0, B:92:0x01fe, B:95:0x0216, B:96:0x021f, B:98:0x023b, B:101:0x0268, B:103:0x026c, B:105:0x0274, B:107:0x029c, B:108:0x02a1, B:112:0x02c3, B:115:0x02ea, B:116:0x02fa, B:118:0x0305, B:120:0x032c, B:123:0x0334, B:125:0x0349, B:127:0x034d, B:124:0x033c, B:129:0x0359, B:133:0x0362, B:93:0x0205, B:32:0x007a, B:34:0x007e, B:8:0x0027), top: B:143:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0359 A[Catch: all -> 0x036e, TryCatch #2 {all -> 0x036e, blocks: (B:4:0x0017, B:7:0x0022, B:11:0x0031, B:13:0x0037, B:16:0x0043, B:17:0x0048, B:18:0x004c, B:22:0x0054, B:24:0x0058, B:26:0x005d, B:28:0x0065, B:53:0x00da, B:57:0x0108, B:74:0x01a8, B:76:0x01b1, B:78:0x01bb, B:80:0x01c1, B:83:0x01ca, B:85:0x01d0, B:86:0x01d9, B:88:0x01e3, B:89:0x01f0, B:92:0x01fe, B:95:0x0216, B:96:0x021f, B:98:0x023b, B:101:0x0268, B:103:0x026c, B:105:0x0274, B:107:0x029c, B:108:0x02a1, B:112:0x02c3, B:115:0x02ea, B:116:0x02fa, B:118:0x0305, B:120:0x032c, B:123:0x0334, B:125:0x0349, B:127:0x034d, B:124:0x033c, B:129:0x0359, B:133:0x0362, B:93:0x0205, B:32:0x007a, B:34:0x007e, B:8:0x0027), top: B:143:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[Catch: all -> 0x036e, TryCatch #2 {all -> 0x036e, blocks: (B:4:0x0017, B:7:0x0022, B:11:0x0031, B:13:0x0037, B:16:0x0043, B:17:0x0048, B:18:0x004c, B:22:0x0054, B:24:0x0058, B:26:0x005d, B:28:0x0065, B:53:0x00da, B:57:0x0108, B:74:0x01a8, B:76:0x01b1, B:78:0x01bb, B:80:0x01c1, B:83:0x01ca, B:85:0x01d0, B:86:0x01d9, B:88:0x01e3, B:89:0x01f0, B:92:0x01fe, B:95:0x0216, B:96:0x021f, B:98:0x023b, B:101:0x0268, B:103:0x026c, B:105:0x0274, B:107:0x029c, B:108:0x02a1, B:112:0x02c3, B:115:0x02ea, B:116:0x02fa, B:118:0x0305, B:120:0x032c, B:123:0x0334, B:125:0x0349, B:127:0x034d, B:124:0x033c, B:129:0x0359, B:133:0x0362, B:93:0x0205, B:32:0x007a, B:34:0x007e, B:8:0x0027), top: B:143:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:35:0x0081, B:37:0x009c, B:39:0x00a3, B:41:0x00b1, B:43:0x00b8, B:45:0x00be, B:46:0x00c3, B:48:0x00c9, B:50:0x00cf, B:52:0x00d5), top: B:139:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3 A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:35:0x0081, B:37:0x009c, B:39:0x00a3, B:41:0x00b1, B:43:0x00b8, B:45:0x00be, B:46:0x00c3, B:48:0x00c9, B:50:0x00cf, B:52:0x00d5), top: B:139:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:35:0x0081, B:37:0x009c, B:39:0x00a3, B:41:0x00b1, B:43:0x00b8, B:45:0x00be, B:46:0x00c3, B:48:0x00c9, B:50:0x00cf, B:52:0x00d5), top: B:139:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:35:0x0081, B:37:0x009c, B:39:0x00a3, B:41:0x00b1, B:43:0x00b8, B:45:0x00be, B:46:0x00c3, B:48:0x00c9, B:50:0x00cf, B:52:0x00d5), top: B:139:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5 A[Catch: all -> 0x00da, TRY_LEAVE, TryCatch #0 {all -> 0x00da, blocks: (B:35:0x0081, B:37:0x009c, B:39:0x00a3, B:41:0x00b1, B:43:0x00b8, B:45:0x00be, B:46:0x00c3, B:48:0x00c9, B:50:0x00cf, B:52:0x00d5), top: B:139:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0178 A[Catch: all -> 0x036c, TryCatch #1 {all -> 0x036c, blocks: (B:60:0x0141, B:61:0x015b, B:65:0x016b, B:67:0x0178, B:68:0x017d, B:72:0x018a), top: B:141:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b1 A[Catch: all -> 0x036e, TryCatch #2 {all -> 0x036e, blocks: (B:4:0x0017, B:7:0x0022, B:11:0x0031, B:13:0x0037, B:16:0x0043, B:17:0x0048, B:18:0x004c, B:22:0x0054, B:24:0x0058, B:26:0x005d, B:28:0x0065, B:53:0x00da, B:57:0x0108, B:74:0x01a8, B:76:0x01b1, B:78:0x01bb, B:80:0x01c1, B:83:0x01ca, B:85:0x01d0, B:86:0x01d9, B:88:0x01e3, B:89:0x01f0, B:92:0x01fe, B:95:0x0216, B:96:0x021f, B:98:0x023b, B:101:0x0268, B:103:0x026c, B:105:0x0274, B:107:0x029c, B:108:0x02a1, B:112:0x02c3, B:115:0x02ea, B:116:0x02fa, B:118:0x0305, B:120:0x032c, B:123:0x0334, B:125:0x0349, B:127:0x034d, B:124:0x033c, B:129:0x0359, B:133:0x0362, B:93:0x0205, B:32:0x007a, B:34:0x007e, B:8:0x0027), top: B:143:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, boolean z, int i2) {
        String strXt;
        int i3;
        int iCw;
        String strAe;
        JSONObject jSONObjectJ;
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2;
        String[] strArrJ;
        String strConcat;
        String str;
        String str2;
        int i4;
        long jCurrentTimeMillis;
        String strUp;
        String strM;
        JSONObject jSONObject;
        String strJ;
        int i5;
        int iJ;
        JSONObject jSONObject2 = new JSONObject();
        if (ndVar != null) {
            try {
                if (TextUtils.isEmpty(ndVar.xt())) {
                    strXt = com.bytedance.sdk.openadsdk.core.rn.uf.tl();
                    if (xtVar != null && xtVar.v() != null) {
                        iJ = com.bytedance.sdk.openadsdk.core.wq.j.m.j(xtVar.v());
                        if (iJ != 1) {
                            jSONObject2.put("req_type", 1);
                        } else if (iJ != 3) {
                            jSONObject2.put("req_type", -1);
                        } else {
                            jSONObject2.put("req_type", 3);
                        }
                    }
                    if (i == 7) {
                        if (ndVar != null && (i5 = ndVar.j) > 0) {
                            jSONObject2.put("req_type", i5);
                        }
                        if (ndVar != null && !TextUtils.isEmpty(ndVar.xt)) {
                            jSONObject2.put("pre_sessions", ndVar.xt);
                            jSONObject2.put("play_again_count", ndVar.cw);
                        }
                    } else if (i == 8 && ndVar != null && (i3 = ndVar.j) > 0) {
                        jSONObject2.put("req_type", i3);
                    }
                    try {
                        strUp = com.bytedance.sdk.openadsdk.core.cw.up.j().up();
                        strM = com.bytedance.sdk.openadsdk.core.cw.up.j().m();
                        jSONObject = new JSONObject();
                        if (!TextUtils.isEmpty(strUp)) {
                            jSONObject.putOpt("version", strUp);
                        }
                        if (xtVar != null) {
                            strJ = com.bytedance.sdk.openadsdk.core.rn.uf.j(xtVar.i());
                            if (!TextUtils.isEmpty(strJ)) {
                                jSONObject.put("external_ab_vid", strJ);
                            }
                        } else {
                            strJ = null;
                        }
                        if (!TextUtils.isEmpty(strM)) {
                            jSONObject.putOpt(RemoteMessageConst.MessageBody.PARAM, strM);
                        }
                        if (!TextUtils.isEmpty(strUp) || !TextUtils.isEmpty(strJ) || !TextUtils.isEmpty(strM)) {
                            jSONObject2.put("abtest", jSONObject);
                        }
                    } catch (Throwable unused) {
                    }
                    jSONObject2.put("request_id", strXt);
                    jSONObject2.put("ad_sdk_version", h.cw);
                    jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
                    jSONObject2.put("is_plugin", h.j());
                    jSONObject2.put("sdk_boost_type", com.bytedance.sdk.openadsdk.core.r.j.r());
                    jSONObject2.put("is_use_tt_video", !h.r() ? 1 : 2);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.core.live.xt xtVarJ = com.bytedance.sdk.openadsdk.core.live.xt.j();
                    iCw = xtVarJ.cw();
                    jSONObject2.put("live_sdk_status", iCw);
                    jSONObject2.put("live_auth_status", xtVarJ.up());
                    jSONObject2.put("live_sdk_config", xtVarJ.tl());
                    jSONObject2.put("live_ad_click_count", xtVarJ.m());
                    oq.i().ws();
                    if (iCw != 2) {
                        try {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            jSONObject2.put("app_start_time", jElapsedRealtime - Process.getStartElapsedRealtime());
                            jSONObject2.put("live_last_init_time", jElapsedRealtime - xtVarJ.g());
                        } catch (Throwable unused2) {
                        }
                    }
                    jSONObject2.put("csj_type", !oq.i().nd() ? 1 : 0);
                    strAe = xtVarJ.ae();
                    if (!TextUtils.isEmpty(strAe)) {
                        jSONObject2.put("live_plugin_version", strAe);
                    }
                    ndVar.j("liveInfo", System.currentTimeMillis() - jCurrentTimeMillis2, i2 != 5);
                    jSONObject2.put("source_type", "app");
                    jSONObject2.put("logsdk_version", com.bytedance.sdk.openadsdk.core.cw.r.j().up(i));
                    jSONObject2.put("app", com.bytedance.sdk.openadsdk.core.rn.oq.xt(i));
                    jSONObjectJ = com.bytedance.sdk.openadsdk.core.cw.j.j(this.j, i);
                    if (jSONObjectJ == null) {
                        if (!v.xt().aq() && !com.bytedance.sdk.openadsdk.core.qv.g.cw()) {
                            jSONObjectJ.remove("free_space");
                        }
                        xtVar2 = xtVar;
                        if (xtVar2 != null && xtVar.az() > 0) {
                            jSONObjectJ.put("orientation", xtVar.az());
                        }
                        if (p.cw() > 0) {
                            jSONObjectJ.put("screenshot_time", String.valueOf(p.cw()));
                        }
                        if (com.bytedance.sdk.openadsdk.core.cw.r.j().ae(i)) {
                            jSONObjectJ.put("wifi_signal", "unknown");
                            jSONObjectJ.put("cellular_signal", "unknown");
                        } else {
                            jSONObjectJ.put("wifi_signal", com.bytedance.sdk.openadsdk.core.rn.oq.j(0));
                            jSONObjectJ.put("cellular_signal", com.bytedance.sdk.openadsdk.core.rn.oq.j(1));
                        }
                        if (i2 != 4) {
                            jSONObjectJ.put("sof_chara", com.bytedance.sdk.openadsdk.core.rn.v.r());
                        }
                        com.bytedance.sdk.openadsdk.core.rn.jy.j(jSONObjectJ);
                        jSONObjectJ.put("cpu_arch", com.bytedance.sdk.openadsdk.core.rn.v.qv());
                        jSONObjectJ.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, com.bytedance.sdk.openadsdk.core.a.j.j().m());
                    } else {
                        xtVar2 = xtVar;
                    }
                    jSONObject2.put(ConstantHelper.LOG_DE, jSONObjectJ);
                    jSONObject2.put("pan_code_serial", "1000");
                    jSONObject2.put(bd.m, j(xtVar2, i));
                    jSONObject2.put(bd.d, com.bytedance.sdk.openadsdk.core.rn.uf.ae());
                    jSONObject2.put("channel", h.m);
                    strArrJ = com.bytedance.sdk.openadsdk.core.cw.j.j(i);
                    strConcat = "";
                    if (strArrJ != null || strArrJ.length < 2) {
                        str = "";
                        str2 = str;
                    } else {
                        str2 = strArrJ[0];
                        str = strArrJ[1];
                    }
                    jSONObject2.put("ip", str2);
                    jSONObject2.put("client_ipv6", str);
                    jSONObject2.put("client_ipv4", com.bytedance.sdk.openadsdk.core.cw.j.j(str2, i));
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(j(xtVar2, i, ndVar));
                    jSONObject2.put("adslots", jSONArray);
                    i4 = ndVar.jy;
                    if (i4 > 0) {
                        jSONObject2.put("load_ad_api", i4);
                    }
                    com.bytedance.sdk.openadsdk.core.cw.j.j(jSONObject2, i);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("start2req_time", SystemClock.elapsedRealtime() - tj.up);
                    jSONObject3.put("start_type", !tj.xt.get() ? 0 : 1);
                    jSONObject3.put("show_count", com.bytedance.sdk.openadsdk.core.jy.cw.j);
                    jSONObject2.put("ads_parameter", jSONObject3);
                    j(jSONObject2, ndVar);
                    jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    jSONObject2.put("ts", jCurrentTimeMillis);
                    if (xtVar.r() != null && strXt != null) {
                        strConcat = String.valueOf(jCurrentTimeMillis).concat(xtVar.r()).concat(strXt);
                    }
                    jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.up.xt(strConcat));
                    if (i2 == 4) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        jSONObject2.putOpt("has_pre_fetch", Boolean.valueOf(v.xt().j(xtVar.r())));
                        if (v.xt().xt(xtVar.r())) {
                            j(7 == xtVar.kt(), jSONObject2, xtVar.r());
                        } else {
                            com.bytedance.sdk.openadsdk.core.kt.ws.j().j(xtVar.r(), (String) null, (String) null, true);
                        }
                        ch chVar = ndVar.ws;
                        if (chVar != null) {
                            chVar.j("precache_time", System.currentTimeMillis() - jCurrentTimeMillis3);
                        }
                    }
                    if (!z) {
                        jSONObject2.put("ad_sdk_version", h.cw);
                        return jSONObject2;
                    }
                    if (i2 == 3) {
                        jSONObject2.put("material_keys", com.bytedance.sdk.openadsdk.core.rn.uf.j(xtVar));
                    }
                } else {
                    strXt = ndVar.xt();
                    if (xtVar != null) {
                        iJ = com.bytedance.sdk.openadsdk.core.wq.j.m.j(xtVar.v());
                        if (iJ != 1) {
                        }
                    }
                    if (i == 7) {
                    }
                    strUp = com.bytedance.sdk.openadsdk.core.cw.up.j().up();
                    strM = com.bytedance.sdk.openadsdk.core.cw.up.j().m();
                    jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(strUp)) {
                    }
                    if (xtVar != null) {
                    }
                    if (!TextUtils.isEmpty(strM)) {
                    }
                    if (!TextUtils.isEmpty(strUp)) {
                        jSONObject2.put("abtest", jSONObject);
                        jSONObject2.put("request_id", strXt);
                        jSONObject2.put("ad_sdk_version", h.cw);
                        jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
                        jSONObject2.put("is_plugin", h.j());
                        jSONObject2.put("sdk_boost_type", com.bytedance.sdk.openadsdk.core.r.j.r());
                        jSONObject2.put("is_use_tt_video", !h.r() ? 1 : 2);
                        long jCurrentTimeMillis22 = System.currentTimeMillis();
                        com.bytedance.sdk.openadsdk.core.live.xt xtVarJ2 = com.bytedance.sdk.openadsdk.core.live.xt.j();
                        iCw = xtVarJ2.cw();
                        jSONObject2.put("live_sdk_status", iCw);
                        jSONObject2.put("live_auth_status", xtVarJ2.up());
                        jSONObject2.put("live_sdk_config", xtVarJ2.tl());
                        jSONObject2.put("live_ad_click_count", xtVarJ2.m());
                        oq.i().ws();
                        if (iCw != 2) {
                        }
                        jSONObject2.put("csj_type", !oq.i().nd() ? 1 : 0);
                        strAe = xtVarJ2.ae();
                        if (!TextUtils.isEmpty(strAe)) {
                        }
                        ndVar.j("liveInfo", System.currentTimeMillis() - jCurrentTimeMillis22, i2 != 5);
                        jSONObject2.put("source_type", "app");
                        jSONObject2.put("logsdk_version", com.bytedance.sdk.openadsdk.core.cw.r.j().up(i));
                        jSONObject2.put("app", com.bytedance.sdk.openadsdk.core.rn.oq.xt(i));
                        jSONObjectJ = com.bytedance.sdk.openadsdk.core.cw.j.j(this.j, i);
                        if (jSONObjectJ == null) {
                        }
                        jSONObject2.put(ConstantHelper.LOG_DE, jSONObjectJ);
                        jSONObject2.put("pan_code_serial", "1000");
                        jSONObject2.put(bd.m, j(xtVar2, i));
                        jSONObject2.put(bd.d, com.bytedance.sdk.openadsdk.core.rn.uf.ae());
                        jSONObject2.put("channel", h.m);
                        strArrJ = com.bytedance.sdk.openadsdk.core.cw.j.j(i);
                        strConcat = "";
                        if (strArrJ != null) {
                            str = "";
                            str2 = str;
                            jSONObject2.put("ip", str2);
                            jSONObject2.put("client_ipv6", str);
                            jSONObject2.put("client_ipv4", com.bytedance.sdk.openadsdk.core.cw.j.j(str2, i));
                            JSONArray jSONArray2 = new JSONArray();
                            jSONArray2.put(j(xtVar2, i, ndVar));
                            jSONObject2.put("adslots", jSONArray2);
                            i4 = ndVar.jy;
                            if (i4 > 0) {
                            }
                            com.bytedance.sdk.openadsdk.core.cw.j.j(jSONObject2, i);
                            JSONObject jSONObject32 = new JSONObject();
                            jSONObject32.put("start2req_time", SystemClock.elapsedRealtime() - tj.up);
                            jSONObject32.put("start_type", !tj.xt.get() ? 0 : 1);
                            jSONObject32.put("show_count", com.bytedance.sdk.openadsdk.core.jy.cw.j);
                            jSONObject2.put("ads_parameter", jSONObject32);
                            j(jSONObject2, ndVar);
                            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            jSONObject2.put("ts", jCurrentTimeMillis);
                            if (xtVar.r() != null) {
                                strConcat = String.valueOf(jCurrentTimeMillis).concat(xtVar.r()).concat(strXt);
                            }
                            jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.up.xt(strConcat));
                            if (i2 == 4) {
                            }
                            if (!z) {
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        } else {
            strXt = com.bytedance.sdk.openadsdk.core.rn.uf.tl();
            if (xtVar != null) {
            }
            if (i == 7) {
            }
            strUp = com.bytedance.sdk.openadsdk.core.cw.up.j().up();
            strM = com.bytedance.sdk.openadsdk.core.cw.up.j().m();
            jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(strUp)) {
            }
            if (xtVar != null) {
            }
            if (!TextUtils.isEmpty(strM)) {
            }
            if (!TextUtils.isEmpty(strUp)) {
            }
        }
        return jSONObject2;
    }

    private JSONObject xt(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar, List<com.bytedance.sdk.openadsdk.i.cw.xt.m> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.umeng.ccg.a.z, "dislike");
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", h.cw);
            com.bytedance.sdk.openadsdk.av.xt.j(jSONObject2);
            if (xtVar != null) {
                jSONObject2.put("extra", xtVar.r());
                if (xtVar.xt() == null) {
                    xtVar.j("other");
                }
                jSONObject2.put("dislike_source", xtVar.xt());
            }
            String strJ = j(list);
            if (strJ != null) {
                jSONObject2.put("comment", strJ);
                list.clear();
            } else {
                jSONObject2.put("comment", (Object) null);
            }
            jSONObject2.put("filter_words", xt(list));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONArray xt(List<com.bytedance.sdk.openadsdk.i.cw.xt.m> list) {
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.i.cw.xt.m> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().j());
            }
            return jSONArray;
        }
        return new JSONArray();
    }

    private static String xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        String strCw = cw(xtVar);
        Map<String, Object> mapL = oq.i().l();
        if (mapL != null && !mapL.isEmpty()) {
            try {
                JSONArray jSONArray = TextUtils.isEmpty(strCw) ? new JSONArray() : new JSONArray(strCw);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("name") : "";
                    if (!TextUtils.isEmpty(strOptString) && mapL.containsKey(strOptString)) {
                        mapL.remove(strOptString);
                    }
                }
                for (Map.Entry<String, Object> entry : mapL.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", entry.getKey());
                        jSONObject.put("value", entry.getValue());
                        jSONArray.put(jSONObject);
                    }
                }
                return j(jSONArray).toString();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
        return strCw;
    }

    private static JSONArray xt(JSONArray jSONArray, String str) {
        JSONObject jSONObject;
        try {
            if (TextUtils.equals("0", str)) {
                jSONObject = new JSONObject();
                jSONObject.put("name", "is_shake_ads");
                jSONObject.put("value", "0");
                oq.i().xt("0");
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                return jSONArray;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONArray.put(jSONArray.length(), jSONObject);
                return jSONArray;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, jSONObject);
            return jSONArray2;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return jSONArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(xp xpVar, String str, String str2, final s.cw cwVar, int i, long j2) {
        JSONObject jSONObjectJ = j(xpVar, str, str2);
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
        if (i == 1) {
            upVarXt.j(xpVar.ae());
        } else {
            upVarXt.j(xpVar.j());
        }
        upVarXt.j(jSONObjectJ);
        upVarXt.up(new HashMap());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.12
            @Override // java.lang.Runnable
            public void run() {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                cwVar.j(602, "time out!");
            }
        }, j2);
        upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.13
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                if (xtVar == null) {
                    cwVar.j(603, "response is null!");
                    return;
                }
                if (!xtVar.tl()) {
                    cwVar.j(xtVar.j(), xtVar.xt());
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(xtVar.r());
                    String strOptString = jSONObject.optString("message");
                    int iOptInt = jSONObject.optInt("status", -1);
                    if (iOptInt != 200) {
                        cwVar.j(iOptInt, strOptString);
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        cwVar.j(jSONObjectOptJSONObject);
                        return;
                    }
                    cwVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, strOptString + ", data is null!");
                } catch (Throwable th) {
                    cwVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, th.getMessage());
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                cwVar.j(601, iOException.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(JSONObject jSONObject, final s.cw<com.bytedance.sdk.component.g.xt> cwVar) {
        String strJ = com.bytedance.sdk.openadsdk.core.rn.uf.j("/api/ad/union/sdk/apply_coupon/v2", false);
        gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
        gxVar.j(strJ);
        gxVar.cw(jSONObject, "coupon_apply");
        gxVar.up(new HashMap());
        gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.17
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                s.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    cwVar2.j(xtVar);
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                s.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    cwVar2.j(601, iOException.getMessage());
                }
            }
        });
    }

    private void j(JSONObject jSONObject, nd ndVar) {
        JSONArray jSONArray;
        if (ndVar == null || (jSONArray = ndVar.up) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    private void j(com.bytedance.sdk.openadsdk.core.tj.xt xtVar, long j2, long j3, long j4, long j5) {
        if (xtVar == null) {
            return;
        }
        xtVar.j(j2);
        xtVar.xt(j4);
        xtVar.cw(j3);
        xtVar.r(j5);
    }

    private boolean j(String str, nd ndVar) {
        float fR = com.bytedance.sdk.openadsdk.core.cw.up.j().r();
        if (ndVar != null && ndVar.r == 2 && fR > 0.0f) {
            return cw(str);
        }
        return xt(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final nd ndVar, final int i, s.xt xtVar2) {
        final com.bytedance.sdk.openadsdk.core.j.j jVar = new com.bytedance.sdk.openadsdk.core.j.j(xtVar2);
        jVar.j(i);
        if ((i != 3 || !com.bytedance.sdk.openadsdk.core.component.splash.r.j(xtVar)) && Looper.myLooper() == Looper.getMainLooper()) {
            com.bytedance.sdk.component.oq.ae.up(new com.bytedance.sdk.component.oq.g("get_ad") { // from class: com.bytedance.sdk.openadsdk.core.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.r(xtVar, ndVar, i, jVar);
                }
            });
        } else {
            r(xtVar, ndVar, i, jVar);
        }
    }

    public com.bytedance.sdk.openadsdk.core.l.xt j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2, nd ndVar, int i, int i2, s.xt xtVar3) {
        com.bytedance.sdk.openadsdk.core.l.xt xtVarXt;
        com.bytedance.sdk.openadsdk.tools.xt.j(xtVar);
        boolean z = i2 == 5;
        ndVar.j("buildAdBodyReady", z);
        JSONObject jSONObjectJ = j(xtVar, ndVar, i, false, i2);
        ndVar.j("doBuildAdBody", z);
        if (jSONObjectJ == null) {
            xtVar2.j(-9);
            xtVar3.j(-9, g.j(-9), xtVar2);
            return null;
        }
        String string = jSONObjectJ.toString();
        if (i2 == 5) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            xtVarXt = com.bytedance.sdk.openadsdk.core.cw.m.j().j(string);
            ndVar.j("encrypt", System.currentTimeMillis() - jCurrentTimeMillis, z);
        } else {
            xtVarXt = com.bytedance.sdk.openadsdk.core.cw.m.j().xt(string);
        }
        if (xtVarXt == null) {
            xtVar2.j(-9);
            xtVar3.j(-9, g.j(-9), xtVar2);
            return null;
        }
        xtVarXt.j(jSONObjectJ);
        return xtVarXt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, s.xt xtVar2, String str, int i2) {
        xt(xtVar, ndVar, i, xtVar2, str, i2);
    }

    private boolean j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2, s.xt xtVar3, boolean z, nd ndVar, int i) {
        if (xtVar3 == null) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.p.g.j()) {
            xtVar2.j(1000);
            xtVar3.j(1000, "广告请求开关已关闭,请联系穿山甲管理员", xtVar2);
            return true;
        }
        if (!z) {
            return false;
        }
        ndVar.j("execGetAdReady", z);
        if (!TextUtils.isEmpty(xtVar.tj()) && ndVar.r <= 0) {
            j(xtVar2, xtVar, xtVar3, ndVar, i);
            com.bytedance.sdk.openadsdk.core.kt.xt.j();
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j(xtVar.r(), ndVar)) {
            xtVar2.j(-8);
            xtVar3.j(-8, g.j(-8), xtVar2);
            com.bytedance.sdk.openadsdk.core.kt.xt.j();
            return true;
        }
        ndVar.j("checkCallFreq", System.currentTimeMillis() - jCurrentTimeMillis, z);
        return false;
    }

    private void j(com.bytedance.sdk.openadsdk.core.tj.xt xtVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2, final s.xt xtVar3, nd ndVar, int i) {
        xtVar.cw(2);
        xtVar.j(xtVar2.tj());
        try {
            boolean z = false;
            JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.cw.m.j(new JSONObject(xtVar2.tj()), false, true);
            if (jSONObjectJ == null) {
                j(xtVar3, xtVar);
                return;
            }
            j jVarJ = j.j(jSONObjectJ, xtVar2, ndVar);
            xtVar.j(jVarJ.oq);
            kt.j(jVarJ.g);
            int i2 = jVarJ.r;
            if (i2 != 20000) {
                xtVar.j(i2);
                xtVar3.j(jVarJ.r, "reason: " + jVarJ.m + "  message: " + jVarJ.up, xtVar);
                return;
            }
            com.bytedance.sdk.openadsdk.core.tj.j jVar = jVarJ.tl;
            if (jVar == null) {
                j(xtVar3, xtVar);
                return;
            }
            jVar.j(jSONObjectJ);
            List<n> listXt = jVarJ.tl.xt();
            if (listXt != null) {
                List<n> arrayList = new ArrayList<>(listXt);
                for (n nVar : listXt) {
                    n nVarJ = com.bytedance.sdk.openadsdk.core.rn.up.j(nVar.wq(), i);
                    if (nVarJ != null) {
                        arrayList.remove(nVar);
                        nVarJ.l(nVar.ua());
                        arrayList.add(nVarJ);
                    } else if (nVar.uf()) {
                        final String str = jVarJ.ae;
                        if (!TextUtils.isEmpty(str) && ndVar != null) {
                            ndVar.j(str);
                        }
                        final String strR = xtVar2.r();
                        final String strJ = com.bytedance.sdk.openadsdk.core.rn.uf.j(xtVar2);
                        v.j().cw(xtVar2, ndVar, i, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.a.20
                            @Override // com.bytedance.sdk.openadsdk.core.s.xt
                            public void j(int i3, String str2, com.bytedance.sdk.openadsdk.core.tj.xt xtVar4) {
                                com.bytedance.sdk.openadsdk.core.kt.ws.j().j(i3, str2, str, strR, strJ);
                                xtVar3.j(i3, str2, xtVar4);
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.s.xt
                            public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar2, com.bytedance.sdk.openadsdk.core.tj.xt xtVar4) {
                                com.bytedance.sdk.openadsdk.core.kt.ws.j().j(0, com.taobao.agoo.a.a.b.JSON_SUCCESS, str, strR, strJ);
                                xtVar3.j(jVar2, xtVar4);
                            }
                        });
                        z = true;
                    }
                }
                if (z) {
                    return;
                } else {
                    jVarJ.tl.j(arrayList);
                }
            }
            xtVar3.j(jVarJ.tl, xtVar);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.cw("NetApiImpl", "get ad error: ", th);
            j(xtVar3, xtVar);
        }
    }

    private com.bytedance.sdk.component.g.xt.up j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, s.xt xtVar2, String str, int i2, com.bytedance.sdk.openadsdk.core.tj.xt xtVar3) throws JSONException {
        byte[] bytes;
        Map<String, String> mapJ;
        com.bytedance.sdk.openadsdk.core.l.xt xtVarJ = j(xtVar, xtVar3, ndVar, i, i2, xtVar2);
        if (xtVarJ == null) {
            return null;
        }
        String strJ = com.bytedance.sdk.openadsdk.core.rn.uf.j(str, true);
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
        String strJ2 = com.bytedance.sdk.openadsdk.tl.cw.j(upVarXt, strJ);
        upVarXt.j(strJ2);
        if (xtVarJ.j() != null) {
            com.bytedance.sdk.openadsdk.tl.cw.j(xtVarJ.j(), 0);
        }
        if (i2 == 5) {
            if (xtVarJ.r() != null) {
                JSONObject jSONObjectR = xtVarJ.r();
                upVarXt.j(jSONObjectR);
                bytes = jSONObjectR.toString().getBytes(StandardCharsets.UTF_8);
                upVarXt.j(false);
            } else {
                if (xtVarJ.cw() == null) {
                    return null;
                }
                bytes = xtVarJ.cw();
                upVarXt.j("application/octet-stream", bytes);
                upVarXt.j(true);
            }
        } else {
            JSONObject jSONObjectR2 = xtVarJ.r();
            upVarXt.j(jSONObjectR2);
            bytes = jSONObjectR2.toString().getBytes(StandardCharsets.UTF_8);
        }
        boolean z = i2 == 5;
        ndVar.j("doHttpReqSignReady", z);
        com.bytedance.sdk.openadsdk.j.j.j jVarJ = com.bytedance.sdk.openadsdk.j.j.j.j(true);
        ndVar.j("MSInst", z);
        Map<String, String> mapJ2 = jVarJ.j(strJ2, bytes);
        ndVar.j("doHttpReqSign", z);
        if (mapJ2 == null) {
            mapJ2 = new HashMap<>();
        }
        if (i2 == 5 && (mapJ = com.bytedance.sdk.openadsdk.tools.xt.j(xtVar.r())) != null) {
            mapJ2.putAll(mapJ);
        }
        com.bytedance.sdk.openadsdk.core.rn.wq.j(mapJ2);
        Map<String, String> mapUp = xtVarJ.up();
        upVarXt.xt("User-Agent", com.bytedance.sdk.openadsdk.core.rn.uf.ae());
        if (mapUp != null) {
            mapJ2.putAll(mapUp);
        }
        if (mapJ2.size() > 0) {
            for (Map.Entry<String, String> entry : mapJ2.entrySet()) {
                upVarXt.xt(entry.getKey(), entry.getValue());
            }
        }
        upVarXt.up(j(bytes, mapUp, xtVarJ));
        ndVar.j("appendHeader", z);
        return upVarXt;
    }

    private Map<String, Object> j(byte[] bArr, Map<String, String> map, com.bytedance.sdk.openadsdk.core.l.xt xtVar) {
        HashMap map2 = new HashMap();
        try {
            com.bytedance.sdk.openadsdk.core.l.j jVar = new com.bytedance.sdk.openadsdk.core.l.j();
            jVar.tl(System.currentTimeMillis());
            jVar.g(bArr == null ? 0L : bArr.length);
            jVar.cw(xtVar.xt());
            if (map != null) {
                jVar.j(map.get("x-pglcypher"));
            }
            jVar.j(xtVar.j());
            jVar.xt(com.bytedance.sdk.component.panglearmor.g.cw());
            jVar.j(v.xt().uq());
            map2.put("load_time_model", jVar);
        } catch (Exception unused) {
        }
        return map2;
    }

    private void j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.cw.get() >= 30000) {
            this.cw.set(jCurrentTimeMillis);
            com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.21
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.core.p.tl.j((com.bytedance.sdk.openadsdk.core.p.up) null).cw();
                }
            }, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException, com.bytedance.sdk.openadsdk.core.tj.xt xtVar, s.xt xtVar2) {
        com.bytedance.sdk.openadsdk.core.kt.xt.j();
        if (iOException != null) {
            xtVar.j(602);
            xtVar2.j(602, iOException.getMessage(), xtVar);
            com.bytedance.sdk.component.utils.vl.j("NetApiImpl", "onFailure: ", 601);
        }
    }

    private void j(Throwable th, com.bytedance.sdk.openadsdk.core.tj.xt xtVar, s.xt xtVar2) {
        if (xtVar2 != null) {
            xtVar.j(4000);
            xtVar2.j(4000, th.getMessage(), xtVar);
            com.bytedance.sdk.component.utils.vl.cw("NetApiImpl", " msg = ", th.getMessage());
        }
    }

    private void j(com.bytedance.sdk.component.g.xt xtVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2, int i, nd ndVar, s.xt xtVar3, com.bytedance.sdk.openadsdk.core.tj.xt xtVar4, com.bytedance.sdk.component.g.xt.r rVar) {
        j jVar;
        String str;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        nd ndVar2 = ndVar;
        com.bytedance.sdk.openadsdk.core.tj.xt xtVar5 = xtVar4;
        if (xtVar == null) {
            return;
        }
        if (xtVar.tl()) {
            try {
                com.bytedance.sdk.openadsdk.core.l.j jVarJ = j(rVar);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strR = xtVar.r();
                xtVar5.j(strR);
                LogAdapter logAdapter = LogAdapter.j;
                if (logAdapter != null) {
                    logAdapter.r("NetApiImpl", "response:");
                    LogAdapter.j.r("NetApiImpl", strR);
                }
                JSONObject jSONObject3 = new JSONObject(strR);
                int iOptInt = jSONObject3.optInt("status_code");
                String strOptString = new JSONObject(xtVar2.tj()).optString("auction_price");
                int i2 = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
                try {
                    if (iOptInt != 20000) {
                        if (iOptInt == 40046) {
                            xtVar5.j(iOptInt);
                            xtVar3.j(40046, g.j(iOptInt), xtVar5);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("adms");
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        JSONObject jSONObject4 = new JSONObject(jSONObjectOptJSONObject.optString(itKeys.next()));
                        jSONObject4.put("auction_price", strOptString);
                        JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.cw.m.j(jSONObject4, false, true);
                        if (jSONObjectJ == null) {
                            j(xtVar3, xtVar4);
                            return;
                        }
                        j jVarJ2 = j.j(jSONObjectJ, xtVar2, ndVar2);
                        xtVar5.j(jVarJ2.oq);
                        int i3 = jVarJ2.r;
                        if (i3 != i2) {
                            xtVar5.j(i3);
                            xtVar3.j(jVarJ2.r, "reason: " + jVarJ2.m + "  message: " + jVarJ2.up, xtVar5);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.tj.j jVar2 = jVarJ2.tl;
                        if (jVar2 == null) {
                            j(xtVar3, xtVar4);
                            return;
                        }
                        jVar2.j(jSONObjectJ);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (ndVar2 != null) {
                            try {
                                jVar = jVarJ2;
                                str = strOptString;
                                jSONObject = jSONObjectOptJSONObject;
                                jSONObject2 = jSONObjectJ;
                                j(xtVar4, jVarJ.g() - ndVar2.ae, jVarJ2.j, jCurrentTimeMillis - jVarJ.g(), jCurrentTimeMillis2 - jCurrentTimeMillis);
                            } catch (Throwable th) {
                                th = th;
                                com.bytedance.sdk.component.utils.vl.cw("NetApiImpl", "get ad error: ", th);
                                j(xtVar3, xtVar4);
                                return;
                            }
                        } else {
                            jVar = jVarJ2;
                            jSONObject = jSONObjectOptJSONObject;
                            jSONObject2 = jSONObjectJ;
                            str = strOptString;
                        }
                        xtVar3.j(jVar.tl, xtVar4);
                        com.bytedance.sdk.openadsdk.xt.xt.j().j(jSONObject2);
                        jSONObjectOptJSONObject = jSONObject;
                        ndVar2 = ndVar;
                        xtVar5 = xtVar4;
                        strOptString = str;
                        i2 = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int iJ = xtVar.j();
            String strXt = xtVar.xt();
            xtVar5.j(iJ);
            xtVar3.j(iJ, strXt, xtVar5);
        }
    }

    private void j(com.bytedance.sdk.component.g.xt xtVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2, int i, nd ndVar, s.xt xtVar3, com.bytedance.sdk.openadsdk.core.tj.xt xtVar4) {
        if (xtVar != null) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(xtVar.r()).optJSONArray("ads");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    if (xtVar3 != null) {
                        xtVar3.j(-9, g.j(-9), xtVar4);
                        return;
                    }
                    return;
                }
                int iH = v.xt().h();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.getJSONObject(i2).optJSONObject("creative");
                    if (jSONObjectOptJSONObject != null) {
                        JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.cw.m.j(new JSONObject(jSONObjectOptJSONObject.optString("adm")), false, true);
                        if (jSONObjectJ == null && xtVar3 != null) {
                            xtVar3.j(-9, g.j(-9), xtVar4);
                        } else {
                            j jVarJ = j.j(jSONObjectJ, xtVar2, ndVar);
                            com.bytedance.sdk.openadsdk.core.rn.up.j(jVarJ.tl, i, iH);
                            if (xtVar3 != null) {
                                xtVar3.j(jVarJ.tl, xtVar4);
                            }
                        }
                    } else if (xtVar3 != null) {
                        xtVar3.j(-9, g.j(-9), xtVar4);
                    }
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                if (xtVar3 != null) {
                    xtVar3.j(-9, g.j(-9), xtVar4);
                }
            }
        }
    }

    private com.bytedance.sdk.openadsdk.core.l.j j(com.bytedance.sdk.component.g.xt.r rVar) {
        try {
            Object obj = rVar.cw().get("load_time_model");
            if (obj instanceof com.bytedance.sdk.openadsdk.core.l.j) {
                com.bytedance.sdk.openadsdk.core.l.j jVar = (com.bytedance.sdk.openadsdk.core.l.j) obj;
                jVar.cw(true);
                return jVar;
            }
        } catch (Throwable unused) {
        }
        return new com.bytedance.sdk.openadsdk.core.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2, s.xt xtVar3, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar4, nd ndVar, int i, int i2) {
        String str;
        int i3;
        long j2;
        JSONObject jSONObject;
        final boolean zBooleanValue;
        JSONObject jSONObject2;
        j jVar;
        com.bytedance.sdk.openadsdk.core.l.j jVar2;
        long length;
        if (xtVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!xtVar.tl()) {
            int iJ = xtVar.j();
            String strXt = xtVar.xt();
            xtVar2.j(iJ);
            xtVar3.j(iJ, strXt, xtVar2);
            com.bytedance.sdk.openadsdk.core.m.xt.xt();
            return;
        }
        if (i2 == 1) {
            j(xtVar, xtVar4, i, ndVar, xtVar3, xtVar2);
            return;
        }
        if (i2 == 3) {
            j(xtVar, xtVar4, i, ndVar, xtVar3, xtVar2, rVar);
            return;
        }
        com.bytedance.sdk.openadsdk.core.l.j jVarJ = j(rVar);
        jVarJ.m(jCurrentTimeMillis);
        com.bytedance.sdk.openadsdk.core.kt.xt.j();
        try {
            final String strR = xtVar.r();
            if (i2 == 5) {
                byte[] bArrOq = xtVar.oq();
                Pair<Boolean, JSONObject> pairJ = com.bytedance.sdk.openadsdk.core.cw.m.j(xtVar, "get_ads", true);
                final JSONObject jSONObject3 = (JSONObject) pairJ.second;
                zBooleanValue = ((Boolean) pairJ.first).booleanValue();
                if (zBooleanValue) {
                    length = TextUtils.isEmpty(strR) ? 0L : strR.getBytes(StandardCharsets.UTF_8).length;
                    xtVar2.j(strR);
                } else {
                    length = bArrOq == null ? 0L : bArrOq.length;
                }
                long j3 = length;
                if (LogAdapter.j == null || jSONObject3 == null) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("logAdapter") { // from class: com.bytedance.sdk.openadsdk.core.a.24
                        @Override // java.lang.Runnable
                        public void run() {
                            Object obj;
                            try {
                                String string = "";
                                if (zBooleanValue) {
                                    string = strR;
                                } else {
                                    Pair<Integer, JSONObject> pairJ2 = com.bytedance.sdk.openadsdk.core.cw.m.j().j(jSONObject3.toString(), false);
                                    if (pairJ2 != null && (obj = pairJ2.second) != null) {
                                        string = ((JSONObject) obj).toString();
                                    }
                                }
                                if (LogAdapter.j == null || TextUtils.isEmpty(string)) {
                                    return;
                                }
                                LogAdapter.j.r("NetApiImpl", "response:");
                                LogAdapter.j.r("NetApiImpl", string);
                            } catch (Exception e) {
                                com.bytedance.sdk.component.utils.vl.cw(e.getMessage());
                            }
                        }
                    });
                }
                j2 = j3;
                jSONObject = jSONObject3;
            } else {
                i3 = 0;
                xtVar2.j(strR);
                LogAdapter logAdapter = LogAdapter.j;
                if (logAdapter != null) {
                    logAdapter.r("NetApiImpl", "response:");
                    LogAdapter.j.r("NetApiImpl", strR);
                }
                JSONObject jSONObject4 = new JSONObject(strR);
                long length2 = TextUtils.isEmpty(strR) ? 0L : strR.getBytes(StandardCharsets.UTF_8).length;
                JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.cw.m.j(jSONObject4, false, true);
                j2 = length2;
                jSONObject = jSONObjectJ;
                zBooleanValue = false;
            }
            jVarJ.ae(j2);
            if (jSONObject == null) {
                j(xtVar3, xtVar2);
                return;
            }
            com.bytedance.sdk.openadsdk.tl.cw.xt(jSONObject, i3);
            j jVarJ2 = j.j(jSONObject, xtVar4, ndVar);
            xtVar2.j(jVarJ2.oq);
            kt.j(jVarJ2.g);
            int i4 = jVarJ2.r;
            if (i4 != 20000) {
                xtVar2.j(i4);
                xtVar2.xt(jVarJ2.m);
                xtVar3.j(jVarJ2.r, "reason: " + jVarJ2.m + "  message: " + jVarJ2.up, xtVar2);
                return;
            }
            com.bytedance.sdk.openadsdk.core.tj.j jVar3 = jVarJ2.tl;
            if (jVar3 == null) {
                j(xtVar3, xtVar2);
                return;
            }
            jVar3.j(jSONObject);
            jVarJ.xt(System.currentTimeMillis());
            if (ndVar != null) {
                jSONObject2 = jSONObject;
                jVar = jVarJ2;
                jVar2 = jVarJ;
                str = "NetApiImpl";
                try {
                    j(xtVar2, jVarJ.g() - ndVar.ae, jVarJ2.j, jVarJ.m() - jVarJ.g(), jVarJ.xt() - jVarJ.m());
                } catch (Throwable th) {
                    th = th;
                    com.bytedance.sdk.component.utils.vl.cw(str, "get ad error: ", th);
                    j(xtVar3, xtVar2);
                    return;
                }
            } else {
                jSONObject2 = jSONObject;
                jVar = jVarJ2;
                jVar2 = jVarJ;
                str = "NetApiImpl";
            }
            xtVar3.j(jVar.tl, xtVar2);
            for (n nVar : jVar.tl.xt()) {
                if (ndVar != null) {
                    nVar.ch(ndVar.xt());
                }
                if (com.bytedance.sdk.openadsdk.up.j.j(nVar)) {
                    com.bytedance.sdk.openadsdk.upie.xt.j().j(this.j, com.bytedance.sdk.openadsdk.up.j.g(nVar));
                }
            }
            if (jVar2.vl() && jVar.tl.xt() != null && !jVar.tl.xt().isEmpty()) {
                n nVar2 = jVar.tl.xt().get(0);
                com.bytedance.sdk.openadsdk.core.r.j().j(nVar2);
                String strXt2 = com.bytedance.sdk.openadsdk.core.rn.uf.xt(i);
                com.bytedance.sdk.openadsdk.core.l.j jVar4 = jVar2;
                jVar4.xt(i2 != 5);
                jVar4.j(i2 != 5 || zBooleanValue);
                jVar4.up(xtVar.up());
                jVar4.r(xtVar.m());
                jVar4.j(jVar.j);
                com.bytedance.sdk.component.xt.j.qv qvVarQv = xtVar.qv();
                if (qvVarQv != null) {
                    jVar4.oq(qvVarQv.j);
                    jVar4.qv(qvVarQv.xt);
                    jVar4.vl(qvVarQv.cw);
                    jVar4.jy(qvVarQv.r);
                    jVar4.ws(qvVarQv.up);
                }
                j(ndVar, nVar2, strXt2, jVar4);
            }
            com.bytedance.sdk.openadsdk.xt.xt.j().j(jSONObject2);
            com.bytedance.sdk.openadsdk.core.m.xt.xt();
        } catch (Throwable th2) {
            th = th2;
            str = "NetApiImpl";
        }
    }

    private void j(nd ndVar, n nVar, String str, com.bytedance.sdk.openadsdk.core.l.j jVar) {
        long jXt;
        long j2;
        if (v.xt().ry() && jVar != null) {
            JSONObject jSONObject = new JSONObject();
            if (ndVar != null) {
                try {
                    if (ndVar.ae > 0) {
                        jSONObject.put("client_start_time", jVar.g() - ndVar.ae);
                        jXt = jVar.xt() - ndVar.ae;
                    } else {
                        jXt = 0;
                    }
                    if (ndVar.tl > 0) {
                        jSONObject.put("real_user_duration", jVar.xt() - ndVar.tl);
                        jSONObject.put("switch_st1_time", ndVar.ae - ndVar.tl);
                    }
                    j2 = jXt;
                } catch (Exception unused) {
                    return;
                }
            } else {
                j2 = 0;
            }
            jSONObject.put("net_send_time", jVar.up() - jVar.g());
            jSONObject.put("net_rcv_time", jVar.r() - jVar.up());
            jSONObject.put("net_callback_time", jVar.m() - jVar.r());
            jSONObject.put("network_time", jVar.m() - jVar.g());
            jSONObject.put("sever_time", jVar.j());
            jSONObject.put("client_end_time", jVar.xt() - jVar.m());
            if (jVar.oq() > 0) {
                jSONObject.put("req_body_length", jVar.oq());
            }
            if (jVar.tl() > 0) {
                jSONObject.put("res_body_length", jVar.tl());
            }
            if (!TextUtils.isEmpty(jVar.qv())) {
                jSONObject.put("x-pglcypher", jVar.qv());
            }
            jSONObject.put("cypher_v", jVar.w());
            jSONObject.put("armor_s", jVar.mi());
            long jCw = jVar.cw();
            if (jCw > 0) {
                jSONObject.put("raw_req_length", jCw);
            }
            int i = 1;
            jSONObject.put("sdk_parallel_load", 1);
            jSONObject.put("net_module", com.bytedance.sdk.openadsdk.core.cw.cw.j().m());
            if (!jVar.ae()) {
                i = 2;
            }
            jSONObject.put("has_base64", i);
            jSONObject.put("req_build_opt", com.bytedance.sdk.openadsdk.core.cw.cw.j().ae());
            jSONObject.put("is_boost", com.bytedance.sdk.openadsdk.core.r.j.r());
            jSONObject.put("opt_config", String.valueOf(v.xt().fk()));
            jSONObject.put("report_index", xt.getAndIncrement());
            if (jVar.av() > 0) {
                jSONObject.put("net_whqueue", jVar.ws() - jVar.jy());
                jSONObject.put("net_wtqueue", jVar.az() - jVar.ws());
                jSONObject.put("net_oconn", jVar.i() - jVar.av());
                jSONObject.put("net_bconn", jVar.av() - jVar.az());
            }
            try {
                JSONObject jSONObjectJ = ndVar.ws.j(-1L);
                Iterator<String> itKeys = jSONObjectJ.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        jSONObject.put(next, jSONObjectJ.opt(next));
                    }
                }
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, str, "load_ad_time", j2, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar, List<com.bytedance.sdk.openadsdk.i.cw.xt.m> list) {
        JSONObject jSONObjectXt;
        if (com.bytedance.sdk.openadsdk.core.p.g.j() && (jSONObjectXt = xt(xtVar, list)) != null) {
            gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
            gxVar.j(com.bytedance.sdk.openadsdk.core.rn.uf.tl("/api/ad/union/dislike_event/"));
            gxVar.cw(jSONObjectXt, "dislike");
            gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.25
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar2) {
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                }
            });
        }
    }

    private String j(List<com.bytedance.sdk.openadsdk.i.cw.xt.m> list) {
        if (list.get(0).j().equals("0:00")) {
            return list.get(0).xt();
        }
        return null;
    }

    public static void j(s.xt xtVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
        xtVar2.j(-1);
        xtVar.j(-1, g.j(-1), xtVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(s.up upVar) {
        upVar.j(-1, g.j(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(s.r rVar) {
        rVar.j(-1, g.j(-1));
    }

    private JSONObject j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            j(jSONObject, "keywords", oq.i().ch());
            jSONObject.put("protection_of_minors", oq.i().ol());
            if (!com.bytedance.sdk.openadsdk.core.cw.r.j().ae(i)) {
                com.bytedance.sdk.openadsdk.av.xt.xt(this.j, jSONObject);
            }
            String strXt = xt(xtVar);
            String strJ = com.bytedance.sdk.openadsdk.core.cw.r.j().j(xtVar.r(), "");
            if (!TextUtils.isEmpty(strJ)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("name", "dynamic_slot_ab_extra");
                jSONObject2.putOpt("value", strJ);
                if (TextUtils.isEmpty(strXt)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(strXt);
                }
                jSONArray.put(jSONObject2);
                String string = jSONArray.toString();
                if (!TextUtils.equals(StringUtil.EMPTY_LIST_STRING, string)) {
                    j(jSONObject, "data", string);
                }
            } else if (!TextUtils.equals(StringUtil.EMPTY_LIST_STRING, strXt)) {
                j(jSONObject, "data", strXt);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static JSONArray j(JSONArray jSONArray, String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("name", "can_use_sensor");
                jSONObject.put("value", str);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                return jSONArray;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return jSONArray;
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONArray.put(jSONArray.length(), jSONObject);
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(0, jSONObject);
        return jSONArray2;
    }

    private static String j(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            JSONArray jSONArrayXt = xt(j((JSONArray) null, str2), str2);
            if (jSONArrayXt == null) {
                return null;
            }
            return jSONArrayXt.toString();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            boolean z = false;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && TextUtils.equals(jSONObjectOptJSONObject.optString("name"), "is_shake_ads")) {
                    if (TextUtils.equals("0", str2)) {
                        jSONObjectOptJSONObject.put("value", "0");
                        oq.i().xt("0");
                    } else {
                        oq.i().xt(jSONObjectOptJSONObject.optString("value"));
                    }
                    z = true;
                }
            }
            if (!z) {
                jSONArray = xt(jSONArray, str2);
            }
            JSONArray jSONArrayJ = j(jSONArray, str2);
            return jSONArrayJ == null ? str : jSONArrayJ.toString();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return str;
        }
    }

    private static JSONArray j(JSONArray jSONArray) throws JSONException {
        if (h.m() && jSONArray != null && jSONArray.length() != 0) {
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            JSONObject jSONObject = null;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("name", null);
                    if (!"device_id".equals(strOptString)) {
                        if ("game_adapter_did".equals(strOptString)) {
                            jSONObject = jSONObject2;
                        } else {
                            jSONArray2.put(jSONObject2);
                        }
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject.put("name", "device_id");
                jSONArray2.put(jSONObject);
                return jSONArray2;
            }
        }
        return jSONArray;
    }

    private void j(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i, nd ndVar) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", xtVar.r());
            jSONObject.put(MediationConstant.KEY_GM_PRIME_RIT, xtVar.mi());
            jSONObject.put("show_seq", xtVar.w());
            jSONObject.put("adtype", i);
            jSONObject.put("themeStatus", oq.i().q());
            jSONObject.put("download_type", 0);
            if (!TextUtils.isEmpty(xtVar.j()) || !TextUtils.isEmpty(xtVar.xt()) || !TextUtils.isEmpty(xtVar.cw()) || com.bytedance.sdk.openadsdk.tools.xt.j()) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(xtVar.j())) {
                    jSONObject2.put(MediationConstant.EXTRA_ADID, xtVar.j());
                }
                if (!TextUtils.isEmpty(xtVar.xt())) {
                    jSONObject2.put("creative_id", xtVar.xt());
                }
                if (xtVar.cw() != null) {
                    jSONObject2.put("ext", xtVar.cw());
                }
                com.bytedance.sdk.openadsdk.tools.xt.j(jSONObject2, xtVar.r());
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (com.bytedance.sdk.openadsdk.tools.xt.j() && oq.i().zz()) {
                com.bytedance.sdk.openadsdk.tools.xt.xt(jSONObject, xtVar.r());
            }
            oq.r rVarSt = oq.i().st();
            if (rVarSt != null && com.bytedance.sdk.openadsdk.core.rn.uf.g().equals("com.pangolin_demo.toutiao")) {
                rVarSt.j(jSONObject);
            }
            int iVl = 1;
            if (i == 3 || i == 4) {
                if (ndVar != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("publisher_timeout_control", ndVar.g);
                    jSONObject3.put("time_out_control", ndVar.oq);
                    jSONObject3.put("time_out", ndVar.qv);
                    jSONObject.put("tmax", jSONObject3);
                }
                jSONObject.put("splash_button_type", 1);
            }
            if (ndVar != null) {
                jSONObject.put("render_method", ndVar.m);
                int i2 = ndVar.m;
                if (i2 == 1) {
                    if (r(xtVar)) {
                        j(i, jSONObject);
                    } else {
                        j(jSONObject, "accepted_size", xtVar.m(), xtVar.ae());
                    }
                } else if (i2 == 2) {
                    if (xtVar.tl() > 0.0f && xtVar.g() > 0.0f) {
                        j(jSONObject, "accepted_size", com.bytedance.sdk.openadsdk.core.rn.ed.cw(this.j, xtVar.tl()), com.bytedance.sdk.openadsdk.core.rn.ed.cw(this.j, xtVar.g()));
                    } else if (r(xtVar)) {
                        j(i, jSONObject);
                    } else {
                        j(jSONObject, "accepted_size", xtVar.m(), xtVar.ae());
                    }
                }
            } else {
                jSONObject.put("render_method", 1);
                j(jSONObject, "accepted_size", xtVar.m(), xtVar.ae());
            }
            jSONObject.put("ptpl_ids", com.bytedance.sdk.openadsdk.core.cw.xt.j().j(xtVar.r(), i));
            jSONObject.put("ptpl_ids_v3", com.bytedance.sdk.openadsdk.core.cw.xt.j().xt(xtVar.r(), i));
            jSONObject.put("pos", com.bytedance.sdk.openadsdk.core.rn.uf.up(i));
            jSONObject.put("is_support_dpl", xtVar.oq());
            jSONObject.put("if_support_render_control", xtVar.qv() ? 1 : 0);
            jSONObject.put("support_icon_style", (h.xt < 5900 || !xtVar.s()) ? 0 : 1);
            if (i == 3 || i == 4) {
                jSONObject.put("splash_load_type", v.xt().g(com.bytedance.sdk.openadsdk.core.rn.uf.xt(xtVar)));
            }
            if (i == 1 || i == 2) {
                jSONObject.put("is_origin_ad", true);
            }
            if (ndVar != null && (obj = ndVar.vl) != null) {
                jSONObject.put("session_params", obj);
            }
            int iVl2 = xtVar.vl();
            if (i == 7) {
                if (com.bytedance.sdk.openadsdk.core.tj.la.j()) {
                    jSONObject.put("insert_ad_control", 1);
                    jSONObject.put("insert_ad_req_num", com.bytedance.sdk.openadsdk.core.tj.la.up());
                }
                if (com.bytedance.sdk.openadsdk.core.tj.la.cw()) {
                    jSONObject.put("refresh_ad_control", 1);
                    jSONObject.put("refresh_ad_req_num", com.bytedance.sdk.openadsdk.core.tj.la.ae());
                }
                if (com.bytedance.sdk.openadsdk.core.tj.la.r()) {
                    jSONObject.put("force_refresh_ad_control", 1);
                    jSONObject.put("refresh_ad_req_num", com.bytedance.sdk.openadsdk.core.tj.la.ae());
                }
                iVl2 = 1;
            }
            if (i == 8) {
                boolean zAv = v.xt().av(xtVar.r());
                boolean zJ = com.bytedance.sdk.openadsdk.core.ws.r.j(xtVar.r());
                if (!zAv) {
                    jSONObject.put("refresh_control", 0);
                } else if (zJ) {
                    jSONObject.put("refresh_control", 0);
                    com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.2
                        @Override // com.bytedance.sdk.openadsdk.vl.j.j
                        public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                jSONObject4.put("cid", "");
                            } catch (JSONException e) {
                                com.bytedance.sdk.component.utils.vl.j(e);
                            }
                            return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("refresh_max").xt(jSONObject4.toString());
                        }
                    }, "refresh_max");
                } else {
                    jSONObject.put("refresh_control", 1);
                    jSONObject.put("refresh_ad_req_num", v.xt().d());
                }
                if (com.bytedance.sdk.openadsdk.core.tj.la.xt()) {
                    jSONObject.put("insert_ad_control", 1);
                    jSONObject.put("insert_ad_req_num", com.bytedance.sdk.openadsdk.core.tj.la.m());
                }
            } else {
                iVl = iVl2;
            }
            if (ndVar != null && ndVar.up != null) {
                iVl = xtVar.vl();
            }
            jSONObject.put("ad_count", iVl);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void j(int i, JSONObject jSONObject) {
        if (xt(i)) {
            j(jSONObject, "accepted_size", com.bytedance.sdk.openadsdk.core.rn.ed.r(this.j), com.bytedance.sdk.openadsdk.core.rn.ed.up(this.j));
        } else {
            j(jSONObject, "accepted_size", 640, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME);
        }
    }

    private void j(JSONObject jSONObject, String str, int i, int i2) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (i > 0 && i2 > 0) {
                jSONObject2.put(MediaFormat.KEY_WIDTH, i);
                jSONObject2.put(MediaFormat.KEY_HEIGHT, i2);
            } else {
                jSONObject2.put(MediaFormat.KEY_WIDTH, 640);
                jSONObject2.put(MediaFormat.KEY_HEIGHT, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME);
            }
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void j(JSONObject jSONObject, String str, float f, float f2) {
        if (f <= 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put(MediaFormat.KEY_WIDTH, (int) f);
            jSONObject2.put(MediaFormat.KEY_HEIGHT, (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(JSONObject jSONObject, final s.up upVar) {
        if (!com.bytedance.sdk.openadsdk.core.p.g.j()) {
            if (upVar != null) {
                upVar.j(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || upVar == null) {
                return;
            }
            gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
            gxVar.j(com.bytedance.sdk.openadsdk.core.rn.uf.tl("/api/ad/union/sdk/reward_video/reward/"));
            gxVar.cw(jSONObject, "verify");
            gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.3
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                    if (xtVar != null) {
                        if (!xtVar.tl()) {
                            String strJ = g.j(-2);
                            int iJ = xtVar.j();
                            if (!xtVar.tl() && !TextUtils.isEmpty(xtVar.xt())) {
                                strJ = xtVar.xt();
                            }
                            upVar.j(iJ, strJ);
                            return;
                        }
                        try {
                            Object obj = com.bytedance.sdk.openadsdk.core.cw.m.j(xtVar, "verify", false).second;
                            r rVarJ = r.j(obj != null ? (JSONObject) obj : new JSONObject(xtVar.r()));
                            int i = rVarJ.j;
                            if (i != 20000) {
                                upVar.j(i, g.j(i));
                                return;
                            } else if (rVarJ.cw == null) {
                                a.this.j(upVar);
                                return;
                            } else {
                                upVar.j(rVarJ);
                                return;
                            }
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    }
                    a.this.j(upVar);
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                    upVar.j(-2, iOException.getMessage());
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(JSONObject jSONObject, final s.r rVar) {
        if (!com.bytedance.sdk.openadsdk.core.p.g.j()) {
            if (rVar != null) {
                rVar.j(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || rVar == null) {
                return;
            }
            JSONObject jSONObjectJ = com.bytedance.sdk.component.utils.j.j(jSONObject);
            com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
            upVarXt.j(com.bytedance.sdk.openadsdk.core.rn.uf.tl("/api/ad/union/sdk/reward_video/live_room/reward"));
            upVarXt.cw(jSONObjectJ.toString());
            upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.4
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar2, com.bytedance.sdk.component.g.xt xtVar) {
                    if (xtVar != null) {
                        if (!xtVar.tl() || TextUtils.isEmpty(xtVar.r())) {
                            String strJ = g.j(-2);
                            int iJ = xtVar.j();
                            if (!xtVar.tl() && !TextUtils.isEmpty(xtVar.xt())) {
                                strJ = xtVar.xt();
                            }
                            rVar.j(iJ, strJ);
                            return;
                        }
                        try {
                            JSONObject jSONObject2 = new JSONObject(xtVar.r());
                            String strCw = jSONObject2.optInt("cypher", -1) == 3 ? com.bytedance.sdk.component.utils.j.cw(jSONObject2.optString("message")) : null;
                            if (!TextUtils.isEmpty(strCw)) {
                                try {
                                    jSONObject2 = new JSONObject(strCw);
                                } catch (Throwable unused) {
                                }
                            }
                            cw cwVarJ = cw.j(jSONObject2);
                            int i = cwVarJ.j;
                            if (i != 20000) {
                                rVar.j(i, g.j(i));
                                return;
                            } else if (cwVarJ.cw == null) {
                                a.this.j(rVar);
                                return;
                            } else {
                                rVar.j(cwVarJ);
                                return;
                            }
                        } catch (JSONException e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    }
                    a.this.j(rVar);
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar2, IOException iOException) {
                    rVar.j(-2, iOException.getMessage());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[PHI: r13
      0x00bf: PHI (r13v10 java.lang.String) = (r13v9 java.lang.String), (r13v14 java.lang.String) binds: [B:34:0x00a6, B:39:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.sdk.openadsdk.core.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z, int i) {
        int iKt;
        String strOptString;
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        nd ndVar = new nd();
        ch chVar = ndVar.ws;
        if (3 == xtVar.kt()) {
            ndVar.ae = System.currentTimeMillis();
        }
        if (z) {
            ndVar.m = 2;
        }
        if (1 == xtVar.av() || 2 == xtVar.av()) {
            ndVar.m = 2;
        }
        if (ndVar.m != 2 && v.xt().oq(xtVar.r())) {
            ndVar.m = 2;
        }
        if (xtVar.kt() > 0) {
            iKt = xtVar.kt();
        } else {
            iKt = i > 0 ? i : 0;
        }
        JSONObject jSONObjectJ = j(xtVar, ndVar, iKt, true, 4);
        chVar.xt("adbody_time");
        j(xtVar, ndVar, iKt);
        chVar.xt("prefetch_time");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("User-Agent", com.bytedance.sdk.openadsdk.core.rn.uf.ae());
            chVar.xt("request_headers_time");
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("bid_request", jSONObjectJ);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        Pair<Integer, JSONObject> pairJ = com.bytedance.sdk.openadsdk.core.cw.m.j().j(jSONObject.toString(), true);
        chVar.xt("encry_time");
        try {
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j(i, chVar);
        } catch (Throwable unused) {
        }
        strOptString = "";
        if (pairJ == null) {
            iIntValue = 3;
        } else {
            Object obj = pairJ.second;
            strOptString = obj != null ? ((JSONObject) obj).optString("message") : "";
            Object obj2 = pairJ.first;
            if (obj2 != null) {
                iIntValue = ((Integer) obj2).intValue();
            }
        }
        if (iIntValue != 3) {
            return "0000000004".concat(String.valueOf(strOptString));
        }
        return "0000000003".concat(String.valueOf(strOptString));
    }

    private boolean j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i) {
        boolean zJ = v.xt().j(xtVar.r());
        if (zJ) {
            up(xtVar, ndVar, i, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.a.5
                @Override // com.bytedance.sdk.openadsdk.core.s.xt
                public void j(int i2, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                    com.bytedance.sdk.openadsdk.core.kt.ws.j().j(i2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.s.xt
                public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                    com.bytedance.sdk.openadsdk.core.kt.ws.j().j(0);
                }
            });
        }
        return zJ;
    }

    private void j(boolean z, JSONObject jSONObject, String str) throws Exception {
        String strJ = com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().j(z, str);
        String strOptString = "0";
        String str2 = null;
        if (strJ != null && !TextUtils.isEmpty(strJ)) {
            if (TextUtils.equals(strJ, "0")) {
                str2 = "0";
            } else if (TextUtils.equals(strJ, "1")) {
                str2 = "1";
            } else {
                JSONObject jSONObject2 = new JSONObject(strJ);
                jSONObject.putOpt("cache_info", jSONObject2);
                strOptString = jSONObject2.optString("req_id");
            }
        }
        com.bytedance.sdk.openadsdk.core.kt.ws.j().j(str, strOptString, str2, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public String j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        return j(xtVar, false, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(String str, String str2, final s.j jVar) {
        if (!com.bytedance.sdk.openadsdk.core.p.g.j()) {
            if (jVar != null) {
                jVar.j(false, -1L, 0L);
                return;
            }
            return;
        }
        if (str == null || str2 == null || jVar == null) {
            return;
        }
        JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.up.xt.r.j(str, str2);
        gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
        String strTl = com.bytedance.sdk.openadsdk.core.rn.uf.tl("/api/ad/union/sdk/material/check/");
        try {
            if (TextUtils.isEmpty(new URL(strTl).getQuery())) {
                strTl = strTl + "?abort_aes=1";
            } else {
                strTl = strTl + "&abort_aes=1";
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        gxVar.j(strTl);
        gxVar.cw(jSONObjectJ, "check_ad");
        gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.6
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                long j2;
                boolean z;
                if (xtVar != null) {
                    if (!xtVar.tl()) {
                        jVar.j(false, xtVar.j() != 0 ? xtVar.j() : -1L, xtVar.g());
                        return;
                    }
                    if (xtVar.r() != null) {
                        try {
                            xt xtVarJ = xt.j(new JSONObject(xtVar.r()));
                            j = xtVarJ.j;
                            j2 = j;
                            z = xtVarJ.xt;
                        } catch (JSONException e2) {
                            com.bytedance.sdk.component.utils.vl.j(e2);
                            j2 = j;
                            z = false;
                        }
                    } else {
                        j2 = j;
                        z = false;
                    }
                    jVar.j(z, j2, xtVar.g());
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                jVar.j(false, 0L, 0L);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(List<com.bytedance.sdk.openadsdk.core.up.xt.r> list, final com.bytedance.sdk.openadsdk.core.up.xt.xt xtVar) {
        if (list == null || list.isEmpty() || xtVar == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.up.xt.r.j(list);
        gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
        String strTl = com.bytedance.sdk.openadsdk.core.rn.uf.tl("/api/ad/union/sdk/material/check_ads/");
        try {
            if (TextUtils.isEmpty(new URL(strTl).getQuery())) {
                strTl = strTl + "?abort_aes=1";
            } else {
                strTl = strTl + "&abort_aes=1";
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        gxVar.j(strTl);
        gxVar.cw(jSONObjectJ, "check_ads_nosplash");
        gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.7
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar2) {
                if (xtVar2 != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    long j2 = -1;
                    if (!xtVar2.tl()) {
                        xtVar.j(null, xtVar2.j() != 0 ? xtVar2.j() : -1L, jCurrentTimeMillis2);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.up.xt.cw cwVarJ = null;
                    if (xtVar2.r() != null) {
                        try {
                            cwVarJ = com.bytedance.sdk.openadsdk.core.up.xt.cw.j(new JSONObject(xtVar2.r()));
                            if (cwVarJ != null) {
                                j2 = cwVarJ.j;
                            }
                        } catch (JSONException e2) {
                            com.bytedance.sdk.component.utils.vl.j(e2);
                        }
                    }
                    xtVar.j(cwVarJ, j2, jCurrentTimeMillis2);
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                xtVar.j(null, -1L, 0L);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(JSONObject jSONObject, final com.bytedance.sdk.openadsdk.core.up.xt.xt xtVar) {
        if (xtVar == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
        String strTl = com.bytedance.sdk.openadsdk.core.rn.uf.tl("/api/ad/union/sdk/material/cali/");
        try {
            if (TextUtils.isEmpty(new URL(strTl).getQuery())) {
                strTl = strTl + "?abort_aes=1";
            } else {
                strTl = strTl + "&abort_aes=1";
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        gxVar.j(strTl);
        gxVar.cw(jSONObject, "checkAndCorrectAd");
        gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.8
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar2) {
                long j2;
                if (xtVar2 != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (xtVar2.tl()) {
                        try {
                            Object obj = com.bytedance.sdk.openadsdk.core.cw.m.j(xtVar2, "checkAndCorrectAd", false).second;
                            com.bytedance.sdk.openadsdk.core.up.xt.up upVarJ = null;
                            JSONObject jSONObject2 = obj != null ? (JSONObject) obj : null;
                            if (jSONObject2 != null) {
                                try {
                                    upVarJ = com.bytedance.sdk.openadsdk.core.up.xt.up.j(jSONObject2);
                                    j2 = upVarJ != null ? upVarJ.j : -1L;
                                } catch (Exception e2) {
                                    com.bytedance.sdk.component.utils.vl.j(e2);
                                    j2 = -1;
                                }
                            } else {
                                j2 = -1;
                            }
                            xtVar.j(upVarJ, j2, jCurrentTimeMillis2);
                            return;
                        } catch (Exception unused) {
                        }
                    }
                    xtVar.j(null, xtVar2.j() != 0 ? xtVar2.j() : -1L, jCurrentTimeMillis2);
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                xtVar.j(null, -1L, 0L);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public com.bytedance.sdk.component.adexpress.j.cw.j j(int i) {
        String strUc;
        com.bytedance.sdk.component.adexpress.j.cw.j jVarR = null;
        if (!com.bytedance.sdk.openadsdk.core.p.g.j()) {
            return null;
        }
        if (i == 2) {
            strUc = v.xt().ri();
        } else {
            strUc = v.xt().uc();
        }
        if (TextUtils.isEmpty(strUc)) {
            return null;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
        cwVarCw.j(com.bytedance.sdk.openadsdk.core.rn.wq.xt(strUc));
        com.bytedance.sdk.component.g.xt xtVarJ = cwVarCw.j();
        if (xtVarJ != null) {
            try {
                if (xtVarJ.tl()) {
                    if (i == 2) {
                        jVarR = com.bytedance.sdk.openadsdk.core.ugeno.m.xt.up(xtVarJ.r());
                    } else {
                        jVarR = com.bytedance.sdk.component.adexpress.j.cw.j.r(xtVarJ.r());
                    }
                }
            } catch (Exception unused) {
            }
        }
        return jVarR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public com.bytedance.sdk.openadsdk.core.tj.r j(final n nVar, String str) {
        String strFk;
        String strJy;
        Object obj;
        if (nVar != null) {
            strFk = nVar.fk();
            com.bytedance.sdk.openadsdk.core.tj.up upVarBy = nVar.by();
            com.bytedance.sdk.openadsdk.core.tj.m mVarEt = nVar.et();
            strJy = mVarEt != null ? mVarEt.jy() : null;
            if (TextUtils.isEmpty(strJy) && upVarBy != null) {
                strJy = upVarBy.r();
            }
            Map<String, Object> mapLg = nVar.lg();
            if (TextUtils.isEmpty(strJy) && mapLg != null && (obj = mapLg.get("ad_package_name")) != null) {
                strJy = obj.toString();
            }
            if (TextUtils.isEmpty(strJy)) {
                strJy = nVar.xt;
            }
        } else {
            strFk = null;
            strJy = null;
        }
        com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
        cwVarCw.j("https://" + v.xt().ki() + "/customer/api/app/pkg_info");
        cwVarCw.j("convert_id", strFk);
        cwVarCw.j("package_name", strJy);
        cwVarCw.j("download_url", com.bytedance.sdk.openadsdk.l.tl.xt(str));
        String str2 = strFk + HXBridgeUtil.UNDERLINE_STR + strJy + HXBridgeUtil.UNDERLINE_STR + str;
        com.bytedance.sdk.openadsdk.core.tj.r rVarJ = com.bytedance.sdk.openadsdk.core.qv.j.j(str2);
        if (rVarJ != null) {
            return rVarJ;
        }
        final com.bytedance.sdk.component.g.xt[] xtVarArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.9
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                xtVarArr[0] = xtVar;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(final com.bytedance.sdk.component.g.xt.r rVar, final IOException iOException) {
                countDownLatch.countDown();
                com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.9.1
                    @Override // com.bytedance.sdk.openadsdk.vl.j.j
                    public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        com.bytedance.sdk.component.g.xt.r rVar2 = rVar;
                        if (rVar2 != null) {
                            jSONObject.putOpt("net_extra", rVar2.r());
                        }
                        IOException iOException2 = iOException;
                        if (iOException2 != null) {
                            jSONObject.putOpt("io_error", iOException2.getMessage());
                        }
                        com.bytedance.sdk.openadsdk.core.kt.j.xt<com.bytedance.sdk.openadsdk.core.kt.j.xt> xtVarXt = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt();
                        n nVar2 = nVar;
                        return xtVarXt.tl(nVar2 != null ? nVar2.os() : "").j("pkg_info_failed").xt(jSONObject.toString());
                    }
                }, "pkg_info_failed");
            }
        });
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        try {
            com.bytedance.sdk.component.g.xt xtVar = xtVarArr[0];
            if (xtVar != null && xtVar.tl() && !TextUtils.isEmpty(xtVarArr[0].r()) && new JSONObject(xtVarArr[0].r()).optInt("code", -1) == 0) {
                com.bytedance.sdk.openadsdk.core.tj.r rVar = new com.bytedance.sdk.openadsdk.core.tj.r(new JSONObject(xtVarArr[0].r()));
                com.bytedance.sdk.openadsdk.core.qv.j.j(str2, rVar);
                return rVar;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(final xp xpVar, final String str, final String str2, final s.cw cwVar, final int i, final long j2) {
        if (cwVar == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("get_wlink") { // from class: com.bytedance.sdk.openadsdk.core.a.10
                @Override // java.lang.Runnable
                public void run() {
                    a.this.xt(xpVar, str, str2, cwVar, i, j2);
                }
            });
        } else {
            xt(xpVar, str, str2, cwVar, i, j2);
        }
    }

    private JSONObject j(xp xpVar, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adv_id", xpVar.cw());
            jSONObject.put("site_id", xpVar.r());
            jSONObject.put("page_url", str);
            jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, str2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(String str) {
        r(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(final JSONObject jSONObject, final s.cw<com.bytedance.sdk.component.g.xt> cwVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.bytedance.sdk.component.oq.ae.j().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.14
                @Override // java.lang.Runnable
                public void run() {
                    a.this.xt(jSONObject, (s.cw<com.bytedance.sdk.component.g.xt>) cwVar);
                }
            });
        } else {
            xt(jSONObject, cwVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(final Function<SparseArray<Object>, Object> function) {
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
        upVarXt.j("https://" + oq.i().kc() + "/ad_union_qa/sdk/query_config_list");
        upVarXt.xt("x-pglcypher", "4");
        upVarXt.xt("x-ad-sdk-version", h.cw);
        upVarXt.xt("x-plugin-version", "7.0.1.2");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", oq.i().f());
            jSONObject.put("os", "android");
            jSONObject.put("ad_sdk_version", h.cw);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
        } catch (Throwable unused) {
        }
        upVarXt.j("application/octet-stream", com.bytedance.sdk.component.panglearmor.g.j().j(com.bytedance.sdk.openadsdk.core.rn.vl.j(jSONObject.toString().getBytes(StandardCharsets.UTF_8))));
        upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.15
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                Function function2 = function;
                if (function2 == null || xtVar == null) {
                    a.this.j((Function<SparseArray<Object>, Object>) function2, -1, "response is null");
                    return;
                }
                String strXt = com.bytedance.sdk.openadsdk.core.rn.vl.xt((TextUtils.equals(xtVar.cw().get("content-type"), "application/octet-stream") || TextUtils.equals(xtVar.cw().get("x-pglcypher"), "4")) ? com.bytedance.sdk.component.panglearmor.g.j().xt(xtVar.oq()) : xtVar.r().getBytes());
                if (TextUtils.isEmpty(strXt)) {
                    a.this.j((Function<SparseArray<Object>, Object>) function, -3, "response unGzipStr is null");
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(strXt);
                    int iOptInt = jSONObject2.optInt("code", -1);
                    String strOptString = jSONObject2.optString("message");
                    if (iOptInt != 0) {
                        a.this.j((Function<SparseArray<Object>, Object>) function, iOptInt, strOptString);
                        return;
                    }
                    String strOptString2 = jSONObject2.optString("data");
                    if (TextUtils.isEmpty(strOptString2)) {
                        a.this.j((Function<SparseArray<Object>, Object>) function, iOptInt, "response data is empty");
                    } else {
                        a.this.j((Function<SparseArray<Object>, Object>) function, strOptString2);
                    }
                } catch (JSONException unused2) {
                    a.this.j((Function<SparseArray<Object>, Object>) function, -1, "response create json error");
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                a.this.j((Function<SparseArray<Object>, Object>) function, -2, "response onFailure");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Function<SparseArray<Object>, Object> function, String str) {
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10000).j(Void.class).j(0, str).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Function<SparseArray<Object>, Object> function, int i, String str) {
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10001).j(Void.class).j(0, Integer.valueOf(i)).j(1, str).xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s
    public void j(final Map<String, Object> map, final Function<SparseArray<Object>, Object> function) {
        if (map == null || map.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
        upVarXt.j("https://" + oq.i().kc() + "/ad_union_qa/sdk/get_ad_config");
        upVarXt.xt("x-pglcypher", "4");
        upVarXt.xt("x-ad-sdk-version", h.cw);
        upVarXt.xt("x-plugin-version", "7.0.1.2");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", oq.i().f());
            jSONObject.put("os", "android");
            jSONObject.put("ad_sdk_version", h.cw);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            upVarXt.j("application/octet-stream", com.bytedance.sdk.component.panglearmor.g.j().j(com.bytedance.sdk.openadsdk.core.rn.vl.j(jSONObject.toString().getBytes(StandardCharsets.UTF_8))));
            upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.a.16
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                    String strXt;
                    int iOptInt = -1;
                    if (xtVar == null) {
                        a.this.j((Function<SparseArray<Object>, Object>) function, -1, "response is null");
                        return;
                    }
                    String str = xtVar.cw().get("content-type");
                    String str2 = xtVar.cw().get("x-pglcypher");
                    String strOptString = "";
                    if (TextUtils.equals(str, "application/octet-stream") || TextUtils.equals(str2, "4")) {
                        strXt = com.bytedance.sdk.openadsdk.core.rn.vl.xt(com.bytedance.sdk.component.panglearmor.g.j().xt(xtVar.oq()));
                        if (TextUtils.isEmpty(strXt)) {
                            strOptString = "data is null";
                        } else {
                            PluginValueSet pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(function);
                            if (!TextUtils.isEmpty(strXt) && function != null && pluginValueSetXt != null && TextUtils.equals((CharSequence) pluginValueSetXt.objectValue(0, String.class), "GetAdConfigImpl")) {
                                oq.i().j(new oq.r(map, strXt));
                            }
                            iOptInt = 0;
                        }
                    } else {
                        try {
                            JSONObject jSONObject2 = new JSONObject(xtVar.r());
                            iOptInt = jSONObject2.optInt("code");
                            String strOptString2 = jSONObject2.optString("message");
                            try {
                                strOptString = jSONObject2.optString("data");
                                PluginValueSet pluginValueSetXt2 = com.bytedance.sdk.openadsdk.i.cw.xt(function);
                                if (!TextUtils.isEmpty(strOptString) && function != null && pluginValueSetXt2 != null && TextUtils.equals((CharSequence) pluginValueSetXt2.objectValue(0, String.class), "GetAdConfigImpl")) {
                                    oq.i().j(new oq.r(map, strOptString));
                                }
                            } catch (JSONException unused) {
                            }
                            String str3 = strOptString;
                            strOptString = strOptString2;
                            strXt = str3;
                        } catch (JSONException unused2) {
                            strXt = "";
                        }
                    }
                    if (iOptInt == 0) {
                        a.this.j((Function<SparseArray<Object>, Object>) function, strXt);
                    } else {
                        a.this.j((Function<SparseArray<Object>, Object>) function, iOptInt, strOptString);
                    }
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                    a.this.j((Function<SparseArray<Object>, Object>) function, -2, "response onFailure");
                }
            });
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
