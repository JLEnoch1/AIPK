package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class hi implements iq<hi, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hj> f621a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f620a = new jg("ClientUploadData");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19570a = new iy("", com.umeng.analytics.pro.ei.m, 1);

    public int a() {
        List<hj> list = this.f621a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hi hiVar) {
        int iA;
        if (!getClass().equals(hiVar.getClass())) {
            return getClass().getName().compareTo(hiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m511a()).compareTo(Boolean.valueOf(hiVar.m511a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m511a() || (iA = ir.a(this.f621a, hiVar.f621a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m510a() throws jc {
        if (this.f621a != null) {
            return;
        }
        throw new jc("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }

    public void a(hj hjVar) {
        if (this.f621a == null) {
            this.f621a = new ArrayList();
        }
        this.f621a.add(hjVar);
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m510a();
                return;
            }
            if (iyVarMo658a.f953a == 1 && b2 == 15) {
                iz izVarMo659a = jbVar.mo659a();
                this.f621a = new ArrayList(izVarMo659a.f954a);
                for (int i = 0; i < izVarMo659a.f954a; i++) {
                    hj hjVar = new hj();
                    hjVar.a(jbVar);
                    this.f621a.add(hjVar);
                }
                jbVar.i();
            } else {
                je.a(jbVar, b2);
            }
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m511a() {
        return this.f621a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m512a(hi hiVar) {
        if (hiVar == null) {
            return false;
        }
        boolean zM511a = m511a();
        boolean zM511a2 = hiVar.m511a();
        if (zM511a || zM511a2) {
            return zM511a && zM511a2 && this.f621a.equals(hiVar.f621a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m510a();
        jbVar.a(f620a);
        if (this.f621a != null) {
            jbVar.a(f19570a);
            jbVar.a(new iz((byte) 12, this.f621a.size()));
            Iterator<hj> it = this.f621a.iterator();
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
        if (obj != null && (obj instanceof hi)) {
            return m512a((hi) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<hj> list = this.f621a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
