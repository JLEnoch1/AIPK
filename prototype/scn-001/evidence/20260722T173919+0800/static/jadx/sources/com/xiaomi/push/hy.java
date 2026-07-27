package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class hy implements iq<hy, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hn> f746a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f745a = new jg("XmPushActionCollectData");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19614a = new iy("", com.umeng.analytics.pro.ei.m, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hy hyVar) {
        int iA;
        if (!getClass().equals(hyVar.getClass())) {
            return getClass().getName().compareTo(hyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m567a()).compareTo(Boolean.valueOf(hyVar.m567a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m567a() || (iA = ir.a(this.f746a, hyVar.f746a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hy a(List<hn> list) {
        this.f746a = list;
        return this;
    }

    public void a() throws jc {
        if (this.f746a != null) {
            return;
        }
        throw new jc("Required field 'dataCollectionItems' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                a();
                return;
            }
            if (iyVarMo658a.f953a == 1 && b2 == 15) {
                iz izVarMo659a = jbVar.mo659a();
                this.f746a = new ArrayList(izVarMo659a.f954a);
                for (int i = 0; i < izVarMo659a.f954a; i++) {
                    hn hnVar = new hn();
                    hnVar.a(jbVar);
                    this.f746a.add(hnVar);
                }
                jbVar.i();
            } else {
                je.a(jbVar, b2);
            }
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m567a() {
        return this.f746a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m568a(hy hyVar) {
        if (hyVar == null) {
            return false;
        }
        boolean zM567a = m567a();
        boolean zM567a2 = hyVar.m567a();
        if (zM567a || zM567a2) {
            return zM567a && zM567a2 && this.f746a.equals(hyVar.f746a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        a();
        jbVar.a(f745a);
        if (this.f746a != null) {
            jbVar.a(f19614a);
            jbVar.a(new iz((byte) 12, this.f746a.size()));
            Iterator<hn> it = this.f746a.iterator();
            while (it.hasNext()) {
                it.next().b(jbVar);
            }
            jbVar.e();
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hy)) {
            return m568a((hy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<hn> list = this.f746a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
