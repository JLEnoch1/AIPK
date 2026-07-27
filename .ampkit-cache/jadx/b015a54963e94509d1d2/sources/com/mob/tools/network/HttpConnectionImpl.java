package com.mob.tools.network;

import com.mob.commons.s;
import com.mob.tools.utils.ReflectHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class HttpConnectionImpl implements HttpConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f13907a;

    static {
        ReflectHelper.importClassNoThrow("org.apache.http.HttpResponse", null);
        ReflectHelper.importClassNoThrow("org.apache.http.Header", null);
    }

    public HttpConnectionImpl(Object obj) {
        this.f13907a = obj;
    }

    @Override // com.mob.tools.network.HttpConnection
    public InputStream getErrorStream() throws IOException {
        return getInputStream();
    }

    @Override // com.mob.tools.network.HttpConnection
    public Map<String, List<String>> getHeaderFields() throws IOException {
        try {
            HashMap map = new HashMap();
            Object objInvokeInstanceMethod = ReflectHelper.invokeInstanceMethod(this.f13907a, "getAllHeaders", new Object[0]);
            if (objInvokeInstanceMethod != null) {
                int iIntValue = ((Integer) ReflectHelper.getInstanceField(objInvokeInstanceMethod, s.a("006gfeYej%ih"))).intValue();
                Object[] objArr = new Object[iIntValue];
                System.arraycopy(objInvokeInstanceMethod, 0, objArr, 0, iIntValue);
                for (int i = 0; i < iIntValue; i++) {
                    Object obj = objArr[i];
                    String str = (String) ReflectHelper.invokeInstanceMethod(obj, s.a("007Tej5fi%egQdKdf(f"), new Object[0]);
                    String str2 = (String) ReflectHelper.invokeInstanceMethod(obj, "getValue", new Object[0]);
                    if (str2 == null) {
                        str2 = "";
                    }
                    map.put(str, Arrays.asList(str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                }
            }
            return map;
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @Override // com.mob.tools.network.HttpConnection
    public InputStream getInputStream() throws IOException {
        try {
            return (InputStream) ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(this.f13907a, "getEntity", new Object[0]), "getContent", new Object[0]);
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @Override // com.mob.tools.network.HttpConnection
    public int getResponseCode() throws IOException {
        try {
            return ((Integer) ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(this.f13907a, "getStatusLine", new Object[0]), "getStatusCode", new Object[0])).intValue();
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }
}
