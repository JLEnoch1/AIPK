package com.hisign.ivs.easy.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes4.dex */
public class FaceLayerView extends View {
    private Paint mBitPaint;
    private Paint mClearPaint;
    private Paint mColorPaint;
    private RectF mDestRect;
    private Bitmap mFaceMask;
    private Rect mFaceRect;
    private Paint mHintPaint;
    private Path mHintPath;
    private RectF mHintRect;
    private RectF mHollowRect;

    public FaceLayerView(Context context) {
        super(context);
        init(context, null, 0);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        Paint paint = new Paint();
        this.mColorPaint = paint;
        paint.setColor(getResources().getColor(context.getResources().getIdentifier("viewBgColor", RemoteMessageConst.Notification.COLOR, context.getPackageName())));
        this.mColorPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mClearPaint = paint2;
        paint2.setColor(0);
        this.mClearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint3 = new Paint(1);
        this.mBitPaint = paint3;
        paint3.setFilterBitmap(true);
        this.mBitPaint.setDither(true);
        Paint paint4 = new Paint();
        this.mHintPaint = paint4;
        paint4.setColor(getResources().getColor(context.getResources().getIdentifier("hintBgColor", RemoteMessageConst.Notification.COLOR, context.getPackageName())));
        this.mHintPaint.setStyle(Paint.Style.FILL);
        this.mHintPath = new Path();
        this.mFaceMask = ((BitmapDrawable) getResources().getDrawable(context.getResources().getIdentifier("htjc_face_mask", "drawable", context.getPackageName()))).getBitmap();
        this.mDestRect = new RectF();
        if (this.mFaceMask != null) {
            this.mFaceRect = new Rect(0, 0, this.mFaceMask.getWidth(), this.mFaceMask.getHeight());
        }
    }

    public void drawHintRect(RectF rectF) {
        this.mHintRect = rectF;
        postInvalidate();
    }

    public void drawHollowRect(RectF rectF) {
        this.mHollowRect = rectF;
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(this.mColorPaint.getColor());
        RectF rectF = this.mHollowRect;
        if (rectF != null) {
            canvas.drawOval(rectF, this.mClearPaint);
        }
        RectF rectF2 = this.mHintRect;
        if (rectF2 != null) {
            this.mHintPath.addArc(rectF2, -150.0f, 120.0f);
            this.mHintPath.close();
            canvas.drawPath(this.mHintPath, this.mHintPaint);
        }
    }

    public void updateBgColor(int i) {
        this.mColorPaint.setColor(i);
        postInvalidate();
    }

    public FaceLayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet, 0);
    }

    public FaceLayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet, i);
    }
}
