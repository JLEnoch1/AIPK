package defpackage;

import android.util.Property;

/* JADX INFO: loaded from: classes3.dex */
public abstract class dm1<T> extends Property<T, Integer> {
    public dm1(String str) {
        super(Integer.class, str);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void set(T t, Integer num) {
        b(t, num.intValue());
    }

    public abstract void b(T t, int i);
}
