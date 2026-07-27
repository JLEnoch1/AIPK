package com.bytedance.msdk.up.xt;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.msdk.tl.az;
import com.bytedance.msdk.tl.cw;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.v;
import com.bytedance.msdk.tl.x;
import com.bytedance.msdk.up.up;
import com.bytedance.sdk.component.panglearmor.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.agoo.a.a.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements j<com.bytedance.msdk.up.j> {
    public static volatile boolean j = false;
    private static volatile boolean xt = true;
    private int cw = 0;
    private int r = 0;

    private JSONObject cw(List<com.bytedance.msdk.up.j> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_user_agent", x.h());
            jSONObject.put("client_ip", x.f());
            jSONObject.put("header", v.xt());
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.msdk.up.j> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().xt);
            }
            jSONObject.put("event_v3", jSONArray);
            jSONObject.put("magic_tag", "ss_app_log");
            jSONObject.put("_gen_time", System.currentTimeMillis());
        } catch (JSONException e) {
            j("getAdEventV3Json", "exception: " + e.toString());
            vl.j(e);
        }
        return jSONObject;
    }

    private byte[] r(List<com.bytedance.msdk.up.j> list) {
        try {
            return j(cw.j(cw(list)).toString());
        } catch (Throwable th) {
            j("buildAdEventV3Body2", "exception: " + th.toString());
            vl.j(th);
            return null;
        }
    }

    private byte[] xt(List<com.bytedance.msdk.up.j> list) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObjectCw = cw(list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (IOException e) {
                    vl.j(e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            gZIPOutputStream.write(jSONObjectCw.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            j("buildAdEventV3BodyRaw", "exception: " + e.toString());
            vl.j(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    vl.j(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.bytedance.msdk.up.xt.j
    public boolean j() {
        return !com.bytedance.msdk.core.xt.xt().xt() && g.xt();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private up j(String str, byte[] bArr, boolean z) {
        String str2;
        boolean z2;
        String str3;
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.msdk.r.xt.j().xt().xt();
        upVarXt.j(str);
        String strTl = com.bytedance.msdk.core.j.qv().tl();
        if (!TextUtils.isEmpty(strTl)) {
            upVarXt.xt("X-Tt-Env", strTl);
            upVarXt.xt("x-use-ppe", "1");
        }
        if (z) {
            upVarXt.xt("x-pglcypher", "4");
            upVarXt.xt("Content-Encoding", "union_sdk_encode");
            str2 = "application/octet-stream";
        } else {
            str2 = "application/octet-stream;tt-data=a";
        }
        upVarXt.xt("User-Agent", com.bytedance.msdk.xt.xt.j);
        upVarXt.j(str2, bArr);
        com.bytedance.sdk.component.g.xt xtVarJ = upVarXt.j();
        boolean z3 = true;
        if (xtVarJ != null) {
            try {
            } catch (JSONException e) {
                int i = this.r;
                this.r = i + 1;
                if (i < 20) {
                    j("doUploadApplogAdEvent", "exception: " + e);
                }
                com.bytedance.msdk.j.up.cw.r("uploadEvent", "ignore:" + e.toString());
                vl.j(e);
            }
            z2 = j(new JSONObject(xtVarJ.r()));
        }
        int iJ = xtVarJ != null ? xtVarJ.j() : 0;
        if (z2 || iJ != 200) {
            if (xtVarJ != null) {
                String strXt = xtVarJ.xt();
                if (z2) {
                    str3 = strXt;
                } else {
                    str3 = strXt + "::" + xtVarJ.r();
                }
            } else {
                str3 = "error unknown";
            }
            z3 = false;
        } else {
            str3 = "server say not success";
        }
        return new up(z2, iJ, str3, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private up j(String str, byte[] bArr) {
        boolean z;
        String str2;
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.msdk.r.xt.j().xt().xt();
        upVarXt.j(str);
        String strTl = com.bytedance.msdk.core.j.qv().tl();
        if (!TextUtils.isEmpty(strTl)) {
            upVarXt.xt("X-Tt-Env", strTl);
            upVarXt.xt("x-use-ppe", "1");
        }
        upVarXt.xt("User-Agent", com.bytedance.msdk.xt.xt.j);
        upVarXt.xt("Content-Encoding", "union_sdk_encode");
        upVarXt.j("application/json; charset=utf-8", bArr);
        com.bytedance.sdk.component.g.xt xtVarJ = upVarXt.j();
        boolean z2 = true;
        if (xtVarJ != null) {
            try {
            } catch (JSONException e) {
                int i = this.r;
                this.r = i + 1;
                if (i < 20) {
                    j("doUploadApplogAdEventV3", "exception: " + e);
                }
                com.bytedance.msdk.j.up.cw.r("uploadEvent", "ignore:" + e.toString());
                vl.j(e);
            }
            z = j(new JSONObject(xtVarJ.r()));
        }
        int iJ = xtVarJ != null ? xtVarJ.j() : 0;
        if (z || iJ != 200) {
            if (xtVarJ != null) {
                String strXt = xtVarJ.xt();
                if (z) {
                    str2 = strXt;
                } else {
                    str2 = strXt + "::" + xtVarJ.r();
                }
            } else {
                str2 = "error unknown";
            }
            z2 = false;
        } else {
            str2 = "server say not success";
        }
        return new up(z, iJ, str2, z2);
    }

    @Override // com.bytedance.msdk.up.xt.j
    public up j(List<com.bytedance.msdk.up.j> list) {
        up upVarJ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (list == null) {
            return null;
        }
        boolean z = true;
        try {
            if (list.isEmpty()) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- v3: " + list.size());
            boolean zJ = j();
            byte[] bArrJ = j(list, zJ);
            if (bArrJ != null && bArrJ.length > 0) {
                upVarJ = j(com.bytedance.msdk.core.cw.xt(), bArrJ, zJ);
            } else {
                upVarJ = j(com.bytedance.msdk.core.cw.xt(), r(list));
            }
            if (list.size() < com.bytedance.msdk.core.xt.xt().s()) {
                z = false;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            l.j(upVarJ.j, list.size(), j(z), jElapsedRealtime2, upVarJ.xt + "::" + upVarJ.cw);
            return upVarJ;
        } catch (Throwable th) {
            int i = this.cw;
            this.cw = i + 1;
            if (i < 20) {
                j("uploadEvent", "exception: " + th.toString());
            }
            com.bytedance.msdk.j.up.cw.r("ReportNetApiImpl", "uploadEvent error:");
            vl.j(th);
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            l.j(false, 0, j(z), jElapsedRealtime3, "-1::" + th);
            return new up(false, 509, "service_busy", false);
        }
    }

    private String j(boolean z) {
        if (xt) {
            xt = false;
            return "1";
        }
        if (!j) {
            return z ? "3" : "2";
        }
        j = false;
        return "4";
    }

    private byte[] j(List<com.bytedance.msdk.up.j> list, boolean z) throws Throwable {
        byte[] bArrJ;
        byte[] bArrXt = xt(list);
        if (bArrXt == null) {
            j("buildAdEventV3Body", "zipData is null");
        } else if (bArrXt.length <= 0) {
            j("buildAdEventV3Body", "zipData len 0");
        }
        if (z) {
            bArrJ = g.j().j(bArrXt);
        } else {
            bArrJ = j(bArrXt, bArrXt.length);
        }
        if (bArrJ == null) {
            j("buildAdEventV3Body", "data is null");
        } else if (bArrJ.length <= 0) {
            j("buildAdEventV3Body", "data len 0");
        }
        return bArrJ;
    }

    private byte[] j(String str) {
        try {
            return str == null ? new byte[0] : str.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    private byte[] j(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return az.j(bArr, i);
                }
            } catch (Throwable th) {
                j("encrypt", "exception: " + th.toString());
                vl.j(th);
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("inputData is ");
        sb.append(bArr == null ? "null" : "0");
        j("encrypt", sb.toString());
        return null;
    }

    public static void j(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ts", Long.valueOf(System.currentTimeMillis()));
            jSONObject.putOpt("v3_Id", str);
            jSONObject.putOpt("v3_err_msg", str2);
            l.j(jSONObject);
        } catch (Throwable unused) {
        }
    }

    private boolean j(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.optInt("code") != 20000) {
                    return b.JSON_SUCCESS.equals(jSONObject.optString("message"));
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
