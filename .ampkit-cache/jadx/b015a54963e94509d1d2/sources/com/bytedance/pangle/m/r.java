package com.bytedance.pangle.m;

import android.os.Build;
import androidx.annotation.NonNull;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.m.m;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class r implements m.j {
    private static boolean xt(@NonNull String str, @NonNull String str2) {
        try {
            return j.j(xt.j(str, str2, xt.xt));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.pangle.m.m.j
    public boolean j(String str, int i) {
        String strXt = com.bytedance.pangle.up.cw.xt(str, i);
        ZeusLogger.d(ZeusLogger.TAG_INSTALL, "full DexOpt:".concat(String.valueOf(strXt)));
        String strCw = com.bytedance.pangle.up.cw.cw(str, i);
        StringBuilder sb = new StringBuilder();
        sb.append(strCw);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("compFully");
        sb.append(xt.xt(strXt));
        String string = sb.toString();
        String str3 = strCw + str2 + xt.j(strXt);
        if (!xt(strXt, string)) {
            return false;
        }
        j(string, str3);
        boolean zJ = xt.j(str3);
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt result:".concat(String.valueOf(zJ)));
        return zJ;
    }

    private void j(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            file.renameTo(new File(str2));
        }
        String str3 = Build.VERSION.SDK_INT >= 26 ? ".odex" : ".dex";
        File file2 = new File(str.replace(str3, ".vdex"));
        if (file2.exists()) {
            file2.renameTo(new File(str2.replace(str3, ".vdex")));
        }
    }
}
