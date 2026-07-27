package com.mob.commons.logcollector;

import com.mob.tools.log.LogCollector;
import com.mob.tools.log.NLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class DefaultLogsCollector implements LogCollector, PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DefaultLogsCollector f13469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, Integer> f13470b = new HashMap<>();

    private DefaultLogsCollector() {
    }

    public static synchronized DefaultLogsCollector get() {
        if (f13469a == null) {
            f13469a = new DefaultLogsCollector();
        }
        return f13469a;
    }

    public void addSDK(String str, int i) {
        synchronized (this.f13470b) {
            this.f13470b.put(str, Integer.valueOf(i));
        }
    }

    @Override // com.mob.tools.log.LogCollector
    public final void log(String str, int i, int i2, String str2, String str3) {
        Integer num = this.f13470b.get(str);
        if (num == null) {
            num = -1;
        }
        NLog.getInstance(str, num.intValue(), str).log(i, str3, new Object[0]);
    }
}
