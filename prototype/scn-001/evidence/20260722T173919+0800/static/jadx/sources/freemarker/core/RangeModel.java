package freemarker.core;

import defpackage.ou3;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
abstract class RangeModel implements ou3, Serializable {
    private final int begin;

    public RangeModel(int i) {
        this.begin = i;
    }

    @Override // defpackage.ou3
    public final freemarker.template.l get(int i) throws TemplateModelException {
        if (i < 0 || i >= size()) {
            throw new _TemplateModelException("Range item index ", Integer.valueOf(i), " is out of bounds.");
        }
        long step = ((long) this.begin) + (((long) getStep()) * ((long) i));
        return step <= 2147483647L ? new SimpleNumber((int) step) : new SimpleNumber(step);
    }

    final int getBegining() {
        return this.begin;
    }

    abstract int getStep();

    abstract boolean isAffectedByStringSlicingBug();

    abstract boolean isRightAdaptive();

    abstract boolean isRightUnbounded();

    @Override // defpackage.ou3
    public abstract /* synthetic */ int size() throws TemplateModelException;
}
