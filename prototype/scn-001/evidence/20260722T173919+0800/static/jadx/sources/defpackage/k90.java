package defpackage;

import java.lang.reflect.Field;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class k90 {
    private static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    private static final j90 b(BaseContinuationImpl baseContinuationImpl) {
        return (j90) baseContinuationImpl.getClass().getAnnotation(j90.class);
    }

    private static final int c(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(BaseContinuationImpl baseContinuationImpl) {
        String strC;
        pn1.f(baseContinuationImpl, "<this>");
        j90 j90VarB = b(baseContinuationImpl);
        if (j90VarB == null) {
            return null;
        }
        a(1, j90VarB.v());
        int iC = c(baseContinuationImpl);
        int i = iC < 0 ? -1 : j90VarB.l()[iC];
        String strB = xb2.f27712a.b(baseContinuationImpl);
        if (strB == null) {
            strC = j90VarB.c();
        } else {
            strC = strB + '/' + j90VarB.c();
        }
        return new StackTraceElement(strC, j90VarB.m(), j90VarB.f(), i);
    }
}
