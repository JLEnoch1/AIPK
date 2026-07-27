package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class id implements iq<id, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<ho> f786a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f785a = new jg("XmPushActionNormalConfig");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19628a = new iy("", com.umeng.analytics.pro.ei.m, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(id idVar) {
        int iA;
        if (!getClass().equals(idVar.getClass())) {
            return getClass().getName().compareTo(idVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m601a()).compareTo(Boolean.valueOf(idVar.m601a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m601a() || (iA = ir.a(this.f786a, idVar.f786a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<ho> a() {
        return this.f786a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m600a() throws jc {
        if (this.f786a != null) {
            return;
        }
        throw new jc("Required field 'normalConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m600a();
                return;
            }
            if (iyVarMo658a.f953a == 1 && b2 == 15) {
                iz izVarMo659a = jbVar.mo659a();
                this.f786a = new ArrayList(izVarMo659a.f954a);
                for (int i = 0; i < izVarMo659a.f954a; i++) {
                    ho hoVar = new ho();
                    hoVar.a(jbVar);
                    this.f786a.add(hoVar);
                }
                jbVar.i();
            } else {
                je.a(jbVar, b2);
            }
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m601a() {
        return this.f786a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m602a(id idVar) {
        if (idVar == null) {
            return false;
        }
        boolean zM601a = m601a();
        boolean zM601a2 = idVar.m601a();
        if (zM601a || zM601a2) {
            return zM601a && zM601a2 && this.f786a.equals(idVar.f786a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m600a();
        jbVar.a(f785a);
        if (this.f786a != null) {
            jbVar.a(f19628a);
            jbVar.a(new iz((byte) 12, this.f786a.size()));
            Iterator<ho> it = this.f786a.iterator();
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
        if (obj != null && (obj instanceof id)) {
            return m602a((id) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<ho> list = this.f786a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
