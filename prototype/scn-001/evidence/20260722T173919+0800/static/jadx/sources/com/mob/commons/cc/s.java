package com.mob.commons.cc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f13392a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, Object> f13394c;
    private s e;
    private boolean f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedList<Object> f13393b = new LinkedList<>();
    private HashMap<String, Class<?>> d = new HashMap<>();

    public s(HashMap<String, Object> map, u uVar) {
        this.f13392a = uVar;
        this.f13394c = new HashMap<>(map);
    }

    public void a(Object obj) {
        this.f13393b.push(obj);
    }

    public void b(String str, Object obj) {
        if (this.f13394c.containsKey(str)) {
            this.f13394c.put(str, obj);
            return;
        }
        s sVar = this.e;
        if (sVar != null) {
            sVar.b(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has not defined");
    }

    public s c() {
        return this.e;
    }

    public int d() {
        return this.f13393b.size();
    }

    public void e() {
        this.f = true;
    }

    public boolean f() {
        return this.f;
    }

    public u g() {
        return this.f13392a;
    }

    public Object a() {
        return this.f13393b.pop();
    }

    public void a(String str, Object obj) {
        if (!this.f13394c.containsKey(str)) {
            this.f13394c.put(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has defined");
    }

    public Object a(String str) {
        for (s sVar = this; sVar != null; sVar = sVar.e) {
            if (sVar.f13394c.containsKey(str)) {
                return sVar.f13394c.get(str);
            }
        }
        throw new RuntimeException("Can not find \"" + str + "\"");
    }

    public Class<?> b(String str) {
        for (s sVar = this; sVar != null; sVar = sVar.e) {
            if (sVar.d.containsKey(str)) {
                return sVar.d.get(str);
            }
        }
        throw new RuntimeException("Can not find class " + str);
    }

    public void a(String str, Class<?> cls) {
        this.d.put(str, cls);
    }

    public s b() {
        s sVar = new s(new HashMap(), this.f13392a);
        sVar.e = this;
        return sVar;
    }

    public Object a(final Object obj, final boolean z, Class<?>... clsArr) {
        return Proxy.newProxyInstance(getClass().getClassLoader(), clsArr, new InvocationHandler() { // from class: com.mob.commons.cc.s.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                Throwable th;
                z zVar;
                LinkedList<Object> linkedListB;
                try {
                    Object obj3 = obj;
                    zVar = obj3 != null ? obj3 instanceof z ? (z) obj3 : (z) ((Map) obj3).get(method.getName()) : null;
                } catch (Throwable unused) {
                }
                if (zVar != null) {
                    if (objArr == null) {
                        objArr = new Object[0];
                    }
                    if (z) {
                        linkedListB = zVar.b(objArr);
                    } else {
                        try {
                            linkedListB = zVar.b(objArr);
                        } finally {
                            th = th;
                            try {
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    if (linkedListB.isEmpty()) {
                        return null;
                    }
                    return linkedListB.get(0);
                    th = null;
                } else {
                    th = null;
                }
                if (th == null) {
                    return null;
                }
                throw th;
            }
        });
    }

    public void a(Method method, int i) throws Throwable {
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = a();
        }
        a(method, objArr);
    }

    public void a(Method method, Object[] objArr) throws Throwable {
        Object obj;
        if (Modifier.isStatic(method.getModifiers())) {
            obj = null;
        } else if (objArr.length > 0) {
            obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                objArr2[i] = objArr[i2];
                i = i2;
            }
            objArr = objArr2;
        } else {
            throw new RuntimeException("receiver not found");
        }
        method.setAccessible(true);
        for (int i3 = 0; i3 < objArr.length; i3++) {
            if (method.getParameterTypes()[i3].isInterface()) {
                Object obj2 = objArr[i3];
                if (obj2 instanceof z) {
                    objArr[i3] = a(obj2, true, method.getParameterTypes()[i3]);
                }
            }
        }
        if (method.getReturnType() == Void.TYPE) {
            method.invoke(obj, objArr);
        } else {
            a(method.invoke(obj, objArr));
        }
    }
}
