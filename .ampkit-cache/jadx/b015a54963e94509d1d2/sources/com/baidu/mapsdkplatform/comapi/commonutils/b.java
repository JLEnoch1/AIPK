package com.baidu.mapsdkplatform.comapi.commonutils;

import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f5384a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5385b = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f5386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f5388c;

        a(c cVar, String str, String str2) {
            this.f5386a = cVar;
            this.f5387b = str;
            this.f5388c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NAEngine.a(this.f5386a.ordinal(), this.f5387b, this.f5388c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$b, reason: collision with other inner class name */
    private enum EnumC0095b {
        eMonitorConsole(1),
        eMonitorNative(2),
        eMonitorNet(4);

        private int e;

        EnumC0095b(int i) {
            this.e = i;
        }

        public int a() {
            return this.e;
        }
    }

    public enum c {
        eNone,
        eMonitorVerbose,
        eMonitorDebug,
        eMonitorInfo,
        eMonitorWarn,
        eMonitorError,
        eMonitorRealTime
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f5395a = new b(null);
    }

    public enum e {
        SDK_MAP,
        Net,
        Engine
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    public static b a() {
        return d.f5395a;
    }

    private void d() {
        NAEngine.a(new String[]{e.SDK_MAP.name(), e.Engine.name()});
    }

    public void b() {
        boolean zIsMapLogEnable = OpenLogUtil.isMapLogEnable();
        f5384a = zIsMapLogEnable;
        if (!zIsMapLogEnable || f5385b) {
            return;
        }
        String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
        if (TextUtils.isEmpty(mapLogFilePath)) {
            mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
        }
        NAEngine.a(false);
        NAEngine.a(mapLogFilePath);
        NAEngine.b(EnumC0095b.eMonitorNative.a());
        NAEngine.a(c.eMonitorError.ordinal());
        d();
        NAEngine.a(true);
        f5385b = true;
    }

    public void c() {
        if (f5384a && f5385b) {
            f5385b = false;
            f5384a = false;
            NAEngine.a(false);
        }
    }

    private b() {
    }

    public void a(String str) {
        a(c.eMonitorRealTime, e.SDK_MAP.name(), str);
    }

    private void a(c cVar, String str, String str2) {
        if (f5384a) {
            MapTaskManager.getSingleThreadPool().submit(new a(cVar, str, str2));
        }
    }
}
