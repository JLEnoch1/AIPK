package com.bytedance.sdk.openadsdk.core.gq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.openadsdk.core.cw.r;
import com.bytedance.sdk.openadsdk.core.gq.j.cw;
import com.bytedance.sdk.openadsdk.core.gq.j.up;
import com.bytedance.sdk.openadsdk.core.rn.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.st;
import com.bytedance.sdk.openadsdk.core.x.xt;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.taobao.agoo.a.a.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile j j;
    private static final List<String> jy = Arrays.asList("-10001", "-10008", "103111", "105002", "-5", "-2", "-15", "-10", "-11");
    private final cw cw;
    private final st r;
    private String[] tl;
    private final r up;
    private final Context xt;
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private long g = 0;
    private long oq = 0;
    private long qv = 0;
    private long vl = 0;
    private boolean m = true;

    private j(Context context) {
        this.xt = context;
        this.cw = cw.j(context);
        r rVarJ = r.j();
        this.up = rVarJ;
        if (rVarJ == null) {
            this.r = new st("", "-1", "", "");
            return;
        }
        String strCw = rVarJ.cw("cr", 3300000L);
        if (TextUtils.isEmpty(strCw)) {
            this.r = new st("", "", "", "");
        } else {
            this.r = new st(rVarJ.cw("vd", j(strCw)), rVarJ.cw(NotificationCompat.CATEGORY_ERROR, j(strCw)), rVarJ.cw("tk", j(strCw)), rVarJ.cw("cr", j(strCw)));
        }
        cw();
    }

    private void cw() {
        r rVar = this.up;
        if (rVar != null) {
            this.oq = rVar.xt("uni_fir_ts", 0L);
            if (uf.j(System.currentTimeMillis(), this.oq)) {
                this.qv = this.up.xt("uni_times", 0L);
                this.vl = this.up.xt("uni_ts", 0L);
            } else {
                this.qv = 0L;
                this.vl = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.ae.set(false);
        this.cw.xt();
    }

    private boolean xt() {
        r rVar = this.up;
        if (rVar != null) {
            String strCw = rVar.cw("cr", 3300000L);
            if (!TextUtils.isEmpty(strCw) && !TextUtils.isEmpty(this.up.cw("tk", j(strCw)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long j(String str) {
        byte b2;
        switch (str.hashCode()) {
            case 49:
                b2 = !str.equals("1") ? (byte) -1 : (byte) 1;
                break;
            case 50:
                if (str.equals("2")) {
                    b2 = 0;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    b2 = 2;
                    break;
                }
                break;
        }
        return b2 != 0 ? 3300000L : 50000L;
    }

    public static j j(Context context) {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j(context);
                }
            }
        }
        return j;
    }

    public st j() {
        if (!xt() && this.m) {
            if (!this.ae.compareAndSet(false, true)) {
                return this.r;
            }
            tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.gq.j.1
                /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    int iJ;
                    String strConcat;
                    final ArrayList arrayList = new ArrayList();
                    if (xt.j(j.this.xt, "android.permission.ACCESS_NETWORK_STATE") != -1) {
                        iJ = j.this.cw.j();
                        if (iJ != 3 || xt.j(j.this.xt, "android.permission.CHANGE_NETWORK_STATE") != -1) {
                            if (iJ == 3 || iJ == 2) {
                                String strJ = up.j();
                                strJ.hashCode();
                                switch (strJ) {
                                    case "0":
                                        j.this.m = false;
                                        strConcat = "3";
                                        break;
                                    case "1":
                                        arrayList.add("https://msg.cmpassport.com/h5/getMobile");
                                        strConcat = "";
                                        break;
                                    case "2":
                                        arrayList.add("https://nisportal.10010.com:9001/api?appid=1554778161154");
                                        strConcat = "";
                                        break;
                                    case "3":
                                        arrayList.add("https://id6.me/gw/preuniq.do");
                                        strConcat = "";
                                        break;
                                    case "4":
                                    case "6":
                                        arrayList.add("https://msg.cmpassport.com/h5/getMobile");
                                        arrayList.add("https://id6.me/gw/preuniq.do");
                                        arrayList.add("https://nisportal.10010.com:9001/api?appid=1554778161154");
                                        strConcat = "";
                                        break;
                                    default:
                                        j.this.m = false;
                                        strConcat = "2";
                                        break;
                                }
                            } else {
                                strConcat = "4".concat(String.valueOf(iJ));
                            }
                        }
                        if (TextUtils.isEmpty(strConcat)) {
                            j.this.r.j("", strConcat, "", "");
                            j.this.ae.set(false);
                            return;
                        }
                        j.this.r.j("", "1", "", "");
                        if (iJ == 3) {
                            j.this.cw.j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.gq.j.1.1
                                @Override // com.bytedance.sdk.openadsdk.core.gq.j.cw.j
                                public void j(Network network) {
                                    if (network == null) {
                                        j.this.r();
                                    } else {
                                        j.this.j(network, (List<String>) arrayList);
                                    }
                                }
                            });
                            return;
                        } else {
                            j.this.j((Network) null, arrayList);
                            return;
                        }
                    }
                    iJ = 0;
                    j.this.m = false;
                    strConcat = "5";
                    if (TextUtils.isEmpty(strConcat)) {
                    }
                }
            });
            return this.r;
        }
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b A[ADDED_TO_REGION, EDGE_INSN: B:76:0x010b->B:58:0x010b BREAK  A[LOOP:0: B:3:0x0007->B:79:0x0007], REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Network network, List<String> list) {
        int iHashCode;
        byte b2;
        String str;
        String str2;
        String strJ;
        String str3;
        String strJ2;
        for (String str4 : list) {
            try {
                iHashCode = str4.hashCode();
            } catch (Exception unused) {
                this.r.j("", GlobalSetting.NATIVE_UNIFIED_AD, "", "");
            }
            if (iHashCode == 15305274) {
                if (str4.equals("https://msg.cmpassport.com/h5/getMobile")) {
                    b2 = 0;
                }
                if (b2 != 0) {
                }
                j(network, strJ, strJ2, str, str3, str2);
                if (!TextUtils.isEmpty(this.r.xt())) {
                }
            } else {
                if (iHashCode != 899606572) {
                    b2 = (iHashCode == 1964448447 && str4.equals("https://id6.me/gw/preuniq.do")) ? (byte) 1 : (byte) -1;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                this.ae.set(false);
                                return;
                            }
                            long j2 = this.qv + 1;
                            this.qv = j2;
                            r rVar = this.up;
                            if (rVar != null) {
                                rVar.j("uni_times", j2);
                                if (this.qv == 1) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    this.oq = jCurrentTimeMillis;
                                    this.up.j("uni_fir_ts", jCurrentTimeMillis);
                                }
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            str = "2";
                            if (uf.j(jCurrentTimeMillis2, this.oq) && this.qv >= 30 && jCurrentTimeMillis2 - this.vl < 3000000) {
                                this.r.j("2", GlobalSetting.UNIFIED_BANNER_AD, "", "2");
                            } else {
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                this.vl = jCurrentTimeMillis3;
                                r rVar2 = this.up;
                                if (rVar2 != null) {
                                    rVar2.j("uni_ts", jCurrentTimeMillis3);
                                }
                                strJ = str4;
                                strJ2 = null;
                                str2 = null;
                                str3 = "2";
                            }
                            if (!TextUtils.isEmpty(this.r.xt()) || (!TextUtils.isEmpty(this.r.j()) && !jy.contains(this.r.j()))) {
                                break;
                            }
                        } else {
                            String strJ3 = com.bytedance.sdk.component.utils.j.j(8);
                            str2 = strJ3;
                            str = "3";
                            strJ2 = null;
                            str3 = "1";
                            strJ = com.bytedance.sdk.openadsdk.core.gq.j.r.j(str4, strJ3);
                        }
                    } else {
                        str = "1";
                        str2 = null;
                        strJ = str4;
                        str3 = "0";
                        strJ2 = com.bytedance.sdk.openadsdk.core.gq.j.r.j();
                    }
                    j(network, strJ, strJ2, str, str3, str2);
                    if (!TextUtils.isEmpty(this.r.xt())) {
                        break;
                    }
                    break;
                    break;
                }
                if (str4.equals("https://nisportal.10010.com:9001/api?appid=1554778161154")) {
                    b2 = 2;
                }
                if (b2 != 0) {
                }
                j(network, strJ, strJ2, str, str3, str2);
                if (!TextUtils.isEmpty(this.r.xt())) {
                }
            }
        }
        if (!TextUtils.isEmpty(this.r.j()) && jy.contains(this.r.j())) {
            this.m = false;
        }
        r();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(Network network, String str, String str2, String str3, String str4, String str5) {
        byte b2;
        String str6;
        String string;
        JSONObject jSONObjectJ = ("1".equals(str3) && TextUtils.isEmpty(str2)) ? null : com.bytedance.sdk.openadsdk.core.gq.j.xt.j(network, str, str2);
        String str7 = "";
        if (jSONObjectJ == null) {
            this.r.j(str4, GlobalSetting.NATIVE_UNIFIED_AD, "", str3);
            return;
        }
        try {
            switch (str3.hashCode()) {
                case 49:
                    b2 = !str3.equals("1") ? (byte) -1 : (byte) 0;
                    break;
                case 50:
                    if (str3.equals("2")) {
                        b2 = 2;
                        break;
                    }
                    break;
                case 51:
                    if (str3.equals("3")) {
                        b2 = 1;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (b2 == 0) {
                JSONObject jSONObject = jSONObjectJ.getJSONObject(AgooConstants.MESSAGE_BODY);
                String string2 = jSONObject.getString(b.JSON_ERRORCODE);
                if ("103000".equals(string2)) {
                    string = jSONObject.getString("token");
                    str6 = string;
                    str7 = "0";
                } else {
                    str6 = "";
                    str7 = string2;
                }
            } else if (b2 == 1) {
                String strValueOf = String.valueOf(jSONObjectJ.getInt("result"));
                if ("0".equals(strValueOf)) {
                    string = new JSONObject(com.bytedance.sdk.openadsdk.core.gq.j.j.j(false, com.bytedance.sdk.component.utils.up.j(jSONObjectJ.getString("data")), str5)).getString("accessCode");
                    str6 = string;
                    str7 = "0";
                } else {
                    str7 = strValueOf;
                    str6 = "";
                }
            } else if (b2 != 2) {
                str6 = "";
            } else {
                String strOptString = jSONObjectJ.has("code") ? jSONObjectJ.optString("code") : "";
                if (jSONObjectJ.has("authurl")) {
                    String string3 = jSONObjectJ.getString("authurl");
                    if (!TextUtils.isEmpty(string3)) {
                        Pair<String, String> pairJ = j(network, string3 + "/api?appid=1554778161154", str3, str4);
                        Object obj = pairJ.first;
                        if (obj != null) {
                            strOptString = (String) obj;
                        }
                        Object obj2 = pairJ.second;
                        if (obj2 != null) {
                            str7 = (String) obj2;
                        }
                    }
                }
                str6 = str7;
                str7 = strOptString;
            }
            this.r.j(str4, str7, str6, str3);
            if (this.up == null || TextUtils.isEmpty(str6)) {
                return;
            }
            this.up.r("vd", str4);
            this.up.r("cr", str3);
            this.up.r(NotificationCompat.CATEGORY_ERROR, str7);
            this.up.r("tk", str6);
        } catch (Exception unused) {
        }
    }

    private Pair<String, String> j(Network network, String str, String str2, String str3) {
        String string;
        JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.gq.j.xt.j(network, str, null);
        String string2 = GlobalSetting.NATIVE_UNIFIED_AD;
        try {
            if (jSONObjectJ == null) {
                this.r.j(str3, GlobalSetting.NATIVE_UNIFIED_AD, "", str2);
                return new Pair<>(GlobalSetting.NATIVE_UNIFIED_AD, "");
            }
            if (jSONObjectJ.has("err_code")) {
                string2 = jSONObjectJ.getString("err_code");
            }
            if (this.tl == null || System.currentTimeMillis() - this.g > 3600000) {
                this.tl = oq.g();
                this.g = System.currentTimeMillis();
            }
            String[] strArr = this.tl;
            if (strArr.length == 2 && !TextUtils.isEmpty(strArr[1])) {
                this.r.j(this.tl[1]);
            }
            if (jSONObjectJ.has("province")) {
                this.r.xt(jSONObjectJ.getString("province"));
            }
            if (jSONObjectJ.has("code")) {
                string2 = "0";
                string = jSONObjectJ.getString("code");
            } else {
                string = "";
            }
            return new Pair<>(string2, string);
        } catch (Throwable unused) {
            return new Pair<>(GlobalSetting.NATIVE_UNIFIED_AD, "");
        }
    }
}
