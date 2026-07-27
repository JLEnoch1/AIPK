package com.bytedance.adsdk.ugeno.j.j;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.cj;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up extends j {
    private String ae;
    private float cw;
    private boolean g;
    private PorterDuffXfermode jy;
    private float m;
    private Path oq;
    private Path qv;
    private float r;
    private boolean tl;
    private Paint up;
    private Path vl;

    public up(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
        super(cwVar, jSONObject);
        this.tl = true;
        this.g = true;
        Paint paint = new Paint();
        this.up = paint;
        paint.setAntiAlias(true);
        this.xt.g().setLayerType(2, null);
        this.jy = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.oq = new Path();
        this.qv = new Path();
        this.vl = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public List<PropertyValuesHolder> cw() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(r(), this.m, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void j(Canvas canvas) {
        int iHl;
        int iHl2;
        if (this.xt.hl() > 0.0f) {
            iHl = (int) (this.cw * this.xt.hl());
            iHl2 = (int) (this.r * this.xt.hl());
            this.up.setXfermode(this.jy);
            String str = this.ae;
            str.hashCode();
            switch (str) {
                case "bottom":
                    canvas.drawRect(0.0f, iHl2, this.cw, this.r, this.up);
                    break;
                case "center":
                    this.oq.reset();
                    this.qv.reset();
                    this.vl.reset();
                    this.oq.addCircle(this.cw / 2.0f, this.r / 2.0f, iHl, Path.Direction.CW);
                    Path path = this.qv;
                    float f = this.cw;
                    path.addRect(f / 2.0f, 0.0f, f, this.r, Path.Direction.CW);
                    this.qv.op(this.oq, Path.Op.DIFFERENCE);
                    this.vl.addRect(0.0f, 0.0f, this.cw / 2.0f, this.r, Path.Direction.CW);
                    this.vl.op(this.oq, Path.Op.DIFFERENCE);
                    canvas.drawPath(this.qv, this.up);
                    canvas.drawPath(this.vl, this.up);
                    break;
                case "top":
                    canvas.drawRect(0.0f, 0.0f, this.cw, this.r - iHl2, this.up);
                    break;
                case "left":
                    canvas.drawRect(0.0f, 0.0f, this.cw - iHl, this.r, this.up);
                    break;
                case "right":
                    canvas.drawRect(iHl, 0.0f, this.cw, this.r, this.up);
                    break;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void xt() {
        this.m = (float) this.j.optDouble(cj.r, 0.0d);
        this.ae = this.j.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "center");
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void j(int i, int i2) {
        if (i > 0 && this.tl) {
            this.cw = i;
            this.tl = false;
        }
        if (i2 <= 0 || !this.g) {
            return;
        }
        this.r = i2;
        this.g = false;
    }
}
