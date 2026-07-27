package com.bytedance.sdk.openadsdk.core.playable;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class PlayableVideoContainer extends FrameLayout {
    private long ae;
    private float cw;
    private final Paint j;
    private View m;
    private FrameLayout r;
    private View.OnClickListener tl;
    private View up;
    private float xt;

    public PlayableVideoContainer(Context context) {
        super(context);
        this.j = new Paint();
        this.ae = 0L;
        xt();
    }

    private View cw() {
        int iCw = ed.cw(getContext(), 8.0f);
        int iCw2 = ed.cw(getContext(), 7.0f);
        int iCw3 = ed.cw(getContext(), 5.0f);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(Color.parseColor("#77000000"));
        TextView textView = new TextView(getContext());
        textView.setId(2114387599);
        textView.setText("可以\n拖动");
        textView.setTextColor(-1);
        textView.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        ImageView imageView = new ImageView(getContext());
        kt.j(getContext(), "tt_arrow_up", imageView);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iCw2, iCw3);
        layoutParams2.setMargins(iCw, iCw, iCw, iCw);
        layoutParams2.addRule(14);
        layoutParams2.addRule(2, textView.getId());
        relativeLayout.addView(imageView, layoutParams2);
        ImageView imageView2 = new ImageView(getContext());
        kt.j(getContext(), "tt_arrow_down", imageView2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iCw2, iCw3);
        layoutParams3.setMargins(iCw, iCw, iCw, iCw);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView.getId());
        relativeLayout.addView(imageView2, layoutParams3);
        ImageView imageView3 = new ImageView(getContext());
        kt.j(getContext(), "tt_arrow_left", imageView3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iCw3, iCw2);
        layoutParams4.setMargins(iCw, iCw, iCw, iCw);
        layoutParams4.addRule(15);
        layoutParams4.addRule(0, textView.getId());
        relativeLayout.addView(imageView3, layoutParams4);
        ImageView imageView4 = new ImageView(getContext());
        kt.j(getContext(), "tt_arrow_right", imageView4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iCw3, iCw2);
        layoutParams5.setMargins(iCw, iCw, iCw, iCw);
        layoutParams5.addRule(15);
        layoutParams5.addRule(1, textView.getId());
        relativeLayout.addView(imageView4, layoutParams5);
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    private void m() {
        int height;
        final int height2;
        final int width;
        int width2;
        int iR = ed.r(getContext());
        int iUp = ed.up(getContext());
        final int left = getLeft();
        final int top = getTop();
        int left2 = getLeft();
        int right = iR - getRight();
        int top2 = getTop();
        int bottom = iUp - getBottom();
        int iCw = ed.cw(getContext(), 20.0f);
        int iMin = Math.min(Math.min(left2, right), Math.min(top2, bottom));
        if (left2 == iMin) {
            getWidth();
            int top3 = getTop();
            int bottom2 = getBottom();
            if (top3 < 0) {
                bottom2 = iCw + getHeight();
                top3 = iCw;
            }
            height2 = bottom2 > iUp ? (iUp - iCw) - getHeight() : top3;
            width = iCw;
        } else if (right == iMin) {
            width2 = (iR - iCw) - getWidth();
            int top4 = getTop();
            int bottom3 = getBottom();
            if (top4 < 0) {
                bottom3 = iCw + getHeight();
                top4 = iCw;
            }
            if (bottom3 > iUp) {
                height = (iUp - iCw) - getHeight();
                width = width2;
                height2 = height;
            } else {
                width = width2;
                height2 = top4;
            }
        } else if (top2 == iMin) {
            int left3 = getLeft();
            int right2 = getRight();
            getHeight();
            if (left3 < 0) {
                right2 = iCw + getWidth();
                left3 = iCw;
            }
            width = right2 > iR ? (iR - iCw) - getWidth() : left3;
            height2 = iCw;
        } else {
            int left4 = getLeft();
            int right3 = getRight();
            height = (iUp - iCw) - getHeight();
            if (left4 < 0) {
                right3 = iCw + getWidth();
                left4 = iCw;
            }
            if (right3 > iR) {
                width2 = (iR - iCw) - getWidth();
                width = width2;
                height2 = height;
            } else {
                height2 = height;
                width = left4;
            }
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.playable.PlayableVideoContainer.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int i = (int) (left + ((width - r0) * animatedFraction));
                int i2 = (int) (top + ((height2 - r1) * animatedFraction));
                PlayableVideoContainer.this.j(i, i2, PlayableVideoContainer.this.getWidth() + i, PlayableVideoContainer.this.getHeight() + i2);
            }
        });
        duration.start();
    }

    private View r() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(Color.parseColor("#77000000"));
        TextView textView = new TextView(getContext());
        textView.setId(2114387599);
        textView.setText("视频异常\n无法播放");
        textView.setTextColor(-1);
        textView.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    private void up() {
        View.OnClickListener onClickListener = this.tl;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    private void xt() {
        int iCw = ed.cw(getContext(), 2.0f);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setPadding(iCw, iCw, iCw, iCw);
        addView(frameLayout, -1, -1);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2);
        this.up = cw();
        frameLayout.addView(this.up, new ViewGroup.MarginLayoutParams(-1, -1));
        this.m = r();
        frameLayout.addView(this.m, new ViewGroup.MarginLayoutParams(-1, -1));
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.core.playable.PlayableVideoContainer.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ed.cw(v.getContext(), 12.0f));
            }
        });
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild = super.drawChild(canvas, view, j);
        this.j.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredHeight(), new int[]{Color.parseColor("#FFDD42"), Color.parseColor("#FFB744") * 1}, (float[]) null, Shader.TileMode.CLAMP));
        this.j.setColor(SupportMenu.CATEGORY_MASK);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setAntiAlias(true);
        this.j.setStrokeWidth(ed.cw(getContext(), 4.0f));
        canvas.drawRoundRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ed.cw(getContext(), 12.0f), ed.cw(getContext(), 12.0f), this.j);
        return zDrawChild;
    }

    public FrameLayout getVideoContainer() {
        return this.r;
    }

    public void j() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.playable.PlayableVideoContainer.2
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup.LayoutParams layoutParams = PlayableVideoContainer.this.getLayoutParams();
                layoutParams.width = ed.cw(PlayableVideoContainer.this.getContext(), 94.0f);
                layoutParams.height = ed.cw(PlayableVideoContainer.this.getContext(), 167.0f);
                PlayableVideoContainer.this.setLayoutParams(layoutParams);
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                float fAbs = Math.abs(motionEvent.getX() - this.xt);
                float fAbs2 = Math.abs(motionEvent.getY() - this.cw);
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.ae;
                if (fAbs < 10.0f && fAbs2 < 10.0f && jElapsedRealtime < 200) {
                    up();
                    return true;
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - this.xt;
                float y = motionEvent.getY() - this.cw;
                if (x != 0.0f && y != 0.0f) {
                    int left = (int) (getLeft() + x);
                    int top = (int) (getTop() + y);
                    j(left, top, getWidth() + left, getHeight() + top);
                }
            } else if (action == 3) {
            }
            m();
            setPressed(false);
        } else {
            this.xt = motionEvent.getX();
            this.cw = motionEvent.getY();
            this.ae = SystemClock.elapsedRealtime();
        }
        return true;
    }

    public void setCustomClickListener(View.OnClickListener onClickListener) {
        this.tl = onClickListener;
    }

    public void j(boolean z) {
        if (!z) {
            ed.j(this.m, 8);
        } else {
            ed.j(this.m, 0);
            ed.j(this.up, 8);
        }
    }

    public void j(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = i;
        layoutParams.topMargin = i2;
        layoutParams.gravity = 0;
        layout(i, i2, i3, i4);
    }

    public void xt(boolean z) {
        if (z) {
            ed.j(this.up, 0);
            ed.j(this.m, 8);
        } else {
            ed.j(this.up, 8);
        }
    }
}
