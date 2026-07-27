package x3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n {

    private enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static int f(CharSequence charSequence, int i6, int i7) {
        a aVarG;
        a aVarG2;
        char cCharAt;
        a aVarG3 = g(charSequence, i6);
        a aVar = a.ONE_DIGIT;
        if (aVarG3 == aVar) {
            return 100;
        }
        a aVar2 = a.UNCODABLE;
        if (aVarG3 == aVar2) {
            return (i6 >= charSequence.length() || ((cCharAt = charSequence.charAt(i6)) >= ' ' && (i7 != 101 || cCharAt >= '`'))) ? 100 : 101;
        }
        if (i7 == 99) {
            return 99;
        }
        if (i7 != 100) {
            if (aVarG3 == a.FNC_1) {
                aVarG3 = g(charSequence, i6 + 1);
            }
            return aVarG3 == a.TWO_DIGITS ? 99 : 100;
        }
        a aVar3 = a.FNC_1;
        if (aVarG3 == aVar3 || (aVarG = g(charSequence, i6 + 2)) == aVar2 || aVarG == aVar) {
            return 100;
        }
        if (aVarG == aVar3) {
            return g(charSequence, i6 + 3) == a.TWO_DIGITS ? 99 : 100;
        }
        int i8 = i6 + 4;
        while (true) {
            aVarG2 = g(charSequence, i8);
            if (aVarG2 != a.TWO_DIGITS) {
                break;
            }
            i8 += 2;
        }
        return aVarG2 == a.ONE_DIGIT ? 100 : 99;
    }

    private static a g(CharSequence charSequence, int i6) {
        int length = charSequence.length();
        if (i6 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i6);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i7 = i6 + 1;
        if (i7 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i7);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // x3.n, com.google.zxing.r
    public s3.b a(String str, com.google.zxing.a aVar, int i6, int i7, Map map) {
        if (aVar == com.google.zxing.a.CODE_128) {
            return super.a(str, aVar, i6, i7, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got " + aVar);
    }

    @Override // x3.n
    public boolean[] c(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
        }
        int iB = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = str.charAt(i6);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: " + cCharAt);
                    }
                    break;
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1;
        while (true) {
            int i11 = 103;
            if (i7 >= length) {
                int[][] iArr = c.f14615a;
                arrayList.add(iArr[i8 % 103]);
                arrayList.add(iArr[106]);
                int i12 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i13 : iArr2) {
                        i12 += i13;
                    }
                }
                boolean[] zArr = new boolean[i12];
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    iB += n.b(zArr, iB, (int[]) it.next(), true);
                }
                return zArr;
            }
            int iF = f(str, i7, i9);
            int iCharAt = 100;
            if (iF == i9) {
                switch (str.charAt(i7)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i9 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i9 == 100) {
                            iCharAt = str.charAt(i7) - ' ';
                        } else if (i9 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i7, i7 + 2));
                            i7++;
                        } else {
                            iCharAt = str.charAt(i7) - ' ';
                            if (iCharAt < 0) {
                                iCharAt += 96;
                            }
                        }
                        break;
                }
                i7++;
            } else {
                if (i9 != 0) {
                    i11 = iF;
                } else if (iF == 100) {
                    i11 = 104;
                } else if (iF != 101) {
                    i11 = 105;
                }
                iCharAt = i11;
                i9 = iF;
            }
            arrayList.add(c.f14615a[iCharAt]);
            i8 += iCharAt * i10;
            if (i7 != 0) {
                i10++;
            }
        }
    }
}
