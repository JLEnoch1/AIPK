package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class BookPageView extends View {
    Point ae;
    Point cw;
    Paint j;
    Point m;
    Point r;
    Point up;
    Paint xt;

    public BookPageView(Context context) {
        super(context);
        this.j = new Paint();
        this.xt = new Paint();
        this.cw = new Point();
        this.r = new Point();
        this.up = new Point();
        this.m = new Point();
        this.ae = new Point();
        this.j.setColor(-16711936);
        this.j.setTextSize(25.0f);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.BookPageView.1
            @Override // java.lang.Runnable
            public void run() {
                BookPageView.this.cw.x = r0.getWidth() - 10;
                BookPageView.this.cw.y = r0.getHeight() - 10;
                BookPageView.this.xt.setShader(new LinearGradient(0.0f, 0.0f, BookPageView.this.getWidth(), BookPageView.this.getHeight(), -7829368, -12303292, Shader.TileMode.MIRROR));
                BookPageView.this.xt.setStyle(Paint.Style.FILL_AND_STROKE);
                BookPageView.this.xt.setStrokeWidth(6.0f);
                BookPageView.this.xt.setShadowLayer(10.0f, 5.0f, 5.0f, -1);
            }
        });
    }

    public Path getFilterAreaPath() {
        Path path = new Path();
        Point point = this.r;
        path.moveTo(point.x, point.y);
        Point point2 = this.m;
        path.lineTo(point2.x, point2.y);
        Point point3 = this.ae;
        path.lineTo(point3.x, point3.y);
        path.close();
        return path;
    }

    public void j(Point point) {
        Point point2 = this.cw;
        point2.x = point.x;
        point2.y = point.y;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        j();
        Path path = new Path();
        Point point = this.m;
        path.moveTo(point.x, point.y);
        Point point2 = this.cw;
        path.lineTo(point2.x, point2.y);
        Point point3 = this.ae;
        path.lineTo(point3.x, point3.y);
        path.close();
        canvas.drawPath(path, this.xt);
    }

    private void j() {
        this.r.x = getWidth();
        this.r.y = getHeight();
        Point point = this.up;
        Point point2 = this.cw;
        int i = point2.x;
        Point point3 = this.r;
        int i2 = (i + point3.x) / 2;
        point.x = i2;
        int i3 = (point2.y + point3.y) / 2;
        point.y = i3;
        Point point4 = this.m;
        int i4 = point3.y;
        point4.x = i2 - (((i4 - i3) * (i4 - i3)) / (point3.x - i2));
        point4.y = i4;
        Point point5 = this.ae;
        point5.x = point3.x;
        int i5 = point.y;
        int i6 = point3.x;
        int i7 = point.x;
        point5.y = i5 - (((i6 - i7) * (i6 - i7)) / (point3.y - i5));
    }
}
