package com.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleYPointMap implements ECPointMap {
    public final ECFieldElement scale;

    public ScaleYPointMap(ECFieldElement eCFieldElement) {
        this.scale = eCFieldElement;
    }

    @Override // com.bouncycastle.math.ec.ECPointMap
    public ECPoint map(ECPoint eCPoint) {
        return eCPoint.scaleY(this.scale);
    }
}
