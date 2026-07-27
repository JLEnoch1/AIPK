package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public class z83 extends mi3 {
    @Override // defpackage.mi3
    public void J(Canvas canvas, Paint paint) {
        if (d() != null) {
            paint.setStyle(Paint.Style.STROKE);
            int iMin = Math.min(d().width(), d().height()) / 2;
            paint.setStrokeWidth(iMin / 12);
            canvas.drawCircle(d().centerX(), d().centerY(), iMin, paint);
        }
    }
}
