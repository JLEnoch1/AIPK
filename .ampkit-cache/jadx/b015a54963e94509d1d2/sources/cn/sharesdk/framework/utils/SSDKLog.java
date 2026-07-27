package cn.sharesdk.framework.utils;

import cn.sharesdk.framework.ShareSDK;
import com.mob.commons.logcollector.DefaultLogsCollector;
import com.mob.tools.log.NLog;

/* JADX INFO: loaded from: classes.dex */
public class SSDKLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static NLog f2868a;

    public static NLog a() {
        f2868a = NLog.getInstance(ShareSDK.SDK_TAG);
        DefaultLogsCollector.get().addSDK(ShareSDK.SDK_TAG, ShareSDK.SDK_VERSION_CODE);
        return f2868a;
    }

    public static NLog b() {
        if (f2868a == null) {
            a();
        }
        return f2868a;
    }
}
