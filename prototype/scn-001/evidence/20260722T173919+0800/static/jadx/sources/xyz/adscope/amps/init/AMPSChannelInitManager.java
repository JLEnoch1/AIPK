package xyz.adscope.amps.init;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.common.AMPSEnum;
import xyz.adscope.amps.init.inter.AMPSChannelInitMediation;
import xyz.adscope.amps.tool.AMPSAdapterFactory;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSChannelInitManager {
    private static AMPSChannelInitManager instance;
    private ConcurrentHashMap<String, Object> channelInitMap = new ConcurrentHashMap<>();
    private String mASNPSDKVersion;
    private String mBDSDKVersion;
    private String mBZSDKVersion;
    private String mCSJSDKVersion;
    private String mGDTSDKVersion;
    private String mGMSDKVersion;
    private String mHWSDKVersion;
    private String mKSSDKVersion;
    private String mQMSDKVersion;

    private AMPSChannelInitManager() {
    }

    public static synchronized AMPSChannelInitManager getInstance() {
        if (instance == null) {
            synchronized (AMPSChannelInitManager.class) {
                instance = new AMPSChannelInitManager();
            }
        }
        return instance;
    }

    public String getASNPSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mASNPSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_ASNP)) != null) {
            this.mASNPSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mASNPSDKVersion;
    }

    public String getBDSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mBDSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_BD)) != null) {
            this.mBDSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mBDSDKVersion;
    }

    public String getBZSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mBZSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_BZ)) != null) {
            this.mBZSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mBZSDKVersion;
    }

    public String getCSJSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mCSJSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_CSJ)) != null) {
            this.mCSJSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mCSJSDKVersion;
    }

    public ConcurrentHashMap<String, Object> getChannelInitMap() {
        return this.channelInitMap;
    }

    public AMPSEnum.ChannelInitStatus getChannelInitStatus(String str) {
        if (this.channelInitMap == null || TextUtils.isEmpty(str) || !this.channelInitMap.containsKey(str) || !(this.channelInitMap.get(str) instanceof AMPSEnum.ChannelInitStatus)) {
            return null;
        }
        return (AMPSEnum.ChannelInitStatus) this.channelInitMap.get(str);
    }

    public String getChannelSdkVersion(String str) {
        if (this.channelInitMap == null || TextUtils.isEmpty(str) || !this.channelInitMap.containsKey(str) || !(this.channelInitMap.get(str) instanceof String)) {
            return null;
        }
        return (String) this.channelInitMap.get(str);
    }

    public String getGDTSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mGDTSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_GDT)) != null) {
            this.mGDTSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mGDTSDKVersion;
    }

    public String getGMSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mGMSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_GM)) != null) {
            this.mGMSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mGMSDKVersion;
    }

    public String getHWSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mHWSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_HW)) != null) {
            this.mHWSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mHWSDKVersion;
    }

    public String getKSSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mKSSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_KS)) != null) {
            this.mKSSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mKSSDKVersion;
    }

    public String getQMSDKVersion() {
        AMPSChannelInitMediation aMPSChannelInitMediationCreateAdapterInit;
        if (this.mQMSDKVersion == null && (aMPSChannelInitMediationCreateAdapterInit = AMPSAdapterFactory.createAdapterInit(AMPSConstants.CHANNEL_ADAPTER_INIT_CLASSNAME_QM)) != null) {
            this.mQMSDKVersion = aMPSChannelInitMediationCreateAdapterInit.getNetworkVersion();
        }
        return this.mQMSDKVersion;
    }

    public void putChannelInitStatus(String str, AMPSEnum.ChannelInitStatus channelInitStatus) {
        if (this.channelInitMap == null) {
            this.channelInitMap = new ConcurrentHashMap<>();
        }
        this.channelInitMap.put(str, channelInitStatus);
    }

    public void putChannelSdkVersion(String str, String str2) {
        if (this.channelInitMap == null) {
            this.channelInitMap = new ConcurrentHashMap<>();
        }
        this.channelInitMap.put(str, str2);
    }
}
