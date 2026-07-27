package com.netease.nimlib.i;

import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginService;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService;
import com.netease.nimlib.sdk.v2.setting.V2NIMSettingService;
import com.netease.nimlib.sdk.v2.team.V2NIMTeamService;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class g implements InvocationHandler {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<Class, Object> f15178a;

        static {
            HashMap map = new HashMap(7);
            f15178a = map;
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Boolean.TYPE, Boolean.FALSE);
            map.put(Byte.TYPE, (byte) 0);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Object b(Class cls, Object obj) {
            if (obj == null) {
                Map<Class, Object> map = f15178a;
                if (map.containsKey(cls)) {
                    return map.get(cls);
                }
            }
            return obj;
        }
    }

    g() {
    }

    private static boolean a(Method method) {
        if (method == null) {
            return false;
        }
        Class<?> declaringClass = method.getDeclaringClass();
        return declaringClass.equals(V2NIMLoginService.class) || declaringClass.equals(V2NIMConversationService.class) || declaringClass.equals(V2NIMConversationGroupService.class) || declaringClass.equals(V2NIMTeamService.class) || declaringClass.equals(V2NIMSettingService.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.netease.nimlib.i.l] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.netease.nimlib.i.l] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.netease.nimlib.v2.g.k] */
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        ?? lVar;
        com.netease.nimlib.a.a aVar;
        int iA = 0;
        boolean z = true;
        boolean z2 = method.getReturnType().equals(Void.TYPE) || method.getReturnType().equals(Void.class);
        boolean z3 = (z2 || method.getReturnType().isAssignableFrom(n.class)) ? false : true;
        Class<?>[] parameterTypes = method.getParameterTypes();
        boolean z4 = false;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < parameterTypes.length; i4++) {
            Class<?> cls = parameterTypes[i4];
            if (V2NIMSuccessCallback.class.isAssignableFrom(cls)) {
                i = i4;
            } else if (V2NIMFailureCallback.class.isAssignableFrom(cls)) {
                i2 = i4;
            } else if (V2NIMProgressCallback.class.isAssignableFrom(cls)) {
                i3 = i4;
            }
            z4 = true;
        }
        if (z4) {
            z2 = false;
            z = false;
        } else if (!a(method)) {
            z = z3;
        }
        if (!z && (aVar = (com.netease.nimlib.a.a) method.getAnnotation(com.netease.nimlib.a.a.class)) != null) {
            iA = aVar.a();
        }
        if (z4) {
            lVar = new com.netease.nimlib.v2.g.k();
            if (i != -1) {
                lVar.a((V2NIMSuccessCallback) objArr[i]);
            }
            if (i2 != -1) {
                lVar.a((V2NIMFailureCallback) objArr[i2]);
            }
            if (i3 != -1) {
                lVar.a((V2NIMProgressCallback) objArr[i3]);
            }
        } else {
            lVar = new l();
        }
        lVar.a(objArr).a(method).a(z).c(iA).p().b(z2);
        Object objA = b.a((l) lVar);
        return z ? a.b(method.getReturnType(), objA) : objA;
    }
}
