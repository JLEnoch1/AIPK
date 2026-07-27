package com.taobao.accs.client;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalClientInfo {
    public static final String AGOO_SERVICE_ID = "agooSend";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f17913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f17914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile GlobalClientInfo f17915c;
    private static final Map<String, String> h;
    private ConcurrentHashMap<String, ILoginInfo> d;
    private ActivityManager e;
    private ConnectivityManager f;
    private PackageInfo g;
    private final Map<String, AccsAbstractDataListener> i = new ConcurrentHashMap();

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        h = concurrentHashMap;
        concurrentHashMap.put(AGOO_SERVICE_ID, "org.android.agoo.accs.AgooService");
        concurrentHashMap.put(AgooConstants.AGOO_SERVICE_AGOOACK, "org.android.agoo.accs.AgooService");
        concurrentHashMap.put("agooTokenReport", "org.android.agoo.accs.AgooService");
    }

    private GlobalClientInfo(Context context) {
        if (context == null) {
            throw new RuntimeException("Context is null!!");
        }
        if (f17913a == null) {
            f17913a = context.getApplicationContext();
        }
        ThreadPoolExecutorFactory.execute(new d(this));
    }

    public static Context getContext() {
        return f17913a;
    }

    public static GlobalClientInfo getInstance(Context context) {
        if (f17915c == null) {
            synchronized (GlobalClientInfo.class) {
                if (f17915c == null) {
                    f17915c = new GlobalClientInfo(context);
                }
            }
        }
        return f17915c;
    }

    public void clearLoginInfoImpl() {
        this.d = null;
    }

    public ActivityManager getActivityManager() {
        if (this.e == null) {
            this.e = (ActivityManager) f17913a.getSystemService("activity");
        }
        return this.e;
    }

    public ConnectivityManager getConnectivityManager() {
        if (this.f == null) {
            this.f = (ConnectivityManager) f17913a.getSystemService("connectivity");
        }
        return this.f;
    }

    public AccsAbstractDataListener getListener(String str) {
        return this.i.get(str);
    }

    public String getNick(String str) {
        ILoginInfo iLoginInfo;
        ConcurrentHashMap<String, ILoginInfo> concurrentHashMap = this.d;
        if (concurrentHashMap == null || (iLoginInfo = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return iLoginInfo.getNick();
    }

    public PackageInfo getPackageInfo() {
        try {
            if (this.g == null) {
                this.g = f17913a.getPackageManager().getPackageInfo(f17913a.getPackageName(), 0);
            }
        } catch (Throwable th) {
            ALog.e("GlobalClientInfo", "getPackageInfo", th, new Object[0]);
        }
        return this.g;
    }

    public String getService(String str) {
        return h.get(str);
    }

    public String getSid(String str) {
        ILoginInfo iLoginInfo;
        ConcurrentHashMap<String, ILoginInfo> concurrentHashMap = this.d;
        if (concurrentHashMap == null || (iLoginInfo = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return iLoginInfo.getSid();
    }

    public String getUserId(String str) {
        ILoginInfo iLoginInfo;
        ConcurrentHashMap<String, ILoginInfo> concurrentHashMap = this.d;
        if (concurrentHashMap == null || (iLoginInfo = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return iLoginInfo.getUserId();
    }

    public void registerListener(String str, AccsAbstractDataListener accsAbstractDataListener) {
        if (TextUtils.isEmpty(str) || accsAbstractDataListener == null) {
            return;
        }
        this.i.put(str, accsAbstractDataListener);
    }

    public void registerService(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        h.put(str, str2);
    }

    public void setLoginInfoImpl(String str, ILoginInfo iLoginInfo) {
        if (this.d == null) {
            this.d = new ConcurrentHashMap<>(1);
        }
        if (iLoginInfo != null) {
            this.d.put(str, iLoginInfo);
        }
    }

    public void unRegisterService(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h.remove(str);
    }

    public void unregisterListener(String str) {
        this.i.remove(str);
    }
}
