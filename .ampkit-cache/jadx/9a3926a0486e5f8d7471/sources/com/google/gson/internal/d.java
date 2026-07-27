package com.google.gson.internal;

import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements q, Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f5918g = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5922d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f5919a = -1.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5920b = 136;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5921c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f5923e = Collections.emptyList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f5924f = Collections.emptyList();

    class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f5925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f5927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.gson.d f5928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p3.a f5929e;

        a(boolean z5, boolean z6, com.google.gson.d dVar, p3.a aVar) {
            this.f5926b = z5;
            this.f5927c = z6;
            this.f5928d = dVar;
            this.f5929e = aVar;
        }

        private p e() {
            p pVar = this.f5925a;
            if (pVar != null) {
                return pVar;
            }
            p pVarM = this.f5928d.m(d.this, this.f5929e);
            this.f5925a = pVarM;
            return pVarM;
        }

        @Override // com.google.gson.p
        public Object b(JsonReader jsonReader) throws IOException {
            if (!this.f5926b) {
                return e().b(jsonReader);
            }
            jsonReader.skipValue();
            return null;
        }

        @Override // com.google.gson.p
        public void d(JsonWriter jsonWriter, Object obj) throws IOException {
            if (this.f5927c) {
                jsonWriter.nullValue();
            } else {
                e().d(jsonWriter, obj);
            }
        }
    }

    private boolean d(Class cls) {
        if (this.f5919a == -1.0d || l((k3.d) cls.getAnnotation(k3.d.class), (k3.e) cls.getAnnotation(k3.e.class))) {
            return (!this.f5921c && h(cls)) || g(cls);
        }
        return true;
    }

    private boolean e(Class cls, boolean z5) {
        Iterator it = (z5 ? this.f5923e : this.f5924f).iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.a.a(it.next());
        throw null;
    }

    private boolean g(Class cls) {
        return (Enum.class.isAssignableFrom(cls) || i(cls) || (!cls.isAnonymousClass() && !cls.isLocalClass())) ? false : true;
    }

    private boolean h(Class cls) {
        return cls.isMemberClass() && !i(cls);
    }

    private boolean i(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean j(k3.d dVar) {
        return dVar == null || dVar.value() <= this.f5919a;
    }

    private boolean k(k3.e eVar) {
        return eVar == null || eVar.value() > this.f5919a;
    }

    private boolean l(k3.d dVar, k3.e eVar) {
        return j(dVar) && k(eVar);
    }

    @Override // com.google.gson.q
    public p a(com.google.gson.d dVar, p3.a aVar) {
        Class clsC = aVar.c();
        boolean zD = d(clsC);
        boolean z5 = zD || e(clsC, true);
        boolean z6 = zD || e(clsC, false);
        if (z5 || z6) {
            return new a(z6, z5, dVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public boolean c(Class cls, boolean z5) {
        return d(cls) || e(cls, z5);
    }

    public boolean f(Field field, boolean z5) {
        k3.a aVar;
        if ((this.f5920b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f5919a != -1.0d && !l((k3.d) field.getAnnotation(k3.d.class), (k3.e) field.getAnnotation(k3.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f5922d && ((aVar = (k3.a) field.getAnnotation(k3.a.class)) == null || (!z5 ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.f5921c && h(field.getType())) || g(field.getType())) {
            return true;
        }
        List list = z5 ? this.f5923e : this.f5924f;
        if (list.isEmpty()) {
            return false;
        }
        new com.google.gson.a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.a.a(it.next());
        throw null;
    }
}
