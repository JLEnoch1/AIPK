package freemarker.core;

import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class RightUnboundedRangeModel extends RangeModel {
    RightUnboundedRangeModel(int i) {
        super(i);
    }

    @Override // freemarker.core.RangeModel
    final int getStep() {
        return 1;
    }

    @Override // freemarker.core.RangeModel
    final boolean isAffectedByStringSlicingBug() {
        return false;
    }

    @Override // freemarker.core.RangeModel
    final boolean isRightAdaptive() {
        return true;
    }

    @Override // freemarker.core.RangeModel
    final boolean isRightUnbounded() {
        return true;
    }

    @Override // freemarker.core.RangeModel, defpackage.ou3
    public abstract /* synthetic */ int size() throws TemplateModelException;
}
