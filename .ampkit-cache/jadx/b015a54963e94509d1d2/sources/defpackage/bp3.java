package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.da1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class bp3 implements da1 {
    private static final String u = "bp3";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ColorInt
    private int[] f2206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColorInt
    private final int[] f2207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final da1.a f2208c;
    private ByteBuffer d;
    private byte[] e;
    private short[] f;
    private byte[] g;
    private byte[] h;
    private byte[] i;

    @ColorInt
    private int[] j;
    private int k;
    private ka1 l;
    private Bitmap m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;

    @Nullable
    private Boolean s;

    @NonNull
    private Bitmap.Config t;

    public bp3(@NonNull da1.a aVar, ka1 ka1Var, ByteBuffer byteBuffer, int i) {
        this(aVar);
        q(ka1Var, byteBuffer, i);
    }

    @ColorInt
    private int i(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.p + i; i9++) {
            byte[] bArr = this.i;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f2206a[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.p + i11; i12++) {
            byte[] bArr2 = this.i;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f2206a[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    private void j(ia1 ia1Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.j;
        int i6 = ia1Var.d;
        int i7 = this.p;
        int i8 = i6 / i7;
        int i9 = ia1Var.f22148b / i7;
        int i10 = ia1Var.f22149c / i7;
        int i11 = ia1Var.f22147a / i7;
        boolean z = this.k == 0;
        int i12 = this.r;
        int i13 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.f2206a;
        Boolean bool = this.s;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < i8) {
            Boolean bool2 = bool;
            if (ia1Var.e) {
                if (i15 >= i8) {
                    int i18 = i17 + 1;
                    i = i8;
                    if (i18 == 2) {
                        i17 = i18;
                        i15 = 4;
                    } else if (i18 == 3) {
                        i17 = i18;
                        i15 = 2;
                        i14 = 4;
                    } else if (i18 != 4) {
                        i17 = i18;
                    } else {
                        i17 = i18;
                        i15 = 1;
                        i14 = 2;
                    }
                } else {
                    i = i8;
                }
                i2 = i15 + i14;
            } else {
                i = i8;
                i2 = i15;
                i15 = i16;
            }
            int i19 = i15 + i9;
            boolean z2 = i7 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i16 * i7 * ia1Var.f22149c;
                if (z2) {
                    int i25 = i21;
                    while (i25 < i22) {
                        int i26 = i9;
                        int i27 = iArr2[bArr[i24] & 255];
                        if (i27 != 0) {
                            iArr[i25] = i27;
                        } else if (z && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i24 += i7;
                        i25++;
                        i9 = i26;
                    }
                } else {
                    i5 = i9;
                    int i28 = ((i22 - i21) * i7) + i24;
                    int i29 = i21;
                    while (true) {
                        i4 = i10;
                        if (i29 < i22) {
                            int i30 = i(i24, i28, ia1Var.f22149c);
                            if (i30 != 0) {
                                iArr[i29] = i30;
                            } else if (z && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i24 += i7;
                            i29++;
                            i10 = i4;
                        }
                    }
                    bool = bool2;
                    i16++;
                    i9 = i5;
                    i8 = i;
                    i10 = i4;
                    i15 = i3;
                }
            } else {
                i3 = i2;
            }
            i5 = i9;
            i4 = i10;
            bool = bool2;
            i16++;
            i9 = i5;
            i8 = i;
            i10 = i4;
            i15 = i3;
        }
        Boolean bool3 = bool;
        if (this.s == null) {
            this.s = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private void k(ia1 ia1Var) {
        ia1 ia1Var2 = ia1Var;
        int[] iArr = this.j;
        int i = ia1Var2.d;
        int i2 = ia1Var2.f22148b;
        int i3 = ia1Var2.f22149c;
        int i4 = ia1Var2.f22147a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.f2206a;
        int i6 = 0;
        byte b2 = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = ia1Var2.f22149c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b3 = bArr[i11];
                int i13 = i;
                int i14 = b3 & 255;
                if (i14 != b2) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b2 = b3;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            ia1Var2 = ia1Var;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b2 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void l(ia1 ia1Var) {
        int i;
        int i2;
        short s;
        bp3 bp3Var = this;
        if (ia1Var != null) {
            bp3Var.d.position(ia1Var.j);
        }
        if (ia1Var == null) {
            ka1 ka1Var = bp3Var.l;
            i = ka1Var.f;
            i2 = ka1Var.g;
        } else {
            i = ia1Var.f22149c;
            i2 = ia1Var.d;
        }
        int i3 = i * i2;
        byte[] bArr = bp3Var.i;
        if (bArr == null || bArr.length < i3) {
            bp3Var.i = bp3Var.f2208c.b(i3);
        }
        byte[] bArr2 = bp3Var.i;
        if (bp3Var.f == null) {
            bp3Var.f = new short[4096];
        }
        short[] sArr = bp3Var.f;
        if (bp3Var.g == null) {
            bp3Var.g = new byte[4096];
        }
        byte[] bArr3 = bp3Var.g;
        if (bp3Var.h == null) {
            bp3Var.h = new byte[4097];
        }
        byte[] bArr4 = bp3Var.h;
        int iP = p();
        int i4 = 1 << iP;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iP + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = bp3Var.e;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int iO = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            if (i9 >= i3) {
                break;
            }
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    bp3Var.o = 3;
                    break;
                }
                i14 = 0;
            }
            i16 += (bArr5[i14] & 255) << i15;
            i14++;
            iO--;
            int i21 = i15 + 8;
            int i22 = i12;
            int i23 = i11;
            int i24 = i18;
            int i25 = i7;
            int i26 = i19;
            while (true) {
                if (i21 < i23) {
                    i18 = i24;
                    i12 = i22;
                    i15 = i21;
                    bp3Var = this;
                    i19 = i26;
                    i7 = i25;
                    i11 = i23;
                    break;
                }
                int i27 = i6;
                int i28 = i16 & i13;
                i16 >>= i23;
                i21 -= i23;
                if (i28 == i4) {
                    i13 = i8;
                    i23 = i25;
                    i22 = i27;
                    i6 = i22;
                    i24 = -1;
                } else {
                    if (i28 == i5) {
                        i15 = i21;
                        i19 = i26;
                        i12 = i22;
                        i7 = i25;
                        i6 = i27;
                        i18 = i24;
                        i11 = i23;
                        bp3Var = this;
                        break;
                    }
                    if (i24 == -1) {
                        bArr2[i17] = bArr3[i28];
                        i17++;
                        i9++;
                        i24 = i28;
                        i26 = i24;
                        i6 = i27;
                        i21 = i21;
                    } else {
                        if (i28 >= i22) {
                            bArr4[i20] = (byte) i26;
                            i20++;
                            s = i24;
                        } else {
                            s = i28;
                        }
                        while (s >= i4) {
                            bArr4[i20] = bArr3[s];
                            i20++;
                            s = sArr[s];
                        }
                        i26 = bArr3[s] & 255;
                        byte b2 = (byte) i26;
                        bArr2[i17] = b2;
                        while (true) {
                            i17++;
                            i9++;
                            if (i20 <= 0) {
                                break;
                            }
                            i20--;
                            bArr2[i17] = bArr4[i20];
                        }
                        byte[] bArr6 = bArr4;
                        if (i22 < 4096) {
                            sArr[i22] = (short) i24;
                            bArr3[i22] = b2;
                            i22++;
                            if ((i22 & i13) == 0 && i22 < 4096) {
                                i23++;
                                i13 += i22;
                            }
                        }
                        i24 = i28;
                        i6 = i27;
                        i21 = i21;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i17, i3, (byte) 0);
    }

    private Bitmap n() {
        Boolean bool = this.s;
        Bitmap bitmapC = this.f2208c.c(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.d;
        byteBuffer.get(this.e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.d.get() & 255;
    }

    private Bitmap r(ia1 ia1Var, ia1 ia1Var2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (ia1Var2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.f2208c.a(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (ia1Var2 != null && ia1Var2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (ia1Var2 != null && (i2 = ia1Var2.g) > 0) {
            if (i2 == 2) {
                if (!ia1Var.f) {
                    ka1 ka1Var = this.l;
                    int i4 = ka1Var.l;
                    if (ia1Var.k == null || ka1Var.j != ia1Var.h) {
                        i3 = i4;
                    }
                }
                int i5 = ia1Var2.d;
                int i6 = this.p;
                int i7 = i5 / i6;
                int i8 = ia1Var2.f22148b / i6;
                int i9 = ia1Var2.f22149c / i6;
                int i10 = ia1Var2.f22147a / i6;
                int i11 = this.r;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i16 = this.r;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.q);
            }
        }
        l(ia1Var);
        if (ia1Var.e || this.p != 1) {
            j(ia1Var);
        } else {
            k(ia1Var);
        }
        if (this.n && ((i = ia1Var.g) == 0 || i == 1)) {
            if (this.m == null) {
                this.m = n();
            }
            Bitmap bitmap3 = this.m;
            int i17 = this.r;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.q);
        }
        Bitmap bitmapN = n();
        int i18 = this.r;
        bitmapN.setPixels(iArr, 0, i18, 0, 0, i18, this.q);
        return bitmapN;
    }

    @Override // defpackage.da1
    @Nullable
    public synchronized Bitmap a() {
        if (this.l.f23304c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.l.f23304c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (i != 1 && i != 2) {
            this.o = 0;
            if (this.e == null) {
                this.e = this.f2208c.b(255);
            }
            ia1 ia1Var = this.l.e.get(this.k);
            int i2 = this.k - 1;
            ia1 ia1Var2 = i2 >= 0 ? this.l.e.get(i2) : null;
            int[] iArr = ia1Var.k;
            if (iArr == null) {
                iArr = this.l.f23302a;
            }
            this.f2206a = iArr;
            if (iArr == null) {
                String str2 = u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (ia1Var.f) {
                System.arraycopy(iArr, 0, this.f2207b, 0, iArr.length);
                int[] iArr2 = this.f2207b;
                this.f2206a = iArr2;
                iArr2[ia1Var.h] = 0;
                if (ia1Var.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return r(ia1Var, ia1Var2);
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // defpackage.da1
    public void b() {
        this.k = (this.k + 1) % this.l.f23304c;
    }

    @Override // defpackage.da1
    public int c() {
        return this.l.f23304c;
    }

    @Override // defpackage.da1
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.f2208c.e(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.f2208c.f(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.f2208c.a(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.f2208c.e(bArr2);
        }
    }

    @Override // defpackage.da1
    public void d(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // defpackage.da1
    public int e() {
        int i;
        if (this.l.f23304c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return m(i);
    }

    @Override // defpackage.da1
    public void f() {
        this.k = -1;
    }

    @Override // defpackage.da1
    public int g() {
        return this.k;
    }

    @Override // defpackage.da1
    @NonNull
    public ByteBuffer getData() {
        return this.d;
    }

    @Override // defpackage.da1
    public int h() {
        return this.d.limit() + this.i.length + (this.j.length * 4);
    }

    public int m(int i) {
        if (i >= 0) {
            ka1 ka1Var = this.l;
            if (i < ka1Var.f23304c) {
                return ka1Var.e.get(i).i;
            }
        }
        return -1;
    }

    public synchronized void q(@NonNull ka1 ka1Var, @NonNull ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int iHighestOneBit = Integer.highestOneBit(i);
        this.o = 0;
        this.l = ka1Var;
        this.k = -1;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.d = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.d.order(ByteOrder.LITTLE_ENDIAN);
        this.n = false;
        Iterator<ia1> it = ka1Var.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().g == 3) {
                this.n = true;
                break;
            }
        }
        this.p = iHighestOneBit;
        int i2 = ka1Var.f;
        this.r = i2 / iHighestOneBit;
        int i3 = ka1Var.g;
        this.q = i3 / iHighestOneBit;
        this.i = this.f2208c.b(i2 * i3);
        this.j = this.f2208c.d(this.r * this.q);
    }

    public bp3(@NonNull da1.a aVar) {
        this.f2207b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.f2208c = aVar;
        this.l = new ka1();
    }
}
