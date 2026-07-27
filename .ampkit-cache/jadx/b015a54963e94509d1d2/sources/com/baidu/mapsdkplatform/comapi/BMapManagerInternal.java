package com.baidu.mapsdkplatform.comapi;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.mapsdkplatform.comapi.util.c;
import com.baidu.mapsdkplatform.comapi.util.f;
import com.baidu.mapsdkplatform.comjni.tools.a;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BMapManagerInternal implements PermissionCheck.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static BMapManagerInternal f5331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f5332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NetworkListener f5333c;
    private int d;
    private CopyOnWriteArrayList<MapAuthListener> e = new CopyOnWriteArrayList<>();

    static {
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        a.a();
    }

    private BMapManagerInternal() {
    }

    private void b() {
        Context context;
        NetworkListener networkListener = this.f5333c;
        if (networkListener == null || (context = this.f5332b) == null) {
            return;
        }
        context.unregisterReceiver(networkListener);
    }

    public static BMapManagerInternal getInstance() {
        if (f5331a == null) {
            f5331a = new BMapManagerInternal();
        }
        return f5331a;
    }

    public void a(Context context) {
        this.f5332b = context;
    }

    public void c() {
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            b();
            Iterator<MapAuthListener> it = this.e.iterator();
            while (it.hasNext()) {
                this.e.remove(it.next());
            }
            f.u();
        }
    }

    public Context d() {
        if (this.f5332b == null) {
            this.f5332b = JNIInitializer.getCachedContext();
        }
        return this.f5332b;
    }

    public void e() {
        if (this.d == 0) {
            if (this.f5332b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                this.f5332b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            this.f5333c = new NetworkListener();
            a();
            SysUpdateObservable.getInstance().updateNetworkInfo(this.f5332b);
        }
        this.d++;
    }

    public boolean permcheck() {
        if (this.f5332b == null) {
            Context cachedContext = JNIInitializer.getCachedContext();
            this.f5332b = cachedContext;
            if (cachedContext == null) {
                Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                return false;
            }
        }
        f.e(this.f5332b);
        if (Initializer.isAgreePrivacyMode()) {
            PermissionCheck.setPrivacyMode(true);
        } else {
            PermissionCheck.setPrivacyMode(false);
        }
        f.b(this.f5332b);
        c.a().a(this.f5332b);
        f.v();
        PermissionCheck.init(this.f5332b);
        PermissionCheck.setPermissionCheckResultListener(this);
        PermissionCheck.permissionCheck();
        if (Initializer.isAgreePrivacyMode()) {
            return true;
        }
        throw new BaiduMapSDKException("not agree privacyMode, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
    }

    public void removeMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.e.remove(mapAuthListener);
        }
    }

    public void setMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.e.add(mapAuthListener);
        }
    }

    private void a() {
        NetworkListener networkListener;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        Context context = this.f5332b;
        if (context == null || (networkListener = this.f5333c) == null) {
            return;
        }
        context.registerReceiver(networkListener, intentFilter);
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.PermissionCheck.d
    public void a(PermissionCheck.c cVar) {
        if (cVar == null) {
            return;
        }
        if (cVar.f5488a == 0) {
            f.F = cVar.e;
            for (MapAuthListener mapAuthListener : this.e) {
                if (mapAuthListener != null) {
                    mapAuthListener.setAuthParam(f.F);
                }
            }
            f.a(cVar.f5489b, cVar.f5490c);
        } else {
            Log.e("baidumapsdk", "Authentication Error\n" + cVar.toString());
        }
        int i = cVar.f5488a;
        if (i == PermissionCheck.k || i == PermissionCheck.j || i == PermissionCheck.l) {
            return;
        }
        c.a().c(cVar.f);
        c.a().d(cVar.g);
    }
}
