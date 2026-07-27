package com.bykv.vk.openvk.component.video.api.renderview;

import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.renderview.xt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class SSRenderSurfaceView extends SSSurfaceView implements SurfaceHolder.Callback, xt {
    private static final ArrayList<cw> cw = new ArrayList<>();
    private WeakReference<j> j;
    private xt.j r;
    private cw xt;

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public View getView() {
        return this;
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public void j(j jVar) {
        this.j = new WeakReference<>(jVar);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<cw> it = cw.iterator();
        while (it.hasNext()) {
            cw next = it.next();
            if (next != null && next.j() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.xt);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(xt.j jVar) {
        this.r = jVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_SurfaceView", "surfaceChanged: ");
        WeakReference<j> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.j.get().j(surfaceHolder, i, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<j> weakReference = this.j;
        if (weakReference != null && weakReference.get() != null) {
            this.j.get().j(surfaceHolder);
        }
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_SurfaceView", "surfaceCreated: ");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_SurfaceView", "surfaceDestroyed: ");
        WeakReference<j> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.j.get().xt(surfaceHolder);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public void j(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }
}
