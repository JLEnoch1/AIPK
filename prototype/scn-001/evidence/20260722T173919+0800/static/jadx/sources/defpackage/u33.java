package defpackage;

import com.google.common.collect.Range;
import com.google.errorprone.annotations.DoNotMock;
import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock("Use ImmutableRangeMap or TreeRangeMap")
public interface u33<K extends Comparable, V> {
    Map<Range<K>, V> asMapOfRanges();
}
