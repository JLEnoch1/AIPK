package com.netease.nimlib.o;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e<T>.a f15868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e<T>.a f15869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15870c = 0;
    private final int d;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        T f15871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<T>.a f15872b;

        private a() {
        }
    }

    public e(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("capacity invalid");
        }
        this.d = i;
    }

    private void b(T t) {
        int i = this.f15870c;
        if (i == 0) {
            e<T>.a aVar = new a();
            this.f15868a = aVar;
            aVar.f15871a = t;
            this.f15869b = aVar;
            this.f15870c++;
            return;
        }
        if (i > 0) {
            e<T>.a aVar2 = new a();
            aVar2.f15871a = t;
            this.f15869b.f15872b = aVar2;
            this.f15869b = aVar2;
            this.f15870c++;
        }
    }

    public void a(T t) {
        if (c() != this.d) {
            b(t);
        } else {
            a();
            b(t);
        }
    }

    public int c() {
        return this.f15870c;
    }

    public List<T> d() {
        ArrayList arrayList = new ArrayList(c());
        for (e<T>.a aVar = this.f15868a; aVar != null; aVar = aVar.f15872b) {
            arrayList.add(aVar.f15871a);
        }
        return arrayList;
    }

    public T a() {
        int i = this.f15870c;
        if (i != 0) {
            e<T>.a aVar = this.f15868a;
            this.f15868a = aVar.f15872b;
            this.f15870c = i - 1;
            return aVar.f15871a;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void b() {
        while (c() != 0) {
            a();
        }
    }
}
