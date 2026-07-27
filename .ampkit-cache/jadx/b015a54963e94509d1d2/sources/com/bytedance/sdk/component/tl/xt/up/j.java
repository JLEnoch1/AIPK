package com.bytedance.sdk.component.tl.xt.up;

import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.tl.j.j.m;
import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.tl;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.tl.xt.cw.cw;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.agoo.a.a.b;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.tl.j.j.j<com.bytedance.sdk.component.tl.j.xt> {
    private static final SimpleDateFormat xt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private final String cw = "x-pglcypher";
    private final boolean j = xt();
    private up r;

    private boolean m(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private Map<String, String> r(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (m(jSONObject)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    private int up(JSONObject jSONObject) {
        int iIndexOf;
        if (jSONObject == null) {
            return 0;
        }
        try {
            String strOptString = jSONObject.optString("s_sig_ts");
            if (strOptString == null || (iIndexOf = strOptString.indexOf(HXBridgeUtil.UNDERLINE_STR)) < 5) {
                return 512;
            }
            String strSubstring = strOptString.substring(0, iIndexOf);
            String strSubstring2 = strOptString.substring(iIndexOf + 1);
            JSONObject jSONObjectG = j().r().vl().g();
            if (j((jSONObjectG != null ? jSONObjectG.optString("device_id") : "") + HXBridgeUtil.UNDERLINE_STR + strSubstring, strSubstring2)) {
                return Math.abs((System.currentTimeMillis() / 1000) - Long.valueOf(strSubstring).longValue()) > 300 ? 513 : 0;
            }
            return 512;
        } catch (Throwable unused) {
            return 512;
        }
    }

    private String xt(int i) {
        return i >= 4 ? "application/octet-stream" : "application/octet-stream;tt-data=a";
    }

    public static byte[] xt(JSONObject jSONObject) {
        return jSONObject == null ? new byte[0] : jSONObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public boolean cw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase(b.JSON_SUCCESS);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static PublicKey cw() throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKtjHB7PDkflFl5bX4x/25mE9x2/C6kd\n8wVgzXFiC67Jx+meptu1hL54XgnPnI+AvxXhEgN/+DZUmrRPdvB+UZECAwEAAQ==".getBytes(Charset.forName("UTF-8")), 2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public up j() {
        if (this.r == null) {
            this.r = com.bytedance.sdk.component.tl.xt.j.cw("csj").cw();
        }
        return this.r;
    }

    private static boolean xt() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public List<com.bytedance.sdk.component.tl.j.xt> xt(List<com.bytedance.sdk.component.tl.j.xt> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectAe = xtVar.ae();
                String strOptString = jSONObjectAe.optString("label");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObjectAe.optString(NotificationCompat.CATEGORY_EVENT);
                }
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, strOptString);
                long jOptLong = jSONObjectAe.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", xt.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObjectAe.has("params") && jSONObjectAe.has(NotificationCompat.CATEGORY_EVENT)) {
                    jSONObject2 = jSONObjectAe.optJSONObject("params");
                } else {
                    Iterator<String> itKeys = jSONObjectAe.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.equals(next, "label")) {
                            jSONObject2.putOpt(next, jSONObjectAe.opt(next));
                        }
                    }
                }
                jSONObject.putOpt("params", jSONObject2);
                com.bytedance.sdk.component.tl.xt.r.j.j jVar = new com.bytedance.sdk.component.tl.xt.r.j.j(xtVar.cw(), jSONObject);
                jVar.j(xtVar.r());
                jVar.xt(xtVar.up());
                arrayList.add(jVar);
            } catch (Exception e) {
                cw.cw(e.getMessage(), j());
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.component.tl.j.j.j
    public com.bytedance.sdk.component.tl.xt.xt.cw.xt j(List<com.bytedance.sdk.component.tl.j.xt> list) {
        tl tlVarVl;
        com.bytedance.sdk.component.tl.xt.xt.cw.xt xtVarJ;
        String strM;
        r rVarR = j().r();
        if (rVarR != null) {
            try {
                if (rVarR.r() && (tlVarVl = rVarR.vl()) != null && list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    String str = "1streqid";
                    String strM2 = "2ndreqid";
                    String str2 = "";
                    boolean z = false;
                    for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
                        try {
                            if (TextUtils.equals(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW, com.bytedance.sdk.component.tl.xt.cw.j.j(xtVar, j()))) {
                                String strJ = com.bytedance.sdk.component.tl.xt.cw.j.j(xtVar.ae(), this.r);
                                if (!z) {
                                    strM = com.bytedance.sdk.component.tl.xt.cw.j.m(xtVar, this.r);
                                } else {
                                    strM2 = com.bytedance.sdk.component.tl.xt.cw.j.m(xtVar, this.r);
                                    strM = strM2;
                                }
                                str2 = strJ;
                                str = strM;
                                z = true;
                            }
                            arrayList.add(xtVar);
                        } catch (Throwable th) {
                            th = th;
                            cw.cw("NetApiImpl", "uploadEvent error" + th.getMessage(), j());
                            return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(false, 509, th.getMessage(), false, "error");
                        }
                    }
                    int iOq = tlVarVl.oq();
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    JSONObject jSONObjectJ = tlVarVl.j(xt(arrayList), this.j);
                    byte[] bArrJ = tlVarVl.j(jSONObjectJ, iOq);
                    if (bArrJ == null) {
                        JSONObject jSONObjectJ2 = tlVarVl.j(jSONObjectJ);
                        bArrJ = xt(jSONObjectJ2);
                        xtVarJ = j(bArrJ, r(jSONObjectJ2), "application/json; charset=utf-8");
                    } else {
                        xtVarJ = j(bArrJ, j(iOq), xt(iOq));
                    }
                    if (z) {
                        int length = bArrJ != null ? bArrJ.length : 0;
                        if (xtVarJ != null) {
                            com.bytedance.sdk.component.tl.xt.cw.j.j(xtVarJ.j, xtVarJ.xt, xtVarJ.cw, str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + strM2, length, str2);
                        }
                    }
                    return xtVarJ;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return null;
    }

    private void xt(byte[] bArr, Map<String, String> map, String str) {
        up upVarJ;
        r rVarR;
        tl tlVarVl;
        if (bArr == null || bArr.length == 0 || (upVarJ = j()) == null || (rVarR = upVarJ.r()) == null || (tlVarVl = rVarR.vl()) == null || !tlVarVl.j()) {
            return;
        }
        m mVarUp = tlVarVl.up();
        mVarUp.j(tlVarVl.xt());
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mVarUp.j(entry.getKey(), entry.getValue());
            }
        }
        mVarUp.j(str, bArr);
        mVarUp.j("User-Agent", rVarR.up());
        mVarUp.j(new com.bytedance.sdk.component.tl.j.j.cw() { // from class: com.bytedance.sdk.component.tl.xt.up.j.1
            @Override // com.bytedance.sdk.component.tl.j.j.cw
            public void j(com.bytedance.sdk.component.tl.j.j.r rVar, com.bytedance.sdk.component.tl.j.j.up upVar) {
                if (upVar == null || !upVar.j()) {
                    j.this.j();
                } else {
                    upVar.xt();
                    j.this.j();
                }
            }

            @Override // com.bytedance.sdk.component.tl.j.j.cw
            public void j(com.bytedance.sdk.component.tl.j.j.r rVar, IOException iOException) {
                iOException.getMessage();
                j.this.j();
            }
        });
    }

    private Map<String, String> j(int i) {
        HashMap map = new HashMap();
        if (i >= 4) {
            map.put("Content-Encoding", "union_sdk_encode");
            map.put("x-pglcypher", String.valueOf(i));
        }
        map.put("Content-Type", xt(i));
        return map;
    }

    private com.bytedance.sdk.component.tl.xt.xt.cw.xt j(byte[] bArr, Map<String, String> map, String str) {
        int iUp;
        boolean zCw;
        boolean z;
        int i;
        boolean z2;
        String str2;
        try {
            r rVarR = j().r();
            tl tlVarVl = rVarR.vl();
            m mVarUp = tlVarVl.up();
            mVarUp.j(tlVarVl.m());
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    mVarUp.j(entry.getKey(), entry.getValue());
                }
            }
            mVarUp.j(str, bArr);
            mVarUp.j("User-Agent", rVarR.up());
            com.bytedance.sdk.component.tl.j.j.up upVarJ = mVarUp.j();
            if (upVarJ == null) {
                return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(false, 510, "RSP IS NULL", false, "error");
            }
            if (!upVarJ.j() || TextUtils.isEmpty(upVarJ.xt())) {
                iUp = 0;
                zCw = false;
            } else {
                JSONObject jSONObject = new JSONObject(upVarJ.xt());
                zCw = cw(jSONObject);
                iUp = up(jSONObject);
            }
            int iCw = upVarJ.cw();
            String str3 = upVarJ.up() != null ? upVarJ.up().get("x-tt-logid") : "error";
            boolean z3 = !zCw && iCw == 200;
            String strR = upVarJ.r();
            if (strR == null || TextUtils.isEmpty(strR)) {
                strR = "DEFAULT OK";
            }
            if (iUp != 0) {
                str2 = "RSP FAIL";
                i = iUp;
                z = false;
                z2 = true;
            } else {
                z = zCw;
                i = iCw;
                z2 = z3;
                str2 = strR;
            }
            xt(bArr, map, str);
            return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(z, i, str2, z2, str3);
        } catch (Throwable th) {
            cw.cw("NetApiImpl", "uploadEvent error" + th.getMessage(), j());
            return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(false, 511, th.getMessage(), false, "error");
        }
    }

    private boolean j(String str, String str2) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(cw().getEncoded()));
        Signature signature = Signature.getInstance("Sha1withRSA");
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(str.getBytes());
        return signature.verify(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 2));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:23|(1:35)(13:27|28|(1:30)(1:31)|32|(0)|49|37|52|38|(1:40)|41|46|47)|36|49|37|52|38|(0)|41|46|47) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
    
        r1 = r0;
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        r0 = r2;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        r8 = r12;
        r6 = r0;
        r7 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6 A[Catch: all -> 0x00be, TRY_LEAVE, TryCatch #2 {all -> 0x00be, blocks: (B:38:0x00b0, B:40:0x00b6), top: B:52:0x00b0 }] */
    @Override // com.bytedance.sdk.component.tl.j.j.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.sdk.component.tl.xt.xt.cw.xt j(JSONObject jSONObject) {
        tl tlVarVl;
        boolean z;
        com.bytedance.sdk.component.tl.j.j.up upVarJ;
        boolean z2;
        r rVarR = j().r();
        if (rVarR == null || !rVarR.r() || jSONObject == null || jSONObject.length() <= 0 || (tlVarVl = rVarR.vl()) == null) {
            return null;
        }
        m mVarUp = tlVarVl.up();
        mVarUp.j(tlVarVl.ae());
        int iOq = tlVarVl.oq();
        byte[] bArrXt = tlVarVl.xt(jSONObject, iOq);
        if (bArrXt == null) {
            mVarUp.xt(tlVarVl.j(jSONObject).toString());
        } else {
            mVarUp.j(xt(iOq), bArrXt);
            mVarUp.j("x-pglcypher", String.valueOf(iOq));
        }
        mVarUp.j("User-Agent", rVarR.up());
        String strR = "error unknown";
        boolean z3 = false;
        try {
            upVarJ = mVarUp.j();
        } catch (Throwable unused) {
            int i = 0;
            z = false;
        }
        if (upVarJ == null) {
            return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(false, 0, "error unknown", false, "ignore");
        }
        if (upVarJ.j() && !TextUtils.isEmpty(upVarJ.xt())) {
            JSONObject jSONObject2 = new JSONObject(upVarJ.xt());
            int iOptInt = jSONObject2.optInt("code", -1);
            strR = jSONObject2.optString("data", "");
            z = true;
            z2 = iOptInt == 20000;
            if (iOptInt != 60005) {
            }
            int iCw = upVarJ.cw();
            if (!upVarJ.j()) {
                strR = upVarJ.r();
            }
            String str = strR;
            int i2 = iCw;
            boolean z4 = z2;
            return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(z4, i2, str, z, "ignore");
        }
        z2 = false;
        z = false;
        int iCw2 = upVarJ.cw();
        if (!upVarJ.j()) {
        }
        String str2 = strR;
        int i22 = iCw2;
        boolean z42 = z2;
        return new com.bytedance.sdk.component.tl.xt.xt.cw.xt(z42, i22, str2, z, "ignore");
    }
}
