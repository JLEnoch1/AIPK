package com.mob.commons;

import android.os.Looper;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;

/* JADX INFO: loaded from: classes4.dex */
public class MobMeta implements PublicMemberKeeper {
    public static <T> T get(MobProduct mobProduct, String str, Class<T> cls, T t) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            MobLog.getInstance().w("WARNING: gt mta in main: key = " + str);
        }
        Object objA = C0759r.a(str, cls, mobProduct);
        if (objA == null) {
            objA = C0759r.a(str);
        }
        return objA == null ? t : (T) objA;
    }
}
