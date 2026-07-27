package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import defpackage.wc1;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes2.dex */
public final class Hashing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f11448a = (int) System.currentTimeMillis();

    @Immutable
    enum ChecksumType implements e<Checksum> {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.hash.Hashing.ChecksumType, defpackage.dr3
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.hash.Hashing.ChecksumType, defpackage.dr3
            public Checksum get() {
                return new Adler32();
            }
        };

        public final wc1 hashFunction;

        @Override // defpackage.dr3
        @CanIgnoreReturnValue
        public abstract /* synthetic */ Object get();

        ChecksumType(String str) {
            this.hashFunction = new ChecksumHashFunction(this, 32, str);
        }
    }

    public static wc1 a() {
        return Murmur3_128HashFunction.MURMUR3_128;
    }
}
