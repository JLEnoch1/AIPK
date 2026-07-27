package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5895a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof e) && ((e) obj).f5895a.equals(this.f5895a));
    }

    public void h(f fVar) {
        if (fVar == null) {
            fVar = h.f5896a;
        }
        this.f5895a.add(fVar);
    }

    public int hashCode() {
        return this.f5895a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f5895a.iterator();
    }
}
