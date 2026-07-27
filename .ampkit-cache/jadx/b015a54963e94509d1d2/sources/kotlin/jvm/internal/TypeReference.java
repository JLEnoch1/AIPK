package kotlin.jvm.internal;

import androidx.webkit.ProxyConfig;
import defpackage.at1;
import defpackage.bt1;
import defpackage.ce0;
import defpackage.e31;
import defpackage.ks1;
import defpackage.ls1;
import defpackage.pn1;
import defpackage.zr1;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes5.dex */
public final class TypeReference implements at1 {
    public static final a e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ls1 f23477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<bt1> f23478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final at1 f23479c;
    private final int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23480a;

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
            f23480a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b(bt1 bt1Var) {
        String strValueOf;
        if (bt1Var.a() == null) {
            return ProxyConfig.MATCH_ALL_SCHEMES;
        }
        at1 type = bt1Var.getType();
        TypeReference typeReference = type instanceof TypeReference ? (TypeReference) type : null;
        if (typeReference == null || (strValueOf = typeReference.c(true)) == null) {
            strValueOf = String.valueOf(bt1Var.getType());
        }
        int i = b.f23480a[bt1Var.a().ordinal()];
        if (i == 1) {
            return strValueOf;
        }
        if (i == 2) {
            return "in " + strValueOf;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + strValueOf;
    }

    private final String c(boolean z) {
        String name;
        ls1 ls1VarG = g();
        ks1 ks1Var = ls1VarG instanceof ks1 ? (ks1) ls1VarG : null;
        Class<?> clsA = ks1Var != null ? zr1.a(ks1Var) : null;
        if (clsA == null) {
            name = g().toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsA.isArray()) {
            name = e(clsA);
        } else if (z && clsA.isPrimitive()) {
            ls1 ls1VarG2 = g();
            pn1.d(ls1VarG2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = zr1.b((ks1) ls1VarG2).getName();
        } else {
            name = clsA.getName();
        }
        String str = name + (d().isEmpty() ? "" : CollectionsKt___CollectionsKt.U(d(), ", ", "<", ">", 0, null, new e31<bt1, CharSequence>() { // from class: kotlin.jvm.internal.TypeReference$asString$args$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final CharSequence invoke(bt1 bt1Var) {
                pn1.f(bt1Var, "it");
                return this.this$0.b(bt1Var);
            }
        }, 24, null)) + (h() ? "?" : "");
        at1 at1Var = this.f23479c;
        if (!(at1Var instanceof TypeReference)) {
            return str;
        }
        String strC = ((TypeReference) at1Var).c(true);
        if (pn1.a(strC, str)) {
            return str;
        }
        if (pn1.a(strC, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strC + ')';
    }

    private final String e(Class<?> cls) {
        return pn1.a(cls, boolean[].class) ? "kotlin.BooleanArray" : pn1.a(cls, char[].class) ? "kotlin.CharArray" : pn1.a(cls, byte[].class) ? "kotlin.ByteArray" : pn1.a(cls, short[].class) ? "kotlin.ShortArray" : pn1.a(cls, int[].class) ? "kotlin.IntArray" : pn1.a(cls, float[].class) ? "kotlin.FloatArray" : pn1.a(cls, long[].class) ? "kotlin.LongArray" : pn1.a(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public List<bt1> d() {
        return this.f23478b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) obj;
            if (pn1.a(g(), typeReference.g()) && pn1.a(d(), typeReference.d()) && pn1.a(this.f23479c, typeReference.f23479c) && this.d == typeReference.d) {
                return true;
            }
        }
        return false;
    }

    public ls1 g() {
        return this.f23477a;
    }

    public boolean h() {
        return (this.d & 1) != 0;
    }

    public int hashCode() {
        return (((g().hashCode() * 31) + d().hashCode()) * 31) + this.d;
    }

    public String toString() {
        return c(false) + " (Kotlin reflection is not available)";
    }
}
