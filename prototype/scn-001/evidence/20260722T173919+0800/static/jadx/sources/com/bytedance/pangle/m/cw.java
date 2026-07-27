package com.bytedance.pangle.m;

import androidx.annotation.NonNull;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.m.m;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements m.j {
    @Override // com.bytedance.pangle.m.m.j
    public boolean j(String str, int i) {
        String strJ = ae.j(str, i);
        String strCw = com.bytedance.pangle.up.cw.cw(str, i);
        String[] strArrSplit = strJ.split(Constants.COLON_SEPARATOR);
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt start:".concat(strJ));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int length = strArrSplit.length;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            if (i2 >= length) {
                z = z2;
                break;
            }
            String str2 = strArrSplit[i2];
            if (!j(str2, strCw + File.separator + xt.j(str2))) {
                break;
            }
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt result:true");
            i2++;
            z2 = true;
        }
        ZeusLogger.d(ZeusLogger.TAG_LOAD, "compile cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " result:" + z);
        return z;
    }

    private boolean j(@NonNull String str, @NonNull String str2) {
        try {
            DexFile.loadDex(str, str2, 0);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
