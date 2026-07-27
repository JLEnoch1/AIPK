package com.bytedance.sdk.component.g.r;

import android.content.Context;
import com.bytedance.sdk.component.g.cw.ae;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static void j(Context context, int i, String str, int i2) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put(j(i2), str);
            }
            cw.xt("MultiProcessFileUtils", "saveData = ".concat(String.valueOf(str)));
            if (ae.j().j(i2).r() != null) {
                ae.j().j(i2).r().j(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String j(Context context, int i, int i2) {
        String strJ;
        if (i != 1) {
            strJ = "";
        } else {
            try {
                if (ae.j().j(i2).r() != null) {
                    strJ = ae.j().j(i2).r().j(context, j(i2), "");
                }
            } catch (Exception unused) {
            }
        }
        return strJ instanceof String ? String.valueOf(strJ) : "";
    }

    private static String j(int i) {
        return "tnc_config".concat(String.valueOf(i));
    }
}
