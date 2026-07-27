package xyz.adscope.common.v2.beta;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Map;
import xyz.adscope.common.v2.tool.roll.RandomProbability;

/* JADX INFO: loaded from: classes6.dex */
class BetaTestImpl implements IBetaTest {
    private final Map<String, BetaTestRandomProbability> probabilityMap = new HashMap();

    private static class BetaTestRandomProbability {
        private Boolean hasCheckInvoke;
        private final IBetaTestConfig mConfig;

        private boolean checkInvokeRealTime() {
            IBetaTestConfig iBetaTestConfig = this.mConfig;
            if (iBetaTestConfig == null || !RandomProbability.roll(iBetaTestConfig.getRandomProbability())) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long startTimestamp = this.mConfig.getStartTimestamp();
            long endTimestamp = this.mConfig.getEndTimestamp();
            long durationMillisecond = this.mConfig.getDurationMillisecond();
            if (startTimestamp <= 0 || endTimestamp <= 0 || jCurrentTimeMillis < startTimestamp || jCurrentTimeMillis > endTimestamp) {
                return jCurrentTimeMillis >= startTimestamp && jCurrentTimeMillis <= startTimestamp + durationMillisecond;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean invokeBetaTest(int i) {
            if (i == 9) {
                return checkInvokeRealTime();
            }
            if (i != 8) {
                return false;
            }
            if (this.hasCheckInvoke == null) {
                this.hasCheckInvoke = Boolean.valueOf(checkInvokeRealTime());
            }
            return this.hasCheckInvoke.booleanValue();
        }

        private BetaTestRandomProbability(IBetaTestConfig iBetaTestConfig) {
            this.hasCheckInvoke = null;
            this.mConfig = iBetaTestConfig;
        }
    }

    BetaTestImpl() {
    }

    @Override // xyz.adscope.common.v2.beta.IBetaTest
    public void initBetaConfig(IBetaTestConfig iBetaTestConfig) {
        if (iBetaTestConfig != null) {
            this.probabilityMap.put(iBetaTestConfig.getBetaTestPlanID() + HXBridgeUtil.UNDERLINE_STR + iBetaTestConfig.getSDKBizID(), new BetaTestRandomProbability(iBetaTestConfig));
        }
    }

    @Override // xyz.adscope.common.v2.beta.IBetaTest
    public boolean invokeBetaTest(String str, String str2, int i) {
        BetaTestRandomProbability betaTestRandomProbability;
        String str3 = str + HXBridgeUtil.UNDERLINE_STR + str2;
        if (!this.probabilityMap.containsKey(str3) || (betaTestRandomProbability = this.probabilityMap.get(str3)) == null) {
            return false;
        }
        return betaTestRandomProbability.invokeBetaTest(i);
    }
}
