package com.bytedance.sdk.openadsdk.ats.j;

import com.bytedance.sdk.component.r.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements up {
    private Method cw;
    private Class j;
    private boolean m;
    private Method r;
    private Method up;
    private Method xt;

    public xt() {
        try {
            Class<?> clsLoadClass = getClass().getClassLoader().loadClass("android.os.SystemProperties");
            this.j = clsLoadClass;
            Method declaredMethod = clsLoadClass.getDeclaredMethod("get", String.class);
            this.xt = declaredMethod;
            declaredMethod.setAccessible(true);
            this.m = true;
        } catch (Exception unused) {
            this.j = null;
            this.m = false;
        }
    }

    private Method j(String str, Class<?>... clsArr) {
        try {
            Method declaredMethod = this.j.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(3)
    public long cw(String str) {
        if (this.r == null) {
            this.r = j("getLong", String.class, Long.TYPE);
        }
        Long l = (Long) j(this.r, str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(5)
    public void j(String str, String str2) {
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(4)
    public boolean r(String str) {
        if (this.up == null) {
            this.up = j("getBoolean", String.class, Boolean.TYPE);
        }
        Boolean bool = (Boolean) j(this.up, str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(2)
    public int xt(String str) {
        if (this.cw == null) {
            this.cw = j("getInt", String.class, Integer.TYPE);
        }
        Integer num = (Integer) j(this.cw, str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private <T> T j(Method method, String str) {
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(this.j, str);
        } catch (Exception e) {
            vl.xt("SystemPropRefect", "invoke failed", e);
            return null;
        }
    }

    public boolean j() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(1)
    public String j(String str) {
        return (String) j(this.xt, str);
    }
}
