package com.bytedance.adsdk.j.j.j;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.bytedance.adsdk.j.j.j.g;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends g<com.bytedance.adsdk.j.j.xt.j, com.bytedance.adsdk.j.j.xt.xt> {
    private com.bytedance.adsdk.j.j.xt.xt ae;
    private final Paint g;
    private final j oq;
    private int tl;

    private static class j {
        ByteBuffer cw;
        byte j;
        Rect xt;

        private j() {
            this.xt = new Rect();
        }
    }

    public xt(com.bytedance.adsdk.j.j.cw.xt xtVar, g.j jVar) {
        super(xtVar, jVar);
        Paint paint = new Paint();
        this.g = paint;
        this.oq = new j();
        paint.setAntiAlias(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.j.j.j.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.j.j.xt.xt r() {
        if (this.ae == null) {
            this.ae = new com.bytedance.adsdk.j.j.xt.xt();
        }
        return this.ae;
    }

    @Override // com.bytedance.adsdk.j.j.j.g
    protected void cw() {
        this.oq.cw = null;
        this.ae = null;
    }

    @Override // com.bytedance.adsdk.j.j.j.g
    protected int xt() {
        return this.tl;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.j.j.j.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.j.j.xt.j cw(com.bytedance.adsdk.j.j.xt.m mVar) {
        return new com.bytedance.adsdk.j.j.xt.j(mVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.bytedance.adsdk.j.j.j.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Rect xt(com.bytedance.adsdk.j.j.xt.j jVar) throws IOException {
        List<up> listJ = r.j(jVar);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        Iterator<up> it = listJ.iterator();
        cw cwVar = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            up next = it.next();
            if (next instanceof com.bytedance.adsdk.j.j.j.j) {
                this.tl = ((com.bytedance.adsdk.j.j.j.j) next).cw;
                z = true;
            } else if (next instanceof m) {
                cwVar = new cw(jVar, (m) next);
                cwVar.up = arrayList;
                cwVar.cw = bArr;
                this.j.add(cwVar);
            } else if (next instanceof ae) {
                if (cwVar != null) {
                    cwVar.r.add(next);
                }
            } else if (next instanceof oq) {
                if (!z) {
                    jy jyVar = new jy(jVar);
                    jyVar.tl = i;
                    jyVar.g = i2;
                    this.j.add(jyVar);
                    this.tl = 1;
                    break;
                }
                if (cwVar != null) {
                    cwVar.r.add(next);
                }
            } else if (next instanceof vl) {
                vl vlVar = (vl) next;
                i = vlVar.xt;
                i2 = vlVar.cw;
                bArr = vlVar.tl;
            } else if (!(next instanceof qv)) {
                arrayList.add(next);
            }
        }
        int i3 = i * i2;
        int i4 = this.cw;
        this.up = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        j jVar2 = this.oq;
        int i5 = this.cw;
        jVar2.cw = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    @Override // com.bytedance.adsdk.j.j.j.g
    protected void j(tl<com.bytedance.adsdk.j.j.xt.j, com.bytedance.adsdk.j.j.xt.xt> tlVar) {
        if (tlVar == null || this.m == null) {
            return;
        }
        try {
            Bitmap bitmapJ = j(this.m.width() / this.cw, this.m.height() / this.cw);
            Canvas canvas = this.r.get(bitmapJ);
            if (canvas == null) {
                canvas = new Canvas(bitmapJ);
                this.r.put(bitmapJ, canvas);
            }
            Canvas canvas2 = canvas;
            if (tlVar instanceof cw) {
                this.up.rewind();
                bitmapJ.copyPixelsFromBuffer(this.up);
                if (this.xt == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.oq.xt);
                    j jVar = this.oq;
                    byte b2 = jVar.j;
                    if (b2 == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b2 == 2) {
                        jVar.cw.rewind();
                        bitmapJ.copyPixelsFromBuffer(this.oq.cw);
                    }
                    canvas2.restore();
                }
                if (((cw) tlVar).xt == 2) {
                    j jVar2 = this.oq;
                    if (jVar2.j != 2) {
                        jVar2.cw.rewind();
                        bitmapJ.copyPixelsToBuffer(this.oq.cw);
                    }
                }
                this.oq.j = ((cw) tlVar).xt;
                canvas2.save();
                if (((cw) tlVar).j == 0) {
                    int i = tlVar.oq;
                    int i2 = this.cw;
                    int i3 = tlVar.qv;
                    canvas2.clipRect(i / i2, i3 / i2, (i + tlVar.tl) / i2, (i3 + tlVar.g) / i2);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.oq.xt;
                int i4 = tlVar.oq;
                int i5 = this.cw;
                int i6 = tlVar.qv;
                rect.set(i4 / i5, i6 / i5, (i4 + tlVar.tl) / i5, (i6 + tlVar.g) / i5);
                canvas2.restore();
            }
            Bitmap bitmapJ2 = j(tlVar.tl, tlVar.g);
            j(tlVar.j(canvas2, this.g, this.cw, bitmapJ2, r()));
            j(bitmapJ2);
            this.up.rewind();
            bitmapJ.copyPixelsToBuffer(this.up);
            j(bitmapJ);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }
}
