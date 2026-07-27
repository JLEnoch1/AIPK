package com.bytedance.sdk.component.panglearmor;

import android.app.Activity;
import android.app.Application;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static volatile cw j;
    private final ArrayList<String> xt = new ArrayList<>();
    private final AtomicBoolean cw = new AtomicBoolean(false);
    private long r = System.currentTimeMillis();
    private long up = 0;
    private long m = 0;
    private String ae = "";
    private String tl = "";
    private String g = "";
    private boolean oq = false;
    private boolean qv = false;

    public static cw j(Application application) {
        if (j == null) {
            synchronized (cw.class) {
                if (j == null) {
                    cw cwVar = new cw();
                    j = cwVar;
                    cwVar.oq = oq.j(application);
                    j.qv = oq.j(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                    j.j();
                }
            }
        }
        return j;
    }

    public void xt(@ForbidWrapParam Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.xt.contains(localClassName)) {
            this.xt.remove(localClassName);
        }
        if (this.xt.size() == 0) {
            this.r = System.currentTimeMillis();
            this.cw.set(true);
            this.tl = localClassName;
        }
    }

    public void j(@ForbidWrapParam Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.xt.size() == 0) {
            this.ae = localClassName;
            this.up = System.currentTimeMillis();
            this.m = System.currentTimeMillis() - this.r;
            this.cw.set(false);
        }
        if (!this.xt.contains(localClassName)) {
            this.xt.add(localClassName);
        }
        this.g = localClassName;
    }

    private void j() {
        int size;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField("stopped");
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i = 0; i < size; i++) {
                    Object objValueAt = arrayMap.valueAt(i);
                    if (!((Boolean) declaredField2.get(objValueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(objValueAt)).getLocalClassName();
                        if (!this.xt.contains(localClassName)) {
                            this.xt.add(localClassName);
                        }
                    }
                }
                this.cw.set(this.xt.size() <= 0);
            }
        } catch (Exception unused) {
        }
    }

    public String j(String str, long j2, int i, boolean z) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = jCurrentTimeMillis - this.up;
        long j4 = jCurrentTimeMillis - j2;
        int i2 = j4 < 500 ? 1 : 0;
        if (this.cw.get() && this.qv) {
            i2 |= 2;
        }
        if (!this.cw.get() && this.m >= PushUIConfig.dismissTime && j3 < 1000) {
            i2 = this.tl.equals(this.g) ? i2 | 4 : i2 | 8;
        }
        try {
            string = new JSONObject().put("rst", i2).put("bakdur", this.m).put("popt", j3).put("uct", j4).put("isbak", this.cw).put("alert", this.qv).put("rit", i).put(RemoteMessageConst.Notification.TAG, str).put(NotificationCompat.CATEGORY_SYSTEM, this.oq).put("size", this.xt.size()).put("mutipro", z).toString();
        } catch (JSONException unused) {
            string = "";
        }
        this.ae = "";
        this.m = 0L;
        this.up = 0L;
        this.r = System.currentTimeMillis();
        return string;
    }
}
