package com.google.zxing.multi.qrcode;

import com.google.zxing.ResultMetadataType;
import defpackage.g83;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class QRCodeMultiReader$SAComparator implements Serializable, Comparator<g83> {
    private QRCodeMultiReader$SAComparator() {
    }

    @Override // java.util.Comparator
    public int compare(g83 g83Var, g83 g83Var2) {
        Map<ResultMetadataType, Object> mapE = g83Var.e();
        ResultMetadataType resultMetadataType = ResultMetadataType.STRUCTURED_APPEND_SEQUENCE;
        int iIntValue = ((Integer) mapE.get(resultMetadataType)).intValue();
        int iIntValue2 = ((Integer) g83Var2.e().get(resultMetadataType)).intValue();
        if (iIntValue < iIntValue2) {
            return -1;
        }
        return iIntValue > iIntValue2 ? 1 : 0;
    }
}
