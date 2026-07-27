package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ic implements iq<ic, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hq> f784a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f783a = new jg("XmPushActionCustomConfig");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19627a = new iy("", com.umeng.analytics.pro.ei.m, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ic icVar) {
        int iA;
        if (!getClass().equals(icVar.getClass())) {
            return getClass().getName().compareTo(icVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m598a()).compareTo(Boolean.valueOf(icVar.m598a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m598a() || (iA = ir.a(this.f784a, icVar.f784a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<hq> a() {
        return this.f784a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m597a() throws jc {
        if (this.f784a != null) {
            return;
        }
        throw new jc("Required field 'customConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m597a();
                return;
            }
            if (iyVarMo658a.f953a == 1 && b2 == 15) {
                iz izVarMo659a = jbVar.mo659a();
                this.f784a = new ArrayList(izVarMo659a.f954a);
                for (int i = 0; i < izVarMo659a.f954a; i++) {
                    hq hqVar = new hq();
                    hqVar.a(jbVar);
                    this.f784a.add(hqVar);
                }
                jbVar.i();
            } else {
                je.a(jbVar, b2);
            }
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m598a() {
        return this.f784a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m599a(ic icVar) {
        if (icVar == null) {
            return false;
        }
        boolean zM598a = m598a();
        boolean zM598a2 = icVar.m598a();
        if (zM598a || zM598a2) {
            return zM598a && zM598a2 && this.f784a.equals(icVar.f784a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m597a();
        jbVar.a(f783a);
        if (this.f784a != null) {
            jbVar.a(f19627a);
            jbVar.a(new iz((byte) 12, this.f784a.size()));
            Iterator<hq> it = this.f784a.iterator();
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
        if (obj != null && (obj instanceof ic)) {
            return m599a((ic) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<hq> list = this.f784a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
