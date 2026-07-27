package defpackage;

import com.google.common.collect.o0;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public interface t93<R, C, V> extends o0<R, C, V> {
    @Override // com.google.common.collect.o0
    SortedSet<R> rowKeySet();

    @Override // com.google.common.collect.o0
    SortedMap<R, Map<C, V>> rowMap();
}
