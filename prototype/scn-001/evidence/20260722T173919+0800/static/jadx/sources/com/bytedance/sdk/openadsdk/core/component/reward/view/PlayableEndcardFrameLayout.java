package com.bytedance.sdk.openadsdk.core.component.reward.view;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class PlayableEndcardFrameLayout extends FrameLayout {
    private j j;
    private int xt;

    public interface j {
        void j();
    }

    public PlayableEndcardFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.xt = y;
        } else if (action == 2 && Math.abs(this.xt - y) > 100) {
            j();
            this.xt = y;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void j(j jVar) {
        this.j = jVar;
    }

    private void j() {
        j jVar = this.j;
        if (jVar != null) {
            jVar.j();
        }
    }
}
