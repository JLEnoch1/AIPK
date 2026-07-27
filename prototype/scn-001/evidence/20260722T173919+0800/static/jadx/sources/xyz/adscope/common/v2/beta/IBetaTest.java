package xyz.adscope.common.v2.beta;

/* JADX INFO: loaded from: classes6.dex */
public interface IBetaTest {

    public interface CheckFrequency {
        public static final int CHECK_FREQUENCY_INIT = 8;
        public static final int CHECK_FREQUENCY_REALTIME = 9;
    }

    void initBetaConfig(IBetaTestConfig iBetaTestConfig);

    boolean invokeBetaTest(String str, String str2, int i);
}
