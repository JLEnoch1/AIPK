package xyz.adscope.amps.plan;

import android.text.TextUtils;
import xyz.adscope.amps.manager.AMPSSDKManager;
import xyz.adscope.amps.model.AMPSGlobalModel;
import xyz.adscope.amps.model.config.response.AMPSConfigResponseModel;
import xyz.adscope.amps.model.config.response.TestPlanModel;
import xyz.adscope.amps.tool.util.AMPSRandomUtil;

/* JADX INFO: loaded from: classes6.dex */
public class BetaPlanMediation {
    private static BetaPlanMediation instance;
    private boolean isExecuteBetaPlan;
    private boolean isExecuteHapAppBetaPlan;
    private boolean isHaveJudgeBetaPlan;
    private boolean isHaveJudgeHapAppBetaPlan;
    private String logPlanId = "aa2623c4a099eaa875162146c8a9e483";
    private String hapAppPlanId = "c0447125b1a93ba9aa0b3399bcc902ce";

    public static synchronized BetaPlanMediation getInstance() {
        if (instance == null) {
            synchronized (BetaPlanMediation.class) {
                instance = new BetaPlanMediation();
            }
        }
        return instance;
    }

    public boolean isExecuteBetaPlan() {
        AMPSConfigResponseModel configureResponseModel;
        TestPlanModel testPlan;
        if (this.isHaveJudgeBetaPlan) {
            return this.isExecuteBetaPlan;
        }
        this.isHaveJudgeBetaPlan = true;
        AMPSGlobalModel globalModel = AMPSSDKManager.getInstance().getIAMPSInitInterface().getGlobalModel();
        if (globalModel == null || (configureResponseModel = globalModel.getConfigureResponseModel()) == null || (testPlan = configureResponseModel.getTestPlan()) == null || !this.logPlanId.equals(testPlan.getPlanId())) {
            return false;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!AMPSRandomUtil.isHitRandomNum(Integer.parseInt(testPlan.getRandom()))) {
            return false;
        }
        String startTime = testPlan.getStartTime();
        String endTime = testPlan.getEndTime();
        String duration = testPlan.getDuration();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = (TextUtils.isEmpty(startTime) || "0".equals(startTime)) ? 0L : Long.parseLong(startTime);
        long j2 = (TextUtils.isEmpty(endTime) || "0".equals(endTime)) ? 0L : Long.parseLong(endTime);
        int i = (TextUtils.isEmpty(duration) || "0".equals(duration)) ? 0 : Integer.parseInt(duration);
        if (j > 0 && j2 > 0 && jCurrentTimeMillis >= j && jCurrentTimeMillis <= j2) {
            this.isExecuteBetaPlan = true;
            return true;
        }
        if (jCurrentTimeMillis >= j && jCurrentTimeMillis <= j + ((long) i)) {
            this.isExecuteBetaPlan = true;
            return true;
        }
        return false;
    }

    public boolean isExecuteHapBetaPlan() {
        AMPSConfigResponseModel configureResponseModel;
        TestPlanModel testPlan;
        if (this.isHaveJudgeHapAppBetaPlan) {
            return this.isExecuteHapAppBetaPlan;
        }
        this.isHaveJudgeHapAppBetaPlan = true;
        AMPSGlobalModel globalModel = AMPSSDKManager.getInstance().getIAMPSInitInterface().getGlobalModel();
        if (globalModel == null || (configureResponseModel = globalModel.getConfigureResponseModel()) == null || (testPlan = configureResponseModel.getTestPlan()) == null || !this.hapAppPlanId.equals(testPlan.getPlanId())) {
            return false;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!AMPSRandomUtil.isHitRandomNum(Integer.parseInt(testPlan.getRandom()))) {
            return false;
        }
        String startTime = testPlan.getStartTime();
        String endTime = testPlan.getEndTime();
        String duration = testPlan.getDuration();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = (TextUtils.isEmpty(startTime) || "0".equals(startTime)) ? 0L : Long.parseLong(startTime);
        long j2 = (TextUtils.isEmpty(endTime) || "0".equals(endTime)) ? 0L : Long.parseLong(endTime);
        int i = (TextUtils.isEmpty(duration) || "0".equals(duration)) ? 0 : Integer.parseInt(duration);
        if (j > 0 && j2 > 0 && jCurrentTimeMillis >= j && jCurrentTimeMillis <= j2) {
            this.isExecuteHapAppBetaPlan = true;
            return true;
        }
        if (jCurrentTimeMillis >= j && jCurrentTimeMillis <= j + ((long) i)) {
            this.isExecuteHapAppBetaPlan = true;
            return true;
        }
        return false;
    }
}
