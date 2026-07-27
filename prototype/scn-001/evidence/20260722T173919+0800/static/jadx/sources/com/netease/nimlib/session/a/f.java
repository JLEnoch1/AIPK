package com.netease.nimlib.session.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.j;
import com.netease.nimlib.session.y;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f16668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16669c;

    @NonNull
    private final HashMap<String, g> d = new HashMap<>();

    private f(long j, y yVar) {
        this.f16667a = j;
        this.f16668b = yVar;
    }

    public static f a(@NonNull com.netease.nimlib.push.packet.b.c cVar, @NonNull List<com.netease.nimlib.push.packet.b.c> list) {
        f fVar = new f(cVar.e(1), y.a(cVar.d(2)));
        Iterator<com.netease.nimlib.push.packet.b.c> it = list.iterator();
        while (it.hasNext()) {
            g gVarA = g.a(it.next());
            if (gVarA != null && gVarA.b() != null && gVarA.c() != null) {
                fVar.a(gVarA);
            }
        }
        return fVar;
    }

    public long b() {
        return this.f16669c;
    }

    public Map<String, g> c() {
        return this.d;
    }

    public String toString() {
        return "RecentReliableInfo{syncRequestRoamingTimestamp=" + this.f16667a + ", type=" + this.f16668b + ", syncResponseTimestamp=" + this.f16669c + ", syncSessionReliableInfos=" + this.d + '}';
    }

    public y a() {
        return this.f16668b;
    }

    public void a(long j) {
        this.f16669c = j;
    }

    @Nullable
    public g a(String str, SessionTypeEnum sessionTypeEnum) {
        return this.d.get(j.a(sessionTypeEnum, str));
    }

    private void a(g gVar) {
        if (gVar == null) {
            return;
        }
        this.d.put(j.a(gVar.c(), gVar.b()), gVar);
    }
}
