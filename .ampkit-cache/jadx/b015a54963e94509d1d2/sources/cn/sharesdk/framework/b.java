package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.mob.MobSDK;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.Hashon;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2682a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f2683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceHelper f2684c = DeviceHelper.getInstance(MobSDK.getContext());
    private NetworkHelper d = new NetworkHelper();
    private String e = MobSDK.checkRequestUrl("api.share.mob.com");

    private b() {
    }

    public static b a() {
        synchronized (b.class) {
            if (f2683b == null) {
                synchronized (b.class) {
                    if (f2683b == null) {
                        f2683b = new b();
                    }
                }
            }
        }
        return f2683b;
    }

    private String c() {
        return this.e + "/conf5";
    }

    public void b() {
        try {
            ArrayList<KVPair<String>> arrayList = new ArrayList<>();
            String appkey = MobSDK.getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                return;
            }
            arrayList.add(new KVPair<>("appkey", appkey));
            arrayList.add(new KVPair<>(ConstantHelper.LOG_DE, this.f2684c.getDeviceKey()));
            arrayList.add(new KVPair<>("plat", String.valueOf(this.f2684c.getPlatformCode())));
            arrayList.add(new KVPair<>("apppkg", this.f2684c.getPackageName()));
            arrayList.add(new KVPair<>("appver", String.valueOf(this.f2684c.getAppVersion())));
            arrayList.add(new KVPair<>("sdkver", String.valueOf(ShareSDK.SDK_VERSION_CODE)));
            arrayList.add(new KVPair<>("networktype", this.f2684c.getDetailNetworkTypeForStatic()));
            ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
            arrayList2.add(new KVPair<>("User-Identity", cn.sharesdk.framework.a.a.a()));
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 10000;
            networkTimeOut.connectionTimeout = 10000;
            HashMap mapFromJson = new Hashon().fromJson(this.d.httpPost(c(), arrayList, (KVPair<String>) null, arrayList2, networkTimeOut));
            if (!mapFromJson.containsKey("error")) {
                a.f2655b = appkey;
            } else if (String.valueOf(mapFromJson.get("error")).contains("'appkey' is illegal")) {
                a.f2654a = true;
            }
        } catch (Throwable th) {
            SSDKLog.b().d("updateServerConfig " + th, new Object[0]);
        }
    }
}
