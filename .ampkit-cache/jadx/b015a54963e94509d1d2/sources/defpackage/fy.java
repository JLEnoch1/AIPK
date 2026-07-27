package defpackage;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface fy<T extends Comparable<? super T>> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean a(fy<T> fyVar, T t) {
            pn1.f(t, "value");
            return t.compareTo(fyVar.getStart()) >= 0 && t.compareTo(fyVar.getEndInclusive()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean b(fy<T> fyVar) {
            return fyVar.getStart().compareTo(fyVar.getEndInclusive()) > 0;
        }
    }

    T getEndInclusive();

    T getStart();
}
