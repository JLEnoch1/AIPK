package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.map.e.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class e<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<T> f4917c;
    private List<e<T>> d;

    static abstract class a {
        a() {
        }

        abstract Point getPoint();
    }

    public e(c cVar) {
        this(cVar, 0);
    }

    public void a(T t) {
        Point point = t.getPoint();
        if (this.f4915a.a(point.x, point.y)) {
            a(point.x, point.y, t);
        }
    }

    private e(double d, double d2, double d3, double d4, int i) {
        this(new c(d, d2, d3, d4), i);
    }

    private e(c cVar, int i) {
        this.d = null;
        this.f4915a = cVar;
        this.f4916b = i;
    }

    private void a(double d, double d2, T t) {
        List<e<T>> list = this.d;
        if (list != null) {
            c cVar = this.f4915a;
            if (d2 < cVar.f) {
                if (d < cVar.e) {
                    list.get(0).a(d, d2, t);
                    return;
                } else {
                    list.get(1).a(d, d2, t);
                    return;
                }
            }
            if (d < cVar.e) {
                list.get(2).a(d, d2, t);
                return;
            } else {
                list.get(3).a(d, d2, t);
                return;
            }
        }
        if (this.f4917c == null) {
            this.f4917c = new ArrayList();
        }
        this.f4917c.add(t);
        if (this.f4917c.size() <= 40 || this.f4916b >= 40) {
            return;
        }
        a();
    }

    private void a() {
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        c cVar = this.f4915a;
        arrayList.add(new e(cVar.f4912a, cVar.e, cVar.f4913b, cVar.f, this.f4916b + 1));
        List<e<T>> list = this.d;
        c cVar2 = this.f4915a;
        list.add(new e<>(cVar2.e, cVar2.f4914c, cVar2.f4913b, cVar2.f, this.f4916b + 1));
        List<e<T>> list2 = this.d;
        c cVar3 = this.f4915a;
        list2.add(new e<>(cVar3.f4912a, cVar3.e, cVar3.f, cVar3.d, this.f4916b + 1));
        List<e<T>> list3 = this.d;
        c cVar4 = this.f4915a;
        list3.add(new e<>(cVar4.e, cVar4.f4914c, cVar4.f, cVar4.d, this.f4916b + 1));
        List<T> list4 = this.f4917c;
        this.f4917c = null;
        Iterator<T> it = list4.iterator();
        while (it.hasNext()) {
            a(r7.getPoint().x, r7.getPoint().y, it.next());
        }
    }
}
