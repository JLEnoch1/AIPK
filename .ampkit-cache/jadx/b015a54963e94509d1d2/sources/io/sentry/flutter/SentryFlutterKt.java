package io.sentry.flutter;

import defpackage.a03;
import defpackage.e31;
import defpackage.k34;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryFlutterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void getIfNotNull(Map<String, ? extends Object> map, String str, e31<? super T, k34> e31Var) {
        a03 a03Var = (Object) map.get(str);
        if (a03Var == null) {
            a03Var = null;
        }
        if (a03Var != null) {
            e31Var.invoke(a03Var);
        }
    }
}
