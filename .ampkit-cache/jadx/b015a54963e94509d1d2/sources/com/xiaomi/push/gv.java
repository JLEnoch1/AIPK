package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes5.dex */
final class gv {

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ew f19547a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f598a;

        a() {
        }
    }

    static a a(Exception exc) {
        m499a(exc);
        boolean z = exc instanceof fw;
        Throwable thA = exc;
        if (z) {
            fw fwVar = (fw) exc;
            thA = exc;
            if (fwVar.a() != null) {
                thA = fwVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        int iA = fn.a(thA);
        if (iA != 0) {
            aVar.f19547a = ew.a(ew.GSLB_REQUEST_SUCCESS.a() + iA);
        }
        if (aVar.f19547a == null) {
            aVar.f19547a = ew.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f19547a == ew.GSLB_TCP_ERR_OTHER) {
            aVar.f598a = str;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m499a(Exception exc) {
        exc.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static a b(Exception exc) {
        ew ewVar;
        ew ewVar2;
        Throwable cause;
        m499a(exc);
        boolean z = exc instanceof fw;
        Throwable thA = exc;
        if (z) {
            fw fwVar = (fw) exc;
            thA = exc;
            if (fwVar.a() != null) {
                thA = fwVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        int iA = fn.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA != 0) {
            ew ewVarA = ew.a(ew.CONN_SUCCESS.a() + iA);
            aVar.f19547a = ewVarA;
            if (ewVarA == ew.CONN_BOSH_ERR && (cause = thA.getCause()) != null && (cause instanceof UnknownHostException)) {
                ewVar = ew.CONN_BOSH_UNKNOWNHOST;
            }
            ewVar2 = aVar.f19547a;
            if (ewVar2 != ew.CONN_TCP_ERR_OTHER || ewVar2 == ew.CONN_XMPP_ERR || ewVar2 == ew.CONN_BOSH_ERR) {
                aVar.f598a = str;
            }
            return aVar;
        }
        ewVar = ew.CONN_XMPP_ERR;
        aVar.f19547a = ewVar;
        ewVar2 = aVar.f19547a;
        if (ewVar2 != ew.CONN_TCP_ERR_OTHER) {
            aVar.f598a = str;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static a c(Exception exc) {
        ew ewVar;
        ew ewVar2;
        m499a(exc);
        boolean z = exc instanceof fw;
        Throwable thA = exc;
        if (z) {
            fw fwVar = (fw) exc;
            thA = exc;
            if (fwVar.a() != null) {
                thA = fwVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        int iA = fn.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA == 105) {
            ewVar = ew.BIND_TCP_READ_TIMEOUT;
        } else if (iA == 199) {
            ewVar = ew.BIND_TCP_ERR;
        } else {
            if (iA == 499) {
                aVar.f19547a = ew.BIND_BOSH_ERR;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    ewVar = ew.BIND_BOSH_ITEM_NOT_FOUND;
                }
                ewVar2 = aVar.f19547a;
                if (ewVar2 != ew.BIND_TCP_ERR || ewVar2 == ew.BIND_XMPP_ERR || ewVar2 == ew.BIND_BOSH_ERR) {
                    aVar.f598a = str;
                }
                return aVar;
            }
            ewVar = iA != 109 ? iA != 110 ? ew.BIND_XMPP_ERR : ew.BIND_TCP_BROKEN_PIPE : ew.BIND_TCP_CONNRESET;
        }
        aVar.f19547a = ewVar;
        ewVar2 = aVar.f19547a;
        if (ewVar2 != ew.BIND_TCP_ERR) {
            aVar.f598a = str;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static a d(Exception exc) {
        ew ewVar;
        ew ewVar2;
        m499a(exc);
        boolean z = exc instanceof fw;
        Throwable thA = exc;
        if (z) {
            fw fwVar = (fw) exc;
            thA = exc;
            if (fwVar.a() != null) {
                thA = fwVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        int iA = fn.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA == 105) {
            ewVar = ew.CHANNEL_TCP_READTIMEOUT;
        } else if (iA == 199) {
            ewVar = ew.CHANNEL_TCP_ERR;
        } else {
            if (iA == 499) {
                aVar.f19547a = ew.CHANNEL_BOSH_EXCEPTION;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    ewVar = ew.CHANNEL_BOSH_ITEMNOTFIND;
                }
                ewVar2 = aVar.f19547a;
                if (ewVar2 != ew.CHANNEL_TCP_ERR || ewVar2 == ew.CHANNEL_XMPPEXCEPTION || ewVar2 == ew.CHANNEL_BOSH_EXCEPTION) {
                    aVar.f598a = str;
                }
                return aVar;
            }
            ewVar = iA != 109 ? iA != 110 ? ew.CHANNEL_XMPPEXCEPTION : ew.CHANNEL_TCP_BROKEN_PIPE : ew.CHANNEL_TCP_CONNRESET;
        }
        aVar.f19547a = ewVar;
        ewVar2 = aVar.f19547a;
        if (ewVar2 != ew.CHANNEL_TCP_ERR) {
            aVar.f598a = str;
        }
        return aVar;
    }
}
