package freemarker.core;

import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.utility.DateUtil;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
class f0 extends c0 {
    private final boolean n;

    f0(Boolean bool, int i, boolean z) {
        super(bool, i);
        this.n = z;
    }

    @Override // freemarker.core.q
    protected freemarker.template.l p0(Date date, int i, Environment environment) throws TemplateException {
        r0(i);
        return new SimpleScalar(DateUtil.b(date, i != 1, i != 2, s0(date, i, environment), this.m, this.n ? DateUtil.f21336a : environment.T3(date.getClass()) ? environment.c0() : environment.i0(), environment.u2()));
    }
}
