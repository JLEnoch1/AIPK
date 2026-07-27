package freemarker.core;

import anetwork.channel.util.RequestConstant;
import defpackage.lu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class d1 extends b1 implements n5 {
    private final a l = new a();

    static class a extends b1 {
        a() {
        }

        @Override // freemarker.core.b1
        protected freemarker.template.l p0(Environment environment, freemarker.template.l lVar) throws TemplateModelException {
            Number numberP = d5.p((lu3) lVar, this.g);
            return ((numberP instanceof Integer) || (numberP instanceof Long)) ? new SimpleScalar(numberP.toString()) : new SimpleScalar(environment.c2().format(numberP));
        }
    }

    d1() {
    }

    @Override // freemarker.core.b1, freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof lu3) {
            return p0(environment, lVarK);
        }
        if (lVarK instanceof freemarker.template.j) {
            return new SimpleScalar(((freemarker.template.j) lVarK).getAsBoolean() ? RequestConstant.TRUE : RequestConstant.FALSE);
        }
        throw new UnexpectedTypeException(this.g, lVarK, "number or boolean", new Class[]{lu3.class, freemarker.template.j.class}, environment);
    }

    @Override // freemarker.core.n5
    public int b() {
        return freemarker.template.n.d;
    }

    @Override // freemarker.core.n5
    public Object d() {
        return this.l;
    }

    @Override // freemarker.core.b1
    protected freemarker.template.l p0(Environment environment, freemarker.template.l lVar) throws TemplateModelException {
        Number numberP = d5.p((lu3) lVar, this.g);
        if ((numberP instanceof Integer) || (numberP instanceof Long)) {
            return new SimpleScalar(numberP.toString());
        }
        if (numberP instanceof Double) {
            double dDoubleValue = numberP.doubleValue();
            if (dDoubleValue == Double.POSITIVE_INFINITY) {
                return new SimpleScalar("INF");
            }
            if (dDoubleValue == Double.NEGATIVE_INFINITY) {
                return new SimpleScalar("-INF");
            }
            if (Double.isNaN(dDoubleValue)) {
                return new SimpleScalar("NaN");
            }
        } else if (numberP instanceof Float) {
            float fFloatValue = numberP.floatValue();
            if (fFloatValue == Float.POSITIVE_INFINITY) {
                return new SimpleScalar("INF");
            }
            if (fFloatValue == Float.NEGATIVE_INFINITY) {
                return new SimpleScalar("-INF");
            }
            if (Float.isNaN(fFloatValue)) {
                return new SimpleScalar("NaN");
            }
        }
        return new SimpleScalar(environment.c2().format(numberP));
    }
}
