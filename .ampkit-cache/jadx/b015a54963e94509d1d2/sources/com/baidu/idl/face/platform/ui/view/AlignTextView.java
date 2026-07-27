package com.baidu.idl.face.platform.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class AlignTextView extends TextView {
    private int mLineY;
    private int mViewWidth;

    public AlignTextView(Context context) {
        super(context);
    }

    private void drawScaledText(Canvas canvas, String str, float f) {
        float desiredWidth = 0.0f;
        if (isFirstLineOfParagraph(str)) {
            canvas.drawText("  ", 0.0f, this.mLineY, getPaint());
            desiredWidth = 0.0f + Layout.getDesiredWidth("  ", getPaint());
            str = str.substring(3);
        }
        int length = str.length() - 1;
        int i = 2;
        if (str.length() > 2 && str.charAt(0) == 12288 && str.charAt(1) == 12288) {
            String strSubstring = str.substring(0, 2);
            float desiredWidth2 = Layout.getDesiredWidth(strSubstring, getPaint());
            canvas.drawText(strSubstring, desiredWidth, this.mLineY, getPaint());
            desiredWidth += desiredWidth2;
        } else {
            i = 0;
        }
        float f2 = (this.mViewWidth - f) / length;
        while (i < str.length()) {
            String strValueOf = String.valueOf(str.charAt(i));
            float desiredWidth3 = Layout.getDesiredWidth(strValueOf, getPaint());
            canvas.drawText(strValueOf, desiredWidth, this.mLineY, getPaint());
            desiredWidth += desiredWidth3 + f2;
            i++;
        }
    }

    private boolean isFirstLineOfParagraph(String str) {
        return str.length() > 3 && str.charAt(0) == ' ' && str.charAt(1) == ' ';
    }

    private boolean needScale(String str) {
        return (str.length() == 0 || str.charAt(str.length() - 1) == '\n') ? false : true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.drawableState = getDrawableState();
        this.mViewWidth = getMeasuredWidth();
        String string = getText().toString();
        this.mLineY = 0;
        this.mLineY = (int) (0 + getTextSize());
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        int iCeil = (int) ((((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent)) * layout.getSpacingMultiplier()) + layout.getSpacingAdd());
        for (int i = 0; i < layout.getLineCount(); i++) {
            int lineStart = layout.getLineStart(i);
            int lineEnd = layout.getLineEnd(i);
            float desiredWidth = Layout.getDesiredWidth(string, lineStart, lineEnd, getPaint());
            String strSubstring = string.substring(lineStart, lineEnd);
            if (strSubstring.equals("")) {
                return;
            }
            if (i >= layout.getLineCount() - 1) {
                canvas.drawText(strSubstring, 0.0f, this.mLineY, paint);
            } else if (needScale(strSubstring)) {
                drawScaledText(canvas, strSubstring, desiredWidth);
            } else {
                canvas.drawText(strSubstring, 0.0f, this.mLineY, paint);
            }
            this.mLineY += iCeil;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    public AlignTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
