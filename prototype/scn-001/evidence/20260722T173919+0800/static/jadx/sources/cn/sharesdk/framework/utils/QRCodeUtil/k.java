package cn.sharesdk.framework.utils.QRCodeUtil;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.Hashon;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Hashon f2858c = new Hashon();
    private NetworkHelper e = new NetworkHelper();
    private DeviceHelper d = DeviceHelper.getInstance(MobSDK.getContext());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cn.sharesdk.framework.b.a.e f2857b = cn.sharesdk.framework.b.a.e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2856a = (this.d.getPackageName() + HXBridgeUtil.SPLIT_MARK + this.d.getAppVersionName()) + " ShareSDK/3.9.1 " + ("Android/" + this.d.getOSVersionInt());
}
