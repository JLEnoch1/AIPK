package com.bytedance.sdk.openadsdk.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ScrollView;
import com.bytedance.sdk.component.widget.SSWebView;

/* JADX INFO: loaded from: classes3.dex */
public class SSWebViewVideoPage extends SSWebView {
    private boolean ae;
    private float m;
    private ViewParent tl;
    private boolean up;

    public SSWebViewVideoPage(Context context) {
        super(context);
        this.up = true;
        this.m = -1.0f;
        this.ae = false;
    }

    public void ae() {
        if (this.ae) {
            return;
        }
        this.tl.requestDisallowInterceptTouchEvent(false);
        this.ae = true;
    }

    public void j(boolean z) {
        if (((ScrollView) this.tl).getScrollY() == 0) {
            if (z) {
                m();
                return;
            } else {
                ae();
                return;
            }
        }
        if (!this.up) {
            m();
        } else if (z) {
            ae();
        } else {
            m();
        }
    }

    public void m() {
        if (this.ae) {
            return;
        }
        this.tl.requestDisallowInterceptTouchEvent(true);
        this.ae = true;
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
        if (i2 == 0 && z2) {
            this.up = true;
        } else {
            this.up = false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.tl == null) {
            this.tl = j((View) this);
        }
        if (motionEvent.getAction() == 0) {
            this.m = motionEvent.getY();
        } else if (motionEvent.getAction() == 2) {
            float y = motionEvent.getY() - this.m;
            if (y > 0.0f) {
                j(true);
            } else if (y != 0.0f && y < 0.0f) {
                j(false);
            }
            this.m = motionEvent.getY();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m();
            this.ae = false;
        }
        return super.onTouchEvent(motionEvent);
    }
}
