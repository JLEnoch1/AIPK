package cn.sharesdk.framework;

import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.b.b.f;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.MobSDK;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class Service {

    public static abstract class ServiceEvent {
        private static final int PLATFORM = 1;
        protected Service service;

        public ServiceEvent(Service service) {
            this.service = service;
        }

        protected HashMap<String, Object> filterShareContent(int i, Platform.ShareParams shareParams, HashMap<String, Object> map) {
            Platform platform;
            try {
                platform = ShareSDK.getPlatform(ShareSDK.platformIdToName(i));
            } catch (Throwable th) {
                SSDKLog.b().d("ShareSDK Service filterShareContent catch: " + th, new Object[0]);
                platform = null;
            }
            if (platform == null) {
                return null;
            }
            f.a aVarFilterShareContent = platform.filterShareContent(shareParams, map);
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("shareID", aVarFilterShareContent.f2712a);
            map2.put("shareContent", new Hashon().fromJson(aVarFilterShareContent.toString()));
            SSDKLog.b().i("filterShareContent ==>>%s", map2);
            return map2;
        }

        protected HashMap<String, Object> toMap() {
            HashMap<String, Object> map = new HashMap<>();
            DeviceHelper deviceHelper = DeviceHelper.getInstance(MobSDK.getContext());
            map.put("deviceid", deviceHelper.getDeviceKey());
            map.put("appkey", MobSDK.getAppkey());
            map.put("apppkg", deviceHelper.getPackageName());
            map.put("appver", Integer.valueOf(deviceHelper.getAppVersion()));
            map.put("sdkver", Integer.valueOf(this.service.getServiceVersionInt()));
            map.put("plat", 1);
            map.put("networktype", deviceHelper.getDetailNetworkTypeForStatic());
            map.put("deviceData", deviceHelper.getDeviceDataNotAES());
            return map;
        }

        public final String toString() {
            return new Hashon().fromHashMap(toMap());
        }
    }

    public String getDeviceKey() {
        return DeviceHelper.getInstance(MobSDK.getContext()).getDeviceKey();
    }

    protected abstract int getServiceVersionInt();

    public abstract String getServiceVersionName();

    public void onBind() {
    }

    public void onUnbind() {
    }
}
