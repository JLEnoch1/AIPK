package com.netease.nimlib.n.d;

import com.netease.nimlib.n.d.a.a.b;
import com.netease.nimlib.n.d.a.a.c;
import com.netease.nimlib.n.d.a.a.d;
import com.netease.nimlib.n.d.a.a.e;
import com.netease.nimlib.n.d.a.a.f;
import com.netease.nimlib.n.d.a.a.g;
import com.netease.nimlib.n.d.a.a.h;
import com.netease.nimlib.n.e.i;
import com.netease.nimlib.n.e.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15581a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.netease.nimlib.n.d.a.a.a> f15582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f15583c;
    private final List<c> d;
    private final List<d> e;
    private final List<e> f;
    private final List<f> g;
    private final List<g> h;
    private final List<h> i;

    /* JADX INFO: renamed from: com.netease.nimlib.n.d.a$a, reason: collision with other inner class name */
    private static class C0561a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f15584a = new a();
    }

    public static a a() {
        return C0561a.f15584a;
    }

    private boolean b(Map<String, Object> map) {
        Iterator<b> it = this.f15583c.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private boolean c(Map<String, Object> map) {
        Iterator<c> it = this.d.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private boolean d(Map<String, Object> map) {
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private boolean e(Map<String, Object> map) {
        Iterator<e> it = this.f.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private boolean f(Map<String, Object> map) {
        Iterator<f> it = this.g.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private boolean g(Map<String, Object> map) {
        Iterator<g> it = this.h.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private boolean h(Map<String, Object> map) {
        Iterator<h> it = this.i.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }

    private a() {
        this.f15582b = new ArrayList();
        this.f15583c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        arrayList.add(new com.netease.nimlib.n.d.a.a());
        arrayList.add(new com.netease.nimlib.n.d.a.b());
        arrayList.add(new com.netease.nimlib.n.d.a.c());
        arrayList2.add(new com.netease.nimlib.n.d.a.d());
    }

    public static void a(boolean z) {
        f15581a = z;
    }

    public boolean a(com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a> bVar) {
        if (!f15581a) {
            return false;
        }
        if (bVar instanceof com.netease.nimlib.n.e.a) {
            return a((com.netease.nimlib.n.e.a) bVar);
        }
        if (bVar instanceof com.netease.nimlib.n.e.b) {
            return a((com.netease.nimlib.n.e.b) bVar);
        }
        if (bVar instanceof com.netease.nimlib.n.e.d) {
            return a((com.netease.nimlib.n.e.d) bVar);
        }
        if (bVar instanceof com.netease.nimlib.n.e.e) {
            return a((com.netease.nimlib.n.e.e) bVar);
        }
        if (bVar instanceof com.netease.nimlib.n.e.f) {
            return a((com.netease.nimlib.n.e.f) bVar);
        }
        if (bVar instanceof com.netease.nimlib.n.e.g) {
            return a((com.netease.nimlib.n.e.g) bVar);
        }
        if (bVar instanceof i) {
            return a((i) bVar);
        }
        if (bVar instanceof j) {
            return a((j) bVar);
        }
        return false;
    }

    public boolean a(String str, Map<String, Object> map) {
        if (!f15581a || str == null || map == null) {
            return false;
        }
        switch (str) {
        }
        return false;
    }

    private boolean a(com.netease.nimlib.n.e.a aVar) {
        Iterator<com.netease.nimlib.n.d.a.a.a> it = this.f15582b.iterator();
        while (it.hasNext()) {
            if (it.next().a(aVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(com.netease.nimlib.n.e.b bVar) {
        Iterator<b> it = this.f15583c.iterator();
        while (it.hasNext()) {
            if (it.next().a(bVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(com.netease.nimlib.n.e.d dVar) {
        Iterator<c> it = this.d.iterator();
        while (it.hasNext()) {
            if (it.next().a(dVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(com.netease.nimlib.n.e.e eVar) {
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().a(eVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(com.netease.nimlib.n.e.f fVar) {
        Iterator<e> it = this.f.iterator();
        while (it.hasNext()) {
            if (it.next().a(fVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(com.netease.nimlib.n.e.g gVar) {
        Iterator<f> it = this.g.iterator();
        while (it.hasNext()) {
            if (it.next().a(gVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(i iVar) {
        Iterator<g> it = this.h.iterator();
        while (it.hasNext()) {
            if (it.next().a(iVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(j jVar) {
        Iterator<h> it = this.i.iterator();
        while (it.hasNext()) {
            if (it.next().a(jVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(Map<String, Object> map) {
        Iterator<com.netease.nimlib.n.d.a.a.a> it = this.f15582b.iterator();
        while (it.hasNext()) {
            if (it.next().a(map)) {
                return true;
            }
        }
        return false;
    }
}
