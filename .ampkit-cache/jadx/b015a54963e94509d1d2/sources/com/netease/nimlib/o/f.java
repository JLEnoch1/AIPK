package com.netease.nimlib.o;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    public interface a<T> {
        void callback(T t);
    }

    public interface b<T, S> {
        S transform(T t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, R extends T> boolean a(Collection<T> collection, Collection<R> collection2) {
        if (collection == null) {
            return false;
        }
        if (c((Collection) collection2)) {
            return true;
        }
        return collection.addAll(collection2);
    }

    public static <T> HashSet<T> b(@Nullable T t) {
        HashSet<T> hashSet = new HashSet<>();
        hashSet.add(t);
        return hashSet;
    }

    @NonNull
    public static <T, S> ArrayList<S> c(Collection<T> collection, b<T, S> bVar) {
        return b(collection, false, bVar);
    }

    @NonNull
    public static <T> List<T> d(Collection<T> collection, b<T, Boolean> bVar) {
        if (c((Collection) collection) || bVar == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : collection) {
            if (Boolean.TRUE.equals(bVar.transform(t))) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @Nullable
    public static <T> T e(@Nullable Collection<T> collection, @Nullable b<T, Boolean> bVar) {
        if (!c((Collection) collection) && bVar != null) {
            for (T t : collection) {
                if (Boolean.TRUE.equals(bVar.transform(t))) {
                    return t;
                }
            }
        }
        return null;
    }

    public static <T> void f(Collection<T> collection, b<T, Boolean> bVar) {
        if (c((Collection) collection) || bVar == null) {
            return;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (Boolean.FALSE.equals(bVar.transform(it.next()))) {
                return;
            }
        }
    }

    @NonNull
    public static <T, S> Set<S> c(Collection<T> collection, boolean z, b<T, S> bVar) {
        if (c((Collection) collection) || bVar == null) {
            return new HashSet(0);
        }
        HashSet hashSet = new HashSet(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            S sTransform = bVar.transform(it.next());
            if (!z || sTransform != null) {
                hashSet.add(sTransform);
            }
        }
        return hashSet;
    }

    @SafeVarargs
    public static <T> ArrayList<T> a(@Nullable T... tArr) {
        if (tArr != null && tArr.length > 0) {
            return new ArrayList<>(Arrays.asList(tArr));
        }
        return new ArrayList<>(0);
    }

    public static <T> boolean b(Collection<T> collection, b<T, Boolean> bVar) {
        return e(collection, bVar) != null;
    }

    @NonNull
    public static <T, S> ArrayList<S> b(Collection<T> collection, boolean z, b<T, S> bVar) {
        if (!c((Collection) collection) && bVar != null) {
            ArrayList<S> arrayList = new ArrayList<>(collection.size());
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                S sTransform = bVar.transform(it.next());
                if (!z || sTransform != null) {
                    arrayList.add(sTransform);
                }
            }
            return arrayList;
        }
        return new ArrayList<>(0);
    }

    public static <T> int e(Collection<T> collection) {
        return a(collection, 0);
    }

    public static <T> String f(Collection<T> collection) {
        return a(collection, ", ");
    }

    public static <T> ArrayList<T> a(@Nullable T t) {
        ArrayList<T> arrayList = new ArrayList<>(1);
        arrayList.add(t);
        return arrayList;
    }

    public static <T> boolean d(Collection<T> collection) {
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    public static HashSet<String> a(@Nullable JSONArray jSONArray) {
        int length;
        if (jSONArray != null && (length = jSONArray.length()) != 0) {
            HashSet<String> hashSet = new HashSet<>(length);
            for (int i = 0; i < length; i++) {
                try {
                    hashSet.add(jSONArray.getString(i));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return hashSet;
        }
        return new HashSet<>(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c(Object obj) {
        return Boolean.TRUE;
    }

    public static <T> boolean c(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <T> boolean b(Collection<T> collection) {
        return collection != null && collection.isEmpty();
    }

    public static <T> void b(List<T> list, Comparator<T> comparator) {
        Object[] array = list.toArray();
        Arrays.sort(array, comparator);
        ListIterator<T> listIterator = list.listIterator();
        for (Object obj : array) {
            listIterator.next();
            listIterator.set(obj);
        }
    }

    public static <T> boolean a(Collection<T> collection, b<T, Boolean> bVar) {
        boolean z = false;
        if (!c((Collection) collection) && bVar != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (Boolean.TRUE.equals(bVar.transform(it.next()))) {
                    it.remove();
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
    
        if (r5.hasNext() == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008c, code lost:
    
        if (r1 >= r7) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008e, code lost:
    
        r3.add(r5.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009a, code lost:
    
        if (r6.hasNext() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        if (r1 >= r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        r3.add(r6.next());
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> List<T> a(List<T> list, List<T> list2, int i, Comparator<T> comparator) {
        int i2 = 0;
        if ((c((Collection) list) && c((Collection) list2)) || comparator == null) {
            return new ArrayList(0);
        }
        int iE = e(list);
        int iE2 = e(list2);
        if (i <= 0) {
            i = iE + iE2;
        }
        int iMin = Math.min(i, iE + iE2);
        if (c((Collection) list)) {
            return list2.subList(0, iMin);
        }
        if (c((Collection) list2)) {
            return list.subList(0, iMin);
        }
        Iterator<T> it = list.iterator();
        Iterator<T> it2 = list2.iterator();
        T next = it.next();
        T next2 = it2.next();
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (comparator.compare(next, next2) <= 0) {
                arrayList.add(next);
                i2++;
                if (i2 < iMin) {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        arrayList.add(next2);
                        break;
                    }
                } else {
                    return arrayList;
                }
            } else {
                arrayList.add(next2);
                i2++;
                if (i2 < iMin) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                    } else {
                        arrayList.add(next);
                        break;
                    }
                } else {
                    return arrayList;
                }
            }
        }
    }

    public static <T, S> HashMap<S, ArrayList<T>> a(Collection<T> collection, boolean z, b<T, S> bVar) {
        if (!c((Collection) collection) && bVar != null) {
            HashMap<S, ArrayList<T>> map = new HashMap<>();
            for (T t : collection) {
                S sTransform = bVar.transform(t);
                if (!z || sTransform != null) {
                    ArrayList<T> arrayList = map.get(sTransform);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(sTransform, arrayList);
                    }
                    arrayList.add(t);
                }
            }
            return map;
        }
        return new HashMap<>(0);
    }

    @Nullable
    public static <T> T a(@Nullable Collection<T> collection) {
        return (T) e(collection, new b() { // from class: x45
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return f.c(obj);
            }
        });
    }

    public static <T> int a(List<T> list, b<T, Boolean> bVar) {
        if (!c((Collection) list) && bVar != null) {
            ListIterator<T> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                int iNextIndex = listIterator.nextIndex();
                if (Boolean.TRUE.equals(bVar.transform(listIterator.next()))) {
                    return iNextIndex;
                }
            }
        }
        return -1;
    }

    public static <T> int a(List<T> list, Comparator<T> comparator) {
        if (c((Collection) list) || comparator == null) {
            return -1;
        }
        Iterator<T> it = list.iterator();
        T next = it.next();
        int i = 0;
        int i2 = 1;
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                i = i2;
                next = next2;
            }
            i2++;
        }
        return i;
    }

    public static <T> int a(Collection<T> collection, int i) {
        return collection == null ? i : collection.size();
    }

    public static <T> String a(Collection<T> collection, String str) {
        return a(collection, str, new b() { // from class: y45
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return String.valueOf(obj);
            }
        });
    }

    public static <T> String a(Collection<T> collection, String str, b<T, String> bVar) {
        return a(collection, str, "", "", bVar);
    }

    public static <T> String a(Collection<T> collection, String str, String str2, String str3, b<T, String> bVar) {
        StringBuilder sb = new StringBuilder();
        if (c((Collection) collection)) {
            return str2 + str3;
        }
        for (T t : collection) {
            sb.append(str);
            sb.append(bVar.transform(t));
        }
        return str2 + sb.substring(str.length()) + str3;
    }

    public static <T> void a(Collection<T> collection, int i, a<Collection<T>> aVar) {
        if (c((Collection) collection) || i <= 0 || aVar == null) {
            return;
        }
        int size = collection.size();
        com.netease.nimlib.log.b.I("processInChunks size = " + size);
        if (size <= i) {
            aVar.callback(collection);
            return;
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            if (arrayList.size() >= i) {
                aVar.callback(arrayList);
                arrayList = new ArrayList(i);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        aVar.callback(arrayList);
    }
}
