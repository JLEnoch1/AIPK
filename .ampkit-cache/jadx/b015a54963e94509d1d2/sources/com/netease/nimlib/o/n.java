package com.netease.nimlib.o;

import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f15884c;
        private String d;
        private String e;
        private String f;

        public String b() {
            return this.f;
        }

        public boolean c() {
            return this.f15882a;
        }

        private a() {
            this.f15882a = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(ComponentInfo componentInfo) {
            if (componentInfo == null) {
                this.f15882a = false;
                return;
            }
            this.f15882a = true;
            this.f15883b = componentInfo.enabled;
            this.f15884c = componentInfo.exported;
            this.e = componentInfo.processName;
            if (componentInfo instanceof ServiceInfo) {
                this.d = ((ServiceInfo) componentInfo).permission;
            } else if (componentInfo instanceof ActivityInfo) {
                this.d = ((ActivityInfo) componentInfo).permission;
            } else if (componentInfo instanceof ProviderInfo) {
                this.f = ((ProviderInfo) componentInfo).authority;
            }
        }

        public String a() {
            return this.e;
        }
    }

    public static boolean a(Context context, Class cls) {
        return b(context, cls).f15882a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a b(Context context, Class cls) {
        ComponentInfo providerInfo = null;
        a aVar = new a();
        if (cls == null) {
            com.netease.nimlib.log.c.b.a.f("ManifestHelper", "getComponentInfoByName className is null");
            return aVar;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context.getPackageName(), cls.getName());
        com.netease.nimlib.log.c.b.a.N("ComponentName = " + componentName);
        try {
            if (Service.class.isAssignableFrom(cls)) {
                com.netease.nimlib.log.c.b.a.N(cls + " is Service");
                providerInfo = packageManager.getServiceInfo(componentName, 1152);
            } else if (BroadcastReceiver.class.isAssignableFrom(cls)) {
                com.netease.nimlib.log.c.b.a.N(cls + " is BroadcastReceiver");
                providerInfo = packageManager.getReceiverInfo(componentName, 1152);
            } else if (Activity.class.isAssignableFrom(cls)) {
                com.netease.nimlib.log.c.b.a.N(cls + " is Activity");
                providerInfo = packageManager.getActivityInfo(componentName, 1152);
            } else if (ContentProvider.class.isAssignableFrom(cls)) {
                com.netease.nimlib.log.c.b.a.N(cls + " is ContentProvider");
                providerInfo = packageManager.getProviderInfo(componentName, 1152);
            }
            com.netease.nimlib.log.c.b.a.N("ComponentInfo = " + providerInfo);
            aVar.a(providerInfo);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("ManifestHelper", "getComponentInfoByName throw exception", e);
            aVar.f15882a = false;
        }
        return aVar;
    }
}
