package com.netease.nimlib.biz;

import android.content.Context;
import android.util.Log;
import com.netease.nimlib.biz.b;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.yunxin.artemis.Artemis.YXArtemis;
import com.netease.yunxin.artemis.Artemis.YXArtemisLogCallback;
import com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static boolean a() {
        boolean zB = com.netease.nimlib.abtest.c.a().b("net_detect", "detect_open", "open");
        com.netease.nimlib.log.c.b.a.c("ArtemisHelper", "Artemis is enable in ABTest: " + zB);
        return zB;
    }

    private static void b() {
        try {
            int i = YXArtemis.f17571a;
            YXArtemis.class.getDeclaredMethod("setLogCallback", YXArtemisLogCallback.class).invoke(null, Proxy.newProxyInstance(YXArtemisLogCallback.class.getClassLoader(), new Class[]{YXArtemisLogCallback.class}, new InvocationHandler() { // from class: ts4
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return b.b(obj, method, objArr);
                }
            }));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "setArtemisLogCallback failed, " + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context) {
        String str;
        Context context2;
        Class<YXArtemis> cls;
        String strD;
        String strC;
        String strD2;
        if (NIMUtil.isMainProcess(context)) {
            com.netease.nimlib.log.c.b.a.c("ArtemisHelper", "onLoginDone code: RES_SUCCESS, try to start Artemis.");
            if (a()) {
                b();
                try {
                    cls = YXArtemis.class;
                    int i = YXArtemis.f17571a;
                } catch (Throwable th) {
                    th = th;
                    str = null;
                    context2 = null;
                    cls = null;
                    strD = null;
                }
                try {
                    Method declaredMethod = cls.getDeclaredMethod("startWithAppKey", Context.class, String.class, String.class, String.class, String.class, String.class, Boolean.TYPE);
                    Context contextB = com.netease.nimlib.c.b();
                    try {
                        strD = com.netease.nimlib.c.d();
                        try {
                            strC = com.netease.nimlib.push.c.c();
                            try {
                                if (c.c()) {
                                    try {
                                        strD2 = c.d();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        context2 = contextB;
                                        str = null;
                                        String str2 = String.format("exception:%s,context:%s,appKey:%s,sdkVersion:%s,sdkType:IM,deviceId:%s,eid:%s,isExecDirect:true,stack:%s", th, context2, strD, "10.2.6-beta", strC, str, Log.getStackTraceString(th));
                                        if (cls != null) {
                                        }
                                        com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis start failed, " + str2);
                                    }
                                } else {
                                    strD2 = "";
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = null;
                                context2 = contextB;
                                String str22 = String.format("exception:%s,context:%s,appKey:%s,sdkVersion:%s,sdkType:IM,deviceId:%s,eid:%s,isExecDirect:true,stack:%s", th, context2, strD, "10.2.6-beta", strC, str, Log.getStackTraceString(th));
                                if (cls != null) {
                                    com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis load failed.");
                                } else {
                                    com.netease.nimlib.n.e.a("Artemis", com.netease.nimlib.n.b.k.kGetAddress, th.toString(), "Start library Artemis failed. " + str22);
                                    com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis startWithAppKey() failed.");
                                }
                                com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis start failed, " + str22);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str = null;
                            strC = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str = null;
                        strD = null;
                        strC = null;
                    }
                    try {
                        declaredMethod.invoke(null, contextB, strD, "10.2.6-beta", "IM", strC, strD2, Boolean.TRUE);
                        com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "YXArtemis start success");
                    } catch (Throwable th6) {
                        th = th6;
                        context2 = contextB;
                        str = strD2;
                        String str222 = String.format("exception:%s,context:%s,appKey:%s,sdkVersion:%s,sdkType:IM,deviceId:%s,eid:%s,isExecDirect:true,stack:%s", th, context2, strD, "10.2.6-beta", strC, str, Log.getStackTraceString(th));
                        if (cls != null) {
                        }
                        com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis start failed, " + str222);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = null;
                    context2 = null;
                    strD = null;
                    strC = strD;
                    String str2222 = String.format("exception:%s,context:%s,appKey:%s,sdkVersion:%s,sdkType:IM,deviceId:%s,eid:%s,isExecDirect:true,stack:%s", th, context2, strD, "10.2.6-beta", strC, str, Log.getStackTraceString(th));
                    if (cls != null) {
                    }
                    com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis start failed, " + str2222);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!method.getName().equals("onLog")) {
            return null;
        }
        com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis inner log: " + objArr[0]);
        return null;
    }

    public static void a(Map<String, Object> map) {
        try {
            int i = YXArtemis.f17571a;
            YXArtemis.class.getDeclaredMethod("runTask", Map.class, YXArtemisRunTaskCallback.class).invoke(null, map, Proxy.newProxyInstance(YXArtemisRunTaskCallback.class.getClassLoader(), new Class[]{YXArtemisRunTaskCallback.class}, new InvocationHandler() { // from class: es4
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return b.a(obj, method, objArr);
                }
            }));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!method.getName().equals("onCompleted")) {
            return null;
        }
        com.netease.nimlib.log.c.b.a.d("ArtemisHelper", "Artemis inner run task result: " + objArr[0]);
        return null;
    }
}
