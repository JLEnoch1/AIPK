package defpackage;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class y40<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28281a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    private final Map<E, Integer> f28282b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    private Set<E> f28283c = Collections.emptySet();

    @GuardedBy("lock")
    private List<E> d = Collections.emptyList();

    public void a(E e) {
        synchronized (this.f28281a) {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.add(e);
            this.d = Collections.unmodifiableList(arrayList);
            Integer num = this.f28282b.get(e);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f28283c);
                hashSet.add(e);
                this.f28283c = Collections.unmodifiableSet(hashSet);
            }
            this.f28282b.put(e, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        }
    }

    public void c(E e) {
        synchronized (this.f28281a) {
            Integer num = this.f28282b.get(e);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(e);
            this.d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f28282b.remove(e);
                HashSet hashSet = new HashSet(this.f28283c);
                hashSet.remove(e);
                this.f28283c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f28282b.put(e, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public int count(E e) {
        int iIntValue;
        synchronized (this.f28281a) {
            iIntValue = this.f28282b.containsKey(e) ? this.f28282b.get(e).intValue() : 0;
        }
        return iIntValue;
    }

    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.f28281a) {
            set = this.f28283c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f28281a) {
            it = this.d.iterator();
        }
        return it;
    }
}
