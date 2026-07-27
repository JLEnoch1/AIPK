package ms.bz.bd.c.Pgl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f24325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f24326b;

    @SuppressLint({"MissingPermission"})
    public static synchronized String a(Context context) {
        TelephonyManager telephonyManager;
        String str = f24325a;
        if (str != null) {
            return q1.a(str);
        }
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
        if (telephonyManager == null) {
            throw new NullPointerException("null TM");
        }
        Method declaredMethod = telephonyManager.getClass().getDeclaredMethod(new String(pbla.a("6765744465766963654964")), new Class[0]);
        declaredMethod.setAccessible(true);
        f24325a = (String) declaredMethod.invoke(telephonyManager, new Object[0]);
        return q1.a(f24325a);
    }

    @SuppressLint({"MissingPermission"})
    public static synchronized String b(Context context) {
        TelephonyManager telephonyManager;
        String str = f24325a;
        if (str != null) {
            return q1.a(str);
        }
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
        if (telephonyManager == null) {
            throw new NullPointerException("null TM");
        }
        Method declaredMethod = telephonyManager.getClass().getDeclaredMethod(new String(pbla.a("676574537562736372696265724964")), new Class[0]);
        declaredMethod.setAccessible(true);
        f24326b = (String) declaredMethod.invoke(telephonyManager, new Object[0]);
        return q1.a(f24326b);
    }
}
