package kotlin.enums;

import defpackage.ce0;
import defpackage.pn1;
import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: loaded from: classes5.dex */
public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {
    private static final a Companion = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<E> f23459c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public EnumEntriesSerializationProxy(E[] eArr) {
        pn1.f(eArr, "entries");
        Class<E> cls = (Class<E>) eArr.getClass().getComponentType();
        pn1.c(cls);
        this.f23459c = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.f23459c.getEnumConstants();
        pn1.e(enumConstants, "c.enumConstants");
        return EnumEntriesKt.a(enumConstants);
    }
}
