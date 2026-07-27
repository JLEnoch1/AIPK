package freemarker.core;

import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
final class NonListableRightUnboundedRangeModel extends RightUnboundedRangeModel {
    NonListableRightUnboundedRangeModel(int i) {
        super(i);
    }

    @Override // freemarker.core.RightUnboundedRangeModel, freemarker.core.RangeModel, defpackage.ou3
    public int size() throws TemplateModelException {
        return 0;
    }
}
