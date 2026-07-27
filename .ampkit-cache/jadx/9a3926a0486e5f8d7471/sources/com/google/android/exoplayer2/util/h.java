package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4748a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4749b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f4750c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f4751d = Collections.emptyList();

    public void a(Object obj) {
        synchronized (this.f4748a) {
            ArrayList arrayList = new ArrayList(this.f4751d);
            arrayList.add(obj);
            this.f4751d = Collections.unmodifiableList(arrayList);
            Integer num = (Integer) this.f4749b.get(obj);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f4750c);
                hashSet.add(obj);
                this.f4750c = Collections.unmodifiableSet(hashSet);
            }
            this.f4749b.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        }
    }

    public void b(Object obj) {
        synchronized (this.f4748a) {
            Integer num = (Integer) this.f4749b.get(obj);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f4751d);
            arrayList.remove(obj);
            this.f4751d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f4749b.remove(obj);
                HashSet hashSet = new HashSet(this.f4750c);
                hashSet.remove(obj);
                this.f4750c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f4749b.put(obj, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public Set elementSet() {
        Set set;
        synchronized (this.f4748a) {
            set = this.f4750c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f4748a) {
            it = this.f4751d.iterator();
        }
        return it;
    }
}
