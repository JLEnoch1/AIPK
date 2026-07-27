package com.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a {
    public static ECFieldElement a(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return eCFieldElement.square().add(eCFieldElement2).add(eCFieldElement3);
    }
}
