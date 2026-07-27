package com.netease.nimlib.qchat.model;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<Long> f16532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16533c;

    public aa(long j, List<Long> list, long j2) {
        this.f16531a = j;
        if (list != null) {
            this.f16532b = new HashSet(list);
        } else {
            this.f16532b = new HashSet(0);
        }
        this.f16533c = j2;
    }

    public long a() {
        return this.f16531a;
    }

    @NonNull
    public Set<Long> b() {
        return this.f16532b;
    }

    public long c() {
        return this.f16533c;
    }

    public String toString() {
        return "QChatServerRoleInfo{serverId=" + this.f16531a + ", roleIds=" + this.f16532b + ", timetag=" + this.f16533c + '}';
    }

    public static aa a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        long jE = cVar.e(1);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayB = com.netease.nimlib.o.l.b(cVar.c(2));
        if (jSONArrayB != null && jSONArrayB.length() > 0) {
            for (int i = 0; i < jSONArrayB.length(); i++) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(jSONArrayB.getString(i))));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return new aa(jE, arrayList, cVar.e(3));
    }
}
