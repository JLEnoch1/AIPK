package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public interface ci3<K, V> extends xc2<K, V> {
    @Override // defpackage.xc2
    Set<Map.Entry<K, V>> entries();

    @Override // defpackage.xc2
    Set<V> get(K k);

    @Override // defpackage.xc2
    @CanIgnoreReturnValue
    Set<V> removeAll(@CheckForNull Object obj);

    @Override // defpackage.xc2
    @CanIgnoreReturnValue
    Set<V> replaceValues(K k, Iterable<? extends V> iterable);
}
