package com.netease.nimlib.v2.p.b;

import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f17523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f17524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f17525c;

    public b(a aVar, l lVar, List<String> list) {
        this.f17523a = aVar;
        this.f17524b = lVar;
        this.f17525c = list;
    }

    public String a() {
        a aVar = this.f17523a;
        if (aVar == null) {
            return null;
        }
        return aVar.a();
    }

    public V2NIMTeamType b() {
        a aVar = this.f17523a;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    public a c() {
        return this.f17523a;
    }

    public l d() {
        return this.f17524b;
    }

    public List<String> e() {
        return this.f17525c;
    }

    public String toString() {
        return "V2TeamMemberRequestData{teamKey=" + this.f17523a + ", transaction=" + this.f17524b + ", accountIds=" + this.f17525c + '}';
    }
}
