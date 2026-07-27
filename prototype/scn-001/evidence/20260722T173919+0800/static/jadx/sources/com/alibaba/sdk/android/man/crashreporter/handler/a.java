package com.alibaba.sdk.android.man.crashreporter.handler;

import android.content.Context;
import com.alibaba.sdk.android.man.crashreporter.IUTCrashCaughtListener;
import com.alibaba.sdk.android.man.crashreporter.MotuCrashReporter;
import com.alibaba.sdk.android.man.crashreporter.ReporterConfigure;
import com.alibaba.sdk.android.man.crashreporter.d.c;
import com.alibaba.sdk.android.man.crashreporter.e.i;
import com.alibaba.sdk.android.man.crashreporter.global.CrashReportDataForSave;
import com.alibaba.sdk.android.man.crashreporter.handler.nativeCrashHandler.NativeCrashHandler;
import com.alibaba.sdk.android.man.util.UTWrapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private static int w = 61005;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3394a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.man.crashreporter.a.b f111a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f3395b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private c f113a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.man.crashreporter.c.b f112a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.man.crashreporter.handler.a.a f114a = null;
    private NativeCrashHandler nativeCrashHandler = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.man.crashreporter.handler.b.a f115a = null;
    private AtomicBoolean crashing = new AtomicBoolean(false);

    @Override // com.alibaba.sdk.android.man.crashreporter.handler.b
    public boolean a(Context context, ReporterConfigure reporterConfigure, com.alibaba.sdk.android.man.crashreporter.c cVar) {
        String[] strArrSplit;
        try {
            if (context == null) {
                com.alibaba.sdk.android.man.crashreporter.b.a.e("init handler failure!");
                return false;
            }
            this.f3394a = context;
            this.f111a = new com.alibaba.sdk.android.man.crashreporter.a.a();
            this.f3395b = new com.alibaba.sdk.android.man.crashreporter.d.b();
            this.f113a = new com.alibaba.sdk.android.man.crashreporter.d.a(context, cVar);
            this.f112a = new com.alibaba.sdk.android.man.crashreporter.c.a();
            if (!this.f111a.a(context, reporterConfigure, cVar, this.f3395b, this.f113a) || !this.f3395b.c(context) || !this.f112a.a(context, this.f111a, this.f3395b, this.f113a)) {
                return false;
            }
            if (reporterConfigure.enableCatchUncaughtException) {
                this.f114a = new com.alibaba.sdk.android.man.crashreporter.handler.a.a(this.crashing, this);
            }
            if (reporterConfigure.enableCatchNativeException) {
                NativeCrashHandler nativeCrashHandlerInit = NativeCrashHandler.init(context);
                this.nativeCrashHandler = nativeCrashHandlerInit;
                if (nativeCrashHandlerInit.regist(this.crashing, this, reporterConfigure.enableDebug, cVar)) {
                    com.alibaba.sdk.android.man.crashreporter.b.a.e("native crash handler regist succ!");
                }
            }
            String str = cVar.appVersion;
            if (str != null && (strArrSplit = str.split("\\.")) != null && strArrSplit.length >= 4) {
                if (reporterConfigure.enableCatchANRException) {
                    this.f115a = new com.alibaba.sdk.android.man.crashreporter.handler.b.a(context, this, this.crashing, reporterConfigure.enabeANRTimeoutInterval, reporterConfigure.enableANRMainThreadOnly);
                }
                if (reporterConfigure.enableDebug) {
                    com.alibaba.sdk.android.man.crashreporter.handler.c.a.a("isDebug", cVar.appVersion);
                }
            }
            this.f112a.b(this.f111a.a(0, 0, 0, 0));
            return true;
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("init handler err", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m63b(String str) {
        try {
            if (this.f111a == null || this.f3395b == null || this.f3394a == null) {
                return;
            }
            com.alibaba.sdk.android.man.crashreporter.handler.c.b.a("TBCRASH_REPORTER_SDK", 2, w);
            com.alibaba.sdk.android.man.crashreporter.b.a.e("ANR handler start.");
            CrashReportDataForSave crashReportDataForSaveA = this.f111a.a(str);
            if (crashReportDataForSaveA != null && !a(crashReportDataForSaveA.content)) {
                this.f112a.a(crashReportDataForSaveA, this.f111a.a(0, 0, 0, 0), 2);
            }
            UTWrapper.commitCrashEvent();
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("handle stuck failure", e);
        }
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.handler.b
    public boolean c() {
        com.alibaba.sdk.android.man.crashreporter.handler.a.a aVar = this.f114a;
        if (aVar != null) {
            aVar.b();
            com.alibaba.sdk.android.man.crashreporter.b.a.e("Java crash handler is removed success.");
        } else {
            com.alibaba.sdk.android.man.crashreporter.b.a.e("Java crash handler is null.");
        }
        NativeCrashHandler nativeCrashHandler = this.nativeCrashHandler;
        if (nativeCrashHandler == null) {
            com.alibaba.sdk.android.man.crashreporter.b.a.e("Native crash handler is null.");
        } else if (!nativeCrashHandler.removeNativeCrashHandler()) {
            return false;
        }
        com.alibaba.sdk.android.man.crashreporter.handler.b.a aVar2 = this.f115a;
        if (aVar2 != null) {
            aVar2.c();
            return true;
        }
        com.alibaba.sdk.android.man.crashreporter.b.a.e("Stuck crash handler is null.");
        return true;
    }

    private String b(String str) {
        try {
            return !i.b(str) ? str.replaceAll("\n", "++") : str;
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("getMessageToUTArgs err.", e);
            return str;
        }
    }

    public void a(Throwable th, Thread thread, String str, String str2) {
        try {
            if (this.f111a == null || this.f3395b == null || this.f3394a == null) {
                return;
            }
            com.alibaba.sdk.android.man.crashreporter.handler.c.b.a("TBCRASH_REPORTER_SDK", 0, w);
            com.alibaba.sdk.android.man.crashreporter.b.a.e("crash handler start.");
            Map mapA = a(th, thread);
            this.f111a.a(str, str2, b(str2), mapA);
            UTWrapper.commitCrashEvent();
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.a("handleJavaCrash err!", e);
        }
    }

    public void a(String str, String str2, String str3) {
        try {
            if (this.f111a == null || this.f3395b == null || this.f3394a == null) {
                return;
            }
            com.alibaba.sdk.android.man.crashreporter.b.a.e("native crash handler start.");
            this.f111a.b(str2, str, str3, a(null, null));
            UTWrapper.commitCrashEvent();
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("handle native stackTrace failure", e);
        }
    }

    private boolean a(String str) {
        List mySenderListenerList = MotuCrashReporter.getInstance().getMySenderListenerList();
        if (mySenderListenerList != null) {
            try {
                if (mySenderListenerList.size() != 0) {
                    com.alibaba.sdk.android.man.crashreporter.b.a.e("start call sender listener!");
                    for (int i = 0; i < mySenderListenerList.size(); i++) {
                        ((com.alibaba.sdk.android.man.crashreporter.a) mySenderListenerList.get(i)).a(str);
                    }
                    return true;
                }
            } catch (Exception e) {
                com.alibaba.sdk.android.man.crashreporter.b.a.d("call sender listener err", e);
            }
        }
        return false;
    }

    private Map a(Throwable th, Thread thread) {
        List myListenerList = MotuCrashReporter.getInstance().getMyListenerList();
        String strExtraInfo = MotuCrashReporter.getInstance().getStrExtraInfo();
        HashMap map = new HashMap();
        for (int i = 0; i < myListenerList.size(); i++) {
            try {
                IUTCrashCaughtListener iUTCrashCaughtListener = (IUTCrashCaughtListener) myListenerList.get(i);
                com.alibaba.sdk.android.man.crashreporter.b.a.b("ext listener is:", iUTCrashCaughtListener.toString());
                Map<String, Object> mapOnCrashCaught = iUTCrashCaughtListener.onCrashCaught(thread, th);
                if (mapOnCrashCaught != null) {
                    for (Map.Entry<String, Object> entry : mapOnCrashCaught.entrySet()) {
                        map.put(entry.getKey(), entry.getValue().toString());
                    }
                }
            } catch (Throwable th2) {
                com.alibaba.sdk.android.man.crashreporter.b.a.d("Listener's extraMsg store error.", th2);
                return null;
            }
        }
        if (strExtraInfo != null) {
            map.put("exaInfo", strExtraInfo);
        }
        if (map.size() > 0) {
            return map;
        }
        return null;
    }
}
