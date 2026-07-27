package com.bytedance.adsdk.ugeno.j.j;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j {
    private static final int ae = Color.parseColor("#7ed321");
    private int cw;
    private Paint m;
    private int r;
    private int up;

    public xt(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
        super(cwVar, jSONObject);
        Paint paint = new Paint();
        this.m = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public List<PropertyValuesHolder> cw() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(r(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void j(Canvas canvas) {
        try {
            if (this.xt.hh() > 0.0f) {
                this.m.setColor(this.cw);
                this.m.setAlpha((int) ((1.0f - this.xt.hh()) * 255.0f));
                ((ViewGroup) this.xt.g().getParent()).setClipChildren(true);
                canvas.drawCircle(this.r, this.up, Math.min(r0, r2) * 2 * this.xt.hh(), this.m);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void xt() {
        this.cw = com.bytedance.adsdk.ugeno.m.j.j(this.j.optString("backgroundColor"), ae);
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void j(int i, int i2) {
        this.r = i / 2;
        this.up = i2 / 2;
    }
}
