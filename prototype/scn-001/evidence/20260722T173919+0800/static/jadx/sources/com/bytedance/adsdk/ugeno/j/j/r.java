package com.bytedance.adsdk.ugeno.j.j;

import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.m.j;
import com.bytedance.adsdk.ugeno.m.tl;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r extends j {
    private static final float av;
    private static final float az;
    private static final float i;
    private static final float ws;
    private int ae;
    private int cw;
    private float g;
    private Path jy;
    private j.C0200j m;
    private int oq;
    private int qv;
    private Paint r;
    private int tl;
    private Path up;
    private boolean vl;
    private float w;

    static {
        float radians = (float) Math.toRadians(30.0d);
        ws = radians;
        az = (float) Math.tan(radians);
        av = (float) Math.cos(radians);
        i = (float) Math.sin(radians);
    }

    public r(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
        super(cwVar, jSONObject);
        this.vl = true;
        Paint paint = new Paint();
        this.r = paint;
        paint.setAntiAlias(true);
        this.up = new Path();
        this.g = this.xt.tj();
        this.jy = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public List<PropertyValuesHolder> cw() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(r(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    @SuppressLint({"DrawAllocation"})
    public void j(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.xt.z() > 0.0f) {
                int i2 = this.oq;
                float f = az;
                float fZ = (i2 + (i2 * f)) * this.xt.z();
                this.jy.reset();
                this.jy.moveTo(fZ, 0.0f);
                int i3 = this.qv;
                float f2 = fZ - (i3 * f);
                this.jy.lineTo(f2, i3);
                this.jy.lineTo(f2 + this.cw, this.qv);
                this.jy.lineTo(this.cw + fZ, 0.0f);
                this.jy.close();
                float f3 = this.w;
                float f4 = av * f3;
                float f5 = f3 * i;
                if (!this.vl || this.m == null) {
                    float f6 = fZ + f4;
                    int i4 = this.tl;
                    linearGradient = new LinearGradient(fZ, 0.0f, f6, f5, new int[]{i4, this.ae, i4}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(fZ, 0.0f, fZ + f4, f5, this.m.xt, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.r.setShader(linearGradient);
                Path path = this.up;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.jy, this.r);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void xt() {
        this.cw = (int) tl.j(this.xt.g().getContext(), this.j.optInt("shineWidth", 30));
        String strOptString = this.j.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith("linear")) {
            this.m = com.bytedance.adsdk.ugeno.m.j.xt(str);
        } else {
            int iJ = com.bytedance.adsdk.ugeno.m.j.j(str);
            this.ae = iJ;
            this.tl = com.bytedance.adsdk.ugeno.m.j.j(iJ, 32);
            this.vl = false;
        }
        this.w = av * this.cw;
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void j(int i2, int i3) {
        this.oq = i2;
        this.qv = i3;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i2, i3);
            Path path = this.up;
            float f = this.g;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }
}
