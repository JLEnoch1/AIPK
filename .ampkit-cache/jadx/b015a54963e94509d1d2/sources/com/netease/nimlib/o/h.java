package com.netease.nimlib.o;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class h<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedList<E> f15875b;

    public h() {
        this.f15875b = new LinkedList<>();
        this.f15874a = 100;
    }

    public boolean a(E e) {
        if (this.f15875b.size() >= this.f15874a) {
            this.f15875b.removeFirst();
        }
        return this.f15875b.add(e);
    }

    public boolean b(E e) {
        return this.f15875b.contains(e);
    }

    public h(int i) {
        this.f15875b = new LinkedList<>();
        if (i <= 0) {
            this.f15874a = 100;
        } else {
            this.f15874a = i;
        }
    }
}
