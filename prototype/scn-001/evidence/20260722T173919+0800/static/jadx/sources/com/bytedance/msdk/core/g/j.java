package com.bytedance.msdk.core.g;

import android.text.TextUtils;
import com.bytedance.j.xt.ae;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.bt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    protected final Map<String, String> j = new HashMap();
    protected final l xt;

    public j(String str) {
        this.xt = l.j(str, com.bytedance.msdk.core.xt.getContext());
        cw();
    }

    private void cw(int i, String str, double d) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return;
        }
        this.xt.j(str, d + HXBridgeUtil.UNDERLINE_STR + System.currentTimeMillis());
        j(str);
    }

    public static String j(int i) {
        switch (i) {
            case 1:
                return MediationConstant.RIT_TYPE_BANNER;
            case 2:
                return MediationConstant.RIT_TYPE_INTERSTITIAL;
            case 3:
            case 4:
                return "splash";
            case 5:
                return AMPSConstants.AdType.AD_TYPE_NATIVE;
            case 6:
            default:
                return null;
            case 7:
                return MediationConstant.RIT_TYPE_REWARD_VIDEO;
            case 8:
                return "fullscreenVideo";
            case 9:
                return MediationConstant.RIT_TYPE_DRAW;
            case 10:
                return MediationConstant.RIT_TYPE_INTERSTITIAL_FULL;
        }
    }

    protected abstract Map<String, String> j();

    protected abstract JSONObject j(com.bytedance.msdk.core.oq.cw cwVar);

    protected void j(int i, String str, int i2, double d) {
        if (i2 == 1) {
            j(i, str, d);
        } else if (i2 == 3) {
            xt(i, str, d);
        } else if (i2 == 2) {
            cw(i, str, d);
        }
    }

    protected abstract void j(String str, int i, String str2);

    protected abstract void j(String str, String str2);

    protected void xt() {
        Map<String, ?> mapXt = this.xt.xt();
        if (mapXt != null) {
            for (Map.Entry<String, ?> entry : mapXt.entrySet()) {
                if (entry != null) {
                    j(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
        }
    }

    protected abstract boolean xt(String str, JSONObject jSONObject, Map<String, Object> map);

    protected double j(int i, String str, int i2) {
        if (i2 == 1) {
            return BigDecimal.valueOf(Double.parseDouble(j(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        if (i2 == 3) {
            return BigDecimal.valueOf(Double.parseDouble(xt(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        if (i2 == 2) {
            return BigDecimal.valueOf(Double.parseDouble(cw(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        return 0.0d;
    }

    private String cw(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            String strXt = this.xt.xt(str);
            if (!TextUtils.isEmpty(strXt) && !"0".equals(strXt)) {
                String[] strArrSplit = strXt.split(HXBridgeUtil.UNDERLINE_STR);
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str3.matches("[0-9]+")) {
                        try {
                            if (com.bytedance.msdk.core.xt.xt().j(System.currentTimeMillis() - Long.parseLong(str3))) {
                                return str2;
                            }
                            this.xt.m(str);
                        } catch (NumberFormatException unused) {
                            this.xt.m(str);
                            ae.j("自定义上报 saveTime format exception valueTimestamp " + strXt);
                        }
                    } else {
                        this.xt.m(str);
                        ae.j("自定义上报 saveTime is not number valueTimestamp " + strXt);
                    }
                }
            }
        }
        return "0";
    }

    private void xt(int i, String str, double d) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return;
        }
        this.xt.j(str, d + HXBridgeUtil.UNDERLINE_STR + System.currentTimeMillis());
        j(str);
    }

    public void j(double d, double d2, String str, String str2) {
        if (this.xt == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        j(str, "_last_post_cpm_", str2, d);
        j(str, "_last_bidding_cpm_", str2, d2);
    }

    private String xt(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            String strXt = this.xt.xt(str);
            if (!TextUtils.isEmpty(strXt) && !"0".equals(strXt)) {
                String[] strArrSplit = strXt.split(HXBridgeUtil.UNDERLINE_STR);
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (com.bytedance.msdk.core.xt.xt().j(System.currentTimeMillis() - Long.parseLong(str3))) {
                        return str2;
                    }
                    this.xt.m(str);
                }
            }
        }
        return "0";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double[] j(int r18, double r19, double r21, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.core.g.j.j(int, double, double, java.lang.String, java.lang.String):double[]");
    }

    protected String xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c2 : charArray) {
            sb.append(this.j.get(String.valueOf(c2)));
        }
        return sb.toString();
    }

    protected void cw() {
        this.j.put("0", bt.at);
        this.j.put("1", "b");
        this.j.put("2", bt.aD);
        this.j.put("3", "d");
        this.j.put("4", "e");
        this.j.put("5", "f");
        this.j.put(GlobalSetting.NATIVE_UNIFIED_AD, "g");
        this.j.put(GlobalSetting.UNIFIED_BANNER_AD, "h");
        this.j.put("8", bt.aA);
        this.j.put("9", "j");
        this.j.put(".", "k");
    }

    protected void j(String str, String str2, String str3, double d) {
        String str4 = str + str2;
        this.xt.j(str4, str3 + HXBridgeUtil.UNDERLINE_STR + d);
    }

    private synchronized void j(int i, String str, double d) {
        String str2 = "label_size_" + str;
        int iXt = this.xt.xt(str2, 0) + 1;
        String strJ = j(str, iXt);
        String strJ2 = j(str, d);
        j(strJ, i, strJ2);
        this.xt.j(strJ, strJ2);
        this.xt.j(str2, iXt);
    }

    private String j(int i, String str) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return "0";
        }
        double[] dArr = new double[2];
        Iterator<Map.Entry<String, String>> it = j().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (next != null) {
                String value = next.getValue();
                if (!TextUtils.isEmpty(value) && value.contains(str)) {
                    String[] strArrSplit = value.split(HXBridgeUtil.UNDERLINE_STR);
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    String str4 = strArrSplit[2];
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                        if (com.bytedance.msdk.core.xt.xt().j(System.currentTimeMillis() - Long.parseLong(str4))) {
                            dArr[0] = dArr[0] + 1.0d;
                            dArr[1] = dArr[1] + Double.parseDouble(str3);
                        } else {
                            it.remove();
                            this.xt.m(next.getKey());
                            String str5 = "label_size_" + str;
                            l lVar = this.xt;
                            lVar.j(str5, lVar.cw(str5) - 1);
                        }
                    }
                }
            }
        }
        return j(dArr);
    }

    public void j(String str) {
        for (int iCw = this.xt.cw("label_size_" + str); iCw > 0; iCw--) {
            try {
                String strJ = j(str, iCw);
                this.xt.m(strJ);
                j().remove(strJ);
            } catch (Throwable th) {
                com.bytedance.msdk.j.up.cw.r("CalculateLabelValueImpl", "clearFromSpByRit,ignore:" + th.toString());
            }
        }
    }

    private String j(String str, int i) {
        return "cpm_key_" + str + HXBridgeUtil.UNDERLINE_STR + i;
    }

    private String j(String str, double d) {
        return str + HXBridgeUtil.UNDERLINE_STR + d + HXBridgeUtil.UNDERLINE_STR + System.currentTimeMillis();
    }

    public String j(double[] dArr) {
        double d = dArr[0];
        return d != 0.0d ? new BigDecimal(dArr[1] / d).setScale(2, RoundingMode.HALF_UP).toString() : "-1.0";
    }

    protected void j(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (!com.bytedance.msdk.core.xt.xt().hl() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (xt(str, jSONObject2, map == null ? new HashMap<>() : map)) {
            try {
                jSONObject.putOpt("label", jSONObject2);
                if (map == null || map.get(HiAnalyticsConstant.BI_KEY_COST_TIME) == null) {
                    return;
                }
                jSONObject.put("uvalueExcTime", map.get(HiAnalyticsConstant.BI_KEY_COST_TIME));
            } catch (JSONException e) {
                vl.j(e);
            }
        }
    }
}
