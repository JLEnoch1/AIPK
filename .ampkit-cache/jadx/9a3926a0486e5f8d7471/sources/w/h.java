package w;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f14108b;

        a() {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f14109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f14110b;

        b(char c6, float[] fArr) {
            this.f14109a = c6;
            this.f14110b = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void a(Path path, float[] fArr, char c6, char c7, float[] fArr2) {
            int i6;
            int i7;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            char c8 = c7;
            float f14 = fArr[0];
            float f15 = fArr[1];
            float f16 = fArr[2];
            float f17 = fArr[3];
            float f18 = fArr[4];
            float f19 = fArr[5];
            switch (c8) {
                case 'A':
                case 'a':
                    i6 = 7;
                    break;
                case 'C':
                case 'c':
                    i6 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i6 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i6 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i6 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f18, f19);
                    f14 = f18;
                    f16 = f14;
                    f15 = f19;
                    f17 = f15;
                    i6 = 2;
                    break;
            }
            float f20 = f14;
            float f21 = f15;
            float f22 = f18;
            float f23 = f19;
            int i8 = 0;
            char c9 = c6;
            while (i8 < fArr2.length) {
                if (c8 != 'A') {
                    if (c8 == 'C') {
                        i7 = i8;
                        int i9 = i7 + 2;
                        int i10 = i7 + 3;
                        int i11 = i7 + 4;
                        int i12 = i7 + 5;
                        path.cubicTo(fArr2[i7 + 0], fArr2[i7 + 1], fArr2[i9], fArr2[i10], fArr2[i11], fArr2[i12]);
                        f20 = fArr2[i11];
                        float f24 = fArr2[i12];
                        float f25 = fArr2[i9];
                        float f26 = fArr2[i10];
                        f21 = f24;
                        f17 = f26;
                        f16 = f25;
                    } else if (c8 == 'H') {
                        i7 = i8;
                        int i13 = i7 + 0;
                        path.lineTo(fArr2[i13], f21);
                        f20 = fArr2[i13];
                    } else if (c8 == 'Q') {
                        i7 = i8;
                        int i14 = i7 + 0;
                        int i15 = i7 + 1;
                        int i16 = i7 + 2;
                        int i17 = i7 + 3;
                        path.quadTo(fArr2[i14], fArr2[i15], fArr2[i16], fArr2[i17]);
                        float f27 = fArr2[i14];
                        float f28 = fArr2[i15];
                        f20 = fArr2[i16];
                        f21 = fArr2[i17];
                        f16 = f27;
                        f17 = f28;
                    } else if (c8 == 'V') {
                        i7 = i8;
                        int i18 = i7 + 0;
                        path.lineTo(f20, fArr2[i18]);
                        f21 = fArr2[i18];
                    } else if (c8 != 'a') {
                        if (c8 != 'c') {
                            if (c8 == 'h') {
                                int i19 = i8 + 0;
                                path.rLineTo(fArr2[i19], 0.0f);
                                f20 += fArr2[i19];
                            } else if (c8 != 'q') {
                                if (c8 == 'v') {
                                    int i20 = i8 + 0;
                                    path.rLineTo(0.0f, fArr2[i20]);
                                    f9 = fArr2[i20];
                                } else if (c8 == 'L') {
                                    int i21 = i8 + 0;
                                    int i22 = i8 + 1;
                                    path.lineTo(fArr2[i21], fArr2[i22]);
                                    f20 = fArr2[i21];
                                    f21 = fArr2[i22];
                                } else if (c8 == 'M') {
                                    f20 = fArr2[i8 + 0];
                                    f21 = fArr2[i8 + 1];
                                    if (i8 > 0) {
                                        path.lineTo(f20, f21);
                                    } else {
                                        path.moveTo(f20, f21);
                                        i7 = i8;
                                        f23 = f21;
                                        f22 = f20;
                                    }
                                } else if (c8 == 'S') {
                                    if (c9 == 'c' || c9 == 's' || c9 == 'C' || c9 == 'S') {
                                        f20 = (f20 * 2.0f) - f16;
                                        f21 = (f21 * 2.0f) - f17;
                                    }
                                    float f29 = f21;
                                    int i23 = i8 + 0;
                                    int i24 = i8 + 1;
                                    int i25 = i8 + 2;
                                    int i26 = i8 + 3;
                                    path.cubicTo(f20, f29, fArr2[i23], fArr2[i24], fArr2[i25], fArr2[i26]);
                                    f6 = fArr2[i23];
                                    f7 = fArr2[i24];
                                    f20 = fArr2[i25];
                                    f21 = fArr2[i26];
                                    f16 = f6;
                                    f17 = f7;
                                } else if (c8 == 'T') {
                                    if (c9 == 'q' || c9 == 't' || c9 == 'Q' || c9 == 'T') {
                                        f20 = (f20 * 2.0f) - f16;
                                        f21 = (f21 * 2.0f) - f17;
                                    }
                                    int i27 = i8 + 0;
                                    int i28 = i8 + 1;
                                    path.quadTo(f20, f21, fArr2[i27], fArr2[i28]);
                                    float f30 = fArr2[i27];
                                    float f31 = fArr2[i28];
                                    i7 = i8;
                                    f17 = f21;
                                    f16 = f20;
                                    f20 = f30;
                                    f21 = f31;
                                } else if (c8 == 'l') {
                                    int i29 = i8 + 0;
                                    int i30 = i8 + 1;
                                    path.rLineTo(fArr2[i29], fArr2[i30]);
                                    f20 += fArr2[i29];
                                    f9 = fArr2[i30];
                                } else if (c8 == 'm') {
                                    float f32 = fArr2[i8 + 0];
                                    f20 += f32;
                                    float f33 = fArr2[i8 + 1];
                                    f21 += f33;
                                    if (i8 > 0) {
                                        path.rLineTo(f32, f33);
                                    } else {
                                        path.rMoveTo(f32, f33);
                                        i7 = i8;
                                        f23 = f21;
                                        f22 = f20;
                                    }
                                } else if (c8 == 's') {
                                    if (c9 == 'c' || c9 == 's' || c9 == 'C' || c9 == 'S') {
                                        float f34 = f20 - f16;
                                        f10 = f21 - f17;
                                        f11 = f34;
                                    } else {
                                        f11 = 0.0f;
                                        f10 = 0.0f;
                                    }
                                    int i31 = i8 + 0;
                                    int i32 = i8 + 1;
                                    int i33 = i8 + 2;
                                    int i34 = i8 + 3;
                                    path.rCubicTo(f11, f10, fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f6 = fArr2[i31] + f20;
                                    f7 = fArr2[i32] + f21;
                                    f20 += fArr2[i33];
                                    f8 = fArr2[i34];
                                } else if (c8 == 't') {
                                    if (c9 == 'q' || c9 == 't' || c9 == 'Q' || c9 == 'T') {
                                        f12 = f20 - f16;
                                        f13 = f21 - f17;
                                    } else {
                                        f13 = 0.0f;
                                        f12 = 0.0f;
                                    }
                                    int i35 = i8 + 0;
                                    int i36 = i8 + 1;
                                    path.rQuadTo(f12, f13, fArr2[i35], fArr2[i36]);
                                    float f35 = f12 + f20;
                                    float f36 = f13 + f21;
                                    f20 += fArr2[i35];
                                    f21 += fArr2[i36];
                                    f17 = f36;
                                    f16 = f35;
                                }
                                f21 += f9;
                            } else {
                                int i37 = i8 + 0;
                                int i38 = i8 + 1;
                                int i39 = i8 + 2;
                                int i40 = i8 + 3;
                                path.rQuadTo(fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                f6 = fArr2[i37] + f20;
                                f7 = fArr2[i38] + f21;
                                f20 += fArr2[i39];
                                f8 = fArr2[i40];
                            }
                            i7 = i8;
                        } else {
                            int i41 = i8 + 2;
                            int i42 = i8 + 3;
                            int i43 = i8 + 4;
                            int i44 = i8 + 5;
                            path.rCubicTo(fArr2[i8 + 0], fArr2[i8 + 1], fArr2[i41], fArr2[i42], fArr2[i43], fArr2[i44]);
                            f6 = fArr2[i41] + f20;
                            f7 = fArr2[i42] + f21;
                            f20 += fArr2[i43];
                            f8 = fArr2[i44];
                        }
                        f21 += f8;
                        f16 = f6;
                        f17 = f7;
                        i7 = i8;
                    } else {
                        int i45 = i8 + 5;
                        int i46 = i8 + 6;
                        i7 = i8;
                        c(path, f20, f21, fArr2[i45] + f20, fArr2[i46] + f21, fArr2[i8 + 0], fArr2[i8 + 1], fArr2[i8 + 2], fArr2[i8 + 3] != 0.0f, fArr2[i8 + 4] != 0.0f);
                        f20 += fArr2[i45];
                        f21 += fArr2[i46];
                    }
                    i8 = i7 + i6;
                    c9 = c7;
                    c8 = c9;
                } else {
                    i7 = i8;
                    int i47 = i7 + 5;
                    int i48 = i7 + 6;
                    c(path, f20, f21, fArr2[i47], fArr2[i48], fArr2[i7 + 0], fArr2[i7 + 1], fArr2[i7 + 2], fArr2[i7 + 3] != 0.0f, fArr2[i7 + 4] != 0.0f);
                    f20 = fArr2[i47];
                    f21 = fArr2[i48];
                }
                f17 = f21;
                f16 = f20;
                i8 = i7 + i6;
                c9 = c7;
                c8 = c9;
            }
            fArr[0] = f20;
            fArr[1] = f21;
            fArr[2] = f16;
            fArr[3] = f17;
            fArr[4] = f22;
            fArr[5] = f23;
        }

        private static void b(Path path, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
            double d15 = d8;
            int iCeil = (int) Math.ceil(Math.abs((d14 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d12);
            double dSin = Math.sin(d12);
            double dCos2 = Math.cos(d13);
            double dSin2 = Math.sin(d13);
            double d16 = -d15;
            double d17 = d16 * dCos;
            double d18 = d9 * dSin;
            double d19 = (d17 * dSin2) - (d18 * dCos2);
            double d20 = d16 * dSin;
            double d21 = d9 * dCos;
            double d22 = (dSin2 * d20) + (dCos2 * d21);
            double d23 = d14 / ((double) iCeil);
            double d24 = d13;
            double d25 = d22;
            double d26 = d19;
            int i6 = 0;
            double d27 = d10;
            double d28 = d11;
            while (i6 < iCeil) {
                double d29 = d24 + d23;
                double dSin3 = Math.sin(d29);
                double dCos3 = Math.cos(d29);
                double d30 = (d6 + ((d15 * dCos) * dCos3)) - (d18 * dSin3);
                double d31 = d7 + (d15 * dSin * dCos3) + (d21 * dSin3);
                double d32 = (d17 * dSin3) - (d18 * dCos3);
                double d33 = (dSin3 * d20) + (dCos3 * d21);
                double d34 = d29 - d24;
                double dTan = Math.tan(d34 / 2.0d);
                double dSin4 = (Math.sin(d34) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d35 = d27 + (d26 * dSin4);
                double d36 = dCos;
                double d37 = dSin;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d35, (float) (d28 + (d25 * dSin4)), (float) (d30 - (dSin4 * d32)), (float) (d31 - (dSin4 * d33)), (float) d30, (float) d31);
                i6++;
                d23 = d23;
                dSin = d37;
                d27 = d30;
                d20 = d20;
                dCos = d36;
                d24 = d29;
                d25 = d33;
                d26 = d32;
                iCeil = iCeil;
                d28 = d31;
                d15 = d8;
            }
        }

        private static void c(Path path, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z5, boolean z6) {
            double d6;
            double d7;
            double radians = Math.toRadians(f12);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d8 = f6;
            double d9 = d8 * dCos;
            double d10 = f7;
            double d11 = f10;
            double d12 = (d9 + (d10 * dSin)) / d11;
            double d13 = (((double) (-f6)) * dSin) + (d10 * dCos);
            double d14 = f11;
            double d15 = d13 / d14;
            double d16 = f9;
            double d17 = ((((double) f8) * dCos) + (d16 * dSin)) / d11;
            double d18 = ((((double) (-f8)) * dSin) + (d16 * dCos)) / d14;
            double d19 = d12 - d17;
            double d20 = d15 - d18;
            double d21 = (d12 + d17) / 2.0d;
            double d22 = (d15 + d18) / 2.0d;
            double d23 = (d19 * d19) + (d20 * d20);
            if (d23 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d24 = (1.0d / d23) - 0.25d;
            if (d24 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d23);
                float fSqrt = (float) (Math.sqrt(d23) / 1.99999d);
                c(path, f6, f7, f8, f9, f10 * fSqrt, f11 * fSqrt, f12, z5, z6);
                return;
            }
            double dSqrt = Math.sqrt(d24);
            double d25 = d19 * dSqrt;
            double d26 = dSqrt * d20;
            if (z5 == z6) {
                d6 = d21 - d26;
                d7 = d22 + d25;
            } else {
                d6 = d21 + d26;
                d7 = d22 - d25;
            }
            double dAtan2 = Math.atan2(d15 - d7, d12 - d6);
            double dAtan22 = Math.atan2(d18 - d7, d17 - d6) - dAtan2;
            if (z6 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d27 = d6 * d11;
            double d28 = d7 * d14;
            b(path, (d27 * dCos) - (d28 * dSin), (d27 * dSin) + (d28 * dCos), d11, d14, d8, d10, radians, dAtan2, dAtan22);
        }

        public static void e(b[] bVarArr, Path path) {
            float[] fArr = new float[6];
            char c6 = 'm';
            for (int i6 = 0; i6 < bVarArr.length; i6++) {
                b bVar = bVarArr[i6];
                a(path, fArr, c6, bVar.f14109a, bVar.f14110b);
                c6 = bVarArr[i6].f14109a;
            }
        }

        public void d(b bVar, b bVar2, float f6) {
            this.f14109a = bVar.f14109a;
            int i6 = 0;
            while (true) {
                float[] fArr = bVar.f14110b;
                if (i6 >= fArr.length) {
                    return;
                }
                this.f14110b[i6] = (fArr[i6] * (1.0f - f6)) + (bVar2.f14110b[i6] * f6);
                i6++;
            }
        }

        b(b bVar) {
            this.f14109a = bVar.f14109a;
            float[] fArr = bVar.f14110b;
            this.f14110b = h.c(fArr, 0, fArr.length);
        }
    }

    private static void a(ArrayList arrayList, char c6, float[] fArr) {
        arrayList.add(new b(c6, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            b bVar = bVarArr[i6];
            char c6 = bVar.f14109a;
            b bVar2 = bVarArr2[i6];
            if (c6 != bVar2.f14109a || bVar.f14110b.length != bVar2.f14110b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i6, int i7) {
        if (i6 > i7) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i6 < 0 || i6 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i8 = i7 - i6;
        int iMin = Math.min(i8, length - i6);
        float[] fArr2 = new float[i8];
        System.arraycopy(fArr, i6, fArr2, 0, iMin);
        return fArr2;
    }

    public static b[] d(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = 1;
        int i7 = 0;
        while (i6 < str.length()) {
            int i8 = i(str, i6);
            String strTrim = str.substring(i7, i8).trim();
            if (strTrim.length() > 0) {
                a(arrayList, strTrim.charAt(0), h(strTrim));
            }
            i7 = i8;
            i6 = i8 + 1;
        }
        if (i6 - i7 == 1 && i7 < str.length()) {
            a(arrayList, str.charAt(i7), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[arrayList.size()]);
    }

    public static Path e(String str) {
        Path path = new Path();
        b[] bVarArrD = d(str);
        if (bVarArrD == null) {
            return null;
        }
        try {
            b.e(bVarArrD, path);
            return path;
        } catch (RuntimeException e6) {
            throw new RuntimeException("Error in parsing " + str, e6);
        }
    }

    public static b[] f(b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            bVarArr2[i6] = new b(bVarArr[i6]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r2 == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038 A[LOOP:0: B:3:0x0007->B:24:0x0038, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void g(String str, int i6, a aVar) {
        aVar.f14108b = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        for (int i7 = i6; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == ' ') {
                z5 = false;
                z7 = true;
                if (z7) {
                }
            } else {
                if (cCharAt != 'E' && cCharAt != 'e') {
                    switch (cCharAt) {
                        case ',':
                            break;
                        case '-':
                            if (i7 != i6) {
                            }
                            z5 = false;
                            break;
                        case '.':
                            if (!z6) {
                                z5 = false;
                                z6 = true;
                            }
                            aVar.f14108b = true;
                            z5 = false;
                            z7 = true;
                            break;
                        default:
                            z5 = false;
                            break;
                    }
                } else {
                    z5 = true;
                }
                if (z7) {
                }
            }
            aVar.f14107a = i7;
        }
        aVar.f14107a = i7;
    }

    private static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i6 = 1;
            int i7 = 0;
            while (i6 < length) {
                g(str, i6, aVar);
                int i8 = aVar.f14107a;
                if (i6 < i8) {
                    fArr[i7] = Float.parseFloat(str.substring(i6, i8));
                    i7++;
                }
                i6 = aVar.f14108b ? i8 : i8 + 1;
            }
            return c(fArr, 0, i7);
        } catch (NumberFormatException e6) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e6);
        }
    }

    private static int i(String str, int i6) {
        while (i6 < str.length()) {
            char cCharAt = str.charAt(i6);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i6;
            }
            i6++;
        }
        return i6;
    }

    public static void j(b[] bVarArr, b[] bVarArr2) {
        for (int i6 = 0; i6 < bVarArr2.length; i6++) {
            bVarArr[i6].f14109a = bVarArr2[i6].f14109a;
            int i7 = 0;
            while (true) {
                float[] fArr = bVarArr2[i6].f14110b;
                if (i7 < fArr.length) {
                    bVarArr[i6].f14110b[i7] = fArr[i7];
                    i7++;
                }
            }
        }
    }
}
