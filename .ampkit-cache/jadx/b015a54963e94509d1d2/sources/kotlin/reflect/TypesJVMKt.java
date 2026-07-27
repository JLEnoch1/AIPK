package kotlin.reflect;

import defpackage.nh3;
import defpackage.pn1;
import java.lang.reflect.Type;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.p;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class TypesJVMKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            nh3 nh3VarI = SequencesKt__SequencesKt.i(type, TypesJVMKt$typeToString$unwrap$1.INSTANCE);
            name = ((Class) SequencesKt___SequencesKt.t(nh3VarI)).getName() + p.r(StringUtil.EMPTY_LIST_STRING, SequencesKt___SequencesKt.k(nh3VarI));
        } else {
            name = cls.getName();
        }
        pn1.e(name, "{\n        if (type.isArr…   } else type.name\n    }");
        return name;
    }
}
