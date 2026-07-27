package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    private static final void a(int i6, int i7) {
        if (i7 <= i6) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i6 + ", got " + i7 + ". Please update the Kotlin standard library.").toString());
    }

    private static final e b(a aVar) {
        return (e) aVar.getClass().getAnnotation(e.class);
    }

    private static final int c(a aVar) {
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(a aVar) {
        String strC;
        l.d(aVar, "<this>");
        e eVarB = b(aVar);
        if (eVarB == null) {
            return null;
        }
        a(1, eVarB.v());
        int iC = c(aVar);
        int i6 = iC < 0 ? -1 : eVarB.l()[iC];
        String strB = h.f11511a.b(aVar);
        if (strB == null) {
            strC = eVarB.c();
        } else {
            strC = strB + '/' + eVarB.c();
        }
        return new StackTraceElement(strC, eVarB.m(), eVarB.f(), i6);
    }
}
