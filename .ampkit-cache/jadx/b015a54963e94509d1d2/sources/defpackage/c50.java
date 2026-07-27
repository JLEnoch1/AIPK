package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.text.StringsKt__StringsKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes5.dex */
@IgnoreJRERequirement
public final class c50 extends t implements nw3<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2408b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2409a;

    public static final class a implements CoroutineContext.b<c50> {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public final long J() {
        return this.f2409a;
    }

    @Override // defpackage.nw3
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void r(CoroutineContext coroutineContext, String str) {
        Thread.currentThread().setName(str);
    }

    @Override // defpackage.nw3
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public String I(CoroutineContext coroutineContext) {
        String strJ;
        d50 d50Var = (d50) coroutineContext.get(d50.f20025b);
        if (d50Var == null || (strJ = d50Var.J()) == null) {
            strJ = "coroutine";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int iR = StringsKt__StringsKt.R(name, " @", 0, false, 6, null);
        if (iR < 0) {
            iR = name.length();
        }
        StringBuilder sb = new StringBuilder(strJ.length() + iR + 10);
        String strSubstring = name.substring(0, iR);
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(" @");
        sb.append(strJ);
        sb.append('#');
        sb.append(this.f2409a);
        String string = sb.toString();
        pn1.e(string, "StringBuilder(capacity).…builderAction).toString()");
        threadCurrentThread.setName(string);
        return name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c50) && this.f2409a == ((c50) obj).f2409a;
    }

    public int hashCode() {
        return lr4.a(this.f2409a);
    }

    public String toString() {
        return "CoroutineId(" + this.f2409a + ')';
    }
}
