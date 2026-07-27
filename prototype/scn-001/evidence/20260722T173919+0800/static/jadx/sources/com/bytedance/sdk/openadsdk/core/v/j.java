package com.bytedance.sdk.openadsdk.core.v;

import android.os.SystemClock;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.g;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.ws;
import com.huawei.hms.utils.FileUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static volatile long j = 0;
    private static volatile String xt = "0";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.v.j$j, reason: collision with other inner class name */
    public static class C0365j implements g {
        @Override // com.bytedance.sdk.component.xt.j.g
        public av j(g.j jVar) throws IOException {
            i iVarM;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ws wsVarJ = jVar.j();
            av avVarJ = jVar.j(wsVarJ);
            if (!"GET".equalsIgnoreCase(wsVarJ.cw()) || (iVarM = avVarJ.m()) == null) {
                return avVarJ;
            }
            long j = iVarM.j();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (jElapsedRealtime2 > 0 && j > FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                String unused = j.xt = String.format("%.2f", Double.valueOf(((j / 1024.0d) / jElapsedRealtime2) * 1000.0d));
                long unused2 = j.j = System.currentTimeMillis();
                String unused3 = j.xt;
            }
            return avVarJ;
        }
    }

    public static String j() {
        return System.currentTimeMillis() - j < 7200000 ? xt : "0";
    }
}
