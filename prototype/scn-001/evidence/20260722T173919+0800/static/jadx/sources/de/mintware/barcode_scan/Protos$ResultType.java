package de.mintware.barcode_scan;

import com.google.protobuf.x;

/* JADX INFO: loaded from: classes5.dex */
public enum Protos$ResultType implements x.c {
    Barcode(0),
    Cancelled(1),
    Error(2),
    UNRECOGNIZED(-1);

    public static final int Barcode_VALUE = 0;
    public static final int Cancelled_VALUE = 1;
    public static final int Error_VALUE = 2;
    private static final x.d<Protos$ResultType> internalValueMap = new x.d<Protos$ResultType>() { // from class: de.mintware.barcode_scan.Protos$ResultType.a
        @Override // com.google.protobuf.x.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Protos$ResultType a(int i) {
            return Protos$ResultType.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements x.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final x.e f20113a = new b();

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean a(int i) {
            return Protos$ResultType.forNumber(i) != null;
        }
    }

    Protos$ResultType(int i) {
        this.value = i;
    }

    public static Protos$ResultType forNumber(int i) {
        if (i == 0) {
            return Barcode;
        }
        if (i == 1) {
            return Cancelled;
        }
        if (i != 2) {
            return null;
        }
        return Error;
    }

    public static x.d<Protos$ResultType> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.f20113a;
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Protos$ResultType valueOf(int i) {
        return forNumber(i);
    }
}
