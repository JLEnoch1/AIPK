package com.netease.nimlib.n.d.a;

import com.netease.nimlib.n.b.f;
import com.netease.nimlib.n.b.l;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.netease.nimlib.n.d.a.a.c {
    @Override // com.netease.nimlib.n.d.a.a.c
    public boolean a(com.netease.nimlib.n.e.d dVar) {
        if (Objects.equals(dVar.g(), String.valueOf(f.kLinkKeep.a()))) {
            List<com.netease.nimlib.n.c.d> listM = dVar.m();
            if (listM != null && listM.size() == 2) {
                com.netease.nimlib.n.c.d dVar2 = listM.get(0);
                com.netease.nimlib.n.c.d dVar3 = listM.get(1);
                if (dVar2 != null && dVar2.e().intValue() == l.kConnected.a() && dVar3 != null && dVar3.e().intValue() == l.kDisconnected.a()) {
                    if (!Objects.equals(dVar3.h(), "Heartbeat-discovered link failure") && (!Objects.equals(dVar2.c(), dVar3.c()) || !Objects.equals(dVar2.b(), dVar3.b()))) {
                        return true;
                    }
                    if (Objects.equals(dVar2.i(), dVar3.i())) {
                        dVar2.b(false);
                        dVar3.b(false);
                    } else {
                        dVar2.b(true);
                        dVar3.b(true);
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.netease.nimlib.n.d.a.a.c
    public boolean a(Map<String, Object> map) {
        return Objects.equals(map.get(com.umeng.ccg.a.z), String.valueOf(f.kLinkKeep.a()));
    }
}
