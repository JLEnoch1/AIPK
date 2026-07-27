package com.bytedance.sdk.openadsdk.mediation.bridge.valueset;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.api.m;
import com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomInitConfig;
import com.bytedance.sdk.openadsdk.mediation.j.xt;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import defpackage.xy4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MediationInitConfig {
    private static String j = "MEDIATION_LOG";
    private ValueSet cw;
    private ValueSet r;
    private ValueSet xt;

    private MediationInitConfig(ValueSet valueSet) {
        this.xt = valueSet;
        if (valueSet != null) {
            this.r = xy4.j((SparseArray) valueSet.objectValue(8457, SparseArray.class)).k();
            this.cw = xy4.j((SparseArray) this.xt.objectValue(8475, SparseArray.class)).k();
        }
        j();
    }

    public static MediationInitConfig create(ValueSet valueSet) {
        return new MediationInitConfig(valueSet);
    }

    private void cw() {
        m.cw(j, "---------  sdk 初始化信息 start ----");
        m.cw(j, "isDebug：" + isDebug());
        m.cw(j, "getClassName：" + getClassName());
        m.cw(j, "getAppId：" + getAppId());
        m.cw(j, "getAppName：" + getAppName());
        m.cw(j, "getADNName：" + getADNName());
        m.cw(j, "getAppKey：" + getAppKey());
        m.cw(j, "getInitCallback：" + getInitCallback());
        m.cw(j, "getAgeGroup：" + getAgeGroup());
        m.cw(j, "isCustom：" + isCustom());
        m.cw(j, "getCustomInitConfig：" + getCustomInitConfig());
        m.cw(j, "getCustomInitMap：" + getCustomInitMap());
        m.cw(j, "getCustomGMConfiguration：" + getCustomGMConfiguration());
        m.cw(j, "getKsAdapterVersion：" + getKsAdapterVersion());
        m.cw(j, "getGromoreVersion：" + getGromoreVersion());
        m.cw(j, "getAdmobAdapterVersion：" + getAdmobAdapterVersion());
        m.cw(j, "getBaiduAdapterVersion：" + getBaiduAdapterVersion());
        m.cw(j, "getGdtAdapterVersion：" + getGdtAdapterVersion());
        m.cw(j, "getKlevinAdapterVersion：" + getKlevinAdapterVersion());
        m.cw(j, "getMintegralAdapterVersion：" + getMintegralAdapterVersion());
        m.cw(j, "getSigmobAdapterVersion：" + getSigmobAdapterVersion());
        m.cw(j, "getUnityAdapterVersion：" + getUnityAdapterVersion());
        m.cw(j, "getMap：" + getInitAdnMap());
        m.cw(j, "---------  sdk 初始化信息 end ----");
    }

    private void j() {
        cw();
        r();
        xt();
    }

    private void r() {
        m.cw(j, "---------  sdk 隐私设置 start ----");
        m.cw(j, "isCanUseLocation：" + isCanUseLocation());
        IMediationLocation location = getLocation();
        if (location != null) {
            m.cw(j, "getLocation getLatitude：" + location.getLatitude());
            m.cw(j, "getLocation getLongitude：" + location.getLongitude());
        } else {
            m.cw(j, "getLocation is null");
        }
        m.cw(j, "appList：" + appList());
        m.cw(j, "isCanUsePhoneState：" + isCanUsePhoneState());
        m.cw(j, "isLimitPersonalAds：" + isLimitPersonalAds());
        m.cw(j, "getDevImei：" + getDevImei());
        m.cw(j, "isCanUseWifiState：" + isCanUseWifiState());
        m.cw(j, "getMacAddress：" + getMacAddress());
        m.cw(j, "isCanUseWriteExternal：" + isCanUseWriteExternal());
        m.cw(j, "isCanUseAndroidId：" + isCanUseAndroidId());
        m.cw(j, "getAndroidId：" + getAndroidId());
        m.cw(j, "isCanUseMessage：" + isCanUseMessage());
        List<String> appList = getAppList();
        m.cw(j, "getAppList：".concat(String.valueOf(appList)));
        if (appList != null) {
            Iterator<String> it = appList.iterator();
            while (it.hasNext()) {
                m.cw(j, "getAppList item: ".concat(String.valueOf(it.next())));
            }
        }
        List<String> devImeis = getDevImeis();
        m.cw(j, "getDevImeis：".concat(String.valueOf(devImeis)));
        if (devImeis != null) {
            Iterator<String> it2 = devImeis.iterator();
            while (it2.hasNext()) {
                m.cw(j, "getDevImeis item: ".concat(String.valueOf(it2.next())));
            }
        }
        m.cw(j, "getDevOaid：" + getDevOaid());
        m.cw(j, "isCanUseOaid：" + isCanUseOaid());
        m.cw(j, "isCanUseMacAddress：" + isCanUseMacAddress());
        m.cw(j, "isProgrammaticRecommend：" + isProgrammaticRecommend());
        m.cw(j, "isCanUsePermissionRecordAudio：" + isCanUsePermissionRecordAudio());
        m.cw(j, "---------  sdk 隐私设置 end ----");
    }

    private boolean up() {
        ValueSet valueSet = this.xt;
        return (valueSet == null || valueSet.isEmpty()) ? false : true;
    }

    private void xt() {
        m.cw(j, "---------  sdk 聚合信息 start ----");
        m.cw(j, "getHttps：" + getHttps());
        m.cw(j, "getWxAppId：" + getWxAppId());
        m.cw(j, "getPublisherDid：" + getPublisherDid());
        m.cw(j, "isOpenAdnTest：" + isOpenAdnTest());
        m.cw(j, "getMediationConfigUserInfoForSegment：" + getMediationConfigUserInfoForSegment());
        m.cw(j, "getLocalExtra：" + getLocalExtra());
        m.cw(j, "getCustomLocalConfig：" + getCustomLocalConfig());
        m.cw(j, "getOpensdkVer：" + getOpensdkVer());
        m.cw(j, "isWxInstalled：" + isWxInstalled());
        m.cw(j, "isSupportH265：" + isSupportH265());
        m.cw(j, "isSupportSplashZoomout：" + isSupportSplashZoomout());
        m.cw(j, "---------  sdk 聚合信息 end ----");
    }

    public boolean appList() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8026);
        }
        return true;
    }

    public String getADNName() {
        return up() ? this.xt.stringValue(AVMDLDataLoader.KeyIsLiveGetPlayCacheSec) : "";
    }

    public String getAdapterManagerClassName() {
        ValueSet valueSet = this.xt;
        if (valueSet != null) {
            return valueSet.stringValue(8560);
        }
        return null;
    }

    public String getAdmobAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8412) : "";
    }

    public int getAgeGroup() {
        if (up()) {
            return this.xt.intValue(7);
        }
        return 0;
    }

    public String getAndroidId() {
        ValueSet valueSet = this.cw;
        return valueSet != null ? valueSet.stringValue(8485) : "";
    }

    public String getAppId() {
        if (up()) {
            return this.xt.stringValue(3);
        }
        return null;
    }

    public String getAppKey() {
        return up() ? this.xt.stringValue(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold) : "";
    }

    public List<String> getAppList() {
        Function<SparseArray<Object>, Object> functionJ;
        ValueSet valueSet = this.cw;
        if (valueSet != null && (functionJ = xt.j(valueSet.objectValue(8311, Object.class))) != null) {
            Object obj = functionJ instanceof Supplier ? ((Supplier) functionJ).get() : null;
            if (obj instanceof SparseArray) {
                return (List) MediationValueUtil.objectValue(((SparseArray) obj).get(8476), List.class, null);
            }
        }
        return new LinkedList();
    }

    public String getAppName() {
        return up() ? this.xt.stringValue(8) : "";
    }

    public String getBaiduAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8413) : "";
    }

    public String getClassName() {
        return up() ? this.xt.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    public Function getCustomGMConfiguration() {
        if (up()) {
            return xt.j(this.xt.objectValue(8401, Object.class));
        }
        return null;
    }

    public MediationCustomInitConfig getCustomInitConfig() {
        if (up()) {
            return (MediationCustomInitConfig) this.xt.objectValue(8099, MediationCustomInitConfig.class);
        }
        return null;
    }

    public ValueSet getCustomInitConfigValueSet() {
        if (up()) {
            return xy4.j((SparseArray) this.xt.objectValue(8545, SparseArray.class)).k();
        }
        return null;
    }

    public Map getCustomInitMap() {
        if (up()) {
            return (Map) this.xt.objectValue(8400, Map.class);
        }
        return null;
    }

    public JSONObject getCustomLocalConfig() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return (JSONObject) valueSet.objectValue(8463, JSONObject.class);
        }
        return null;
    }

    public String getDevImei() {
        ValueSet valueSet = this.cw;
        return valueSet != null ? valueSet.stringValue(8484) : "";
    }

    public List<String> getDevImeis() {
        Function<SparseArray<Object>, Object> functionJ;
        ValueSet valueSet = this.cw;
        if (valueSet != null && (functionJ = xt.j(valueSet.objectValue(8311, Object.class))) != null) {
            Object obj = functionJ instanceof Supplier ? ((Supplier) functionJ).get() : null;
            if (obj instanceof SparseArray) {
                return (List) MediationValueUtil.objectValue(((SparseArray) obj).get(8477), List.class, null);
            }
        }
        return new LinkedList();
    }

    public String getDevOaid() {
        ValueSet valueSet = this.cw;
        return valueSet != null ? valueSet.stringValue(8486) : "";
    }

    public String getGdtAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8414) : "";
    }

    public String getGromoreVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8411) : "";
    }

    public boolean getHttps() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return valueSet.booleanValue(8458);
        }
        return false;
    }

    public Map getInitAdnMap() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? (Map) valueSet.objectValue(8425, Map.class) : new HashMap();
    }

    public Function getInitCallback() {
        if (up()) {
            return xt.j(this.xt.objectValue(JosStatusCodes.RNT_CODE_NETWORK_ERROR, Object.class));
        }
        return null;
    }

    public String getKlevinAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8415) : "";
    }

    public String getKsAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8410) : "";
    }

    public Map getLocalExtra() {
        ValueSet valueSet = this.r;
        return valueSet != null ? (Map) valueSet.objectValue(8462, Map.class) : new HashMap();
    }

    public IMediationLocation getLocation() {
        Function<SparseArray<Object>, Object> functionJ;
        ValueSet valueSet = this.cw;
        if (valueSet != null && (functionJ = xt.j(valueSet.objectValue(8312, Object.class))) != null) {
            Object obj = functionJ instanceof Supplier ? ((Supplier) functionJ).get() : null;
            if (obj instanceof SparseArray) {
                SparseArray sparseArray = (SparseArray) obj;
                final double dDoubleValue = ((Double) MediationValueUtil.objectValue(sparseArray.get(8481), Double.class, Double.valueOf(0.0d))).doubleValue();
                final double dDoubleValue2 = ((Double) MediationValueUtil.objectValue(sparseArray.get(8482), Double.class, Double.valueOf(0.0d))).doubleValue();
                return new IMediationLocation() { // from class: com.bytedance.sdk.openadsdk.mediation.bridge.valueset.MediationInitConfig.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation
                    public double getLatitude() {
                        return dDoubleValue;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation
                    public double getLongitude() {
                        return dDoubleValue2;
                    }
                };
            }
        }
        return null;
    }

    public String getMacAddress() {
        ValueSet valueSet = this.cw;
        return valueSet != null ? valueSet.stringValue(8487) : "";
    }

    public Function getMediationConfigUserInfoForSegment() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return xt.j(valueSet.objectValue(8310, Object.class));
        }
        return null;
    }

    public String getMintegralAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8416) : "";
    }

    public String getOpensdkVer() {
        ValueSet valueSet = this.r;
        return valueSet != null ? valueSet.stringValue(8464) : "";
    }

    public String getPublisherDid() {
        ValueSet valueSet = this.r;
        return valueSet != null ? valueSet.stringValue(8460) : "";
    }

    public String getSigmobAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8417) : "";
    }

    public String getUnityAdapterVersion() {
        ValueSet valueSet = this.xt;
        return valueSet != null ? valueSet.stringValue(8418) : "";
    }

    public ValueSet getValueSet() {
        return this.xt;
    }

    public String getWxAppId() {
        ValueSet valueSet = this.r;
        return valueSet != null ? valueSet.stringValue(8459) : "";
    }

    public boolean isCanUseAndroidId() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8479);
        }
        return true;
    }

    public boolean isCanUseLocation() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8024);
        }
        return true;
    }

    public boolean isCanUseMacAddress() {
        return isCanUseWifiState();
    }

    public boolean isCanUseMessage() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8562);
        }
        return true;
    }

    public boolean isCanUseOaid() {
        Function<SparseArray<Object>, Object> functionJ;
        ValueSet valueSet = this.cw;
        if (valueSet == null || (functionJ = xt.j(valueSet.objectValue(8311, Object.class))) == null) {
            return true;
        }
        Object obj = functionJ instanceof Supplier ? ((Supplier) functionJ).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8478), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return true;
    }

    public boolean isCanUsePermissionRecordAudio() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8549);
        }
        return true;
    }

    public boolean isCanUsePhoneState() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8023);
        }
        return true;
    }

    public boolean isCanUseWifiState() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8480);
        }
        return true;
    }

    public boolean isCanUseWriteExternal() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return valueSet.booleanValue(8025);
        }
        return true;
    }

    public boolean isCustom() {
        if (up()) {
            return this.xt.booleanValue(8098);
        }
        return false;
    }

    public boolean isDebug() {
        ValueSet valueSet = this.xt;
        if (valueSet != null) {
            return valueSet.booleanValue(1);
        }
        return false;
    }

    public boolean isLimitPersonalAds() {
        Function<SparseArray<Object>, Object> functionJ;
        ValueSet valueSet = this.cw;
        if (valueSet == null || (functionJ = xt.j(valueSet.objectValue(8311, Object.class))) == null) {
            return false;
        }
        Object obj = functionJ instanceof Supplier ? ((Supplier) functionJ).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8027), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public boolean isOpenAdnTest() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return valueSet.booleanValue(8461);
        }
        return false;
    }

    public boolean isProgrammaticRecommend() {
        Function<SparseArray<Object>, Object> functionJ;
        ValueSet valueSet = this.cw;
        if (valueSet == null || (functionJ = xt.j(valueSet.objectValue(8311, Object.class))) == null) {
            return true;
        }
        Object obj = functionJ instanceof Supplier ? ((Supplier) functionJ).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8028), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return true;
    }

    public boolean isSupportH265() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return valueSet.booleanValue(8466);
        }
        return false;
    }

    public boolean isSupportSplashZoomout() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return valueSet.booleanValue(8467);
        }
        return false;
    }

    public boolean isWxInstalled() {
        ValueSet valueSet = this.r;
        if (valueSet != null) {
            return valueSet.booleanValue(8465);
        }
        return false;
    }

    public void setMediationCustomControllerValueSet(ValueSet valueSet) {
        this.cw = valueSet;
        r();
    }

    public Map<String, Object> userPrivacyConfig() {
        ValueSet valueSet = this.cw;
        if (valueSet != null) {
            return (Map) valueSet.objectValue(8554, Map.class);
        }
        return null;
    }
}
