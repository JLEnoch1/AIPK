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
import com.bytedance.adsdk.lottie.kt;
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
    */
    private void j(com.bytedance.adsdk.lottie.model.xt xtVar, Matrix matrix, com.bytedance.adsdk.lottie.model.cw cwVar, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        int i;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar = this.s;
        if (jVar != null) {
            fFloatValue = jVar.ae().floatValue();
        } else {
            fFloatValue = xtVar.cw;
        }
        float f = fFloatValue / 100.0f;
        float fJ = com.bytedance.adsdk.lottie.up.g.j(matrix);
        List<String> listJ = j(xtVar.j);
        int size = listJ.size();
        float f2 = xtVar.up / 10.0f;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar2 = this.ch;
        if (jVar2 != null) {
            fFloatValue2 = jVar2.ae().floatValue();
        } else {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar3 = this.x;
            if (jVar3 != null) {
                fFloatValue2 = jVar3.ae().floatValue();
            }
            float f3 = f2;
            i = 0;
            int i2 = -1;
            while (i < size) {
                String str = listJ.get(i);
                PointF pointF = xtVar.jy;
                int i3 = i;
                List<j> listJ2 = j(str, pointF == null ? 0.0f : pointF.x, cwVar, f, f3, true);
                int i4 = 0;
                while (i4 < listJ2.size()) {
                    j jVar4 = listJ2.get(i4);
                    int i5 = i2 + 1;
                    canvas.save();
                    j(canvas, xtVar, i5, jVar4.xt);
                    j(jVar4.j, xtVar, cwVar, canvas, fJ, f, f3);
                    canvas.restore();
                    i4++;
                    listJ2 = listJ2;
                    i2 = i5;
                }
                i = i3 + 1;
            }
        }
        f2 += fFloatValue2;
        float f32 = f2;
        i = 0;
        int i22 = -1;
        while (i < size) {
        }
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
    */
    private void j(com.bytedance.adsdk.lottie.model.xt xtVar, com.bytedance.adsdk.lottie.model.cw cwVar, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        int size;
        int i;
        Typeface typefaceJ = j(cwVar);
        if (typefaceJ == null) {
            return;
        }
        String strCw = xtVar.j;
        kt ktVarCh = this.av.ch();
        if (ktVarCh != null) {
            strCw = ktVarCh.cw(qv(), strCw);
        }
        this.oq.setTypeface(typefaceJ);
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar = this.s;
        if (jVar != null) {
            fFloatValue = jVar.ae().floatValue();
        } else {
            fFloatValue = xtVar.cw;
        }
        this.oq.setTextSize(com.bytedance.adsdk.lottie.up.g.j() * fFloatValue);
        this.qv.setTypeface(this.oq.getTypeface());
        this.qv.setTextSize(this.oq.getTextSize());
        float f = xtVar.up / 10.0f;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar2 = this.ch;
        if (jVar2 != null) {
            fFloatValue2 = jVar2.ae().floatValue();
        } else {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar3 = this.x;
            if (jVar3 != null) {
                fFloatValue2 = jVar3.ae().floatValue();
            }
            float fJ = ((f * com.bytedance.adsdk.lottie.up.g.j()) * fFloatValue) / 100.0f;
            List<String> listJ = j(strCw);
            size = listJ.size();
            i = 0;
            int i2 = -1;
            while (i < size) {
                String str = listJ.get(i);
                PointF pointF = xtVar.jy;
                int i3 = i;
                List<j> listJ2 = j(str, pointF == null ? 0.0f : pointF.x, cwVar, 0.0f, fJ, false);
                for (int i4 = 0; i4 < listJ2.size(); i4++) {
                    j jVar4 = listJ2.get(i4);
                    i2++;
                    canvas.save();
                    j(canvas, xtVar, i2, jVar4.xt);
                    j(jVar4.j, xtVar, canvas, fJ);
                    canvas.restore();
                }
                i = i3 + 1;
            }
        }
        f += fFloatValue2;
        float fJ2 = ((f * com.bytedance.adsdk.lottie.up.g.j()) * fFloatValue) / 100.0f;
        List<String> listJ3 = j(strCw);
        size = listJ3.size();
        i = 0;
        int i22 = -1;
        while (i < size) {
        }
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
