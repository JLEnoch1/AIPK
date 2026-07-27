package com.alibaba.mtl.log.sign;

import android.content.Context;
import com.alibaba.mtl.log.a;
import com.alibaba.mtl.log.d.i;
import com.taobao.accs.common.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SecurityRequestAuth implements IRequestAuth {
    private String ad;
    private String g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f3293b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f3294c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f3292a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Field f71a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Field f73b = null;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private Field f74c = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Method f72a = null;
    private int z = 1;
    private boolean F = false;

    public SecurityRequestAuth(String str, String str2) {
        this.g = str;
        this.ad = str2;
    }

    private synchronized void D() {
        Class<?> cls;
        Method method;
        boolean zBooleanValue;
        if (this.F) {
            return;
        }
        Class<?> cls2 = null;
        try {
            cls = Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager");
            try {
                this.f3293b = cls.getMethod("getInstance", Context.class).invoke(null, a.getContext());
                this.f3294c = cls.getMethod("getSecureSignatureComp", new Class[0]).invoke(this.f3293b, new Object[0]);
            } catch (Throwable th) {
                th = th;
                i.a("SecurityRequestAuth", "initSecurityCheck", th);
            }
        } catch (Throwable th2) {
            th = th2;
            cls = null;
        }
        if (cls == null) {
            this.F = true;
            return;
        }
        try {
            Class<?> cls3 = Class.forName("com.alibaba.wireless.security.open.SecurityGuardParamContext");
            this.f3292a = cls3;
            this.f71a = cls3.getDeclaredField(Constants.KEY_APP_KEY);
            this.f73b = this.f3292a.getDeclaredField("paramMap");
            this.f74c = this.f3292a.getDeclaredField("requestType");
            try {
                method = cls.getMethod("isOpen", new Class[0]);
            } catch (Throwable th3) {
                i.a("SecurityRequestAuth", "initSecurityCheck", th3);
                method = null;
            }
            if (method != null) {
                zBooleanValue = ((Boolean) method.invoke(this.f3293b, new Object[0])).booleanValue();
            } else {
                try {
                    cls2 = Class.forName("com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent");
                } catch (Throwable th4) {
                    i.a("SecurityRequestAuth", "initSecurityCheck", th4);
                }
                zBooleanValue = cls2 == null;
            }
            this.z = zBooleanValue ? 1 : 12;
            this.f72a = Class.forName("com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent").getMethod("signRequest", this.f3292a, String.class);
        } catch (Throwable th5) {
            i.a("SecurityRequestAuth", "initSecurityCheck", th5);
        }
        this.F = true;
        return;
    }

    @Override // com.alibaba.mtl.log.sign.IRequestAuth
    public String getAppkey() {
        return this.g;
    }

    @Override // com.alibaba.mtl.log.sign.IRequestAuth
    public String getSign(String str) {
        Class cls;
        if (!this.F) {
            D();
        }
        if (this.g == null) {
            i.a("SecurityRequestAuth", "There is no appkey,please check it!");
            return null;
        }
        if (str == null || this.f3293b == null || (cls = this.f3292a) == null || this.f71a == null || this.f73b == null || this.f74c == null || this.f72a == null || this.f3294c == null) {
            return null;
        }
        try {
            Object objNewInstance = cls.newInstance();
            this.f71a.set(objNewInstance, this.g);
            ((Map) this.f73b.get(objNewInstance)).put("INPUT", str);
            this.f74c.set(objNewInstance, Integer.valueOf(this.z));
            return (String) this.f72a.invoke(this.f3294c, objNewInstance, this.ad);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
