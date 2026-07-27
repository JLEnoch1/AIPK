package b4;

/* JADX INFO: loaded from: classes.dex */
abstract class d {
    static int a(b bVar) {
        return b(bVar, true) + b(bVar, false);
    }

    private static int b(b bVar, boolean z5) {
        int iD = z5 ? bVar.d() : bVar.e();
        int iE = z5 ? bVar.e() : bVar.d();
        byte[][] bArrC = bVar.c();
        int i6 = 0;
        for (int i7 = 0; i7 < iD; i7++) {
            byte b6 = -1;
            int i8 = 0;
            for (int i9 = 0; i9 < iE; i9++) {
                byte b7 = z5 ? bArrC[i7][i9] : bArrC[i9][i7];
                if (b7 == b6) {
                    i8++;
                } else {
                    if (i8 >= 5) {
                        i6 += (i8 - 5) + 3;
                    }
                    b6 = b7;
                    i8 = 1;
                }
            }
            if (i8 >= 5) {
                i6 += (i8 - 5) + 3;
            }
        }
        return i6;
    }

    static int c(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i6 = 0;
        for (int i7 = 0; i7 < iD - 1; i7++) {
            byte[] bArr = bArrC[i7];
            int i8 = 0;
            while (i8 < iE - 1) {
                byte b6 = bArr[i8];
                int i9 = i8 + 1;
                if (b6 == bArr[i9]) {
                    byte[] bArr2 = bArrC[i7 + 1];
                    if (b6 == bArr2[i8] && b6 == bArr2[i9]) {
                        i6++;
                    }
                }
                i8 = i9;
            }
        }
        return i6 * 3;
    }

    static int d(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i6 = 0;
        for (int i7 = 0; i7 < iD; i7++) {
            for (int i8 = 0; i8 < iE; i8++) {
                byte[] bArr = bArrC[i7];
                int i9 = i8 + 6;
                if (i9 < iE && bArr[i8] == 1 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 1 && bArr[i8 + 3] == 1 && bArr[i8 + 4] == 1 && bArr[i8 + 5] == 0 && bArr[i9] == 1 && (g(bArr, i8 - 4, i8) || g(bArr, i8 + 7, i8 + 11))) {
                    i6++;
                }
                int i10 = i7 + 6;
                if (i10 < iD && bArrC[i7][i8] == 1 && bArrC[i7 + 1][i8] == 0 && bArrC[i7 + 2][i8] == 1 && bArrC[i7 + 3][i8] == 1 && bArrC[i7 + 4][i8] == 1 && bArrC[i7 + 5][i8] == 0 && bArrC[i10][i8] == 1 && (h(bArrC, i8, i7 - 4, i7) || h(bArrC, i8, i7 + 7, i7 + 11))) {
                    i6++;
                }
            }
        }
        return i6 * 40;
    }

    static int e(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i6 = 0;
        for (int i7 = 0; i7 < iD; i7++) {
            byte[] bArr = bArrC[i7];
            for (int i8 = 0; i8 < iE; i8++) {
                if (bArr[i8] == 1) {
                    i6++;
                }
            }
        }
        int iD2 = bVar.d() * bVar.e();
        return ((Math.abs((i6 << 1) - iD2) * 10) / iD2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static boolean f(int i6, int i7, int i8) {
        int i9;
        int i10;
        switch (i6) {
            case 0:
                i8 += i7;
                i9 = i8 & 1;
                return i9 != 0;
            case 1:
                i9 = i8 & 1;
                if (i9 != 0) {
                }
                break;
            case 2:
                i9 = i7 % 3;
                if (i9 != 0) {
                }
                break;
            case 3:
                i9 = (i8 + i7) % 3;
                if (i9 != 0) {
                }
                break;
            case 4:
                i8 /= 2;
                i7 /= 3;
                i8 += i7;
                i9 = i8 & 1;
                if (i9 != 0) {
                }
                break;
            case 5:
                int i11 = i8 * i7;
                i9 = (i11 & 1) + (i11 % 3);
                if (i9 != 0) {
                }
                break;
            case 6:
                int i12 = i8 * i7;
                i10 = (i12 & 1) + (i12 % 3);
                i9 = i10 & 1;
                if (i9 != 0) {
                }
                break;
            case 7:
                i10 = ((i8 * i7) % 3) + ((i8 + i7) & 1);
                i9 = i10 & 1;
                if (i9 != 0) {
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i6);
        }
    }

    private static boolean g(byte[] bArr, int i6, int i7) {
        int iMin = Math.min(i7, bArr.length);
        for (int iMax = Math.max(i6, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean h(byte[][] bArr, int i6, int i7, int i8) {
        int iMin = Math.min(i8, bArr.length);
        for (int iMax = Math.max(i7, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i6] == 1) {
                return false;
            }
        }
        return true;
    }
}
