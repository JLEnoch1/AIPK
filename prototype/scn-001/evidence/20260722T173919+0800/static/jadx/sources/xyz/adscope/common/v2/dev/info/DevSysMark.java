package xyz.adscope.common.v2.dev.info;

import android.os.Build;
import android.system.Os;
import android.system.StructStat;
import android.system.StructTimespec;

/* JADX INFO: loaded from: classes6.dex */
public class DevSysMark {
    public String getSysUpdateMark() {
        try {
            int i = Build.VERSION.SDK_INT;
            StructStat structStatStat = Os.stat("/data/data");
            if (structStatStat == null) {
                return "";
            }
            if (i < 27) {
                return structStatStat.st_atime + ".0";
            }
            StructTimespec structTimespec = structStatStat.st_atim;
            return structTimespec.tv_sec + "." + structTimespec.tv_nsec;
        } catch (Throwable unused) {
            return "";
        }
    }
}
