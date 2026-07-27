package com.bykv.vk.openvk.component.video.api.r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public interface xt<T> extends com.bykv.vk.openvk.component.video.api.xt.j {

    public enum j {
        hideCloseBtn,
        alwayShowBackBtn,
        alwayShowMediaView,
        fixedSize,
        hideBackBtn,
        hideTopMoreBtn
    }

    View cw();

    void j();

    void j(int i);

    void j(Drawable drawable);

    void j(T t, WeakReference<Context> weakReference, boolean z);

    void j(boolean z);

    void xt();
}
