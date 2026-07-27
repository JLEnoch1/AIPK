package kotlin.jvm.internal;

import defpackage.ss1;
import defpackage.ws1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MutablePropertyReference extends PropertyReference implements ss1 {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public abstract /* synthetic */ ws1.a getGetter();

    public abstract /* synthetic */ ss1.a getSetter();

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
