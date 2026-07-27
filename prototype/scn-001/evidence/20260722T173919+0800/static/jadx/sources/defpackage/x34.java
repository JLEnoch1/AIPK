package defpackage;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x34 {

    class a extends x34 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f27638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f27639b;

        a(Method method, Object obj) {
            this.f27638a = method;
            this.f27639b = obj;
        }

        @Override // defpackage.x34
        public <T> T c(Class<T> cls) throws Exception {
            x34.a(cls);
            return (T) this.f27638a.invoke(this.f27639b, cls);
        }
    }

    class b extends x34 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f27640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27641b;

        b(Method method, int i) {
            this.f27640a = method;
            this.f27641b = i;
        }

        @Override // defpackage.x34
        public <T> T c(Class<T> cls) throws Exception {
            x34.a(cls);
            return (T) this.f27640a.invoke(null, cls, Integer.valueOf(this.f27641b));
        }
    }

    class c extends x34 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f27642a;

        c(Method method) {
            this.f27642a = method;
        }

        @Override // defpackage.x34
        public <T> T c(Class<T> cls) throws Exception {
            x34.a(cls);
            return (T) this.f27642a.invoke(null, cls, Object.class);
        }
    }

    class d extends x34 {
        d() {
        }

        @Override // defpackage.x34
        public <T> T c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static x34 b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    return new c(declaredMethod3);
                }
            } catch (Exception unused3) {
                return new d();
            }
        }
    }

    public abstract <T> T c(Class<T> cls) throws Exception;
}
