package freemarker.template;

import defpackage.hs1;
import defpackage.rl3;
import defpackage.rz1;
import java.lang.reflect.Array;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes5.dex */
public class b extends freemarker.ext.beans.f {

    @Deprecated
    static final b E = new b();
    private static final Class<?> F;
    private static final h G;
    private boolean A;
    private boolean B;
    private boolean C;
    private final boolean D;

    class a extends d {
        a(Version version) {
            super(version);
        }
    }

    /* JADX INFO: renamed from: freemarker.template.b$b, reason: collision with other inner class name */
    class C0680b extends d {
        C0680b(Version version) {
            super(version);
        }
    }

    static {
        h hVar;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("org.python.core.PyObject");
            hs1 hs1Var = hs1.h;
            hVar = (h) hs1.class.getField("INSTANCE").get(null);
            cls = cls2;
        } catch (Throwable th) {
            if (!(th instanceof ClassNotFoundException)) {
                try {
                    rz1.j("freemarker.template.DefaultObjectWrapper").g("Failed to init Jython support, so it was disabled.", th);
                } catch (Throwable unused) {
                }
            }
            hVar = null;
        }
        F = cls;
        G = hVar;
    }

    @Deprecated
    public b() {
        this(freemarker.template.a.Q0);
    }

    protected static Version G(Version version) {
        n.a(version);
        Version versionG = freemarker.ext.beans.f.G(version);
        int iIntValue = version.intValue();
        int i = n.e;
        return (iIntValue < i || versionG.intValue() >= i) ? versionG : freemarker.template.a.I0;
    }

    @Override // freemarker.ext.beans.f
    protected String K() {
        int iIndexOf;
        String strK = super.K();
        if (strK.startsWith("simpleMapWrapper") && (iIndexOf = strK.indexOf(44)) != -1) {
            strK = strK.substring(iIndexOf + 1).trim();
        }
        return "useAdaptersForContainers=" + this.A + ", forceLegacyNonListCollections=" + this.B + ", iterableSupport=" + this.C + strK;
    }

    protected Object Q(Object obj) {
        int length = Array.getLength(obj);
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(Array.get(obj, i));
        }
        return arrayList;
    }

    public boolean R() {
        return this.B;
    }

    public boolean S() {
        return this.A;
    }

    protected l T(Object obj) throws TemplateModelException {
        if (obj instanceof Node) {
            return U(obj);
        }
        h hVar = G;
        return (hVar == null || !F.isInstance(obj)) ? super.b(obj) : hVar.b(obj);
    }

    public l U(Object obj) {
        return freemarker.ext.dom.h.n((Node) obj);
    }

    @Override // freemarker.ext.beans.f, freemarker.template.h
    public l b(Object obj) throws TemplateModelException {
        if (obj == null) {
            return super.b(null);
        }
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj instanceof String) {
            return new SimpleScalar((String) obj);
        }
        if (obj instanceof Number) {
            return new SimpleNumber((Number) obj);
        }
        if (obj instanceof Date) {
            return obj instanceof java.sql.Date ? new rl3((java.sql.Date) obj) : obj instanceof Time ? new rl3((Time) obj) : obj instanceof Timestamp ? new rl3((Timestamp) obj) : new rl3((Date) obj, o());
        }
        if (obj.getClass().isArray()) {
            if (this.A) {
                return DefaultArrayAdapter.adapt(obj, this);
            }
            obj = Q(obj);
        }
        return obj instanceof Collection ? this.A ? obj instanceof List ? DefaultListAdapter.adapt((List) obj, this) : this.B ? new SimpleSequence((Collection) obj, this) : DefaultNonListCollectionAdapter.adapt((Collection) obj, this) : new SimpleSequence((Collection) obj, this) : obj instanceof Map ? this.A ? DefaultMapAdapter.adapt((Map) obj, this) : new SimpleHash((Map) obj, this) : obj instanceof Boolean ? obj.equals(Boolean.TRUE) ? j.l0 : j.j0 : obj instanceof Iterator ? this.A ? DefaultIteratorAdapter.adapt((Iterator) obj, this) : new SimpleCollection((Iterator) obj, this) : (this.D && (obj instanceof Enumeration)) ? DefaultEnumerationAdapter.adapt((Enumeration) obj, this) : (this.C && (obj instanceof Iterable)) ? DefaultIterableAdapter.adapt((Iterable) obj, this) : T(obj);
    }

    public b(Version version) {
        this((d) new a(version), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected b(freemarker.ext.beans.g gVar, boolean z) {
        super(gVar, z, false);
        boolean z2 = false;
        d c0680b = gVar instanceof d ? (d) gVar : new C0680b(gVar.d());
        boolean zP = c0680b.p();
        this.A = zP;
        if (zP && r().intValue() >= n.i) {
            z2 = true;
        }
        this.D = z2;
        this.B = c0680b.n();
        this.C = c0680b.o();
        k(z);
    }

    protected b(d dVar, boolean z) {
        this((freemarker.ext.beans.g) dVar, z);
    }
}
