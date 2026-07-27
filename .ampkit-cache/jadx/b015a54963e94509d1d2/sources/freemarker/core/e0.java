package freemarker.core;

import defpackage.bu3;
import defpackage.fj4;
import defpackage.nu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.DateUtil;
import freemarker.template.utility.UnrecognizedTimeZoneException;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
class e0 extends c0 {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Date f21044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Environment f21046c;

        a(Date date, int i, Environment environment) {
            this.f21044a = date;
            this.f21045b = i;
            this.f21046c = environment;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // defpackage.bu3, defpackage.au3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object exec(List list) throws TemplateModelException {
            TimeZone timeZoneE;
            e0.this.f0(list, 1);
            freemarker.template.l lVar = (freemarker.template.l) list.get(0);
            if (lVar instanceof defpackage.e5) {
                Object adaptedObject = ((defpackage.e5) lVar).getAdaptedObject(TimeZone.class);
                if (adaptedObject instanceof TimeZone) {
                    timeZoneE = (TimeZone) adaptedObject;
                } else {
                    if (!(lVar instanceof nu3)) {
                        throw k8.w("?" + e0.this.h, 0, "string or java.util.TimeZone", lVar);
                    }
                    String strQ = d5.q((nu3) lVar, null, null);
                    try {
                        timeZoneE = DateUtil.e(strQ);
                    } catch (UnrecognizedTimeZoneException unused) {
                        throw new _TemplateModelException("The time zone string specified for ?", e0.this.h, "(...) is not recognized as a valid time zone name: ", new fj4(strQ));
                    }
                }
            }
            TimeZone timeZone = timeZoneE;
            Date date = this.f21044a;
            int i = this.f21045b;
            return new SimpleScalar(DateUtil.b(date, i != 1, i != 2, e0.this.s0(date, i, this.f21046c), e0.this.m, timeZone, this.f21046c.u2()));
        }
    }

    e0(Boolean bool, int i) {
        super(bool, i);
    }

    @Override // freemarker.core.q
    protected freemarker.template.l p0(Date date, int i, Environment environment) throws TemplateException {
        r0(i);
        return new a(date, i, environment);
    }
}
