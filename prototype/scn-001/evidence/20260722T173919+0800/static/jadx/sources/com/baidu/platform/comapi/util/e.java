package com.baidu.platform.comapi.util;

import android.os.Build;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comjni.map.commonmemcache.NACommonMemCache;
import com.baidu.vi.VIContext;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.taobao.accs.AccsState;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static NACommonMemCache f6029a = new NACommonMemCache();

    public static void a() {
        c();
    }

    public static NACommonMemCache b() {
        return f6029a;
    }

    private static void c() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        f6029a.b(SyncSysInfo.initPhoneInfo());
        d();
        jsonBuilder.reset();
        jsonBuilder.object();
        jsonBuilder.putStringValue(EngineImpl.KEY_CUID, SyncSysInfo.getCid());
        jsonBuilder.putStringValue("app", "1");
        jsonBuilder.putStringValue(FileAttachment.KEY_PATH, VIContext.getContext().getCacheDir().getAbsolutePath() + HXBridgeUtil.SPLIT_MARK);
        jsonBuilder.putStringValue(DispatchConstants.DOMAIN, "");
        jsonBuilder.endObject();
        f6029a.b("longlink", jsonBuilder.getJson());
    }

    public static void d() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.key("sw").value(SysOSUtil.getInstance().getScreenWidth());
        jsonBuilder.key("sh").value(SysOSUtil.getInstance().getScreenHeight());
        jsonBuilder.putStringValue("ver", "2");
        jsonBuilder.putStringValue("pd", "mapsdk");
        jsonBuilder.putStringValue("os", "android");
        jsonBuilder.putStringValue(AccsState.SDK_VERSION, SyncSysInfo.getSoftWareVer());
        jsonBuilder.putStringValue("ov", AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK_INT);
        jsonBuilder.putStringValue(EngineImpl.KEY_CUID, SyncSysInfo.getCid());
        jsonBuilder.putStringValue("ch", "mapsdk");
        jsonBuilder.putStringValue("channel", "mapsdk");
        jsonBuilder.putStringValue("mb", SyncSysInfo.getPhoneType());
        jsonBuilder.putStringValue(FileAttachment.KEY_PATH, SysOSUtil.getInstance().getExternalFilesDir());
        jsonBuilder.endObject();
        f6029a.b("logstatistics", jsonBuilder.getJson());
    }
}
