package com.ut.mini.core.sign;

import android.content.Context;
import com.alibaba.mtl.log.b;
import com.alibaba.mtl.log.d.i;
import com.taobao.accs.common.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class UTSecuritySDKRequestAuthentication implements IUTRequestAuthentication {
    private String ad;
    private String g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f18972b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f18973c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f18971a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Field f162a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Field f164b = null;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private Field f165c = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Method f163a = null;
    private int z = 1;
    private boolean F = false;

    public UTSecuritySDKRequestAuthentication(String str, String str2) {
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
                this.f18972b = cls.getMethod("getInstance", Context.class).invoke(null, b.a().getContext());
                this.f18973c = cls.getMethod("getSecureSignatureComp", new Class[0]).invoke(this.f18972b, new Object[0]);
            } catch (Throwable th) {
                th = th;
                i.a("initSecurityCheck", th.getMessage());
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
            this.f18971a = cls3;
            this.f162a = cls3.getDeclaredField(Constants.KEY_APP_KEY);
            this.f164b = this.f18971a.getDeclaredField("paramMap");
            this.f165c = this.f18971a.getDeclaredField("requestType");
            try {
                method = cls.getMethod("isOpen", new Class[0]);
            } catch (Throwable th3) {
                i.a("initSecurityCheck", th3.getMessage());
                method = null;
            }
            if (method != null) {
                zBooleanValue = ((Boolean) method.invoke(this.f18972b, new Object[0])).booleanValue();
            } else {
                try {
                    cls2 = Class.forName("com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent");
                } catch (Throwable th4) {
                    i.a("initSecurityCheck", th4.getMessage());
                }
                zBooleanValue = cls2 == null;
            }
            this.z = zBooleanValue ? 1 : 12;
            this.f163a = Class.forName("com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent").getMethod("signRequest", this.f18971a, String.class);
        } catch (Throwable th5) {
            i.a("initSecurityCheck", th5.getMessage());
        }
        this.F = true;
        return;
    }

    @Override // com.ut.mini.core.sign.IUTRequestAuthentication
    public String getAppkey() {
        return this.g;
    }

    public String getAuthCode() {
        return this.ad;
    }

    @Override // com.ut.mini.core.sign.IUTRequestAuthentication
    public String getSign(String str) {
        Class cls;
        if (!this.F) {
            D();
        }
        if (this.g == null) {
            i.a("UTSecuritySDKRequestAuthentication:getSign", "There is no appkey,please check it!");
            return null;
        }
        if (str == null || this.f18972b == null || (cls = this.f18971a) == null || this.f162a == null || this.f164b == null || this.f165c == null || this.f163a == null || this.f18973c == null) {
            return null;
        }
        try {
            Object objNewInstance = cls.newInstance();
            this.f162a.set(objNewInstance, this.g);
            ((Map) this.f164b.get(objNewInstance)).put("INPUT", str);
            this.f165c.set(objNewInstance, Integer.valueOf(this.z));
            return (String) this.f163a.invoke(this.f18973c, objNewInstance, this.ad);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
