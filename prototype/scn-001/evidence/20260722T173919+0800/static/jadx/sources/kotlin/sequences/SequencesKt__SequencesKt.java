package kotlin.sequences;

import defpackage.c31;
import defpackage.e04;
import defpackage.e31;
import defpackage.hy0;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.t20;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class SequencesKt__SequencesKt extends f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements nh3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f23481a;

        public a(Iterator it) {
            this.f23481a = it;
        }

        @Override // defpackage.nh3
        public Iterator<T> iterator() {
            return this.f23481a;
        }
    }

    public static <T> nh3<T> c(Iterator<? extends T> it) {
        pn1.f(it, "<this>");
        return d(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> nh3<T> d(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "<this>");
        return nh3Var instanceof t20 ? nh3Var : new t20(nh3Var);
    }

    public static <T> nh3<T> e(nh3<? extends nh3<? extends T>> nh3Var) {
        pn1.f(nh3Var, "<this>");
        return f(nh3Var, new e31<nh3<? extends T>, Iterator<? extends T>>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$flatten$1
            @Override // defpackage.e31
            public final Iterator<T> invoke(nh3<? extends T> nh3Var2) {
                pn1.f(nh3Var2, "it");
                return nh3Var2.iterator();
            }
        });
    }

    private static final <T, R> nh3<R> f(nh3<? extends T> nh3Var, e31<? super T, ? extends Iterator<? extends R>> e31Var) {
        return nh3Var instanceof e04 ? ((e04) nh3Var).c(e31Var) : new hy0(nh3Var, new e31<T, T>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$flatten$3
            @Override // defpackage.e31
            public final T invoke(T t) {
                return t;
            }
        }, e31Var);
    }

    public static <T> nh3<T> g(final c31<? extends T> c31Var) {
        pn1.f(c31Var, "nextFunction");
        return d(new b(c31Var, new e31<T, T>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$generateSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final T invoke(T t) {
                pn1.f(t, "it");
                return c31Var.invoke();
            }
        }));
    }

    public static <T> nh3<T> h(c31<? extends T> c31Var, e31<? super T, ? extends T> e31Var) {
        pn1.f(c31Var, "seedFunction");
        pn1.f(e31Var, "nextFunction");
        return new b(c31Var, e31Var);
    }

    public static <T> nh3<T> i(final T t, e31<? super T, ? extends T> e31Var) {
        pn1.f(e31Var, "nextFunction");
        return t == null ? kotlin.sequences.a.f23483a : new b(new c31<T>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$generateSequence$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public final T invoke() {
                return t;
            }
        }, e31Var);
    }
}
