package freemarker.core;

import freemarker.template.TemplateException;
import java.sql.Time;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
abstract class c0 extends q {
    protected final Boolean l;
    protected final int m;

    protected c0(Boolean bool, int i) {
        this.l = bool;
        this.m = i;
    }

    protected void r0(int i) throws TemplateException {
        if (i == 0) {
            throw new _MiscTemplateException(new j8("The value of the following has unknown date type, but ?", this.h, " needs a value where it's known if it's a date (no time part), time, or date-time value:").b(this.g).h("Use ?date, ?time, or ?datetime to tell FreeMarker the exact type."));
        }
    }

    protected boolean s0(Date date, int i, Environment environment) {
        if (i == 2) {
            return false;
        }
        Boolean bool = this.l;
        return bool != null ? bool.booleanValue() : !(date instanceof Time) || freemarker.template.n.j(this) < freemarker.template.n.d;
    }
}
