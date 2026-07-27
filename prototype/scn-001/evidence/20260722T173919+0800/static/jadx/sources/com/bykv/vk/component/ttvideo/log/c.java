package com.bykv.vk.component.ttvideo.log;

import android.content.Context;
import com.taobao.accs.AccsState;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8032b;
    public String g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8033c = "";
    public String d = "";
    public String e = "";
    public int h = Integer.MIN_VALUE;
    public String f = com.bykv.vk.component.ttvideo.utils.b.a(null);

    c(a aVar, Context context) {
        this.f8031a = aVar;
    }

    public void a() {
        b();
    }

    public void a(String str) {
        this.f8032b = str;
        this.f = com.bykv.vk.component.ttvideo.utils.b.b(str);
    }

    public void b() {
        Map mapVersionInfo;
        a aVar = this.f8031a;
        if (aVar == null || (mapVersionInfo = aVar.versionInfo()) == null) {
            return;
        }
        this.f8033c = (String) mapVersionInfo.get("pc");
        this.d = (String) mapVersionInfo.get(AccsState.SDK_VERSION);
        this.e = (String) mapVersionInfo.get("sdk_version");
    }

    public void b(String str) {
    }
}
