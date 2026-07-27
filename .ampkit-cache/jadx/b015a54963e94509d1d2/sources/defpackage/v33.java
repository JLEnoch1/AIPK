package defpackage;

import com.google.common.collect.Range;
import com.google.errorprone.annotations.DoNotMock;
import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock("Use ImmutableRangeSet or TreeRangeSet")
public interface v33<C extends Comparable> {
    Set<Range<C>> asRanges();

    v33<C> complement();

    boolean encloses(Range<C> range);

    boolean isEmpty();

    void removeAll(v33<C> v33Var);

    v33<C> subRangeSet(Range<C> range);
}
