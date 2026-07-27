package xyz.adscope.common.v2.beta;

/* JADX INFO: loaded from: classes6.dex */
public interface IBetaTestConfig {
    String getBetaTestPlanID();

    long getDurationMillisecond();

    long getEndTimestamp();

    int getRandomProbability();

    String getSDKBizID();

    long getStartTimestamp();
}
