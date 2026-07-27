package com.bytedance.sdk.component.cw.xt.j.ae;

import com.bytedance.sdk.component.cw.xt.x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
final class xt extends up {
    final Method j;
    final Method xt;

    xt(Method method, Method method2) {
        this.j = method;
        this.xt = method2;
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void j(SSLSocket sSLSocket, String str, List<x> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listJ = up.j(list);
            this.j.invoke(sSLParameters, listJ.toArray(new String[listJ.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public String j(SSLSocket sSLSocket) {
        try {
            String str = (String) this.xt.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to get selected protocols", (Exception) e);
        }
    }

    public static xt j() {
        try {
            return new xt(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
