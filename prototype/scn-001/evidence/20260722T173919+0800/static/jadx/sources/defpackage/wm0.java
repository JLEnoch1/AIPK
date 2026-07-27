package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.ei;
import defpackage.h60;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class wm0 {
    private static final byte[] h = {0, 7, 8, ei.m};
    private static final byte[] i = {0, 119, -120, -1};
    private static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f27469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f27470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f27471c;
    private final b d;
    private final a e;
    private final h f;
    private Bitmap g;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f27473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f27474c;
        public final int[] d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f27472a = i;
            this.f27473b = iArr;
            this.f27474c = iArr2;
            this.d = iArr3;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27477c;
        public final int d;
        public final int e;
        public final int f;

        public b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f27475a = i;
            this.f27476b = i2;
            this.f27477c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f27479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f27480c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f27478a = i;
            this.f27479b = z;
            this.f27480c = bArr;
            this.d = bArr2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27483c;
        public final SparseArray<e> d;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.f27481a = i;
            this.f27482b = i2;
            this.f27483c = i3;
            this.d = sparseArray;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27485b;

        public e(int i, int i2) {
            this.f27484a = i;
            this.f27485b = i2;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f27487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27488c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray<g> k;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<g> sparseArray) {
            this.f27486a = i;
            this.f27487b = z;
            this.f27488c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27491c;
        public final int d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f27489a = i;
            this.f27490b = i2;
            this.f27491c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f27494c = new SparseArray<>();
        public final SparseArray<a> d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();

        @Nullable
        public b h;

        @Nullable
        public d i;

        public h(int i, int i2) {
            this.f27492a = i;
            this.f27493b = i2;
        }

        public void a() {
            this.f27494c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public wm0(int i2, int i3) {
        Paint paint = new Paint();
        this.f27469a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f27470b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f27471c = new Canvas();
        this.d = new b(719, 575, 0, 719, 0, 575);
        this.e = new a(0, c(), d(), e());
        this.f = new h(i2, i3);
    }

    private static byte[] a(int i2, int i3, bq2 bq2Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) bq2Var.h(i3);
        }
        return bArr;
    }

    private static int[] c() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    private static int[] d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = f(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = f(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] e() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = f(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH;
                if (i3 == 0) {
                    iArr[i2] = f(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = f(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = f(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = f(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int f(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083 A[LOOP:0: B:3:0x0009->B:33:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int g(defpackage.bq2 r13, int[] r14, @androidx.annotation.Nullable byte[] r15, int r16, int r17, @androidx.annotation.Nullable android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 2
            int r4 = r13.h(r3)
            r5 = 1
            if (r4 == 0) goto L14
            r11 = r2
        L12:
            r12 = 1
            goto L61
        L14:
            boolean r4 = r13.g()
            r6 = 3
            if (r4 == 0) goto L28
            int r4 = r13.h(r6)
            int r4 = r4 + r6
            int r3 = r13.h(r3)
        L24:
            r11 = r2
            r12 = r4
            r4 = r3
            goto L61
        L28:
            boolean r4 = r13.g()
            if (r4 == 0) goto L31
            r11 = r2
            r4 = 0
            goto L12
        L31:
            int r4 = r13.h(r3)
            if (r4 == 0) goto L5e
            if (r4 == r5) goto L5a
            if (r4 == r3) goto L4e
            if (r4 == r6) goto L41
            r11 = r2
            r4 = 0
        L3f:
            r12 = 0
            goto L61
        L41:
            r4 = 8
            int r4 = r13.h(r4)
            int r4 = r4 + 29
            int r3 = r13.h(r3)
            goto L24
        L4e:
            r4 = 4
            int r4 = r13.h(r4)
            int r4 = r4 + 12
            int r3 = r13.h(r3)
            goto L24
        L5a:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L61
        L5e:
            r4 = 0
            r11 = 1
            goto L3f
        L61:
            if (r12 == 0) goto L7f
            if (r8 == 0) goto L7f
            if (r15 == 0) goto L69
            r4 = r15[r4]
        L69:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L7f:
            int r10 = r10 + r12
            if (r11 == 0) goto L83
            return r10
        L83:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm0.g(bq2, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[LOOP:0: B:3:0x0009->B:36:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int h(defpackage.bq2 r13, int[] r14, @androidx.annotation.Nullable byte[] r15, int r16, int r17, @androidx.annotation.Nullable android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 4
            int r4 = r13.h(r3)
            r5 = 1
            if (r4 == 0) goto L15
            r11 = r2
        L12:
            r12 = 1
            goto L6e
        L15:
            boolean r4 = r13.g()
            r6 = 3
            if (r4 != 0) goto L2b
            int r3 = r13.h(r6)
            if (r3 == 0) goto L28
            int r3 = r3 + 2
            r11 = r2
            r12 = r3
            r4 = 0
            goto L6e
        L28:
            r4 = 0
            r11 = 1
            goto L4d
        L2b:
            boolean r4 = r13.g()
            r7 = 2
            if (r4 != 0) goto L3f
            int r4 = r13.h(r7)
            int r4 = r4 + r3
            int r3 = r13.h(r3)
        L3b:
            r11 = r2
            r12 = r4
            r4 = r3
            goto L6e
        L3f:
            int r4 = r13.h(r7)
            if (r4 == 0) goto L6b
            if (r4 == r5) goto L67
            if (r4 == r7) goto L5c
            if (r4 == r6) goto L4f
            r11 = r2
            r4 = 0
        L4d:
            r12 = 0
            goto L6e
        L4f:
            r4 = 8
            int r4 = r13.h(r4)
            int r4 = r4 + 25
            int r3 = r13.h(r3)
            goto L3b
        L5c:
            int r4 = r13.h(r3)
            int r4 = r4 + 9
            int r3 = r13.h(r3)
            goto L3b
        L67:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L6e
        L6b:
            r11 = r2
            r4 = 0
            goto L12
        L6e:
            if (r12 == 0) goto L8c
            if (r8 == 0) goto L8c
            if (r15 == 0) goto L76
            r4 = r15[r4]
        L76:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L8c:
            int r10 = r10 + r12
            if (r11 == 0) goto L90
            return r10
        L90:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm0.h(bq2, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    private static int i(bq2 bq2Var, int[] iArr, @Nullable byte[] bArr, int i2, int i3, @Nullable Paint paint, Canvas canvas) {
        boolean z;
        int iH;
        int i4 = i2;
        boolean z2 = false;
        while (true) {
            int iH2 = bq2Var.h(8);
            if (iH2 != 0) {
                z = z2;
                iH = 1;
            } else if (bq2Var.g()) {
                z = z2;
                iH = bq2Var.h(7);
                iH2 = bq2Var.h(8);
            } else {
                int iH3 = bq2Var.h(7);
                if (iH3 != 0) {
                    z = z2;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    iH2 = 0;
                    z = true;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i4, i3, i4 + iH, i3 + 1, paint);
            }
            i4 += iH;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    private static void j(byte[] bArr, int[] iArr, int i2, int i3, int i4, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        bq2 bq2Var = new bq2(bArr);
        int iG = i3;
        int i5 = i4;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (bq2Var.b() != 0) {
            int iH = bq2Var.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        if (i2 == 3) {
                            bArr3 = bArrA == null ? i : bArrA;
                        } else if (i2 != 2) {
                            bArr2 = null;
                            iG = g(bq2Var, iArr, bArr2, iG, i5, paint, canvas);
                            bq2Var.c();
                        } else {
                            bArr3 = bArrA3 == null ? h : bArrA3;
                        }
                        bArr2 = bArr3;
                        iG = g(bq2Var, iArr, bArr2, iG, i5, paint, canvas);
                        bq2Var.c();
                        break;
                    case 17:
                        iG = h(bq2Var, iArr, i2 == 3 ? bArrA2 == null ? j : bArrA2 : null, iG, i5, paint, canvas);
                        bq2Var.c();
                        break;
                    case 18:
                        iG = i(bq2Var, iArr, null, iG, i5, paint, canvas);
                        break;
                    default:
                        switch (iH) {
                            case 32:
                                bArrA3 = a(4, 4, bq2Var);
                                break;
                            case 33:
                                bArrA = a(4, 8, bq2Var);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, bq2Var);
                                break;
                        }
                        break;
                }
            } else {
                i5 += 2;
                iG = i3;
            }
        }
    }

    private static void k(c cVar, a aVar, int i2, int i3, int i4, @Nullable Paint paint, Canvas canvas) {
        int[] iArr = i2 == 3 ? aVar.d : i2 == 2 ? aVar.f27474c : aVar.f27473b;
        j(cVar.f27480c, iArr, i2, i3, i4, paint, canvas);
        j(cVar.d, iArr, i2, i3, i4 + 1, paint, canvas);
    }

    private static a l(bq2 bq2Var, int i2) {
        int iH;
        int i3;
        int iH2;
        int iH3;
        int iH4;
        int i4 = 8;
        int iH5 = bq2Var.h(8);
        bq2Var.r(8);
        int i5 = 2;
        int i6 = i2 - 2;
        int[] iArrC = c();
        int[] iArrD = d();
        int[] iArrE = e();
        while (i6 > 0) {
            int iH6 = bq2Var.h(i4);
            int iH7 = bq2Var.h(i4);
            int i7 = i6 - 2;
            int[] iArr = (iH7 & 128) != 0 ? iArrC : (iH7 & 64) != 0 ? iArrD : iArrE;
            if ((iH7 & 1) != 0) {
                iH3 = bq2Var.h(i4);
                iH4 = bq2Var.h(i4);
                iH = bq2Var.h(i4);
                iH2 = bq2Var.h(i4);
                i3 = i7 - 4;
            } else {
                int iH8 = bq2Var.h(6) << i5;
                int iH9 = bq2Var.h(4) << 4;
                iH = bq2Var.h(4) << 4;
                i3 = i7 - 2;
                iH2 = bq2Var.h(i5) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH4 = 0;
                iH = 0;
                iH2 = 255;
            }
            double d2 = iH3;
            double d3 = iH4 - 128;
            double d4 = iH - 128;
            iArr[iH6] = f((byte) (255 - (iH2 & 255)), p54.q((int) (d2 + (1.402d * d3)), 0, 255), p54.q((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), p54.q((int) (d2 + (d4 * 1.772d)), 0, 255));
            i6 = i3;
            iH5 = iH5;
            i4 = 8;
            i5 = 2;
        }
        return new a(iH5, iArrC, iArrD, iArrE);
    }

    private static b m(bq2 bq2Var) {
        int i2;
        int iH;
        int i3;
        int i4;
        bq2Var.r(4);
        boolean zG = bq2Var.g();
        bq2Var.r(3);
        int iH2 = bq2Var.h(16);
        int iH3 = bq2Var.h(16);
        if (zG) {
            int iH4 = bq2Var.h(16);
            int iH5 = bq2Var.h(16);
            int iH6 = bq2Var.h(16);
            iH = bq2Var.h(16);
            i2 = iH5;
            i4 = iH6;
            i3 = iH4;
        } else {
            i2 = iH2;
            iH = iH3;
            i3 = 0;
            i4 = 0;
        }
        return new b(iH2, iH3, i3, i2, i4, iH);
    }

    private static c n(bq2 bq2Var) {
        byte[] bArr;
        int iH = bq2Var.h(16);
        bq2Var.r(4);
        int iH2 = bq2Var.h(2);
        boolean zG = bq2Var.g();
        bq2Var.r(1);
        byte[] bArr2 = p54.f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = bq2Var.h(16);
                int iH4 = bq2Var.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    bq2Var.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    bq2Var.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        bq2Var.r(bq2Var.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d o(bq2 bq2Var, int i2) {
        int iH = bq2Var.h(8);
        int iH2 = bq2Var.h(4);
        int iH3 = bq2Var.h(2);
        bq2Var.r(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int iH4 = bq2Var.h(8);
            bq2Var.r(8);
            i3 -= 6;
            sparseArray.put(iH4, new e(bq2Var.h(16), bq2Var.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f p(bq2 bq2Var, int i2) {
        int iH;
        int iH2;
        int iH3 = bq2Var.h(8);
        bq2Var.r(4);
        boolean zG = bq2Var.g();
        bq2Var.r(3);
        int i3 = 16;
        int iH4 = bq2Var.h(16);
        int iH5 = bq2Var.h(16);
        int iH6 = bq2Var.h(3);
        int iH7 = bq2Var.h(3);
        int i4 = 2;
        bq2Var.r(2);
        int iH8 = bq2Var.h(8);
        int iH9 = bq2Var.h(8);
        int iH10 = bq2Var.h(4);
        int iH11 = bq2Var.h(2);
        bq2Var.r(2);
        int i5 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i5 > 0) {
            int iH12 = bq2Var.h(i3);
            int iH13 = bq2Var.h(i4);
            int iH14 = bq2Var.h(i4);
            int iH15 = bq2Var.h(12);
            int i6 = iH11;
            bq2Var.r(4);
            int iH16 = bq2Var.h(12);
            i5 -= 6;
            if (iH13 == 1 || iH13 == 2) {
                i5 -= 2;
                iH = bq2Var.h(8);
                iH2 = bq2Var.h(8);
            } else {
                iH = 0;
                iH2 = 0;
            }
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH, iH2));
            iH11 = i6;
            i4 = 2;
            i3 = 16;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void q(bq2 bq2Var, h hVar) {
        f fVar;
        int iH = bq2Var.h(8);
        int iH2 = bq2Var.h(16);
        int iH3 = bq2Var.h(16);
        int iD = bq2Var.d() + iH3;
        if (iH3 * 8 > bq2Var.b()) {
            yy1.i("DvbParser", "Data field length exceeds limit");
            bq2Var.r(bq2Var.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.f27492a) {
                    d dVar = hVar.i;
                    d dVarO = o(bq2Var, iH3);
                    if (dVarO.f27483c != 0) {
                        hVar.i = dVarO;
                        hVar.f27494c.clear();
                        hVar.d.clear();
                        hVar.e.clear();
                    } else if (dVar != null && dVar.f27482b != dVarO.f27482b) {
                        hVar.i = dVarO;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (iH2 == hVar.f27492a && dVar2 != null) {
                    f fVarP = p(bq2Var, iH3);
                    if (dVar2.f27483c == 0 && (fVar = hVar.f27494c.get(fVarP.f27486a)) != null) {
                        fVarP.a(fVar);
                    }
                    hVar.f27494c.put(fVarP.f27486a, fVarP);
                }
                break;
            case 18:
                if (iH2 == hVar.f27492a) {
                    a aVarL = l(bq2Var, iH3);
                    hVar.d.put(aVarL.f27472a, aVarL);
                } else if (iH2 == hVar.f27493b) {
                    a aVarL2 = l(bq2Var, iH3);
                    hVar.f.put(aVarL2.f27472a, aVarL2);
                }
                break;
            case 19:
                if (iH2 == hVar.f27492a) {
                    c cVarN = n(bq2Var);
                    hVar.e.put(cVarN.f27478a, cVarN);
                } else if (iH2 == hVar.f27493b) {
                    c cVarN2 = n(bq2Var);
                    hVar.g.put(cVarN2.f27478a, cVarN2);
                }
                break;
            case 20:
                if (iH2 == hVar.f27492a) {
                    hVar.h = m(bq2Var);
                }
                break;
        }
        bq2Var.s(iD - bq2Var.d());
    }

    public List<h60> b(byte[] bArr, int i2) {
        int i3;
        SparseArray<g> sparseArray;
        bq2 bq2Var = new bq2(bArr, i2);
        while (bq2Var.b() >= 48 && bq2Var.h(8) == 15) {
            q(bq2Var, this.f);
        }
        h hVar = this.f;
        d dVar = hVar.i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        b bVar = hVar.h;
        if (bVar == null) {
            bVar = this.d;
        }
        Bitmap bitmap = this.g;
        if (bitmap == null || bVar.f27475a + 1 != bitmap.getWidth() || bVar.f27476b + 1 != this.g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f27475a + 1, bVar.f27476b + 1, Bitmap.Config.ARGB_8888);
            this.g = bitmapCreateBitmap;
            this.f27471c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.d;
        for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
            this.f27471c.save();
            e eVarValueAt = sparseArray2.valueAt(i4);
            f fVar = this.f.f27494c.get(sparseArray2.keyAt(i4));
            int i5 = eVarValueAt.f27484a + bVar.f27477c;
            int i6 = eVarValueAt.f27485b + bVar.e;
            this.f27471c.clipRect(i5, i6, Math.min(fVar.f27488c + i5, bVar.d), Math.min(fVar.d + i6, bVar.f));
            a aVar = this.f.d.get(fVar.g);
            if (aVar == null && (aVar = this.f.f.get(fVar.g)) == null) {
                aVar = this.e;
            }
            SparseArray<g> sparseArray3 = fVar.k;
            int i7 = 0;
            while (i7 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i7);
                g gVarValueAt = sparseArray3.valueAt(i7);
                c cVar = this.f.e.get(iKeyAt);
                c cVar2 = cVar == null ? this.f.g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i3 = i7;
                    sparseArray = sparseArray3;
                    k(cVar2, aVar, fVar.f, gVarValueAt.f27491c + i5, i6 + gVarValueAt.d, cVar2.f27479b ? null : this.f27469a, this.f27471c);
                } else {
                    i3 = i7;
                    sparseArray = sparseArray3;
                }
                i7 = i3 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f27487b) {
                int i8 = fVar.f;
                this.f27470b.setColor(i8 == 3 ? aVar.d[fVar.h] : i8 == 2 ? aVar.f27474c[fVar.i] : aVar.f27473b[fVar.j]);
                this.f27471c.drawRect(i5, i6, fVar.f27488c + i5, fVar.d + i6, this.f27470b);
            }
            arrayList.add(new h60.b().f(Bitmap.createBitmap(this.g, i5, i6, fVar.f27488c, fVar.d)).k(i5 / bVar.f27475a).l(0).h(i6 / bVar.f27476b, 0).i(0).n(fVar.f27488c / bVar.f27475a).g(fVar.d / bVar.f27476b).a());
            this.f27471c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f27471c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void r() {
        this.f.a();
    }
}
