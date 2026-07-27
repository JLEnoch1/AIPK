package cn.sharesdk.loopshare.utils;

import cn.sharesdk.loopshare.MobLink;
import com.mob.MobSDK;
import com.mob.tools.utils.SharePrefrenceHelper;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f2938a = MobLink.getSdkVersion();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharePrefrenceHelper f2939b;

    public static synchronized boolean a() {
        c();
        return f2939b.getBoolean("appInstall");
    }

    public static synchronized String b() {
        c();
        if (f2939b.getBoolean("debuggable")) {
            return "";
        }
        return f2939b.getString("config_data");
    }

    private static void c() {
        if (f2939b == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
            f2939b = sharePrefrenceHelper;
            sharePrefrenceHelper.open(MobLink.getSdkTag(), f2938a);
        }
    }

    public static synchronized void a(boolean z) {
        c();
        f2939b.putBoolean("appInstall", Boolean.valueOf(z));
    }

    public static synchronized void a(String str) {
        c();
        f2939b.putString("config_data", str);
        f2939b.putBoolean("debuggable", Boolean.FALSE);
    }
}
