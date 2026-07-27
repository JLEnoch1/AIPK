package com.baidu.platform.comapi.map.d0.f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.d0.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected MapController f5942a;

    public a(MapController mapController) {
        this.f5942a = mapController;
    }

    public void a(com.baidu.platform.comapi.map.d0.e.b bVar) {
    }

    public abstract void a(com.baidu.platform.comapi.map.d0.e.b bVar, Pair<a.d, a.d> pair);

    public abstract void a(com.baidu.platform.comapi.map.d0.e.b bVar, MotionEvent motionEvent);
}
