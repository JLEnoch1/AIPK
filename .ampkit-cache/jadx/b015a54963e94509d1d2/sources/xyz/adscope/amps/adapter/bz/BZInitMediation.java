package xyz.adscope.amps.adapter.bz;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.ad.model.BeiZiLocation;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.beizi.fusion.BeiZiCustomController;
import com.beizi.fusion.BeiZis;
import java.util.HashMap;
import java.util.Map;
import xyz.adscope.amps.AMPSSDK;
import xyz.adscope.amps.base.AMPSBidResult;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.common.AMPSErrorCode;
import xyz.adscope.amps.config.model.AMPSLocation;
import xyz.adscope.amps.init.AMPSInitAdapterConfig;
import xyz.adscope.amps.init.inter.AMPSChannelInitMediation;
import xyz.adscope.amps.init.inter.IAMPSChannelInitCallBack;
import xyz.adscope.amps.tool.AMPSLogUtil;
import xyz.adscope.common.tool.utils.SystemUtil;

/* JADX INFO: loaded from: classes6.dex */
public class BZInitMediation extends AMPSChannelInitMediation {
    private static BZInitMediation instance;
    private boolean isInit = false;

    public static synchronized BZInitMediation getInstance() {
        if (instance == null) {
            synchronized (BZInitMediation.class) {
                instance = new BZInitMediation();
            }
        }
        return instance;
    }

    private String getLossReason(int i) {
        return i != 1 ? i != 3 ? BeiZiBiddingConstant.LossReason.OTHER : "2" : "1";
    }

    private void initBZSDK(final AMPSInitAdapterConfig aMPSInitAdapterConfig, IAMPSChannelInitCallBack iAMPSChannelInitCallBack) {
        Context context = AMPSSDK.getContext();
        if (context == null || aMPSInitAdapterConfig == null || TextUtils.isEmpty(aMPSInitAdapterConfig.getAppId())) {
            AMPSErrorCode.ChannelErrorEnum channelErrorEnum = AMPSErrorCode.ChannelErrorEnum.CHANNEL_ERROR_INIT_ERROR;
            initSDKFail(iAMPSChannelInitCallBack, new AMPSError(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg()));
            return;
        }
        Map<String, Map<String, Object>> localExtraMap = aMPSInitAdapterConfig.getLocalExtraMap();
        if (localExtraMap != null) {
            Map<String, Object> map = localExtraMap.containsKey("bzLocalExtraData") ? localExtraMap.get("bzLocalExtraData") : null;
            if (map != null) {
                BeiZis.setAnyCustomExt(map);
            }
        }
        BeiZis.init(context, aMPSInitAdapterConfig.getAppId(), new BeiZiCustomController() { // from class: xyz.adscope.amps.adapter.bz.BZInitMediation.1
            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean forbidSensor() {
                return aMPSInitAdapterConfig.getPrivacyConfig() != null ? !aMPSInitAdapterConfig.getPrivacyConfig().isCanUseShakeAd() : super.forbidSensor();
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public String getDevOaid() {
                return aMPSInitAdapterConfig.getPrivacyConfig() != null ? aMPSInitAdapterConfig.getPrivacyConfig().getDevOaid() : super.getDevOaid();
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public BeiZiLocation getLocation() {
                AMPSLocation location;
                String str;
                if (aMPSInitAdapterConfig.getPrivacyConfig() == null || (location = aMPSInitAdapterConfig.getPrivacyConfig().getLocation()) == null) {
                    return super.getLocation();
                }
                BeiZiLocation beiZiLocation = new BeiZiLocation();
                beiZiLocation.setLatitude(location.getLatitude() + "");
                beiZiLocation.setLongitude(location.getLongitude() + "");
                int type = location.getType();
                if (type == 0) {
                    str = "GCJ-02";
                } else {
                    if (type != 1) {
                        if (type == 2) {
                            str = "BAIDU";
                        }
                        beiZiLocation.setTime(System.currentTimeMillis());
                        return beiZiLocation;
                    }
                    str = "WGS-84";
                }
                beiZiLocation.setType(str);
                beiZiLocation.setTime(System.currentTimeMillis());
                return beiZiLocation;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseLocation() {
                return aMPSInitAdapterConfig.getPrivacyConfig() != null ? aMPSInitAdapterConfig.getPrivacyConfig().isCanUseLocation() : super.isCanUseLocation();
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseOaid() {
                return aMPSInitAdapterConfig.getPrivacyConfig() != null ? aMPSInitAdapterConfig.getPrivacyConfig().isCanUseOaid() : super.isCanUseOaid();
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUsePhoneState() {
                return aMPSInitAdapterConfig.getPrivacyConfig() != null ? aMPSInitAdapterConfig.getPrivacyConfig().isCanUsePhoneState() : super.isCanUsePhoneState();
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseWifiState() {
                return aMPSInitAdapterConfig.getPrivacyConfig() != null ? aMPSInitAdapterConfig.getPrivacyConfig().isCanUseWifiState() : super.isCanUseWifiState();
            }
        });
        if (!aMPSInitAdapterConfig.isPersonalRecommend()) {
            BeiZis.setSupportPersonalized(false);
        }
        this.isInit = true;
        AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "BZSDK init success");
        initSDKSuccess(iAMPSChannelInitCallBack);
    }

    public Map<String, String> getLossInfo(AMPSBidResult aMPSBidResult) {
        if (aMPSBidResult == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            map.put("winPrice", String.valueOf(aMPSBidResult.getEcpm()));
            map.put("adnId", aMPSBidResult.getChannelName());
            map.put("lossReason", getLossReason(aMPSBidResult.getReason()));
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // xyz.adscope.amps.init.inter.AMPSChannelInitMediation
    public String getNetworkName() {
        return AMPSConstants.AMPS_CHANNEL_NETWORK_NAME_BZ;
    }

    @Override // xyz.adscope.amps.init.inter.AMPSChannelInitMediation
    public String getNetworkVersion() {
        return BeiZis.getSdkVersion();
    }

    public Map<String, String> getWinInfo(AMPSBidResult aMPSBidResult) {
        if (aMPSBidResult == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            map.put("winPrice", String.valueOf(aMPSBidResult.getWinPrice()));
            map.put("highestLossPrice", String.valueOf(aMPSBidResult.getEcpm()));
            map.put("adnId", aMPSBidResult.getChannelName());
            map.put(AMPSConstants.BZ_LOCAL_EXTRA_KEY_AUCTION_EXT, String.valueOf(aMPSBidResult.getWinPrice()));
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // xyz.adscope.amps.init.inter.AMPSChannelInitMediation
    public void initSDK(AMPSInitAdapterConfig aMPSInitAdapterConfig, IAMPSChannelInitCallBack iAMPSChannelInitCallBack) {
        if (!SystemUtil.hasSdk(AMPSConstants.CHANNEL_SDK_BZ_CLASSNAME)) {
            AMPSErrorCode.ChannelErrorEnum channelErrorEnum = AMPSErrorCode.ChannelErrorEnum.CHANNEL_ERROR_SDK_NOT_IMPORT;
            initSDKFail(iAMPSChannelInitCallBack, new AMPSError(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg()));
        } else if (this.isInit) {
            initSDKSuccess(iAMPSChannelInitCallBack);
        } else {
            initBZSDK(aMPSInitAdapterConfig, iAMPSChannelInitCallBack);
        }
    }
}
