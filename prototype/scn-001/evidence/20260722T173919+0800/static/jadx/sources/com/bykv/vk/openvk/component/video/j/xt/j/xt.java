package com.bykv.vk.openvk.component.video.j.xt.j;

import android.content.Context;
import com.bykv.vk.openvk.component.video.j.xt.r;
import com.bykv.vk.openvk.component.video.j.xt.up;
import com.bytedance.sdk.component.oq.g;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j {
    public final File j;

    @Override // com.bykv.vk.openvk.component.video.j.xt.j.j
    public File cw(String str) {
        return up(str);
    }

    public void j() {
        com.bykv.vk.openvk.component.video.j.cw.j.j(new g("clear") { // from class: com.bykv.vk.openvk.component.video.j.xt.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                xt.this.xt();
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.j.j
    public File r(String str) {
        return up(str);
    }

    File up(String str) {
        return new File(this.j, str);
    }

    public void xt() {
        r.cw().r();
        Context context = up.getContext();
        if (context != null) {
            com.bykv.vk.openvk.component.video.j.xt.xt.cw.j(context).j(1);
        }
        for (File file : this.j.listFiles()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }
}
