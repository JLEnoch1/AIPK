package kotlin.sequences;

import defpackage.bx0;
import defpackage.e04;
import defpackage.e31;
import defpackage.nh3;
import defpackage.os1;
import defpackage.pn1;
import defpackage.s31;
import defpackage.uk1;
import defpackage.xk1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.o;
import kotlin.text.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class SequencesKt___SequencesKt extends g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements Iterable<T>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nh3 f23482a;

        public a(nh3 nh3Var) {
            this.f23482a = nh3Var;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f23482a.iterator();
        }
    }

    public static <T> Iterable<T> j(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        return new a(nh3Var);
    }

    public static <T> int k(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        Iterator<? extends T> it = nh3Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                o.q();
            }
        }
        return i;
    }

    public static <T> nh3<T> l(nh3<? extends T> nh3Var, e31<? super T, Boolean> e31Var) {
        pn1.f(nh3Var, "<this>");
        pn1.f(e31Var, "predicate");
        return new bx0(nh3Var, true, e31Var);
    }

    public static <T> nh3<T> m(nh3<? extends T> nh3Var, final s31<? super Integer, ? super T, Boolean> s31Var) {
        pn1.f(nh3Var, "<this>");
        pn1.f(s31Var, "predicate");
        return new e04(new bx0(new xk1(nh3Var), true, new e31<uk1<? extends T>, Boolean>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterIndexed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final Boolean invoke(uk1<? extends T> uk1Var) {
                pn1.f(uk1Var, "it");
                return s31Var.invoke(Integer.valueOf(uk1Var.c()), uk1Var.d());
            }
        }), new e31<uk1<? extends T>, T>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterIndexed$2
            @Override // defpackage.e31
            public final T invoke(uk1<? extends T> uk1Var) {
                pn1.f(uk1Var, "it");
                return uk1Var.d();
            }
        });
    }

    public static final <T> nh3<T> n(nh3<? extends T> nh3Var, e31<? super T, Boolean> e31Var) {
        pn1.f(nh3Var, "<this>");
        pn1.f(e31Var, "predicate");
        return new bx0(nh3Var, false, e31Var);
    }

    public static final <T> nh3<T> o(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        nh3<T> nh3VarN = n(nh3Var, new e31<T, Boolean>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.e31
            public final Boolean invoke(T t) {
                return Boolean.valueOf(t == null);
            }
        });
        pn1.d(nh3VarN, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return nh3VarN;
    }

    public static <T> T p(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        Iterator<? extends T> it = nh3Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final <T, A extends Appendable> A q(nh3<? extends T> nh3Var, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, e31<? super T, ? extends CharSequence> e31Var) throws IOException {
        pn1.f(nh3Var, "<this>");
        pn1.f(a2, "buffer");
        pn1.f(charSequence, "separator");
        pn1.f(charSequence2, "prefix");
        pn1.f(charSequence3, "postfix");
        pn1.f(charSequence4, "truncated");
        a2.append(charSequence2);
        int i2 = 0;
        for (T t : nh3Var) {
            i2++;
            if (i2 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            i.a(a2, t, e31Var);
        }
        if (i >= 0 && i2 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final <T> String r(nh3<? extends T> nh3Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, e31<? super T, ? extends CharSequence> e31Var) {
        pn1.f(nh3Var, "<this>");
        pn1.f(charSequence, "separator");
        pn1.f(charSequence2, "prefix");
        pn1.f(charSequence3, "postfix");
        pn1.f(charSequence4, "truncated");
        String string = ((StringBuilder) q(nh3Var, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, e31Var)).toString();
        pn1.e(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String s(nh3 nh3Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, e31 e31Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            e31Var = null;
        }
        return r(nh3Var, charSequence, charSequence5, charSequence6, i3, charSequence7, e31Var);
    }

    public static <T> T t(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        Iterator<? extends T> it = nh3Var.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T, R> nh3<R> u(nh3<? extends T> nh3Var, e31<? super T, ? extends R> e31Var) {
        pn1.f(nh3Var, "<this>");
        pn1.f(e31Var, "transform");
        return new e04(nh3Var, e31Var);
    }

    public static <T, R> nh3<R> v(nh3<? extends T> nh3Var, e31<? super T, ? extends R> e31Var) {
        pn1.f(nh3Var, "<this>");
        pn1.f(e31Var, "transform");
        return o(new e04(nh3Var, e31Var));
    }

    public static final <T, C extends Collection<? super T>> C w(nh3<? extends T> nh3Var, C c2) {
        pn1.f(nh3Var, "<this>");
        pn1.f(c2, "destination");
        Iterator<? extends T> it = nh3Var.iterator();
        while (it.hasNext()) {
            c2.add(it.next());
        }
        return c2;
    }

    public static <T> List<T> x(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        return o.o(y(nh3Var));
    }

    public static final <T> List<T> y(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        return (List) w(nh3Var, new ArrayList());
    }
}
