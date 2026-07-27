package kotlin.reflect;

import defpackage.at1;
import defpackage.is1;

/* JADX INFO: loaded from: classes5.dex */
public interface KParameter extends is1 {

    public enum Kind {
        INSTANCE,
        EXTENSION_RECEIVER,
        VALUE
    }

    at1 getType();
}
