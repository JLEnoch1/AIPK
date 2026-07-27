package e;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: e.j$e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0231j$e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f9491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Class f9492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Field f9493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Field f9494d;

    static {
        Field declaredField;
        Field declaredField2;
        Constructor<?> declaredConstructor;
        Class<?> cls = Collections.synchronizedCollection(new ArrayList()).getClass();
        f9491a = cls;
        f9492b = Collections.synchronizedList(new LinkedList()).getClass();
        Constructor<?> declaredConstructor2 = null;
        try {
            declaredField = cls.getDeclaredField("mutex");
        } catch (NoSuchFieldException unused) {
            declaredField = null;
        }
        f9493c = declaredField;
        if (declaredField != null) {
            declaredField.setAccessible(true);
        }
        try {
            declaredField2 = cls.getDeclaredField("c");
        } catch (NoSuchFieldException unused2) {
            declaredField2 = null;
        }
        f9494d = declaredField2;
        if (declaredField2 != null) {
            declaredField2.setAccessible(true);
        }
        try {
            declaredConstructor = Collections.synchronizedSet(new HashSet()).getClass().getDeclaredConstructor(Set.class, Object.class);
        } catch (NoSuchMethodException unused3) {
            declaredConstructor = null;
        }
        if (declaredConstructor != null) {
            declaredConstructor.setAccessible(true);
        }
        try {
            declaredConstructor2 = cls.getDeclaredConstructor(Collection.class, Object.class);
        } catch (NoSuchMethodException unused4) {
        }
        if (declaredConstructor2 != null) {
            declaredConstructor2.setAccessible(true);
        }
    }

    static boolean a(Collection collection, f.j$S j_s) {
        boolean zC;
        Field field = f9493c;
        if (field == null) {
            try {
                Collection collection2 = (Collection) f9494d.get(collection);
                return collection2 instanceof InterfaceC0228j$b ? ((InterfaceC0228j$b) collection2).c(j_s) : AbstractC0227j$a.j(collection2, j_s);
            } catch (IllegalAccessException e6) {
                throw new Error("Runtime illegal access in synchronized collection removeIf fall-back.", e6);
            }
        }
        try {
            synchronized (field.get(collection)) {
                Collection collection3 = (Collection) f9494d.get(collection);
                zC = collection3 instanceof InterfaceC0228j$b ? ((InterfaceC0228j$b) collection3).c(j_s) : AbstractC0227j$a.j(collection3, j_s);
            }
            return zC;
        } catch (IllegalAccessException e7) {
            throw new Error("Runtime illegal access in synchronized collection removeIf.", e7);
        }
    }

    static void b(List list, Comparator comparator) {
        Field field = f9493c;
        if (field == null) {
            try {
                AbstractC0227j$a.z((List) f9494d.get(list), comparator);
            } catch (IllegalAccessException e6) {
                throw new Error("Runtime illegal access in synchronized collection sort fall-back.", e6);
            }
        } else {
            try {
                synchronized (field.get(list)) {
                    AbstractC0227j$a.z((List) f9494d.get(list), comparator);
                }
            } catch (IllegalAccessException e7) {
                throw new Error("Runtime illegal access in synchronized list sort.", e7);
            }
        }
    }
}
