package com.google.protobuf;

import com.google.protobuf.x;

/* JADX INFO: loaded from: classes4.dex */
public enum Field$Cardinality implements x.c {
    CARDINALITY_UNKNOWN(0),
    CARDINALITY_OPTIONAL(1),
    CARDINALITY_REQUIRED(2),
    CARDINALITY_REPEATED(3),
    UNRECOGNIZED(-1);

    public static final int CARDINALITY_OPTIONAL_VALUE = 1;
    public static final int CARDINALITY_REPEATED_VALUE = 3;
    public static final int CARDINALITY_REQUIRED_VALUE = 2;
    public static final int CARDINALITY_UNKNOWN_VALUE = 0;
    private static final x.d<Field$Cardinality> internalValueMap = new x.d<Field$Cardinality>() { // from class: com.google.protobuf.Field$Cardinality.a
        @Override // com.google.protobuf.x.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Field$Cardinality a(int i) {
            return Field$Cardinality.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements x.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final x.e f11651a = new b();

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean a(int i) {
            return Field$Cardinality.forNumber(i) != null;
        }
    }

    Field$Cardinality(int i) {
        this.value = i;
    }

    public static Field$Cardinality forNumber(int i) {
        if (i == 0) {
            return CARDINALITY_UNKNOWN;
        }
        if (i == 1) {
            return CARDINALITY_OPTIONAL;
        }
        if (i == 2) {
            return CARDINALITY_REQUIRED;
        }
        if (i != 3) {
            return null;
        }
        return CARDINALITY_REPEATED;
    }

    public static x.d<Field$Cardinality> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.f11651a;
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Field$Cardinality valueOf(int i) {
        return forNumber(i);
    }
}
