package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.view.ViewCompat;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.j.xt.av;
import com.bytedance.adsdk.lottie.j.xt.j;
import com.bytedance.adsdk.lottie.model.layer.tl;
import com.bytedance.adsdk.lottie.model.xt.tl;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw implements com.bytedance.adsdk.lottie.j.j.up, j.InterfaceC0194j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<cw> f8057a;
    private final Paint av;
    private final Paint az;
    private cw ch;
    final tl cw;
    private final String f;
    private final Matrix gq;
    private boolean h;
    private final RectF i;
    final Matrix j;
    private final RectF kt;
    private final List<com.bytedance.adsdk.lottie.j.xt.j<?, ?>> l;
    private Paint la;
    BlurMaskFilter m;
    private final RectF mi;
    private boolean p;
    final av r;
    private float rn;
    private cw s;
    private final RectF tj;
    private boolean tl;
    float up;
    private com.bytedance.adsdk.lottie.j.xt.tl v;
    private final RectF w;
    private com.bytedance.adsdk.lottie.j.xt.r x;
    final com.bytedance.adsdk.lottie.tl xt;
    private final Handler ae = new Handler(Looper.getMainLooper());
    private final Path g = new Path();
    private final Matrix oq = new Matrix();
    private final Matrix qv = new Matrix();
    private final Paint vl = new com.bytedance.adsdk.lottie.j.j(1);
    private final Paint jy = new com.bytedance.adsdk.lottie.j.j(1, PorterDuff.Mode.DST_IN);
    private final Paint ws = new com.bytedance.adsdk.lottie.j.j(1, PorterDuff.Mode.DST_OUT);

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.model.layer.cw$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] j;
        static final /* synthetic */ int[] xt;

        static {
            int[] iArr = new int[tl.j.values().length];
            xt = iArr;
            try {
                iArr[tl.j.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                xt[tl.j.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                xt[tl.j.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                xt[tl.j.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[tl.j.values().length];
            j = iArr2;
            try {
                iArr2[tl.j.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                j[tl.j.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                j[tl.j.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                j[tl.j.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                j[tl.j.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                j[tl.j.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                j[tl.j.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    cw(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2) {
        com.bytedance.adsdk.lottie.j.j jVar = new com.bytedance.adsdk.lottie.j.j(1);
        this.az = jVar;
        this.av = new com.bytedance.adsdk.lottie.j.j(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.w = new RectF();
        this.mi = new RectF();
        this.kt = new RectF();
        this.tj = new RectF();
        this.j = new Matrix();
        this.l = new ArrayList();
        this.p = true;
        this.up = 0.0f;
        this.gq = new Matrix();
        this.rn = 1.0f;
        this.xt = tlVar;
        this.cw = tlVar2;
        this.f = tlVar2.m() + "#draw";
        if (tlVar2.vl() == tl.xt.INVERT) {
            jVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            jVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        av avVarOq = tlVar2.az().oq();
        this.r = avVarOq;
        avVarOq.j((j.InterfaceC0194j) this);
        if (tlVar2.oq() != null && !tlVar2.oq().isEmpty()) {
            com.bytedance.adsdk.lottie.j.xt.tl tlVar3 = new com.bytedance.adsdk.lottie.j.xt.tl(tlVar2.oq());
            this.v = tlVar3;
            Iterator<com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path>> it = tlVar3.xt().iterator();
            while (it.hasNext()) {
                it.next().j(this);
            }
            for (com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2 : this.v.cw()) {
                j(jVar2);
                jVar2.j(this);
            }
        }
        ws();
    }

    private boolean av() {
        if (this.v.xt().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.v.j().size(); i++) {
            if (this.v.j().get(i).j() != tl.j.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void az() {
        this.xt.invalidateSelf();
    }

    private void i() {
        if (this.f8057a != null) {
            return;
        }
        if (this.s == null) {
            this.f8057a = Collections.emptyList();
            return;
        }
        this.f8057a = new ArrayList();
        for (cw cwVar = this.s; cwVar != null; cwVar = cwVar.s) {
            this.f8057a.add(cwVar);
        }
    }

    private void ws() {
        if (this.cw.r().isEmpty()) {
            xt(true);
            return;
        }
        com.bytedance.adsdk.lottie.j.xt.r rVar = new com.bytedance.adsdk.lottie.j.xt.r(this.cw.r());
        this.x = rVar;
        rVar.j();
        this.x.j(new j.InterfaceC0194j() { // from class: com.bytedance.adsdk.lottie.model.layer.cw.1
            @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
            public void j() {
                cw cwVar = cw.this;
                cwVar.xt(cwVar.x.g() == 1.0f);
            }
        });
        xt(this.x.ae().floatValue() == 1.0f);
        j(this.x);
    }

    public String ae() {
        tl tlVar = this.cw;
        if (tlVar != null) {
            return tlVar.ae();
        }
        return null;
    }

    boolean g() {
        com.bytedance.adsdk.lottie.j.xt.tl tlVar = this.v;
        return (tlVar == null || tlVar.xt().isEmpty()) ? false : true;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<com.bytedance.adsdk.lottie.j.j.cw> list, List<com.bytedance.adsdk.lottie.j.j.cw> list2) {
    }

    public com.bytedance.adsdk.lottie.r.oq jy() {
        return this.cw.x();
    }

    public Matrix m() {
        return this.gq;
    }

    public boolean oq() {
        return this.p;
    }

    public String qv() {
        return this.cw.m();
    }

    tl r() {
        return this.cw;
    }

    public float tl() {
        return this.rn;
    }

    boolean up() {
        return this.ch != null;
    }

    public com.bytedance.adsdk.lottie.model.xt.j vl() {
        return this.cw.v();
    }

    public boolean xt() {
        return this.tl;
    }

    private void r(Canvas canvas, Matrix matrix, com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar, com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2) {
        com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.jy);
        this.g.set(jVar.ae());
        this.g.transform(matrix);
        this.vl.setAlpha((int) (jVar2.ae().intValue() * 2.55f));
        canvas.drawPath(this.g, this.vl);
        canvas.restore();
    }

    private void up(Canvas canvas, Matrix matrix, com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar, com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2) {
        com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.jy);
        canvas.drawRect(this.i, this.vl);
        this.ws.setAlpha((int) (jVar2.ae().intValue() * 2.55f));
        this.g.set(jVar.ae());
        this.g.transform(matrix);
        canvas.drawPath(this.g, this.ws);
        canvas.restore();
    }

    public void cw() {
        this.tl = true;
    }

    public void j(Runnable runnable) {
        this.ae.post(runnable);
    }

    void xt(cw cwVar) {
        this.s = cwVar;
    }

    private void cw(float f) {
        this.xt.a().cw().j(this.cw.m(), f);
    }

    static cw j(r rVar, tl tlVar, com.bytedance.adsdk.lottie.tl tlVar2, com.bytedance.adsdk.lottie.m mVar, Context context) {
        switch (AnonymousClass2.j[tlVar.qv().ordinal()]) {
            case 1:
                return new oq(tlVar2, tlVar, rVar, mVar);
            case 2:
                return new r(tlVar2, tlVar, mVar.xt(tlVar.ae()), mVar, context);
            case 3:
                return new qv(tlVar2, tlVar);
            case 4:
                if (j(tlVar2, tlVar, "text:")) {
                    return new m(tlVar2, tlVar, context);
                }
                if (j(tlVar2, tlVar, "videoview:")) {
                    g.j jVarJ = j(tlVar2, tlVar);
                    if (jVarJ != null) {
                        g.j.C0192j c0192j = jVarJ.j;
                        if (c0192j != null && c0192j.j > 0.0f) {
                            return new up(tlVar2, tlVar, context, c0192j);
                        }
                        if (jVarJ.xt) {
                            return new xt(tlVar2, tlVar, context);
                        }
                        return new ws(tlVar2, tlVar, context);
                    }
                    return new ws(tlVar2, tlVar, context);
                }
                if (j(tlVar2, tlVar, "animview:")) {
                    return new j(tlVar2, tlVar, context);
                }
                if (j(tlVar2, tlVar, "view:")) {
                    return new jy(tlVar2, tlVar, context);
                }
                return new ae(tlVar2, tlVar);
            case 5:
                return new g(tlVar2, tlVar);
            case 6:
                return new vl(tlVar2, tlVar);
            default:
                com.bytedance.adsdk.lottie.up.up.xt("Unknown layer type " + tlVar.qv());
                return null;
        }
    }

    private void xt(RectF rectF, Matrix matrix) {
        if (up() && this.cw.vl() != tl.xt.INVERT) {
            this.kt.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.ch.j(this.kt, matrix, true);
            if (rectF.intersect(this.kt)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void cw(Canvas canvas, Matrix matrix, com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar, com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2) {
        com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.ws);
        canvas.drawRect(this.i, this.vl);
        this.ws.setAlpha((int) (jVar2.ae().intValue() * 2.55f));
        this.g.set(jVar.ae());
        this.g.transform(matrix);
        canvas.drawPath(this.g, this.ws);
        canvas.restore();
    }

    public void xt(Canvas canvas, Matrix matrix, int i) {
        j(i);
    }

    private void xt(Canvas canvas, Matrix matrix, com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar, com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2) {
        com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.vl);
        canvas.drawRect(this.i, this.vl);
        this.g.set(jVar.ae());
        this.g.transform(matrix);
        this.vl.setAlpha((int) (jVar2.ae().intValue() * 2.55f));
        canvas.drawPath(this.g, this.ws);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(boolean z) {
        if (z != this.p) {
            this.p = z;
            az();
        }
    }

    public BlurMaskFilter xt(float f) {
        if (this.up == f) {
            return this.m;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.m = blurMaskFilter;
        this.up = f;
        return blurMaskFilter;
    }

    private static g.j j(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2) {
        com.bytedance.adsdk.lottie.g gVarM;
        if (tlVar == null || tlVar2 == null || (gVarM = tlVar.m(tlVar2.ae())) == null) {
            return null;
        }
        return gVarM.oq();
    }

    private static boolean j(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, String str) {
        com.bytedance.adsdk.lottie.g gVarM;
        if (tlVar == null || tlVar2 == null || str == null || (gVarM = tlVar.m(tlVar2.ae())) == null) {
            return false;
        }
        return str.equals(gVarM.jy());
    }

    void j(boolean z) {
        if (z && this.la == null) {
            this.la = new com.bytedance.adsdk.lottie.j.j();
        }
        this.h = z;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        az();
    }

    void j(cw cwVar) {
        this.ch = cwVar;
    }

    public void j(com.bytedance.adsdk.lottie.j.xt.j<?, ?> jVar) {
        if (jVar == null) {
            return;
        }
        this.l.add(jVar);
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        this.j.set(matrix);
        if (z) {
            List<cw> list = this.f8057a;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.j.preConcat(this.f8057a.get(size).r.r());
                }
            } else {
                cw cwVar = this.s;
                if (cwVar != null) {
                    this.j.preConcat(cwVar.r.r());
                }
            }
        }
        this.j.preConcat(this.r.r());
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer numAe;
        com.bytedance.adsdk.lottie.up.j(this.f);
        if (this.p && !this.cw.f()) {
            i();
            com.bytedance.adsdk.lottie.up.j("Layer#parentMatrix");
            this.gq.set(matrix);
            this.oq.reset();
            this.oq.set(matrix);
            for (int size = this.f8057a.size() - 1; size >= 0; size--) {
                this.oq.preConcat(this.f8057a.get(size).r.r());
            }
            com.bytedance.adsdk.lottie.up.xt("Layer#parentMatrix");
            com.bytedance.adsdk.lottie.j.xt.j<?, Integer> jVarJ = this.r.j();
            int iIntValue = (int) ((((i / 255.0f) * ((jVarJ == null || (numAe = jVarJ.ae()) == null) ? 100 : numAe.intValue())) / 100.0f) * 255.0f);
            if (!up() && !g()) {
                this.oq.preConcat(this.r.r());
                com.bytedance.adsdk.lottie.up.j("Layer#drawLayer");
                xt(canvas, this.oq, iIntValue);
                com.bytedance.adsdk.lottie.up.xt("Layer#drawLayer");
                cw(com.bytedance.adsdk.lottie.up.xt(this.f));
                return;
            }
            com.bytedance.adsdk.lottie.up.j("Layer#computeBounds");
            j(this.i, this.oq, false);
            xt(this.i, matrix);
            this.oq.preConcat(this.r.r());
            j(this.i, this.oq);
            this.w.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.qv);
            if (!this.qv.isIdentity()) {
                Matrix matrix2 = this.qv;
                matrix2.invert(matrix2);
                this.qv.mapRect(this.w);
            }
            if (!this.i.intersect(this.w)) {
                this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.bytedance.adsdk.lottie.up.xt("Layer#computeBounds");
            if (this.i.width() >= 1.0f && this.i.height() >= 1.0f) {
                com.bytedance.adsdk.lottie.up.j("Layer#saveLayer");
                this.vl.setAlpha(255);
                com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.vl);
                com.bytedance.adsdk.lottie.up.xt("Layer#saveLayer");
                j(canvas);
                com.bytedance.adsdk.lottie.up.j("Layer#drawLayer");
                xt(canvas, this.oq, iIntValue);
                com.bytedance.adsdk.lottie.up.xt("Layer#drawLayer");
                if (g()) {
                    j(canvas, this.oq);
                }
                if (up()) {
                    com.bytedance.adsdk.lottie.up.j("Layer#drawMatte");
                    com.bytedance.adsdk.lottie.up.j("Layer#saveLayer");
                    com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.az, 19);
                    com.bytedance.adsdk.lottie.up.xt("Layer#saveLayer");
                    j(canvas);
                    this.ch.j(canvas, matrix, iIntValue);
                    com.bytedance.adsdk.lottie.up.j("Layer#restoreLayer");
                    canvas.restore();
                    com.bytedance.adsdk.lottie.up.xt("Layer#restoreLayer");
                    com.bytedance.adsdk.lottie.up.xt("Layer#drawMatte");
                }
                com.bytedance.adsdk.lottie.up.j("Layer#restoreLayer");
                canvas.restore();
                com.bytedance.adsdk.lottie.up.xt("Layer#restoreLayer");
            }
            if (this.h && (paint = this.la) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.la.setColor(-251901);
                this.la.setStrokeWidth(4.0f);
                canvas.drawRect(this.i, this.la);
                this.la.setStyle(Paint.Style.FILL);
                this.la.setColor(1357638635);
                canvas.drawRect(this.i, this.la);
            }
            cw(com.bytedance.adsdk.lottie.up.xt(this.f));
            return;
        }
        com.bytedance.adsdk.lottie.up.xt(this.f);
    }

    private void j(Canvas canvas) {
        com.bytedance.adsdk.lottie.up.j("Layer#clearLayer");
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.av);
        com.bytedance.adsdk.lottie.up.xt("Layer#clearLayer");
    }

    private void j(RectF rectF, Matrix matrix) {
        this.mi.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (g()) {
            int size = this.v.j().size();
            for (int i = 0; i < size; i++) {
                com.bytedance.adsdk.lottie.model.xt.tl tlVar = this.v.j().get(i);
                Path pathAe = this.v.xt().get(i).ae();
                if (pathAe != null) {
                    this.g.set(pathAe);
                    this.g.transform(matrix);
                    int i2 = AnonymousClass2.xt[tlVar.j().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && tlVar.r()) {
                        return;
                    }
                    this.g.computeBounds(this.tj, false);
                    if (i == 0) {
                        this.mi.set(this.tj);
                    } else {
                        RectF rectF2 = this.mi;
                        rectF2.set(Math.min(rectF2.left, this.tj.left), Math.min(this.mi.top, this.tj.top), Math.max(this.mi.right, this.tj.right), Math.max(this.mi.bottom, this.tj.bottom));
                    }
                }
            }
            if (rectF.intersect(this.mi)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    protected void j(int i) {
        this.rn = ((this.r.j() != null ? this.r.j().ae().intValue() : 100) / 100.0f) * (i / 255.0f);
    }

    private void j(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.lottie.up.j("Layer#saveLayer");
        com.bytedance.adsdk.lottie.up.g.j(canvas, this.i, this.jy, 19);
        if (Build.VERSION.SDK_INT < 28) {
            j(canvas);
        }
        com.bytedance.adsdk.lottie.up.xt("Layer#saveLayer");
        for (int i = 0; i < this.v.j().size(); i++) {
            com.bytedance.adsdk.lottie.model.xt.tl tlVar = this.v.j().get(i);
            com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar = this.v.xt().get(i);
            com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2 = this.v.cw().get(i);
            int i2 = AnonymousClass2.xt[tlVar.j().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.vl.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.vl.setAlpha(255);
                        canvas.drawRect(this.i, this.vl);
                    }
                    if (tlVar.r()) {
                        cw(canvas, matrix, jVar, jVar2);
                    } else {
                        j(canvas, matrix, jVar);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (tlVar.r()) {
                            xt(canvas, matrix, jVar, jVar2);
                        } else {
                            j(canvas, matrix, jVar, jVar2);
                        }
                    }
                } else if (tlVar.r()) {
                    up(canvas, matrix, jVar, jVar2);
                } else {
                    r(canvas, matrix, jVar, jVar2);
                }
            } else if (av()) {
                this.vl.setAlpha(255);
                canvas.drawRect(this.i, this.vl);
            }
        }
        com.bytedance.adsdk.lottie.up.j("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.lottie.up.xt("Layer#restoreLayer");
    }

    private void j(Canvas canvas, Matrix matrix, com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar, com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVar2) {
        this.g.set(jVar.ae());
        this.g.transform(matrix);
        this.vl.setAlpha((int) (jVar2.ae().intValue() * 2.55f));
        canvas.drawPath(this.g, this.vl);
    }

    private void j(Canvas canvas, Matrix matrix, com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.ws, Path> jVar) {
        this.g.set(jVar.ae());
        this.g.transform(matrix);
        canvas.drawPath(this.g, this.ws);
    }

    void j(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        this.r.j(f);
        if (this.v != null) {
            for (int i = 0; i < this.v.xt().size(); i++) {
                this.v.xt().get(i).j(f);
            }
        }
        com.bytedance.adsdk.lottie.j.xt.r rVar = this.x;
        if (rVar != null) {
            rVar.j(f);
        }
        cw cwVar = this.ch;
        if (cwVar != null) {
            cwVar.j(f);
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            this.l.get(i2).j(f);
        }
    }
}
