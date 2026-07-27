package xyz.adscope.common.analyse2.publish;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public interface IScopeEventAnalyser {
    void initializeAnalyse(String str);

    void registerAnalyseUpdate(IScopeAnalyserUpdater iScopeAnalyserUpdater);

    void reportCrash(String str, String str2, String str3);

    void reportEvent(String str, String str2, String str3);

    void scheduleHistoryEvent(long j, long j2, TimeUnit timeUnit, String str);
}
