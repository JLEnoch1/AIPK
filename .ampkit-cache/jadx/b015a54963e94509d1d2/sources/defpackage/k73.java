package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class k73 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f23260a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f23261b = new HashMap();

    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f23262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f23263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j73<T, R> f23264c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, j73<T, R> j73Var) {
            this.f23262a = cls;
            this.f23263b = cls2;
            this.f23264c = j73Var;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f23262a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f23263b);
        }
    }

    @NonNull
    private synchronized List<a<?, ?>> c(@NonNull String str) {
        List<a<?, ?>> arrayList;
        if (!this.f23260a.contains(str)) {
            this.f23260a.add(str);
        }
        arrayList = this.f23261b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f23261b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> void a(@NonNull String str, @NonNull j73<T, R> j73Var, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, j73Var));
    }

    @NonNull
    public synchronized <T, R> List<j73<T, R>> b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f23260a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f23261b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f23264c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f23260a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f23261b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f23263b)) {
                        arrayList.add(aVar.f23263b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f23260a);
        this.f23260a.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f23260a.add(it.next());
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f23260a.add(str);
            }
        }
    }
}
