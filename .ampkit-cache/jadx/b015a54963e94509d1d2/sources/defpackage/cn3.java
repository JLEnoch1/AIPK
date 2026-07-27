package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public interface cn3<K, V> extends ci3<K, V> {
    @Override // defpackage.ci3, defpackage.xc2
    SortedSet<V> get(K k);

    @Override // defpackage.ci3, defpackage.xc2
    @CanIgnoreReturnValue
    SortedSet<V> removeAll(@CheckForNull Object obj);

    @Override // defpackage.ci3, defpackage.xc2
    @CanIgnoreReturnValue
    SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable);

    @CheckForNull
    Comparator<? super V> valueComparator();
}
