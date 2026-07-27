package defpackage;

import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;

/* JADX INFO: loaded from: classes5.dex */
public class w43 {
    public ns1 a(FunctionReference functionReference) {
        return functionReference;
    }

    public ks1 b(Class cls) {
        return new ex(cls);
    }

    public ms1 c(Class cls, String str) {
        return new rp2(cls, str);
    }

    public ts1 d(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public us1 e(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public vs1 f(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    public xs1 g(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public ys1 h(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public zs1 i(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    public String j(c41 c41Var) {
        String string = c41Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String k(Lambda lambda) {
        return j(lambda);
    }
}
