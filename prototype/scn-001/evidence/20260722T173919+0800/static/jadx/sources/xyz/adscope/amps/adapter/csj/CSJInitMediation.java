package xyz.adscope.amps.adapter.csj;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.LocationProvider;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.adscope.amps.AMPSSDK;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.common.AMPSErrorCode;
import xyz.adscope.amps.config.AMPSPrivacyConfig;
import xyz.adscope.amps.config.model.AMPSLocation;
import xyz.adscope.amps.init.AMPSInitAdapterConfig;
import xyz.adscope.amps.init.inter.AMPSChannelInitMediation;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;
import xyz.adscope.amps.tool.AMPSLogUtil;
import xyz.adscope.common.tool.utils.SystemUtil;

/* JADX INFO: loaded from: classes6.dex */
public class CSJInitMediation extends AMPSChannelInitMediation {
    private static CSJInitMediation instance;
    private static List<IAMPSChannelInitCallBack> mCallBackList = new ArrayList();
    private boolean isInit = false;
    private boolean isInitIng = false;

    private static TTAdConfig buildConfig(final AMPSInitAdapterConfig aMPSInitAdapterConfig) {
        Map<String, Map<String, Object>> localExtraMap;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        TTAdConfig.Builder builder = new TTAdConfig.Builder();
        builder.appId(aMPSInitAdapterConfig.getAppId());
        builder.debug(aMPSInitAdapterConfig.isDebug());
        builder.supportMultiProcess(false);
        builder.useMediation(false);
        builder.data(getData(aMPSInitAdapterConfig));
        final AMPSPrivacyConfig privacyConfig = aMPSInitAdapterConfig.getPrivacyConfig();
        builder.customController(new TTCustomController() { // from class: xyz.adscope.amps.adapter.csj.CSJInitMediation.2
            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean alist() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseAppList() : super.alist();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public String getAndroidId() {
                AMPSPrivacyConfig aMPSPrivacyConfig;
                if (!isCanUseAndroidId() && (aMPSPrivacyConfig = privacyConfig) != null) {
                    return aMPSPrivacyConfig.getAndroidId();
                }
                return super.getAndroidId();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @Nullable
            public String getDevImei() {
                if (isCanUsePhoneState()) {
                    return super.getDevImei();
                }
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                if (aMPSPrivacyConfig != null) {
                    String devImei = aMPSPrivacyConfig.getDevImei();
                    if (!TextUtils.isEmpty(devImei)) {
                        return devImei;
                    }
                }
                return super.getDevImei();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public String getDevOaid() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.getDevOaid() : super.getDevOaid();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @Nullable
            public String getMacAddress() {
                if (isCanUseWifiState()) {
                    return super.getMacAddress();
                }
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                if (aMPSPrivacyConfig != null) {
                    String macAddress = aMPSPrivacyConfig.getMacAddress();
                    if (!TextUtils.isEmpty(macAddress)) {
                        return macAddress;
                    }
                }
                return super.getMacAddress();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public MediationPrivacyConfig getMediationPrivacyConfig() {
                return new MediationPrivacyConfig() { // from class: xyz.adscope.amps.adapter.csj.CSJInitMediation.2.2
                    @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                    public boolean isCanUseOaid() {
                        AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                        return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseOaid() : super.isCanUseOaid();
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.init.MediationPrivacyConfig, com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig
                    public boolean isLimitPersonalAds() {
                        return aMPSInitAdapterConfig != null ? !r0.isPersonalRecommend() : super.isLimitPersonalAds();
                    }
                };
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @Nullable
            public LocationProvider getTTLocation() {
                final AMPSLocation location;
                if (isCanUseLocation()) {
                    return super.getTTLocation();
                }
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return (aMPSPrivacyConfig == null || (location = aMPSPrivacyConfig.getLocation()) == null) ? super.getTTLocation() : new LocationProvider() { // from class: xyz.adscope.amps.adapter.csj.CSJInitMediation.2.1
                    @Override // com.bytedance.sdk.openadsdk.LocationProvider
                    public double getLatitude() {
                        AMPSLocation aMPSLocation = location;
                        if (aMPSLocation != null) {
                            return aMPSLocation.getLatitude();
                        }
                        return 0.0d;
                    }

                    @Override // com.bytedance.sdk.openadsdk.LocationProvider
                    public double getLongitude() {
                        AMPSLocation aMPSLocation = location;
                        if (aMPSLocation != null) {
                            return aMPSLocation.getLongitude();
                        }
                        return 0.0d;
                    }
                };
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseAndroidId() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseAndroidId() : super.isCanUseAndroidId();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseLocation() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseLocation() : super.isCanUseLocation();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUsePermissionRecordAudio() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseRecordAudio() : super.isCanUsePermissionRecordAudio();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUsePhoneState() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUsePhoneState() : super.isCanUsePhoneState();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseWifiState() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseWifiState() : super.isCanUseWifiState();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseWriteExternal() {
                AMPSPrivacyConfig aMPSPrivacyConfig = privacyConfig;
                return aMPSPrivacyConfig != null ? aMPSPrivacyConfig.isCanUseWriteExternal() : super.isCanUseWriteExternal();
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public Map<String, Object> userPrivacyConfig() {
                AMPSInitAdapterConfig aMPSInitAdapterConfig2;
                Map<String, Map<String, Object>> localExtraMap2;
                Object obj8;
                try {
                    aMPSInitAdapterConfig2 = aMPSInitAdapterConfig;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (aMPSInitAdapterConfig2 != null && (localExtraMap2 = aMPSInitAdapterConfig2.getLocalExtraMap()) != null) {
                    Map<String, Object> map = localExtraMap2.containsKey(AMPSConstants.AMPS_LOCAL_EXTRA_DATA_CSJ) ? localExtraMap2.get(AMPSConstants.AMPS_LOCAL_EXTRA_DATA_CSJ) : null;
                    if (map == null) {
                        return super.userPrivacyConfig();
                    }
                    if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_USER_PRIVACY_CONFIG) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_USER_PRIVACY_CONFIG)) != null && (obj8 instanceof Map)) {
                        return (Map) obj8;
                    }
                    return super.userPrivacyConfig();
                }
                return super.userPrivacyConfig();
            }
        });
        try {
            localExtraMap = aMPSInitAdapterConfig.getLocalExtraMap();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (localExtraMap == null) {
            return builder.build();
        }
        final Map<String, Object> map = localExtraMap.containsKey(AMPSConstants.AMPS_LOCAL_EXTRA_DATA_CSJ) ? localExtraMap.get(AMPSConstants.AMPS_LOCAL_EXTRA_DATA_CSJ) : null;
        if (map == null) {
            return builder.build();
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_PAID) && (obj7 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_PAID)) != null && (obj7 instanceof Boolean)) {
            builder.paid(((Boolean) obj7).booleanValue());
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_KEYWORDS) && (obj6 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_KEYWORDS)) != null && (obj6 instanceof String)) {
            builder.keywords((String) obj6);
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_TITLE_BAR_THEME) && (obj5 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_TITLE_BAR_THEME)) != null && (obj5 instanceof Integer)) {
            builder.titleBarTheme(((Integer) obj5).intValue());
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_ALLOW_SHOW_NOTIFY) && (obj4 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_ALLOW_SHOW_NOTIFY)) != null && (obj4 instanceof Boolean)) {
            builder.allowShowNotify(((Boolean) obj4).booleanValue());
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_DIRECT_DOWNLOAD_NETWORK_TYPE) && (obj3 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_DIRECT_DOWNLOAD_NETWORK_TYPE)) != null && obj3.getClass().isArray()) {
            int[] iArr = (int[]) obj3;
            if (iArr.length > 0) {
                builder.directDownloadNetworkType(iArr);
            }
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_AGE_GROUP) && (obj2 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_AGE_GROUP)) != null && (obj2 instanceof Integer)) {
            builder.setAgeGroup(((Integer) obj2).intValue());
        }
        if (map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_THEME_STATUS) && (obj = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_THEME_STATUS)) != null && (obj instanceof Integer)) {
            builder.themeStatus(((Integer) obj).intValue());
        }
        builder.setMediationConfig(new IMediationConfig() { // from class: xyz.adscope.amps.adapter.csj.CSJInitMediation.3
            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            @Nullable
            public JSONObject getCustomLocalConfig() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            public boolean getHttps() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            @Nullable
            public Map<String, Object> getLocalExtra() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            @Nullable
            public MediationConfigUserInfoForSegment getMediationConfigUserInfoForSegment() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            @Nullable
            public String getOpensdkVer() {
                Object obj8;
                Map map2 = map;
                if (map2 != null && map2.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_OPEN_SDK_VER) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_OPEN_SDK_VER)) != null && (obj8 instanceof String)) {
                    return (String) obj8;
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            @Nullable
            public String getPublisherDid() {
                Object obj8;
                Map map2 = map;
                if (map2 != null && map2.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_PUBLISHER_DID) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_PUBLISHER_DID)) != null && (obj8 instanceof String)) {
                    return (String) obj8;
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            public boolean isOpenAdnTest() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            public boolean isSupportH265() {
                Object obj8;
                Map map2 = map;
                if (map2 != null && map2.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_SUPPORT_H265) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_SUPPORT_H265)) != null && (obj8 instanceof Boolean)) {
                    return ((Boolean) obj8).booleanValue();
                }
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            public boolean isSupportSplashZoomout() {
                Object obj8;
                Map map2 = map;
                if (map2 != null && map2.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_SUPPORT_SPLASH_ZOOM_OUT) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_SUPPORT_SPLASH_ZOOM_OUT)) != null && (obj8 instanceof Boolean)) {
                    return ((Boolean) obj8).booleanValue();
                }
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            public boolean isWxInstalled() {
                Object obj8;
                Map map2 = map;
                if (map2 != null && map2.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_WX_INSTALLED) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_WX_INSTALLED)) != null && (obj8 instanceof Boolean)) {
                    return ((Boolean) obj8).booleanValue();
                }
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
            @Nullable
            public String wxAppId() {
                Object obj8;
                Map map2 = map;
                if (map2 != null && map2.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_WX_APP_ID) && (obj8 = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_KEY_WX_APP_ID)) != null && (obj8 instanceof String)) {
                    return (String) obj8;
                }
                return null;
            }
        });
        return builder.build();
    }

    public static TTAdManager get() {
        return TTAdSdk.getAdManager();
    }

    private static String getData(AMPSInitAdapterConfig aMPSInitAdapterConfig) {
        boolean z;
        Object obj;
        try {
            Map<String, Map<String, Object>> localExtraMap = aMPSInitAdapterConfig.getLocalExtraMap();
            JSONArray jSONArray = null;
            Map<String, Object> map = (localExtraMap == null || !localExtraMap.containsKey(AMPSConstants.AMPS_LOCAL_EXTRA_DATA_CSJ)) ? null : localExtraMap.get(AMPSConstants.AMPS_LOCAL_EXTRA_DATA_CSJ);
            if (map != null && map.containsKey(AMPSConstants.CSJ_LOCAL_EXTRA_DATA) && (obj = map.get(AMPSConstants.CSJ_LOCAL_EXTRA_DATA)) != null && (obj instanceof JSONArray)) {
                jSONArray = (JSONArray) obj;
            }
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            String string = jSONArray.toString();
            boolean z2 = false;
            if (TextUtils.isEmpty(string)) {
                z = false;
            } else {
                boolean zContains = string.contains("personal_ads_type");
                if (string.contains("is_shake_ads")) {
                    z2 = zContains;
                    z = true;
                } else {
                    z2 = zContains;
                    z = false;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "personal_ads_type");
            if (aMPSInitAdapterConfig.isPersonalRecommend()) {
                jSONObject.put("value", "1");
            } else {
                jSONObject.put("value", "0");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "is_shake_ads");
            AMPSPrivacyConfig privacyConfig = aMPSInitAdapterConfig.getPrivacyConfig();
            if (privacyConfig != null) {
                jSONObject2.put("value", privacyConfig.isCanUseShakeAd() ? "1" : "0");
            }
            if (!z2) {
                jSONArray.put(jSONObject);
            }
            if (!z) {
                jSONArray.put(jSONObject2);
            }
            return jSONArray.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static synchronized CSJInitMediation getInstance() {
        if (instance == null) {
            synchronized (CSJInitMediation.class) {
                instance = new CSJInitMediation();
            }
        }
        return instance;
    }

    private void initCSJSDK(AMPSInitAdapterConfig aMPSInitAdapterConfig, IAMPSChannelInitCallBack iAMPSChannelInitCallBack) {
        Context context = AMPSSDK.getContext();
        if (context != null && aMPSInitAdapterConfig != null && !TextUtils.isEmpty(aMPSInitAdapterConfig.getAppId())) {
            TTAdSdk.init(context.getApplicationContext(), buildConfig(aMPSInitAdapterConfig));
            TTAdSdk.start(new TTAdSdk.Callback() { // from class: xyz.adscope.amps.adapter.csj.CSJInitMediation.1
                @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
                public void fail(int i, String str) {
                    try {
                        CSJInitMediation.this.isInitIng = false;
                        synchronized (this) {
                            if (CSJInitMediation.mCallBackList != null && CSJInitMediation.mCallBackList.size() > 0) {
                                Iterator it = CSJInitMediation.mCallBackList.iterator();
                                while (it.hasNext()) {
                                    CSJInitMediation.this.initSDKFail((IAMPSChannelInitCallBack) it.next(), new AMPSError(String.valueOf(i), str));
                                }
                            }
                            CSJInitMediation.mCallBackList.clear();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
                public void success() {
                    try {
                        CSJInitMediation.this.isInitIng = false;
                        CSJInitMediation.this.isInit = true;
                        AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "CSJSDK init success");
                        synchronized (this) {
                            if (CSJInitMediation.mCallBackList != null && CSJInitMediation.mCallBackList.size() > 0) {
                                Iterator it = CSJInitMediation.mCallBackList.iterator();
                                while (it.hasNext()) {
                                    CSJInitMediation.this.initSDKSuccess((IAMPSChannelInitCallBack) it.next());
                                }
                            }
                            CSJInitMediation.mCallBackList.clear();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } else {
            this.isInitIng = false;
            AMPSErrorCode.ChannelErrorEnum channelErrorEnum = AMPSErrorCode.ChannelErrorEnum.CHANNEL_ERROR_INIT_ERROR;
            initSDKFail(iAMPSChannelInitCallBack, new AMPSError(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg()));
        }
    }

    @Override // xyz.adscope.amps.init.inter.AMPSChannelInitMediation
    public String getNetworkName() {
        return AMPSConstants.AMPS_CHANNEL_NETWORK_NAME_CSJ;
    }

    @Override // xyz.adscope.amps.init.inter.AMPSChannelInitMediation
    public String getNetworkVersion() {
        return TTAdSdk.getAdManager() != null ? TTAdSdk.getAdManager().getSDKVersion() : "6.8.1.7";
    }

    @Override // xyz.adscope.amps.init.inter.AMPSChannelInitMediation
    public void initSDK(AMPSInitAdapterConfig aMPSInitAdapterConfig, IAMPSChannelInitCallBack iAMPSChannelInitCallBack) {
        if (!SystemUtil.hasSdk("com.bytedance.sdk.openadsdk.TTAdSdk")) {
            AMPSErrorCode.ChannelErrorEnum channelErrorEnum = AMPSErrorCode.ChannelErrorEnum.CHANNEL_ERROR_SDK_NOT_IMPORT;
            initSDKFail(iAMPSChannelInitCallBack, new AMPSError(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg()));
        } else {
            if (TTAdSdk.isSdkReady() || this.isInit) {
                initSDKSuccess(iAMPSChannelInitCallBack);
                return;
            }
            if (iAMPSChannelInitCallBack != null) {
                mCallBackList.add(iAMPSChannelInitCallBack);
            }
            if (this.isInitIng) {
                return;
            }
            this.isInitIng = true;
            initCSJSDK(aMPSInitAdapterConfig, iAMPSChannelInitCallBack);
        }
    }
}
