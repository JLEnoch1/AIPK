package r3;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f13268b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[][] f13269c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f13270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[][] f13271e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f13272a;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.d() - fVar2.d();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        f13270d = iArr;
        iArr[0][32] = 1;
        for (int i6 = 65; i6 <= 90; i6++) {
            f13270d[0][i6] = (i6 - 65) + 2;
        }
        f13270d[1][32] = 1;
        for (int i7 = 97; i7 <= 122; i7++) {
            f13270d[1][i7] = (i7 - 97) + 2;
        }
        f13270d[2][32] = 1;
        for (int i8 = 48; i8 <= 57; i8++) {
            f13270d[2][i8] = (i8 - 48) + 2;
        }
        int[] iArr2 = f13270d[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, WebSocketProtocol.PAYLOAD_SHORT, 127};
        for (int i9 = 0; i9 < 28; i9++) {
            f13270d[3][iArr3[i9]] = i9;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i10 = 0; i10 < 31; i10++) {
            int i11 = iArr4[i10];
            if (i11 > 0) {
                f13270d[4][i11] = i10;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        f13271e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f13271e;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public d(byte[] bArr) {
        this.f13272a = bArr;
    }

    private static Collection b(Iterable iterable) {
        boolean z5;
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z5 = true;
                    break;
                }
                f fVar2 = (f) it2.next();
                if (fVar2.f(fVar)) {
                    z5 = false;
                    break;
                }
                if (fVar.f(fVar2)) {
                    it2.remove();
                }
            }
            if (z5) {
                linkedList.add(fVar);
            }
        }
        return linkedList;
    }

    private void c(f fVar, int i6, Collection collection) {
        char c6 = (char) (this.f13272a[i6] & 255);
        boolean z5 = f13270d[fVar.e()][c6] > 0;
        f fVarB = null;
        for (int i7 = 0; i7 <= 4; i7++) {
            int i8 = f13270d[i7][c6];
            if (i8 > 0) {
                if (fVarB == null) {
                    fVarB = fVar.b(i6);
                }
                if (!z5 || i7 == fVar.e() || i7 == 2) {
                    collection.add(fVarB.g(i7, i8));
                }
                if (!z5 && f13271e[fVar.e()][i7] >= 0) {
                    collection.add(fVarB.h(i7, i8));
                }
            }
        }
        if (fVar.c() > 0 || f13270d[fVar.e()][c6] == 0) {
            collection.add(fVar.a(i6));
        }
    }

    private static void d(f fVar, int i6, int i7, Collection collection) {
        f fVarB = fVar.b(i6);
        collection.add(fVarB.g(4, i7));
        if (fVar.e() != 4) {
            collection.add(fVarB.h(4, i7));
        }
        if (i7 == 3 || i7 == 4) {
            collection.add(fVarB.g(2, 16 - i7).g(2, 1));
        }
        if (fVar.c() > 0) {
            collection.add(fVar.a(i6).a(i6 + 1));
        }
    }

    private Collection e(Iterable iterable, int i6) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c((f) it.next(), i6, linkedList);
        }
        return b(linkedList);
    }

    private static Collection f(Iterable iterable, int i6, int i7) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            d((f) it.next(), i6, i7, linkedList);
        }
        return b(linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s3.a a() {
        int i6;
        Collection collectionSingletonList = Collections.singletonList(f.f13276e);
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f13272a;
            if (i7 >= bArr.length) {
                return ((f) Collections.min(collectionSingletonList, new a())).i(this.f13272a);
            }
            int i8 = i7 + 1;
            byte b6 = i8 < bArr.length ? bArr[i8] : (byte) 0;
            byte b7 = bArr[i7];
            if (b7 != 13) {
                if (b7 != 44) {
                    if (b7 != 46) {
                        i6 = (b7 == 58 && b6 == 32) ? 5 : 0;
                    } else if (b6 == 32) {
                        i6 = 3;
                    }
                } else if (b6 == 32) {
                    i6 = 4;
                }
            } else if (b6 == 10) {
                i6 = 2;
            }
            if (i6 > 0) {
                collectionSingletonList = f(collectionSingletonList, i7, i6);
                i7 = i8;
            } else {
                collectionSingletonList = e(collectionSingletonList, i7);
            }
            i7++;
        }
    }
}
