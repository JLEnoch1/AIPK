package com.google.android.gms.internal.mlkit_common;

import defpackage.tr6;
import java.util.Arrays;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzaq extends zzai {
    static final zzai zza = new zzaq(null, new Object[0], 0);
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    private zzaq(@CheckForNull Object obj, Object[] objArr, int i) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b8  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzaq zzg(int i, Object[] objArr, d dVar) {
        int iHighestOneBit;
        short[] sArr;
        char c2;
        char c3;
        ?? r3;
        ?? r32;
        boolean z;
        int i2 = i;
        Object[] objArrCopyOf = objArr;
        if (i2 == 0) {
            return (zzaq) zza;
        }
        c cVar = null;
        ?? r33 = 0;
        c cVar2 = null;
        c cVar3 = null;
        int i3 = 1;
        if (i2 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArrCopyOf[1];
            Objects.requireNonNull(obj2);
            h.a(obj, obj2);
            return new zzaq(null, objArrCopyOf, 1);
        }
        tr6.b(i2, objArrCopyOf.length >> 1, "index");
        int iMax = Math.max(i2, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i2 == 1) {
            Object obj3 = objArrCopyOf[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArrCopyOf[1];
            Objects.requireNonNull(obj4);
            h.a(obj3, obj4);
            i2 = 1;
        } else {
            int i4 = iHighestOneBit - 1;
            byte b2 = -1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i5 = 0;
                int i6 = 0;
                while (i5 < i2) {
                    int i7 = i6 + i6;
                    int i8 = i5 + i5;
                    Object obj5 = objArrCopyOf[i8];
                    Objects.requireNonNull(obj5);
                    Object obj6 = objArrCopyOf[i8 ^ i3];
                    Objects.requireNonNull(obj6);
                    h.a(obj5, obj6);
                    int iA = i.a(obj5.hashCode());
                    while (true) {
                        int i9 = iA & i4;
                        int i10 = bArr[i9] & 255;
                        if (i10 == 255) {
                            bArr[i9] = (byte) i7;
                            if (i6 < i5) {
                                objArrCopyOf[i7] = obj5;
                                objArrCopyOf[i7 ^ 1] = obj6;
                            }
                            i6++;
                        } else {
                            if (obj5.equals(objArrCopyOf[i10 == true ? 1 : 0])) {
                                int i11 = ~i10;
                                Object obj7 = objArrCopyOf[i11 == true ? 1 : 0];
                                Objects.requireNonNull(obj7);
                                c cVar4 = new c(obj5, obj6, obj7);
                                objArrCopyOf[i11 == true ? 1 : 0] = obj6;
                                cVar2 = cVar4;
                                break;
                            }
                            iA = i9 + 1;
                        }
                    }
                    i5++;
                    i3 = 1;
                }
                if (i6 == i2) {
                    r33 = bArr;
                } else {
                    sArr = new Object[]{bArr, Integer.valueOf(i6), cVar2};
                }
            } else if (iHighestOneBit <= 32768) {
                sArr = new short[iHighestOneBit];
                Arrays.fill(sArr, (short) -1);
                int i12 = 0;
                for (int i13 = 0; i13 < i2; i13++) {
                    int i14 = i12 + i12;
                    int i15 = i13 + i13;
                    Object obj8 = objArrCopyOf[i15];
                    Objects.requireNonNull(obj8);
                    Object obj9 = objArrCopyOf[i15 ^ 1];
                    Objects.requireNonNull(obj9);
                    h.a(obj8, obj9);
                    int iA2 = i.a(obj8.hashCode());
                    while (true) {
                        int i16 = iA2 & i4;
                        char c4 = (char) sArr[i16];
                        if (c4 == 65535) {
                            sArr[i16] = (short) i14;
                            if (i12 < i13) {
                                objArrCopyOf[i14] = obj8;
                                objArrCopyOf[i14 ^ 1] = obj9;
                            }
                            i12++;
                        } else {
                            if (obj8.equals(objArrCopyOf[c4])) {
                                int i17 = c4 ^ 1;
                                Object obj10 = objArrCopyOf[i17 == true ? 1 : 0];
                                Objects.requireNonNull(obj10);
                                c cVar5 = new c(obj8, obj9, obj10);
                                objArrCopyOf[i17 == true ? 1 : 0] = obj9;
                                cVar3 = cVar5;
                                break;
                            }
                            iA2 = i16 + 1;
                        }
                    }
                }
                if (i12 != i2) {
                    c3 = 2;
                    r32 = new Object[]{sArr, Integer.valueOf(i12), cVar3};
                    c2 = 1;
                    r3 = r32;
                    z = r3 instanceof Object[];
                    ?? r34 = r3;
                    if (z) {
                        Object[] objArr2 = (Object[]) r3;
                        c cVar6 = (c) objArr2[c3];
                        if (dVar == null) {
                            throw cVar6.a();
                        }
                        dVar.f10653c = cVar6;
                        Object obj11 = objArr2[0];
                        int iIntValue = ((Integer) objArr2[c2]).intValue();
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                        r34 = obj11;
                        i2 = iIntValue;
                    }
                    return new zzaq(r34, objArrCopyOf, i2);
                }
            } else {
                int i18 = 1;
                sArr = new int[iHighestOneBit];
                Arrays.fill((int[]) sArr, -1);
                int i19 = 0;
                int i20 = 0;
                while (i19 < i2) {
                    int i21 = i20 + i20;
                    int i22 = i19 + i19;
                    Object obj12 = objArrCopyOf[i22];
                    Objects.requireNonNull(obj12);
                    Object obj13 = objArrCopyOf[i22 ^ i18];
                    Objects.requireNonNull(obj13);
                    h.a(obj12, obj13);
                    int iA3 = i.a(obj12.hashCode());
                    while (true) {
                        int i23 = iA3 & i4;
                        ?? r15 = sArr[i23];
                        if (r15 == b2) {
                            sArr[i23] = i21;
                            if (i20 < i19) {
                                objArrCopyOf[i21] = obj12;
                                objArrCopyOf[i21 ^ 1] = obj13;
                            }
                            i20++;
                        } else {
                            if (obj12.equals(objArrCopyOf[r15])) {
                                int i24 = r15 ^ 1;
                                Object obj14 = objArrCopyOf[i24 == true ? 1 : 0];
                                Objects.requireNonNull(obj14);
                                c cVar7 = new c(obj12, obj13, obj14);
                                objArrCopyOf[i24 == true ? 1 : 0] = obj13;
                                cVar = cVar7;
                                break;
                            }
                            iA3 = i23 + 1;
                            b2 = -1;
                        }
                    }
                    i19++;
                    i18 = 1;
                    b2 = -1;
                }
                if (i20 != i2) {
                    c2 = 1;
                    c3 = 2;
                    r3 = new Object[]{sArr, Integer.valueOf(i20), cVar};
                    z = r3 instanceof Object[];
                    ?? r342 = r3;
                    if (z) {
                    }
                    return new zzaq(r342, objArrCopyOf, i2);
                }
            }
            r33 = sArr;
        }
        c3 = 2;
        r32 = r33;
        c2 = 1;
        r3 = r32;
        z = r3 instanceof Object[];
        ?? r3422 = r3;
        if (z) {
        }
        return new zzaq(r3422, objArrCopyOf, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[EDGE_INSN: B:44:0x0003->B:4:0x0003 BREAK  A[LOOP:0: B:16:0x0038->B:22:0x004e], EDGE_INSN: B:46:0x0003->B:4:0x0003 BREAK  A[LOOP:1: B:26:0x0063->B:32:0x007a], EDGE_INSN: B:48:0x0003->B:4:0x0003 BREAK  A[LOOP:2: B:34:0x0089->B:43:0x00a0]] */
    @Override // com.google.android.gms.internal.mlkit_common.zzai, java.util.Map
    @CheckForNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(@CheckForNull Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i = this.zzd;
            Object[] objArr = this.zzb;
            if (i == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.zzc;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int iA = i.a(obj.hashCode());
                        while (true) {
                            int i2 = iA & length;
                            int i3 = bArr[i2] & 255;
                            if (i3 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i3])) {
                                obj2 = objArr[i3 ^ 1];
                                break;
                            }
                            iA = i2 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int iA2 = i.a(obj.hashCode());
                        while (true) {
                            int i4 = iA2 & length2;
                            char c2 = (char) sArr[i4];
                            if (c2 == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[c2])) {
                                obj2 = objArr[c2 ^ 1];
                                break;
                            }
                            iA2 = i4 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int iA3 = i.a(obj.hashCode());
                        while (true) {
                            int i5 = iA3 & length3;
                            int i6 = iArr[i5];
                            if (i6 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i6])) {
                                obj2 = objArr[i6 ^ 1];
                                break;
                            }
                            iA3 = i5 + 1;
                        }
                    }
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzai
    final zzab zza() {
        return new zzap(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzai
    final zzaj zzd() {
        return new zzan(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzai
    final zzaj zze() {
        return new zzao(this, new zzap(this.zzb, 0, this.zzd));
    }
}
