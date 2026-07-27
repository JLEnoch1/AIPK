package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    static Collection a(Iterable iterable) {
        return (Collection) iterable;
    }

    static StringBuilder b(int i6) {
        i.b(i6, "size");
        return new StringBuilder((int) Math.min(((long) i6) * 8, 1073741824L));
    }
}
