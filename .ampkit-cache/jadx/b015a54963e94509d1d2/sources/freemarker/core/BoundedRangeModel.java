package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
final class BoundedRangeModel extends RangeModel {
    private final boolean affectedByStringSlicingBug;
    private final boolean rightAdaptive;
    private final int size;
    private final int step;

    BoundedRangeModel(int i, int i2, boolean z, boolean z2) {
        super(i);
        this.step = i <= i2 ? 1 : -1;
        this.size = Math.abs(i2 - i) + (z ? 1 : 0);
        this.rightAdaptive = z2;
        this.affectedByStringSlicingBug = z;
    }

    @Override // freemarker.core.RangeModel
    int getStep() {
        return this.step;
    }

    @Override // freemarker.core.RangeModel
    boolean isAffectedByStringSlicingBug() {
        return this.affectedByStringSlicingBug;
    }

    @Override // freemarker.core.RangeModel
    boolean isRightAdaptive() {
        return this.rightAdaptive;
    }

    @Override // freemarker.core.RangeModel
    boolean isRightUnbounded() {
        return false;
    }

    @Override // freemarker.core.RangeModel, defpackage.ou3
    public int size() {
        return this.size;
    }
}
