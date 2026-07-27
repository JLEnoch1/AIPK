package com.bytedance.sdk.component.jy;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface xt {

    public interface j {
        Pair<Boolean, Boolean> j(View view, MotionEvent motionEvent);
    }

    void setTag(int i, Object obj);

    void setTouchEventListener(j jVar);
}
