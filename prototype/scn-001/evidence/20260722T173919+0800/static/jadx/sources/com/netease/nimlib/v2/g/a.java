package com.netease.nimlib.v2.g;

import android.content.Context;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMMultiService;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class a implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f17213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f17214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17215c;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.g.a$a, reason: collision with other inner class name */
    private static class C0590a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<Class, Object> f17216a;

        static {
            HashMap map = new HashMap(7);
            f17216a = map;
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
                Map<Class, Object> map = f17216a;
                if (map.containsKey(cls)) {
                    return map.get(cls);
                }
            }
            return obj;
        }
    }

    public a(Context context, int i) {
        this.f17215c = i;
        this.f17214b = new g(i);
        this.f17213a = new b(context, this.f17214b);
    }

    public void a(Class<?> cls, d dVar) {
        this.f17214b.a(cls, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.netease.nimlib.v2.g.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.netease.nimlib.v2.g.f] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.netease.nimlib.i.a, com.netease.nimlib.v2.g.f] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.netease.nimlib.v2.g.j] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        ?? fVar;
        com.netease.nimlib.a.a aVar;
        int iA = 0;
        boolean z = true;
        boolean z2 = method.getReturnType().equals(Void.TYPE) || method.getReturnType().equals(Void.class);
        boolean z3 = (z2 || method.getReturnType().isAssignableFrom(h.class)) ? false : true;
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
            fVar = new j(this.f17213a);
            if (i != -1) {
                fVar.a((V2NIMSuccessCallback) objArr[i]);
            }
            if (i2 != -1) {
                fVar.a((V2NIMFailureCallback) objArr[i2]);
            }
            if (i3 != -1) {
                fVar.a((V2NIMProgressCallback) objArr[i3]);
            }
        } else {
            fVar = new f(this.f17213a);
        }
        fVar.a(objArr).a(method).a(z).c(iA).p().b(z2);
        fVar.d(this.f17215c);
        Object objA = this.f17213a.a(fVar);
        return z ? C0590a.b(method.getReturnType(), objA) : objA;
    }

    private static boolean a(Method method) {
        if (method == null) {
            return false;
        }
        return method.getDeclaringClass().isAssignableFrom(V2NIMMultiService.class);
    }
}
