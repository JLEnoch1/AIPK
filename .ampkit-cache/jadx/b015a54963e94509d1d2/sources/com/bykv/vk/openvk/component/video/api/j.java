package com.bykv.vk.openvk.component.video.api;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.api.cw.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface j {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.api.j$j, reason: collision with other inner class name */
    public interface InterfaceC0183j {
        void cw(j jVar);

        void j(j jVar);

        void j(j jVar, int i);

        void j(j jVar, int i, int i2);

        void j(j jVar, int i, int i2, int i3);

        void j(j jVar, long j);

        void j(j jVar, long j, long j2);

        void j(j jVar, com.bykv.vk.openvk.component.video.api.cw.xt xtVar);

        void j(j jVar, JSONObject jSONObject, String str);

        void j(j jVar, boolean z);

        void xt(j jVar);

        void xt(j jVar, int i);
    }

    SurfaceHolder ae();

    long av();

    boolean az();

    void cw();

    void cw(boolean z);

    boolean g();

    int i();

    void j();

    void j(float f);

    void j(int i);

    void j(long j);

    void j(SurfaceTexture surfaceTexture);

    void j(SurfaceHolder surfaceHolder);

    void j(r rVar);

    void j(InterfaceC0183j interfaceC0183j);

    void j(boolean z);

    void j(boolean z, long j, boolean z2);

    boolean jy();

    boolean m();

    long mi();

    boolean oq();

    int qv();

    void r();

    SurfaceTexture tl();

    void up();

    int vl();

    long w();

    boolean ws();

    void xt();

    void xt(int i);

    void xt(boolean z);
}
