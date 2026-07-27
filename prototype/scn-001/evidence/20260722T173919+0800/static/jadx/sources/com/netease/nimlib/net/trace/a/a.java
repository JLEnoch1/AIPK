package com.netease.nimlib.net.trace.a;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class a<E> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f15827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<E> f15828b;

    private a(int i) {
        b.a(i >= 0, "maxSize (%s) must >= 0", i);
        this.f15828b = new ArrayDeque<>(i);
        this.f15827a = i;
    }

    public static <E> a<E> a(int i) {
        return new a<>(i);
    }

    protected Queue<E> b() {
        return this.f15828b;
    }

    public int c() {
        return b().size();
    }

    public E d() {
        return this.f15828b.peek();
    }

    public Iterator<E> e() {
        return this.f15828b.iterator();
    }

    public int a() {
        return this.f15827a - c();
    }

    public boolean b(Object obj) {
        return b().remove(b.a(obj));
    }

    public boolean a(E e) {
        b.a(e);
        if (this.f15827a == 0) {
            return true;
        }
        if (c() == this.f15827a) {
            this.f15828b.remove();
        }
        this.f15828b.add(e);
        return true;
    }
}
