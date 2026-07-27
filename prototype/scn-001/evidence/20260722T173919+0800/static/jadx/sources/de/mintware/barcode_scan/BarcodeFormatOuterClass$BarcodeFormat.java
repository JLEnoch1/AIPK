package de.mintware.barcode_scan;

import com.google.protobuf.x;

/* JADX INFO: loaded from: classes5.dex */
public enum BarcodeFormatOuterClass$BarcodeFormat implements x.c {
    unknown(0),
    aztec(1),
    code39(2),
    code93(3),
    ean8(4),
    ean13(5),
    code128(6),
    dataMatrix(7),
    qr(8),
    interleaved2of5(9),
    upce(10),
    pdf417(11),
    UNRECOGNIZED(-1);

    public static final int aztec_VALUE = 1;
    public static final int code128_VALUE = 6;
    public static final int code39_VALUE = 2;
    public static final int code93_VALUE = 3;
    public static final int dataMatrix_VALUE = 7;
    public static final int ean13_VALUE = 5;
    public static final int ean8_VALUE = 4;
    public static final int interleaved2of5_VALUE = 9;
    private static final x.d<BarcodeFormatOuterClass$BarcodeFormat> internalValueMap = new x.d<BarcodeFormatOuterClass$BarcodeFormat>() { // from class: de.mintware.barcode_scan.BarcodeFormatOuterClass$BarcodeFormat.a
        @Override // com.google.protobuf.x.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BarcodeFormatOuterClass$BarcodeFormat a(int i) {
            return BarcodeFormatOuterClass$BarcodeFormat.forNumber(i);
        }
    };
    public static final int pdf417_VALUE = 11;
    public static final int qr_VALUE = 8;
    public static final int unknown_VALUE = 0;
    public static final int upce_VALUE = 10;
    private final int value;

    private static final class b implements x.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final x.e f20105a = new b();

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean a(int i) {
            return BarcodeFormatOuterClass$BarcodeFormat.forNumber(i) != null;
        }
    }

    BarcodeFormatOuterClass$BarcodeFormat(int i) {
        this.value = i;
    }

    public static BarcodeFormatOuterClass$BarcodeFormat forNumber(int i) {
        switch (i) {
            case 0:
                return unknown;
            case 1:
                return aztec;
            case 2:
                return code39;
            case 3:
                return code93;
            case 4:
                return ean8;
            case 5:
                return ean13;
            case 6:
                return code128;
            case 7:
                return dataMatrix;
            case 8:
                return qr;
            case 9:
                return interleaved2of5;
            case 10:
                return upce;
            case 11:
                return pdf417;
            default:
                return null;
        }
    }

    public static x.d<BarcodeFormatOuterClass$BarcodeFormat> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.f20105a;
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BarcodeFormatOuterClass$BarcodeFormat valueOf(int i) {
        return forNumber(i);
    }
}
