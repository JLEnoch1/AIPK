package com.mob.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.mob.commons.CSCenter;
import com.mob.commons.a.l;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f13797b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13798a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f13799c;
    private PackageManager d;
    private ConcurrentHashMap<String, Object> e = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Integer> f = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Long> g = new ConcurrentHashMap<>();

    private e(Context context) {
        this.f13798a = context;
    }

    public static e a(Context context) {
        if (f13797b == null) {
            synchronized (e.class) {
                if (f13797b == null) {
                    f13797b = new e(context);
                }
            }
        }
        return f13797b;
    }

    public ResolveInfo b(Intent intent, int i) {
        if (com.mob.commons.d.b()) {
            return (ResolveInfo) ReflectHelper.invokeInstanceMethod(this.f13798a.getPackageManager(), l.a("015>ek-gIgjelOhXee@gEge3dj>ejeeejZj<fd"), new Object[]{intent, Integer.valueOf(i)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    public int c() {
        if (Build.VERSION.SDK_INT < 24 || !DH.SyncMtd.checkPermission(l.a("035efWedekelejedem)kgXekegejgjgjejel+f7emhkhjgegmeihmglhifhhjeifmgdgegdhj"))) {
            return -1;
        }
        if (!CSCenter.getInstance().isPhoneStateDataEnable()) {
            return CSCenter.getInstance().getNetworkType();
        }
        if (this.f13799c == null) {
            this.f13799c = DH.SyncMtd.getSystemServiceSafe(l.a("005kiIelEfg"));
        }
        return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f13799c, l.a("018^fkHgj1gmLejeHfh:gjZghelekfigdfd2kg"), -1, new Object[0])).intValue();
    }

    public ApplicationInfo d() {
        return this.f13798a.getApplicationInfo();
    }

    public Object b(String str) {
        Object systemServiceSafe;
        if (com.mob.commons.d.f() && com.mob.tools.utils.f.a().a(str) && (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("008h>elCdej6ejelCf"))) != null) {
            return ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, l.a("020Cfk4gjDgf1eLgjUjTjdPfGelgh4f8gfelIdej5ejelBf"), null, str);
        }
        return null;
    }

    public String a(String str) {
        return a(str, "");
    }

    public String a(String str, String str2) {
        Object objInvokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(l.a("027efMedekelejedemelgjemfmfdgjKjg>eghmekel*kgRek<j2ej-gKgj"), null), l.a("003WfkHgj"), str2, str);
        return objInvokeStaticMethodNoThrow != null ? String.valueOf(objInvokeStaticMethodNoThrow) : str2;
    }

    public int b() {
        if (!c.a(this.f13798a).d().e(l.a("035efGedekelejedemGkg[ekegejgjgjejelJfEemhkhjgegmeihmglhifhhjeifmgdgegdhj"))) {
            return -1;
        }
        if (CSCenter.getInstance().isPhoneStateDataEnable()) {
            if (this.f13799c == null) {
                this.f13799c = DH.SyncMtd.getSystemServiceSafe(l.a("005ki_el<fg"));
            }
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f13799c, l.a("014+fk(gj(fhFgjEghelekfigdfd1kg"), -1, new Object[0])).intValue();
        }
        return CSCenter.getInstance().getNetworkType();
    }

    public Enumeration<NetworkInterface> a() {
        try {
            return NetworkInterface.getNetworkInterfaces();
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return null;
        }
    }

    public List<ResolveInfo> a(Intent intent, int i) {
        if (com.mob.commons.d.b()) {
            return (List) ReflectHelper.invokeInstanceMethod(this.f13798a.getPackageManager(), l.a("019+efeh-gYekfdff)fjgfj6fm<g^ekeeejGdg-gj"), new Object[]{intent, Integer.valueOf(i)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    public Object a(String str, int i, boolean z) throws Throwable {
        if (this.d == null) {
            this.d = this.f13798a.getPackageManager();
        }
        if (z) {
            return DH.SyncMtd.invokeInstanceMethod(this.d, l.a("014Hfk)gj_hmNedYfi_eQfk-gGffQfYfgel"), new Object[]{str, Integer.valueOf(i)}, new Class[]{String.class, Integer.TYPE});
        }
        boolean zEquals = str.equals(DH.SyncMtd.getPackageName());
        if (!zEquals && !com.mob.commons.d.b()) {
            return null;
        }
        if (Build.VERSION.SDK_INT > 25 && !zEquals) {
            return j.a(this.f13798a, str, i);
        }
        return DH.SyncMtd.invokeInstanceMethod(this.d, l.a("014Hfk[gj7hm^edZfi+eCfk@g5ff[fJfgel"), new Object[]{str, Integer.valueOf(i)}, new Class[]{String.class, Integer.TYPE});
    }

    public void a(String str, long j, float f, Object obj) {
        if (com.mob.commons.d.e()) {
            try {
                if (com.mob.tools.utils.f.a().a(str)) {
                    Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("008hOel5dej)ejel7f"));
                    Class<?> cls = Class.forName(l.a("033efIedekelejedemGh[el)dej!ejel.fOemgfel*dej2ejelDf_gfejgjPjgfg-ek"));
                    if (systemServiceSafe != null) {
                        ReflectHelper.invokeInstanceMethod(systemServiceSafe, l.a("022Qek)gNefehZgOgjBjIgfel0dejGejel?fFfl)kXed[ejgCgj"), new Object[]{str, Long.valueOf(j), Float.valueOf(f), obj, l.a().c()}, new Class[]{String.class, Long.TYPE, Float.TYPE, cls, Looper.class});
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
            }
        }
    }

    public Enumeration<InetAddress> a(NetworkInterface networkInterface) {
        return (Enumeration) ReflectHelper.invokeInstanceMethodNoThrow(networkInterface, l.a("0169fkZgj)ffUfgjYgeededek:gGgjgjYg@gj"), null, new Object[0]);
    }

    public ApplicationInfo a(String str, int i) throws PackageManager.NameNotFoundException {
        if (this.d == null) {
            this.d = this.f13798a.getPackageManager();
        }
        if (TextUtils.equals(str, this.f13798a.getPackageName()) || com.mob.commons.d.b()) {
            return this.d.getApplicationInfo(str, i);
        }
        return null;
    }
}
