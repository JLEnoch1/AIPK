package com.bytedance.adsdk.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.baidu.mapapi.http.HttpClient;
import com.bytedance.adsdk.lottie.j.xt.az;
import com.bytedance.adsdk.lottie.model.xt;
import com.bytedance.adsdk.lottie.model.xt.av;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.adsdk.lottie.j.xt.j<Typeface, Typeface> f8058a;
    private final StringBuilder ae;
    private final com.bytedance.adsdk.lottie.tl av;
    private final az az;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> ch;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> f;
    private final Matrix g;
    private final com.bytedance.adsdk.lottie.m i;
    private final LongSparseArray<String> jy;
    private com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> kt;
    private com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> mi;
    private final Paint oq;
    private final Paint qv;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> s;
    private com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> tj;
    private final RectF tl;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> v;
    private final Map<com.bytedance.adsdk.lottie.model.r, List<com.bytedance.adsdk.lottie.j.j.r>> vl;
    private com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> w;
    private final List<j> ws;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> x;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.model.layer.vl$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[xt.j.values().length];
            j = iArr;
            try {
                iArr[xt.j.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[xt.j.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[xt.j.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class j {
        private String j;
        private float xt;

        private j() {
            this.j = "";
            this.xt = 0.0f;
        }

        void j(String str, float f) {
            this.j = str;
            this.xt = f;
        }
    }

    vl(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2) {
        com.bytedance.adsdk.lottie.model.j.xt xtVar;
        com.bytedance.adsdk.lottie.model.j.xt xtVar2;
        com.bytedance.adsdk.lottie.model.j.j jVar;
        com.bytedance.adsdk.lottie.model.j.j jVar2;
        super(tlVar, tlVar2);
        this.ae = new StringBuilder(2);
        this.tl = new RectF();
        this.g = new Matrix();
        int i = 1;
        this.oq = new Paint(i) { // from class: com.bytedance.adsdk.lottie.model.layer.vl.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.qv = new Paint(i) { // from class: com.bytedance.adsdk.lottie.model.layer.vl.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.vl = new HashMap();
        this.jy = new LongSparseArray<>();
        this.ws = new ArrayList();
        this.av = tlVar;
        this.i = tlVar2.j();
        az azVarJ = tlVar2.mi().j();
        this.az = azVarJ;
        azVarJ.j(this);
        j(azVarJ);
        com.bytedance.adsdk.lottie.model.j.qv qvVarKt = tlVar2.kt();
        if (qvVarKt != null && (jVar2 = qvVarKt.j) != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVarJ = jVar2.j();
            this.w = jVarJ;
            jVarJ.j(this);
            j(this.w);
        }
        if (qvVarKt != null && (jVar = qvVarKt.xt) != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVarJ2 = jVar.j();
            this.kt = jVarJ2;
            jVarJ2.j(this);
            j(this.kt);
        }
        if (qvVarKt != null && (xtVar2 = qvVarKt.cw) != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ3 = xtVar2.j();
            this.f = jVarJ3;
            jVarJ3.j(this);
            j(this.f);
        }
        if (qvVarKt == null || (xtVar = qvVarKt.r) == null) {
            return;
        }
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ4 = xtVar.j();
        this.x = jVarJ4;
        jVarJ4.j(this);
        j(this.x);
    }

    private boolean cw(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw, com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        super.j(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.i.r().width(), this.i.r().height());
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        super.xt(canvas, matrix, i);
        com.bytedance.adsdk.lottie.model.xt xtVarAe = this.az.ae();
        com.bytedance.adsdk.lottie.model.cw cwVar = this.i.av().get(xtVarAe.xt);
        if (cwVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        j(xtVarAe, matrix);
        if (this.av.s()) {
            j(xtVarAe, matrix, cwVar, canvas);
        } else {
            j(xtVarAe, cwVar, canvas);
        }
        canvas.restore();
    }

    private void j(com.bytedance.adsdk.lottie.model.xt xtVar, Matrix matrix) {
        com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar = this.mi;
        if (jVar != null) {
            this.oq.setColor(jVar.ae().intValue());
        } else {
            com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2 = this.w;
            if (jVar2 != null) {
                this.oq.setColor(jVar2.ae().intValue());
            } else {
                this.oq.setColor(xtVar.tl);
            }
        }
        com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar3 = this.tj;
        if (jVar3 != null) {
            this.qv.setColor(jVar3.ae().intValue());
        } else {
            com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar4 = this.kt;
            if (jVar4 != null) {
                this.qv.setColor(jVar4.ae().intValue());
            } else {
                this.qv.setColor(xtVar.g);
            }
        }
        int iIntValue = ((this.r.j() == null ? 100 : this.r.j().ae().intValue()) * 255) / 100;
        this.oq.setAlpha(iIntValue);
        this.qv.setAlpha(iIntValue);
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar5 = this.v;
        if (jVar5 != null) {
            this.qv.setStrokeWidth(jVar5.ae().floatValue());
            return;
        }
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar6 = this.f;
        if (jVar6 != null) {
            this.qv.setStrokeWidth(jVar6.ae().floatValue());
        } else {
            this.qv.setStrokeWidth(xtVar.oq * com.bytedance.adsdk.lottie.up.g.j());
        }
    }

    private j xt(int i) {
        for (int size = this.ws.size(); size < i; size++) {
            this.ws.add(new j());
        }
        return this.ws.get(i - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(com.bytedance.adsdk.lottie.model.xt r21, android.graphics.Matrix r22, com.bytedance.adsdk.lottie.model.cw r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            com.bytedance.adsdk.lottie.j.xt.j<java.lang.Float, java.lang.Float> r0 = r8.s
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.ae()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L15
        L13:
            float r0 = r9.cw
        L15:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = com.bytedance.adsdk.lottie.up.g.j(r22)
            java.lang.String r0 = r9.j
            java.util.List r12 = r8.j(r0)
            int r13 = r12.size()
            int r0 = r9.up
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            com.bytedance.adsdk.lottie.j.xt.j<java.lang.Float, java.lang.Float> r1 = r8.ch
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r1.ae()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L3b:
            float r0 = r0 + r1
            goto L4c
        L3d:
            com.bytedance.adsdk.lottie.j.xt.j<java.lang.Float, java.lang.Float> r1 = r8.x
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r1.ae()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L3b
        L4c:
            r14 = r0
            r15 = 0
            r0 = -1
            r6 = 0
            r7 = -1
        L51:
            if (r6 >= r13) goto Lb2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.jy
            if (r0 != 0) goto L61
            r0 = 0
            r2 = 0
            goto L64
        L61:
            float r0 = r0.x
            r2 = r0
        L64:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.j(r1, r2, r3, r4, r5, r6)
            r5 = 0
        L75:
            int r0 = r6.size()
            if (r5 >= r0) goto Laf
            java.lang.Object r0 = r6.get(r5)
            com.bytedance.adsdk.lottie.model.layer.vl$j r0 = (com.bytedance.adsdk.lottie.model.layer.vl.j) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = com.bytedance.adsdk.lottie.model.layer.vl.j.j(r0)
            r4 = r24
            r8.j(r4, r9, r7, r1)
            java.lang.String r1 = com.bytedance.adsdk.lottie.model.layer.vl.j.xt(r0)
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.j(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L75
        Laf:
            int r6 = r17 + 1
            goto L51
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.model.layer.vl.j(com.bytedance.adsdk.lottie.model.xt, android.graphics.Matrix, com.bytedance.adsdk.lottie.model.cw, android.graphics.Canvas):void");
    }

    private void j(String str, com.bytedance.adsdk.lottie.model.xt xtVar, com.bytedance.adsdk.lottie.model.cw cwVar, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.lottie.model.r rVar = this.i.az().get(com.bytedance.adsdk.lottie.model.r.j(str.charAt(i), cwVar.j(), cwVar.cw()));
            if (rVar != null) {
                j(rVar, f2, xtVar, canvas);
                canvas.translate((((float) rVar.xt()) * f2 * com.bytedance.adsdk.lottie.up.g.j()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(com.bytedance.adsdk.lottie.model.xt r19, com.bytedance.adsdk.lottie.model.cw r20, android.graphics.Canvas r21) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.model.layer.vl.j(com.bytedance.adsdk.lottie.model.xt, com.bytedance.adsdk.lottie.model.cw, android.graphics.Canvas):void");
    }

    private void j(Canvas canvas, com.bytedance.adsdk.lottie.model.xt xtVar, int i, float f) {
        PointF pointF = xtVar.vl;
        PointF pointF2 = xtVar.jy;
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        float f2 = (i * xtVar.m * fJ) + (pointF == null ? 0.0f : (xtVar.m * 0.6f * fJ) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.j[xtVar.r.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface j(com.bytedance.adsdk.lottie.model.cw cwVar) {
        Typeface typefaceAe;
        com.bytedance.adsdk.lottie.j.xt.j<Typeface, Typeface> jVar = this.f8058a;
        if (jVar != null && (typefaceAe = jVar.ae()) != null) {
            return typefaceAe;
        }
        Typeface typefaceJ = this.av.j(cwVar);
        return typefaceJ != null ? typefaceJ : cwVar.r();
    }

    private List<String> j(String str) {
        return Arrays.asList(str.replaceAll(HttpClient.NEWLINE, "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void j(String str, com.bytedance.adsdk.lottie.model.xt xtVar, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strJ = j(str, length);
            length += strJ.length();
            j(strJ, xtVar, canvas);
            canvas.translate(this.oq.measureText(strJ) + f, 0.0f);
        }
    }

    private List<j> j(String str, float f, com.bytedance.adsdk.lottie.model.cw cwVar, float f2, float f3, boolean z) {
        float fMeasureText;
        float f4 = 0.0f;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        float f5 = 0.0f;
        int i3 = 0;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                com.bytedance.adsdk.lottie.model.r rVar = this.i.az().get(com.bytedance.adsdk.lottie.model.r.j(cCharAt, cwVar.j(), cwVar.cw()));
                if (rVar != null) {
                    fMeasureText = ((float) rVar.xt()) * f2 * com.bytedance.adsdk.lottie.up.g.j();
                }
            } else {
                fMeasureText = this.oq.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                i3 = i4;
                f5 = f7;
                z2 = false;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                j jVarXt = xt(i);
                if (i3 == i2) {
                    jVarXt.j(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    jVarXt.j(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            xt(i).j(str.substring(i2), f4);
        }
        return this.ws.subList(0, i);
    }

    private void j(com.bytedance.adsdk.lottie.model.r rVar, float f, com.bytedance.adsdk.lottie.model.xt xtVar, Canvas canvas) {
        List<com.bytedance.adsdk.lottie.j.j.r> listJ = j(rVar);
        for (int i = 0; i < listJ.size(); i++) {
            Path pathR = listJ.get(i).r();
            pathR.computeBounds(this.tl, false);
            this.g.reset();
            this.g.preTranslate(0.0f, (-xtVar.ae) * com.bytedance.adsdk.lottie.up.g.j());
            this.g.preScale(f, f);
            pathR.transform(this.g);
            if (xtVar.qv) {
                j(pathR, this.oq, canvas);
                j(pathR, this.qv, canvas);
            } else {
                j(pathR, this.qv, canvas);
                j(pathR, this.oq, canvas);
            }
        }
    }

    private void j(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void j(String str, com.bytedance.adsdk.lottie.model.xt xtVar, Canvas canvas) {
        if (xtVar.qv) {
            j(str, this.oq, canvas);
            j(str, this.qv, canvas);
        } else {
            j(str, this.qv, canvas);
            j(str, this.oq, canvas);
        }
    }

    private void j(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.lottie.j.j.r> j(com.bytedance.adsdk.lottie.model.r rVar) {
        if (this.vl.containsKey(rVar)) {
            return this.vl.get(rVar);
        }
        List<av> listJ = rVar.j();
        int size = listJ.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.lottie.j.j.r(this.av, this, listJ.get(i), this.i));
        }
        this.vl.put(rVar, arrayList);
        return arrayList;
    }

    private String j(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!cw(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j2 = iCodePointAt;
        if (this.jy.indexOfKey(j2) >= 0) {
            return this.jy.get(j2);
        }
        this.ae.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.ae.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.ae.toString();
        this.jy.put(j2, string);
        return string;
    }
}
