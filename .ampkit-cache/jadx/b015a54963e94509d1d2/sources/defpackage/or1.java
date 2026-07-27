package defpackage;

import io.sentry.SentryLevel;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class or1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Object> f24915a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24916b;

    or1(int i) {
        this.f24916b = i;
    }

    private List<Object> a(Collection<?> collection, mf1 mf1Var) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(d(it.next(), mf1Var));
        }
        return arrayList;
    }

    private List<Object> b(Object[] objArr, mf1 mf1Var) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(d(obj, mf1Var));
        }
        return arrayList;
    }

    private Map<String, Object> c(Map<?, ?> map, mf1 mf1Var) throws Exception {
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                map2.put(obj.toString(), d(obj2, mf1Var));
            } else {
                map2.put(obj.toString(), null);
            }
        }
        return map2;
    }

    public Object d(Object obj, mf1 mf1Var) throws Exception {
        Object string;
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return rr1.a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (obj instanceof URI) {
            return obj.toString();
        }
        if (obj instanceof InetAddress) {
            return obj.toString();
        }
        if (obj instanceof UUID) {
            return obj.toString();
        }
        if (obj instanceof Currency) {
            return obj.toString();
        }
        if (obj instanceof Calendar) {
            return rr1.c((Calendar) obj);
        }
        if (obj.getClass().isEnum()) {
            return obj.toString();
        }
        if (this.f24915a.contains(obj)) {
            mf1Var.c(SentryLevel.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
            return obj.toString();
        }
        this.f24915a.add(obj);
        try {
            if (this.f24915a.size() > this.f24916b) {
                this.f24915a.remove(obj);
                mf1Var.c(SentryLevel.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            try {
            } catch (Exception e) {
                mf1Var.b(SentryLevel.INFO, "Not serializing object due to throwing sub-path.", e);
            }
            if (obj.getClass().isArray()) {
                string = b((Object[]) obj, mf1Var);
            } else if (obj instanceof Collection) {
                string = a((Collection) obj, mf1Var);
            } else if (obj instanceof Map) {
                string = c((Map) obj, mf1Var);
            } else {
                Map<String, Object> mapE = e(obj, mf1Var);
                if (!mapE.isEmpty()) {
                    obj2 = mapE;
                    return obj2;
                }
                string = obj.toString();
            }
            obj2 = string;
            return obj2;
        } finally {
            this.f24915a.remove(obj);
        }
    }

    public Map<String, Object> e(Object obj, mf1 mf1Var) throws Exception {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap map = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    map.put(name, d(field.get(obj), mf1Var));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    mf1Var.c(SentryLevel.INFO, "Cannot access field " + name + ".", new Object[0]);
                }
            }
        }
        return map;
    }
}
