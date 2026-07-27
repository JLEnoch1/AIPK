package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class lq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23984a;

    class a extends lq1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23985b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lq1 lq1Var, String str) {
            super(lq1Var, null);
            this.f23985b = str;
        }

        @Override // defpackage.lq1
        CharSequence i(@CheckForNull Object obj) {
            return obj == null ? this.f23985b : lq1.this.i(obj);
        }

        @Override // defpackage.lq1
        public lq1 j(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    /* synthetic */ lq1(lq1 lq1Var, a aVar) {
        this(lq1Var);
    }

    public static lq1 g(char c2) {
        return new lq1(String.valueOf(c2));
    }

    public static lq1 h(String str) {
        return new lq1(str);
    }

    @CanIgnoreReturnValue
    public <A extends Appendable> A a(A a2, Iterator<? extends Object> it) throws IOException {
        nz2.p(a2);
        if (it.hasNext()) {
            a2.append(i(it.next()));
            while (it.hasNext()) {
                a2.append(this.f23984a);
                a2.append(i(it.next()));
            }
        }
        return a2;
    }

    @CanIgnoreReturnValue
    public final StringBuilder b(StringBuilder sb, Iterable<? extends Object> iterable) {
        return c(sb, iterable.iterator());
    }

    @CanIgnoreReturnValue
    public final StringBuilder c(StringBuilder sb, Iterator<? extends Object> it) {
        try {
            a(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String d(Iterable<? extends Object> iterable) {
        return e(iterable.iterator());
    }

    public final String e(Iterator<? extends Object> it) {
        return c(new StringBuilder(), it).toString();
    }

    public final String f(Object[] objArr) {
        return d(Arrays.asList(objArr));
    }

    CharSequence i(@CheckForNull Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public lq1 j(String str) {
        nz2.p(str);
        return new a(this, str);
    }

    private lq1(String str) {
        this.f23984a = (String) nz2.p(str);
    }

    private lq1(lq1 lq1Var) {
        this.f23984a = lq1Var.f23984a;
    }
}
