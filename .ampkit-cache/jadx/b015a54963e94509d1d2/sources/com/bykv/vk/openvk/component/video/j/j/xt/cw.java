package com.bykv.vk.openvk.component.video.j.j.xt;

import android.content.Context;
import android.os.Build;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.up.j;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public static final ConcurrentHashMap<String, xt> j = new ConcurrentHashMap<>();

    public static synchronized void j(Context context, r rVar, j.InterfaceC0185j interfaceC0185j) {
        if (rVar == null) {
            com.bykv.vk.openvk.component.video.api.m.cw.j(" url、dir and hash is must property   in VideoInfoModel");
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            ConcurrentHashMap<String, xt> concurrentHashMap = j;
            xt xtVar = concurrentHashMap.get(rVar.i());
            if (xtVar == null) {
                xtVar = new xt(context, rVar);
                concurrentHashMap.put(rVar.i(), xtVar);
                rVar.m();
                rVar.i();
            }
            xtVar.j(interfaceC0185j);
        }
        rVar.m();
        rVar.i();
    }

    public static synchronized void j(r rVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            xt xtVarRemove = j.remove(rVar.i());
            if (xtVarRemove != null) {
                xtVarRemove.j(true);
            }
            rVar.m();
            rVar.i();
        }
    }
}
