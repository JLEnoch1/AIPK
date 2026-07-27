package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Range;
import androidx.annotation.RequiresApi;
import defpackage.fy;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class RangeKt {
    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> and(Range<T> range, Range<T> range2) {
        pn1.f(range, "<this>");
        pn1.f(range2, "other");
        Range<T> rangeIntersect = range.intersect(range2);
        pn1.e(rangeIntersect, "intersect(other)");
        return rangeIntersect;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> plus(Range<T> range, T t) {
        pn1.f(range, "<this>");
        pn1.f(t, "value");
        Range<T> rangeExtend = range.extend(t);
        pn1.e(rangeExtend, "extend(value)");
        return rangeExtend;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> rangeTo(T t, T t2) {
        pn1.f(t, "<this>");
        pn1.f(t2, "that");
        return new Range<>(t, t2);
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> fy<T> toClosedRange(final Range<T> range) {
        pn1.f(range, "<this>");
        return (fy<T>) new fy<T>() { // from class: androidx.core.util.RangeKt.toClosedRange.1
            /* JADX WARN: Incorrect types in method signature: (TT;)Z */
            public boolean contains(Comparable comparable) {
                return fy.a.a(this, comparable);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // defpackage.fy
            public Comparable getEndInclusive() {
                return range.getUpper();
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // defpackage.fy
            public Comparable getStart() {
                return range.getLower();
            }

            public boolean isEmpty() {
                return fy.a.b(this);
            }
        };
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> toRange(fy<T> fyVar) {
        pn1.f(fyVar, "<this>");
        return new Range<>(fyVar.getStart(), fyVar.getEndInclusive());
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> plus(Range<T> range, Range<T> range2) {
        pn1.f(range, "<this>");
        pn1.f(range2, "other");
        Range<T> rangeExtend = range.extend(range2);
        pn1.e(rangeExtend, "extend(other)");
        return rangeExtend;
    }
}
