package xyz.adscope.amps;

import android.content.Context;
import android.content.Intent;
import xyz.adscope.amps.common.AMPSEnum;
import xyz.adscope.amps.config.AMPSPrivacyConfig;
import xyz.adscope.amps.init.AMPSInitConfig;
import xyz.adscope.amps.init.inter.IAMPSInitCallback;
import xyz.adscope.amps.manager.AMPSSDKManager;
import xyz.adscope.amps.tool.util.AMPSIntentInterrupter;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSSDK {
    public static Context getContext() {
        return AMPSSDKManager.getInstance().getContext();
    }

    public static AMPSInitConfig getInitConfig() {
        return AMPSSDKManager.getInstance().getAMPSAdConfig();
    }

    public static String getSdkVersion() {
        return AMPSSDKManager.getInstance().getSdkVersion();
    }

    public static void init(Context context, AMPSInitConfig aMPSInitConfig, IAMPSInitCallback iAMPSInitCallback) {
        AMPSSDKManager.getInstance().initialize(context, aMPSInitConfig, iAMPSInitCallback);
    }

    public static boolean isInterrupterIntent(Context context, Intent intent) {
        return AMPSIntentInterrupter.getInstance().interruptRpkDeeplink(context, intent);
    }

    public static AMPSEnum.AMPSSDKInitStatus sdkInitStatus() {
        return AMPSSDKManager.getInstance().sdkInitStatus();
    }

    public static void setPersonalRecommend(boolean z) {
        AMPSInitConfig aMPSAdConfig = AMPSSDKManager.getInstance().getAMPSAdConfig();
        if (aMPSAdConfig != null) {
            aMPSAdConfig.setPersonalRecommend(z);
        }
    }

    public static void updatePrivacyConfig(AMPSPrivacyConfig aMPSPrivacyConfig) {
        AMPSSDKManager.getInstance().setAMPSPrivacyConfig(aMPSPrivacyConfig);
    }
}
