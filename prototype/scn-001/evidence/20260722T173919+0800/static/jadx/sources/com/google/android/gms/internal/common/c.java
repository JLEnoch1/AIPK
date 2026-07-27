package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {
    c(int i) {
        super(4);
    }

    @CanIgnoreReturnValue
    public final c b(Object obj) {
        super.a(obj);
        return this;
    }

    @CanIgnoreReturnValue
    public final c c(Iterator it) {
        while (it.hasNext()) {
            super.a(it.next());
        }
        return this;
    }
}
