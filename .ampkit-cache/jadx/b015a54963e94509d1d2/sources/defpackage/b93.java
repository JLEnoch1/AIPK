package defpackage;

import freemarker.core.Configurable;
import freemarker.core.Environment;
import freemarker.template.SimpleCollection;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.utility.UndeclaredThrowableException;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class b93 extends a93 implements o90 {
    private static final fs e = new an3(new IdentityHashMap());
    private static final Object f = new Object();
    private static long g = 1;
    private static Set h = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2037c;
    private final long d;

    private static class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final List f2038b = Arrays.asList("arithmetic_engine", "boolean_format", "classic_compatible", "locale", "number_format", "object_wrapper", "template_exception_handler");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Configurable f2039a;

        b(Configurable configurable) {
            super();
            this.f2039a = configurable;
        }

        @Override // defpackage.ut3
        public l get(String str) throws TemplateModelException {
            String strD0 = this.f2039a.d0(str);
            if (strD0 == null) {
                return null;
            }
            return new SimpleScalar(strD0);
        }
    }

    private static class c extends b {
        private static final List d = e.b(b.f2038b, Collections.singleton("sharedVariables"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private l f2040c;

        class a extends e {
            a() {
                super();
            }

            @Override // b93.e
            Collection d() {
                return ((freemarker.template.a) c.this.f2039a).s2();
            }

            @Override // defpackage.ut3
            public l get(String str) {
                return ((freemarker.template.a) c.this.f2039a).r2(str);
            }
        }

        c(freemarker.template.a aVar) {
            super(aVar);
            this.f2040c = new a();
        }

        @Override // b93.e
        Collection d() {
            return d;
        }

        @Override // b93.b, defpackage.ut3
        public l get(String str) throws TemplateModelException {
            return "sharedVariables".equals(str) ? this.f2040c : super.get(str);
        }
    }

    private static class d extends b {
        private static final List d = e.b(b.f2038b, Arrays.asList("currentNamespace", "dataModel", "globalNamespace", "knownVariables", "mainNamespace", "template"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private l f2042c;

        class a extends e {
            a() {
                super();
            }

            @Override // b93.e
            Collection d() {
                try {
                    return ((Environment) d.this.f2039a).y2();
                } catch (TemplateModelException e) {
                    throw new UndeclaredThrowableException(e);
                }
            }

            @Override // defpackage.ut3
            public l get(String str) throws TemplateModelException {
                return ((Environment) d.this.f2039a).h3(str);
            }
        }

        d(Environment environment) {
            super(environment);
            this.f2042c = new a();
        }

        @Override // b93.e
        Collection d() {
            return d;
        }

        @Override // b93.b, defpackage.ut3
        public l get(String str) throws TemplateModelException {
            if ("currentNamespace".equals(str)) {
                return ((Environment) this.f2039a).h2();
            }
            if ("dataModel".equals(str)) {
                return ((Environment) this.f2039a).m2();
            }
            if ("globalNamespace".equals(str)) {
                return ((Environment) this.f2039a).r2();
            }
            if ("knownVariables".equals(str)) {
                return this.f2042c;
            }
            if ("mainNamespace".equals(str)) {
                return ((Environment) this.f2039a).D2();
            }
            if (!"template".equals(str)) {
                return super.get(str);
            }
            try {
                return (l) b93.b(((Environment) this.f2039a).M2());
            } catch (RemoteException e) {
                throw new TemplateModelException((Exception) e);
            }
        }
    }

    private static abstract class e implements vt3 {
        private e() {
        }

        static List b(Collection collection, Collection collection2) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.addAll(collection2);
            Collections.sort(arrayList);
            return arrayList;
        }

        abstract Collection d();

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // defpackage.vt3
        public jt3 keys() {
            return new SimpleCollection(d());
        }

        @Override // defpackage.vt3
        public int size() {
            return d().size();
        }

        @Override // defpackage.vt3
        public jt3 values() throws TemplateModelException {
            Collection collectionD = d();
            ArrayList arrayList = new ArrayList(collectionD.size());
            Iterator it = collectionD.iterator();
            while (it.hasNext()) {
                arrayList.add(get((String) it.next()));
            }
            return new SimpleCollection((Collection) arrayList);
        }
    }

    private static class f extends b {
        private static final List d = e.b(b.f2038b, Arrays.asList("configuration", "name"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SimpleScalar f2044c;

        f(Template template) {
            super(template);
            this.f2044c = new SimpleScalar(template.W1());
        }

        @Override // b93.e
        Collection d() {
            return d;
        }

        @Override // b93.b, defpackage.ut3
        public l get(String str) throws TemplateModelException {
            if (!"configuration".equals(str)) {
                return "name".equals(str) ? this.f2044c : super.get(str);
            }
            try {
                return (l) b93.b(((Template) this.f2039a).R1());
            } catch (RemoteException e) {
                throw new TemplateModelException((Exception) e);
            }
        }
    }

    private b93(Environment environment) throws RemoteException {
        super(new d(environment), 2048);
        this.f2037c = false;
        synchronized (f) {
            long j = g;
            g = 1 + j;
            this.d = j;
        }
    }

    static synchronized Object b(Object obj) throws RemoteException {
        Object cVar;
        fs fsVar = e;
        cVar = fsVar.get(obj);
        if (cVar == null) {
            if (obj instanceof l) {
                cVar = new a93((l) obj, obj instanceof c ? 8192 : obj instanceof f ? 4096 : 0);
            } else if (obj instanceof Environment) {
                cVar = new b93((Environment) obj);
            } else if (obj instanceof Template) {
                cVar = new f((Template) obj);
            } else if (obj instanceof freemarker.template.a) {
                cVar = new c((freemarker.template.a) obj);
            }
        }
        if (cVar != null) {
            fsVar.put(obj, cVar);
        }
        if (cVar instanceof Remote) {
            h.add(cVar);
        }
        return cVar;
    }

    boolean c() {
        return this.f2037c;
    }
}
