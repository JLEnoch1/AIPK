package com.xiaomi.push;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<a> f19313a = new LinkedList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final bi f19314a = new bi();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public int f296a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Object f297a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f298a;

        a(int i, Object obj) {
            this.f296a = i;
            this.f297a = obj;
        }
    }

    public static bi a() {
        return a.f19314a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m256a() {
        if (this.f19313a.size() > 100) {
            this.f19313a.removeFirst();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m257a() {
        return this.f19313a.size();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized LinkedList<a> m258a() {
        LinkedList<a> linkedList;
        linkedList = this.f19313a;
        this.f19313a = new LinkedList<>();
        return linkedList;
    }

    public synchronized void a(Object obj) {
        this.f19313a.add(new a(0, obj));
        m256a();
    }
}
