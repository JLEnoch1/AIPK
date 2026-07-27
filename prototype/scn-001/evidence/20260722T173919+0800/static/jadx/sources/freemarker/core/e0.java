package freemarker.core;

import defpackage.bu3;
import freemarker.template.TemplateException;
import java.util.Date;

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
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object exec(java.util.List r12) throws freemarker.template.TemplateModelException {
            /*
                r11 = this;
                freemarker.core.e0 r0 = freemarker.core.e0.this
                r1 = 1
                r0.f0(r12, r1)
                r0 = 0
                java.lang.Object r12 = r12.get(r0)
                freemarker.template.l r12 = (freemarker.template.l) r12
                boolean r2 = r12 instanceof defpackage.e5
                r3 = 2
                if (r2 == 0) goto L23
                r2 = r12
                e5 r2 = (defpackage.e5) r2
                java.lang.Class<java.util.TimeZone> r4 = java.util.TimeZone.class
                java.lang.Object r2 = r2.getAdaptedObject(r4)
                boolean r4 = r2 instanceof java.util.TimeZone
                if (r4 == 0) goto L23
                java.util.TimeZone r2 = (java.util.TimeZone) r2
            L21:
                r9 = r2
                goto L33
            L23:
                boolean r2 = r12 instanceof defpackage.nu3
                if (r2 == 0) goto L7c
                nu3 r12 = (defpackage.nu3) r12
                r2 = 0
                java.lang.String r12 = freemarker.core.d5.q(r12, r2, r2)
                java.util.TimeZone r2 = freemarker.template.utility.DateUtil.e(r12)     // Catch: freemarker.template.utility.UnrecognizedTimeZoneException -> L5d
                goto L21
            L33:
                freemarker.template.SimpleScalar r12 = new freemarker.template.SimpleScalar
                java.util.Date r4 = r11.f21044a
                int r2 = r11.f21045b
                if (r2 == r1) goto L3d
                r5 = 1
                goto L3e
            L3d:
                r5 = 0
            L3e:
                if (r2 == r3) goto L42
                r6 = 1
                goto L43
            L42:
                r6 = 0
            L43:
                freemarker.core.e0 r0 = freemarker.core.e0.this
                freemarker.core.Environment r1 = r11.f21046c
                boolean r7 = r0.s0(r4, r2, r1)
                freemarker.core.e0 r0 = freemarker.core.e0.this
                int r8 = r0.m
                freemarker.core.Environment r0 = r11.f21046c
                freemarker.template.utility.DateUtil$b r10 = r0.u2()
                java.lang.String r0 = freemarker.template.utility.DateUtil.b(r4, r5, r6, r7, r8, r9, r10)
                r12.<init>(r0)
                return r12
            L5d:
                freemarker.core._TemplateModelException r2 = new freemarker.core._TemplateModelException
                r4 = 4
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.String r5 = "The time zone string specified for ?"
                r4[r0] = r5
                freemarker.core.e0 r0 = freemarker.core.e0.this
                java.lang.String r0 = r0.h
                r4[r1] = r0
                java.lang.String r0 = "(...) is not recognized as a valid time zone name: "
                r4[r3] = r0
                fj4 r0 = new fj4
                r0.<init>(r12)
                r12 = 3
                r4[r12] = r0
                r2.<init>(r4)
                throw r2
            L7c:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "?"
                r1.append(r2)
                freemarker.core.e0 r2 = freemarker.core.e0.this
                java.lang.String r2 = r2.h
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "string or java.util.TimeZone"
                freemarker.template.TemplateModelException r12 = freemarker.core.k8.w(r1, r0, r2, r12)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: freemarker.core.e0.a.exec(java.util.List):java.lang.Object");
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
