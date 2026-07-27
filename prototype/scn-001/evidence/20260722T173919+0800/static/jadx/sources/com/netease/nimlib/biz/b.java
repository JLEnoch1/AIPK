package com.netease.nimlib.biz;

import com.netease.nimlib.biz.b;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r18) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.biz.b.a(android.content.Context):void");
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
