package freemarker.core;

import defpackage.ot3;
import freemarker.template.utility.DateUtil;

/* JADX INFO: loaded from: classes5.dex */
abstract class p5 extends ot3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f21148a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f21149b = new Object();

    protected p5() {
    }

    public DateUtil.a b(Environment environment) {
        Object obj = f21149b;
        DateUtil.a aVar = (DateUtil.a) environment.l2(obj);
        if (aVar != null) {
            return aVar;
        }
        DateUtil.c cVar = new DateUtil.c();
        environment.L3(obj, cVar);
        return cVar;
    }

    public DateUtil.b c(Environment environment) {
        Object obj = f21148a;
        DateUtil.b bVar = (DateUtil.b) environment.l2(obj);
        if (bVar != null) {
            return bVar;
        }
        DateUtil.d dVar = new DateUtil.d();
        environment.L3(obj, dVar);
        return dVar;
    }
}
