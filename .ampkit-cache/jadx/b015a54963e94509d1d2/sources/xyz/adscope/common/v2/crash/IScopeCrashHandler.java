package xyz.adscope.common.v2.crash;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface IScopeCrashHandler {
    List<ScopeCrashLog> getUnReportCrash(Context context, String str);

    boolean hasASNPCausedCrash(Context context, String str);

    void registerCrashHandler(boolean z);
}
