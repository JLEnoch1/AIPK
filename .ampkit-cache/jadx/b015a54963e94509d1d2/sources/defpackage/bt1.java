package defpackage;

import androidx.webkit.ProxyConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes5.dex */
public final class bt1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2251c = new a(null);
    public static final bt1 d = new bt1(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KVariance f2252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final at1 f2253b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2254a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2254a = iArr;
        }
    }

    public bt1(KVariance kVariance, at1 at1Var) {
        String str;
        this.f2252a = kVariance;
        this.f2253b = at1Var;
        if ((kVariance == null) == (at1Var == null)) {
            return;
        }
        if (kVariance == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVariance + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final KVariance a() {
        return this.f2252a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt1)) {
            return false;
        }
        bt1 bt1Var = (bt1) obj;
        return this.f2252a == bt1Var.f2252a && pn1.a(this.f2253b, bt1Var.f2253b);
    }

    public final at1 getType() {
        return this.f2253b;
    }

    public int hashCode() {
        KVariance kVariance = this.f2252a;
        int iHashCode = (kVariance == null ? 0 : kVariance.hashCode()) * 31;
        at1 at1Var = this.f2253b;
        return iHashCode + (at1Var != null ? at1Var.hashCode() : 0);
    }

    public String toString() {
        KVariance kVariance = this.f2252a;
        int i = kVariance == null ? -1 : b.f2254a[kVariance.ordinal()];
        if (i == -1) {
            return ProxyConfig.MATCH_ALL_SCHEMES;
        }
        if (i == 1) {
            return String.valueOf(this.f2253b);
        }
        if (i == 2) {
            return "in " + this.f2253b;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + this.f2253b;
    }
}
