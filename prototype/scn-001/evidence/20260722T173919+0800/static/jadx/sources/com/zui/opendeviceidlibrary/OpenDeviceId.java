package com.zui.opendeviceidlibrary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.zui.deviceidservice.IDeviceidInterface;

/* JADX INFO: loaded from: classes5.dex */
public class OpenDeviceId {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19893c = "OpenDeviceId library";
    private static boolean d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IDeviceidInterface f19895b;
    private ServiceConnection e;
    private CallBack f;

    public interface CallBack {
        void a(OpenDeviceId openDeviceId);
    }

    public OpenDeviceId(Context context, CallBack callBack) {
        this.f19894a = null;
        this.f = null;
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.f19894a = context;
        this.f = callBack;
        this.e = new ServiceConnection() { // from class: com.zui.opendeviceidlibrary.OpenDeviceId.1
            @Override // android.content.ServiceConnection
            public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

            @Override // android.content.ServiceConnection
            public native void onServiceDisconnected(ComponentName componentName);
        };
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        a(this.f19894a.bindService(intent, this.e, 1) ? "bindService Successful!" : "bindService Failed!");
    }

    static native /* synthetic */ IDeviceidInterface a(OpenDeviceId openDeviceId, IDeviceidInterface iDeviceidInterface);

    static native /* synthetic */ CallBack a(OpenDeviceId openDeviceId);

    static native /* synthetic */ void a(OpenDeviceId openDeviceId, String str);

    private native void a(String str);

    private native void b(String str);

    public native String a();

    public native String b();

    public native boolean c();

    public native String d();

    public native String e();

    public native void f();
}
