package com.bytedance.embedapplog;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class w implements Application.ActivityLifecycleCallbacks {
    private static int ae = -1;
    private static long cw;
    private static final HashSet<Integer> g = new HashSet<>(8);
    private static int j;
    private static String m;
    private static String r;
    private static long up;
    private static kc xt;
    private final m tl;

    public w(m mVar) {
        this.tl = mVar;
    }

    public static kc j(String str, String str2, long j2, String str3) {
        kc kcVar = new kc();
        if (TextUtils.isEmpty(str2)) {
            kcVar.ws = str;
        } else {
            kcVar.ws = str + Constants.COLON_SEPARATOR + str2;
        }
        kcVar.xt = j2;
        kcVar.vl = -1L;
        if (str3 == null) {
            str3 = "";
        }
        kcVar.jy = str3;
        f.j(kcVar);
        return kcVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        g.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        g.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kc kcVar = xt;
        if (kcVar != null) {
            r = kcVar.ws;
            long jCurrentTimeMillis = System.currentTimeMillis();
            cw = jCurrentTimeMillis;
            j(xt, jCurrentTimeMillis);
            xt = null;
            if (activity.isChild()) {
                return;
            }
            ae = -1;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kc kcVarJ = j(activity.getClass().getName(), "", System.currentTimeMillis(), r);
        xt = kcVarJ;
        kcVarJ.mi = !g.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        if (activity.isChild()) {
            return;
        }
        try {
            ae = activity.getWindow().getDecorView().hashCode();
        } catch (Exception e) {
            uc.xt(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        j++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (r != null) {
            int i = j - 1;
            j = i;
            if (i <= 0) {
                r = null;
                m = null;
                up = 0L;
                cw = 0L;
            }
        }
    }

    public static kc j(kc kcVar, long j2) {
        kc kcVar2 = (kc) kcVar.clone();
        kcVar2.xt = j2;
        long j3 = j2 - kcVar.xt;
        if (j3 >= 0) {
            kcVar2.vl = j3;
        } else {
            uc.xt((Throwable) null);
        }
        f.j(kcVar2);
        return kcVar2;
    }
}
