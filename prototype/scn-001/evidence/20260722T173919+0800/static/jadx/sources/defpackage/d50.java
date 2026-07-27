package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class d50 extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f20025b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20026a;

    public static final class a implements CoroutineContext.b<d50> {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public final String J() {
        return this.f20026a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d50) && pn1.a(this.f20026a, ((d50) obj).f20026a);
    }

    public int hashCode() {
        return this.f20026a.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f20026a + ')';
    }
}
