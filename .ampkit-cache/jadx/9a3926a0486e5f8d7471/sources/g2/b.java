package g2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.x;
import e2.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f10619h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f10620i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f10621j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f10622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f10623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f10624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0168b f10625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f10626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f10627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f10628g;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f10630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f10631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f10632d;

        public a(int i6, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f10629a = i6;
            this.f10630b = iArr;
            this.f10631c = iArr2;
            this.f10632d = iArr3;
        }
    }

    /* JADX INFO: renamed from: g2.b$b, reason: collision with other inner class name */
    private static final class C0168b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10638f;

        public C0168b(int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f10633a = i6;
            this.f10634b = i7;
            this.f10635c = i8;
            this.f10636d = i9;
            this.f10637e = i10;
            this.f10638f = i11;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f10641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f10642d;

        public c(int i6, boolean z5, byte[] bArr, byte[] bArr2) {
            this.f10639a = i6;
            this.f10640b = z5;
            this.f10641c = bArr;
            this.f10642d = bArr2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f10646d;

        public d(int i6, int i7, int i8, SparseArray sparseArray) {
            this.f10643a = i6;
            this.f10644b = i7;
            this.f10645c = i8;
            this.f10646d = sparseArray;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10648b;

        public e(int i6, int i7) {
            this.f10647a = i6;
            this.f10648b = i7;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10652d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10653e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10654f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f10655g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f10656h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f10657i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f10658j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray f10659k;

        public f(int i6, boolean z5, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, SparseArray sparseArray) {
            this.f10649a = i6;
            this.f10650b = z5;
            this.f10651c = i7;
            this.f10652d = i8;
            this.f10653e = i9;
            this.f10654f = i10;
            this.f10655g = i11;
            this.f10656h = i12;
            this.f10657i = i13;
            this.f10658j = i14;
            this.f10659k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray sparseArray = fVar.f10659k;
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                this.f10659k.put(sparseArray.keyAt(i6), (g) sparseArray.valueAt(i6));
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10665f;

        public g(int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f10660a = i6;
            this.f10661b = i7;
            this.f10662c = i8;
            this.f10663d = i9;
            this.f10664e = i10;
            this.f10665f = i11;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray f10668c = new SparseArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f10669d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray f10670e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray f10671f = new SparseArray();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray f10672g = new SparseArray();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C0168b f10673h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f10674i;

        public h(int i6, int i7) {
            this.f10666a = i6;
            this.f10667b = i7;
        }

        public void a() {
            this.f10668c.clear();
            this.f10669d.clear();
            this.f10670e.clear();
            this.f10671f.clear();
            this.f10672g.clear();
            this.f10673h = null;
            this.f10674i = null;
        }
    }

    public b(int i6, int i7) {
        Paint paint = new Paint();
        this.f10622a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f10623b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f10624c = new Canvas();
        this.f10625d = new C0168b(719, 575, 0, 719, 0, 575);
        this.f10626e = new a(0, c(), d(), e());
        this.f10627f = new h(i6, i7);
    }

    private static byte[] a(int i6, int i7, x xVar) {
        byte[] bArr = new byte[i6];
        for (int i8 = 0; i8 < i6; i8++) {
            bArr[i8] = (byte) xVar.h(i7);
        }
        return bArr;
    }

    private static int[] c() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i6 = 1; i6 < 16; i6++) {
            if (i6 < 8) {
                iArr[i6] = f(255, (i6 & 1) != 0 ? 255 : 0, (i6 & 2) != 0 ? 255 : 0, (i6 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i6] = f(255, (i6 & 1) != 0 ? 127 : 0, (i6 & 2) != 0 ? 127 : 0, (i6 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] e() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i6 = 0; i6 < 256; i6++) {
            if (i6 < 8) {
                iArr[i6] = f(63, (i6 & 1) != 0 ? 255 : 0, (i6 & 2) != 0 ? 255 : 0, (i6 & 4) == 0 ? 0 : 255);
            } else {
                int i7 = i6 & 136;
                if (i7 == 0) {
                    iArr[i6] = f(255, ((i6 & 1) != 0 ? 85 : 0) + ((i6 & 16) != 0 ? 170 : 0), ((i6 & 2) != 0 ? 85 : 0) + ((i6 & 32) != 0 ? 170 : 0), ((i6 & 4) == 0 ? 0 : 85) + ((i6 & 64) == 0 ? 0 : 170));
                } else if (i7 == 8) {
                    iArr[i6] = f(127, ((i6 & 1) != 0 ? 85 : 0) + ((i6 & 16) != 0 ? 170 : 0), ((i6 & 2) != 0 ? 85 : 0) + ((i6 & 32) != 0 ? 170 : 0), ((i6 & 4) == 0 ? 0 : 85) + ((i6 & 64) == 0 ? 0 : 170));
                } else if (i7 == 128) {
                    iArr[i6] = f(255, ((i6 & 1) != 0 ? 43 : 0) + 127 + ((i6 & 16) != 0 ? 85 : 0), ((i6 & 2) != 0 ? 43 : 0) + 127 + ((i6 & 32) != 0 ? 85 : 0), ((i6 & 4) == 0 ? 0 : 43) + 127 + ((i6 & 64) == 0 ? 0 : 85));
                } else if (i7 == 136) {
                    iArr[i6] = f(255, ((i6 & 1) != 0 ? 43 : 0) + ((i6 & 16) != 0 ? 85 : 0), ((i6 & 2) != 0 ? 43 : 0) + ((i6 & 32) != 0 ? 85 : 0), ((i6 & 4) == 0 ? 0 : 43) + ((i6 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int f(int i6, int i7, int i8, int i9) {
        return (i6 << 24) | (i7 << 16) | (i8 << 8) | i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b A[LOOP:0: B:3:0x0009->B:33:0x007b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int g(x xVar, int[] iArr, byte[] bArr, int i6, int i7, Paint paint, Canvas canvas) {
        boolean z5;
        int i8;
        int iH;
        int i9 = i6;
        boolean z6 = false;
        while (true) {
            int iH2 = xVar.h(2);
            if (iH2 != 0) {
                z5 = z6;
            } else {
                if (xVar.g()) {
                    iH = xVar.h(3) + 3;
                } else if (xVar.g()) {
                    z5 = z6;
                    iH2 = 0;
                } else {
                    int iH3 = xVar.h(2);
                    if (iH3 == 0) {
                        iH2 = 0;
                        z5 = true;
                    } else if (iH3 == 1) {
                        z5 = z6;
                        iH2 = 0;
                        i8 = 2;
                        if (i8 != 0 && paint != null) {
                            if (bArr != null) {
                                iH2 = bArr[iH2];
                            }
                            paint.setColor(iArr[iH2]);
                            canvas.drawRect(i9, i7, i9 + i8, i7 + 1, paint);
                        }
                        i9 += i8;
                        if (!z5) {
                            return i9;
                        }
                        z6 = z5;
                    } else if (iH3 == 2) {
                        iH = xVar.h(4) + 12;
                    } else if (iH3 != 3) {
                        z5 = z6;
                        iH2 = 0;
                    } else {
                        iH = xVar.h(8) + 29;
                    }
                    i8 = 0;
                    if (i8 != 0) {
                        if (bArr != null) {
                        }
                        paint.setColor(iArr[iH2]);
                        canvas.drawRect(i9, i7, i9 + i8, i7 + 1, paint);
                    }
                    i9 += i8;
                    if (!z5) {
                    }
                }
                z5 = z6;
                i8 = iH;
                iH2 = xVar.h(2);
                if (i8 != 0) {
                }
                i9 += i8;
                if (!z5) {
                }
            }
            i8 = 1;
            if (i8 != 0) {
            }
            i9 += i8;
            if (!z5) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087 A[LOOP:0: B:3:0x0009->B:36:0x0087, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int h(x xVar, int[] iArr, byte[] bArr, int i6, int i7, Paint paint, Canvas canvas) {
        boolean z5;
        int i8;
        int iH;
        int i9 = i6;
        boolean z6 = false;
        while (true) {
            int iH2 = xVar.h(4);
            if (iH2 != 0) {
                z5 = z6;
            } else {
                if (xVar.g()) {
                    if (xVar.g()) {
                        int iH3 = xVar.h(2);
                        if (iH3 == 0) {
                            z5 = z6;
                            iH2 = 0;
                        } else if (iH3 == 1) {
                            z5 = z6;
                            iH2 = 0;
                            i8 = 2;
                        } else if (iH3 == 2) {
                            iH = xVar.h(4) + 9;
                        } else if (iH3 != 3) {
                            z5 = z6;
                            iH2 = 0;
                            i8 = 0;
                        } else {
                            iH = xVar.h(8) + 25;
                        }
                    } else {
                        iH = xVar.h(2) + 4;
                    }
                    z5 = z6;
                    i8 = iH;
                    iH2 = xVar.h(4);
                } else {
                    int iH4 = xVar.h(3);
                    if (iH4 != 0) {
                        z5 = z6;
                        i8 = iH4 + 2;
                        iH2 = 0;
                    } else {
                        iH2 = 0;
                        z5 = true;
                        i8 = 0;
                    }
                }
                if (i8 != 0 && paint != null) {
                    if (bArr != null) {
                        iH2 = bArr[iH2];
                    }
                    paint.setColor(iArr[iH2]);
                    canvas.drawRect(i9, i7, i9 + i8, i7 + 1, paint);
                }
                i9 += i8;
                if (!z5) {
                    return i9;
                }
                z6 = z5;
            }
            i8 = 1;
            if (i8 != 0) {
                if (bArr != null) {
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i9, i7, i9 + i8, i7 + 1, paint);
            }
            i9 += i8;
            if (!z5) {
            }
        }
    }

    private static int i(x xVar, int[] iArr, byte[] bArr, int i6, int i7, Paint paint, Canvas canvas) {
        boolean z5;
        int iH;
        int i8 = i6;
        boolean z6 = false;
        while (true) {
            int iH2 = xVar.h(8);
            if (iH2 != 0) {
                z5 = z6;
                iH = 1;
            } else if (xVar.g()) {
                z5 = z6;
                iH = xVar.h(7);
                iH2 = xVar.h(8);
            } else {
                int iH3 = xVar.h(7);
                if (iH3 != 0) {
                    z5 = z6;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    iH2 = 0;
                    z5 = true;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i8, i7, i8 + iH, i7 + 1, paint);
            }
            i8 += iH;
            if (z5) {
                return i8;
            }
            z6 = z5;
        }
    }

    private static void j(byte[] bArr, int[] iArr, int i6, int i7, int i8, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        x xVar = new x(bArr);
        int iG = i7;
        int i9 = i8;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (xVar.b() != 0) {
            int iH = xVar.h(8);
            if (iH != 240) {
                switch (iH) {
                    case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                        if (i6 == 3) {
                            bArr3 = bArrA == null ? f10620i : bArrA;
                        } else if (i6 != 2) {
                            bArr2 = null;
                            iG = g(xVar, iArr, bArr2, iG, i9, paint, canvas);
                        } else {
                            bArr3 = bArrA3 == null ? f10619h : bArrA3;
                        }
                        bArr2 = bArr3;
                        iG = g(xVar, iArr, bArr2, iG, i9, paint, canvas);
                        break;
                    case 17:
                        iG = h(xVar, iArr, i6 == 3 ? bArrA2 == null ? f10621j : bArrA2 : null, iG, i9, paint, canvas);
                        break;
                    case 18:
                        iG = i(xVar, iArr, null, iG, i9, paint, canvas);
                        continue;
                    default:
                        switch (iH) {
                            case 32:
                                bArrA3 = a(4, 4, xVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, xVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, xVar);
                                break;
                            default:
                                continue;
                        }
                        break;
                }
                xVar.c();
            } else {
                i9 += 2;
                iG = i7;
            }
        }
    }

    private static void k(c cVar, a aVar, int i6, int i7, int i8, Paint paint, Canvas canvas) {
        int[] iArr = i6 == 3 ? aVar.f10632d : i6 == 2 ? aVar.f10631c : aVar.f10630b;
        j(cVar.f10641c, iArr, i6, i7, i8, paint, canvas);
        j(cVar.f10642d, iArr, i6, i7, i8 + 1, paint, canvas);
    }

    private static a l(x xVar, int i6) {
        int iH;
        int i7;
        int iH2;
        int iH3;
        int iH4;
        int i8 = 8;
        int iH5 = xVar.h(8);
        xVar.r(8);
        int i9 = 2;
        int i10 = i6 - 2;
        int[] iArrC = c();
        int[] iArrD = d();
        int[] iArrE = e();
        while (i10 > 0) {
            int iH6 = xVar.h(i8);
            int iH7 = xVar.h(i8);
            int i11 = i10 - 2;
            int[] iArr = (iH7 & 128) != 0 ? iArrC : (iH7 & 64) != 0 ? iArrD : iArrE;
            if ((iH7 & 1) != 0) {
                iH3 = xVar.h(i8);
                iH4 = xVar.h(i8);
                iH = xVar.h(i8);
                iH2 = xVar.h(i8);
                i7 = i11 - 4;
            } else {
                int iH8 = xVar.h(6) << i9;
                int iH9 = xVar.h(4) << 4;
                iH = xVar.h(4) << 4;
                i7 = i11 - 2;
                iH2 = xVar.h(i9) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH4 = 0;
                iH = 0;
                iH2 = 255;
            }
            double d6 = iH3;
            double d7 = iH4 - 128;
            double d8 = iH - 128;
            iArr[iH6] = f((byte) (255 - (iH2 & 255)), s0.r((int) (d6 + (1.402d * d7)), 0, 255), s0.r((int) ((d6 - (0.34414d * d8)) - (d7 * 0.71414d)), 0, 255), s0.r((int) (d6 + (d8 * 1.772d)), 0, 255));
            i10 = i7;
            iH5 = iH5;
            i8 = 8;
            i9 = 2;
        }
        return new a(iH5, iArrC, iArrD, iArrE);
    }

    private static C0168b m(x xVar) {
        int i6;
        int iH;
        int i7;
        int i8;
        xVar.r(4);
        boolean zG = xVar.g();
        xVar.r(3);
        int iH2 = xVar.h(16);
        int iH3 = xVar.h(16);
        if (zG) {
            int iH4 = xVar.h(16);
            int iH5 = xVar.h(16);
            int iH6 = xVar.h(16);
            iH = xVar.h(16);
            i6 = iH5;
            i8 = iH6;
            i7 = iH4;
        } else {
            i6 = iH2;
            iH = iH3;
            i7 = 0;
            i8 = 0;
        }
        return new C0168b(iH2, iH3, i7, i6, i8, iH);
    }

    private static c n(x xVar) {
        byte[] bArr;
        int iH = xVar.h(16);
        xVar.r(4);
        int iH2 = xVar.h(2);
        boolean zG = xVar.g();
        xVar.r(1);
        byte[] bArr2 = s0.f4806f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = xVar.h(16);
                int iH4 = xVar.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    xVar.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    xVar.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        xVar.r(xVar.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d o(x xVar, int i6) {
        int iH = xVar.h(8);
        int iH2 = xVar.h(4);
        int iH3 = xVar.h(2);
        xVar.r(2);
        int i7 = i6 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int iH4 = xVar.h(8);
            xVar.r(8);
            i7 -= 6;
            sparseArray.put(iH4, new e(xVar.h(16), xVar.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f p(x xVar, int i6) {
        int iH;
        int iH2;
        int iH3 = xVar.h(8);
        xVar.r(4);
        boolean zG = xVar.g();
        xVar.r(3);
        int i7 = 16;
        int iH4 = xVar.h(16);
        int iH5 = xVar.h(16);
        int iH6 = xVar.h(3);
        int iH7 = xVar.h(3);
        int i8 = 2;
        xVar.r(2);
        int iH8 = xVar.h(8);
        int iH9 = xVar.h(8);
        int iH10 = xVar.h(4);
        int iH11 = xVar.h(2);
        xVar.r(2);
        int i9 = i6 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i9 > 0) {
            int iH12 = xVar.h(i7);
            int iH13 = xVar.h(i8);
            int iH14 = xVar.h(i8);
            int iH15 = xVar.h(12);
            int i10 = iH11;
            xVar.r(4);
            int iH16 = xVar.h(12);
            i9 -= 6;
            if (iH13 == 1 || iH13 == 2) {
                i9 -= 2;
                iH = xVar.h(8);
                iH2 = xVar.h(8);
            } else {
                iH = 0;
                iH2 = 0;
            }
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH, iH2));
            iH11 = i10;
            i8 = 2;
            i7 = 16;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void q(x xVar, h hVar) {
        f fVar;
        SparseArray sparseArray;
        a aVar;
        int i6;
        Object obj;
        c cVar;
        int iH = xVar.h(8);
        int iH2 = xVar.h(16);
        int iH3 = xVar.h(16);
        int iD = xVar.d() + iH3;
        if (iH3 * 8 > xVar.b()) {
            n.h("DvbParser", "Data field length exceeds limit");
            xVar.r(xVar.b());
            return;
        }
        switch (iH) {
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                if (iH2 == hVar.f10666a) {
                    d dVar = hVar.f10674i;
                    d dVarO = o(xVar, iH3);
                    if (dVarO.f10645c != 0) {
                        hVar.f10674i = dVarO;
                        hVar.f10668c.clear();
                        hVar.f10669d.clear();
                        hVar.f10670e.clear();
                    } else if (dVar != null && dVar.f10644b != dVarO.f10644b) {
                        hVar.f10674i = dVarO;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f10674i;
                if (iH2 == hVar.f10666a && dVar2 != null) {
                    f fVarP = p(xVar, iH3);
                    if (dVar2.f10645c == 0 && (fVar = (f) hVar.f10668c.get(fVarP.f10649a)) != null) {
                        fVarP.a(fVar);
                    }
                    hVar.f10668c.put(fVarP.f10649a, fVarP);
                }
                break;
            case 18:
                if (iH2 == hVar.f10666a) {
                    a aVarL = l(xVar, iH3);
                    sparseArray = hVar.f10669d;
                    aVar = aVarL;
                } else if (iH2 == hVar.f10667b) {
                    a aVarL2 = l(xVar, iH3);
                    sparseArray = hVar.f10671f;
                    aVar = aVarL2;
                }
                i6 = aVar.f10629a;
                obj = aVar;
                sparseArray.put(i6, obj);
                break;
            case 19:
                if (iH2 == hVar.f10666a) {
                    c cVarN = n(xVar);
                    sparseArray = hVar.f10670e;
                    cVar = cVarN;
                } else if (iH2 == hVar.f10667b) {
                    c cVarN2 = n(xVar);
                    sparseArray = hVar.f10672g;
                    cVar = cVarN2;
                }
                i6 = cVar.f10639a;
                obj = cVar;
                sparseArray.put(i6, obj);
                break;
            case 20:
                if (iH2 == hVar.f10666a) {
                    hVar.f10673h = m(xVar);
                }
                break;
        }
        xVar.s(iD - xVar.d());
    }

    public List b(byte[] bArr, int i6) {
        int i7;
        SparseArray sparseArray;
        x xVar = new x(bArr, i6);
        while (xVar.b() >= 48 && xVar.h(8) == 15) {
            q(xVar, this.f10627f);
        }
        h hVar = this.f10627f;
        d dVar = hVar.f10674i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        C0168b c0168b = hVar.f10673h;
        if (c0168b == null) {
            c0168b = this.f10625d;
        }
        Bitmap bitmap = this.f10628g;
        if (bitmap == null || c0168b.f10633a + 1 != bitmap.getWidth() || c0168b.f10634b + 1 != this.f10628g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c0168b.f10633a + 1, c0168b.f10634b + 1, Bitmap.Config.ARGB_8888);
            this.f10628g = bitmapCreateBitmap;
            this.f10624c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray2 = dVar.f10646d;
        for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
            this.f10624c.save();
            e eVar = (e) sparseArray2.valueAt(i8);
            f fVar = (f) this.f10627f.f10668c.get(sparseArray2.keyAt(i8));
            int i9 = eVar.f10647a + c0168b.f10635c;
            int i10 = eVar.f10648b + c0168b.f10637e;
            this.f10624c.clipRect(i9, i10, Math.min(fVar.f10651c + i9, c0168b.f10636d), Math.min(fVar.f10652d + i10, c0168b.f10638f));
            a aVar = (a) this.f10627f.f10669d.get(fVar.f10655g);
            if (aVar == null && (aVar = (a) this.f10627f.f10671f.get(fVar.f10655g)) == null) {
                aVar = this.f10626e;
            }
            SparseArray sparseArray3 = fVar.f10659k;
            int i11 = 0;
            while (i11 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i11);
                g gVar = (g) sparseArray3.valueAt(i11);
                c cVar = (c) this.f10627f.f10670e.get(iKeyAt);
                c cVar2 = cVar == null ? (c) this.f10627f.f10672g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i7 = i11;
                    sparseArray = sparseArray3;
                    k(cVar2, aVar, fVar.f10654f, gVar.f10662c + i9, i10 + gVar.f10663d, cVar2.f10640b ? null : this.f10622a, this.f10624c);
                } else {
                    i7 = i11;
                    sparseArray = sparseArray3;
                }
                i11 = i7 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f10650b) {
                int i12 = fVar.f10654f;
                this.f10623b.setColor(i12 == 3 ? aVar.f10632d[fVar.f10656h] : i12 == 2 ? aVar.f10631c[fVar.f10657i] : aVar.f10630b[fVar.f10658j]);
                this.f10624c.drawRect(i9, i10, fVar.f10651c + i9, fVar.f10652d + i10, this.f10623b);
            }
            arrayList.add(new b.C0158b().f(Bitmap.createBitmap(this.f10628g, i9, i10, fVar.f10651c, fVar.f10652d)).j(i9 / c0168b.f10633a).k(0).h(i10 / c0168b.f10634b, 0).i(0).l(fVar.f10651c / c0168b.f10633a).g(fVar.f10652d / c0168b.f10634b).a());
            this.f10624c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f10624c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void r() {
        this.f10627f.a();
    }
}
