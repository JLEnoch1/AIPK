package com.bytedance.sdk.component.cw.xt.j.ae;

import com.bytedance.sdk.component.cw.xt.x;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
class cw extends up {
    private final Method cw;
    private final Method j;
    private final Class<?> r;
    private final Class<?> up;
    private final Method xt;

    private static class j implements InvocationHandler {
        private final List<String> cw;
        boolean j;
        String xt;

        j(List<String> list) {
            this.cw = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = com.bytedance.sdk.component.cw.xt.j.cw.xt;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.j = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.cw;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.cw.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.xt = str;
                            return str;
                        }
                    }
                    String str2 = this.cw.get(0);
                    this.xt = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.xt = (String) objArr[0];
            return null;
        }
    }

    cw(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.j = method;
        this.xt = method2;
        this.cw = method3;
        this.r = cls;
        this.up = cls2;
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void j(SSLSocket sSLSocket, String str, List<x> list) {
        try {
            this.j.invoke(null, sSLSocket, Proxy.newProxyInstance(up.class.getClassLoader(), new Class[]{this.r, this.up}, new j(up.j(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to set alpn", (Exception) e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void xt(SSLSocket sSLSocket) {
        try {
            this.cw.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to remove alpn", (Exception) e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public String j(SSLSocket sSLSocket) {
        try {
            j jVar = (j) Proxy.getInvocationHandler(this.xt.invoke(null, sSLSocket));
            boolean z = jVar.j;
            if (!z && jVar.xt == null) {
                up.xt().j(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (z) {
                return null;
            }
            return jVar.xt;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to get selected protocol", (Exception) e);
        }
    }

    public static up j() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new cw(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }
}
