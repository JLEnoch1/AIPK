package com.bytedance.sdk.openadsdk.core.gq.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.kt;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private static final List<String> j = new ArrayList(Arrays.asList("1", "3", "2"));

    private static String j(String str) {
        str.hashCode();
        switch (str) {
            case "46000":
            case "46002":
            case "46004":
            case "46007":
            case "46008":
                return "1";
            case "46001":
            case "46006":
            case "46009":
                return "2";
            case "46003":
            case "46005":
            case "46011":
                return "3";
            default:
                return "0";
        }
    }

    public static String j() {
        String strI = kt.i();
        String strMi = kt.mi();
        String strW = kt.w();
        String strKt = kt.kt();
        if (!kt.av()) {
            return "5";
        }
        if (TextUtils.isEmpty(strI) || TextUtils.isEmpty(strMi)) {
            if (TextUtils.isEmpty(strW) || TextUtils.isEmpty(strKt)) {
                return "4";
            }
            return j(strW + strKt);
        }
        if (TextUtils.isEmpty(strW) || TextUtils.isEmpty(strKt)) {
            return j(strI + strMi);
        }
        String strJ = j(strI + strMi);
        String strJ2 = j(strW + strKt);
        List<String> list = j;
        return (list.contains(strJ) && list.contains(strJ2) && !strJ2.equals(strJ)) ? GlobalSetting.NATIVE_UNIFIED_AD : list.contains(strJ) ? strJ : list.contains(strJ2) ? strJ2 : "0";
    }
}
