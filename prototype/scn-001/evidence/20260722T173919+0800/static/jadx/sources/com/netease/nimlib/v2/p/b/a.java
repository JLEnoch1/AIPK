package com.netease.nimlib.v2.p.b;

import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V2NIMTeamType f17522b;

    public a(String str, V2NIMTeamType v2NIMTeamType) {
        this.f17521a = str;
        this.f17522b = v2NIMTeamType;
    }

    public String a() {
        return this.f17521a;
    }

    public V2NIMTeamType b() {
        return this.f17522b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f17521a, aVar.f17521a) && this.f17522b == aVar.f17522b;
    }

    public int hashCode() {
        return Objects.hash(this.f17521a, this.f17522b);
    }

    public String toString() {
        return "V2TeamKey{teamId='" + this.f17521a + "', teamType=" + this.f17522b + '}';
    }
}
