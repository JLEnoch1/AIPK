package xyz.adscope.amps.tool.util;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSRegularUtil {
    public static boolean isInteger(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (Pattern.compile("-?\\d+").matcher(str).matches()) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
