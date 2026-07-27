package com.netease.nimlib.friend;

import com.netease.nimlib.sdk.friend.constant.FriendRelationship;
import com.netease.nimlib.sdk.friend.constant.FriendSource;
import com.netease.nimlib.sdk.friend.model.Friend;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Friend {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f15069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f15070c;
    private Byte d;
    private String e;
    private Long f;
    private Map<String, Object> g;
    private String h;
    private Long i;
    private Long j;
    private String k;

    public static final b a(String str) {
        b bVar = new b();
        bVar.b(str);
        bVar.a((Integer) 1);
        bVar.b((Integer) 1);
        bVar.a((Byte) (byte) 0);
        return bVar;
    }

    public void b(String str) {
        this.f15068a = str;
    }

    public void c(Long l) {
        this.i = l;
    }

    public void d(String str) {
        this.h = str;
        this.g = a.c(str);
    }

    public void e(String str) {
        this.k = str;
    }

    public Long f() {
        return this.i;
    }

    public Long g() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.friend.model.Friend
    public String getAccount() {
        return this.f15068a;
    }

    @Override // com.netease.nimlib.sdk.friend.model.Friend
    public String getAlias() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.friend.model.Friend
    public Map<String, Object> getExtension() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.friend.model.Friend
    public String getServerExtension() {
        return this.k;
    }

    public String h() {
        return this.h;
    }

    public com.netease.nimlib.v2.d.a.c i() {
        com.netease.nimlib.v2.d.a.c cVar = new com.netease.nimlib.v2.d.a.c(getAccount());
        cVar.a(getAlias());
        if (d() != null) {
            cVar.b(d().intValue());
        }
        if (e() != null) {
            cVar.c(e().longValue());
        }
        if (f() != null) {
            cVar.a(f().longValue());
        }
        cVar.c(getServerExtension());
        if (c() != null) {
            cVar.a(c().intValue());
        }
        cVar.b(h());
        if (b() != null) {
            cVar.a(b().getValue());
        } else {
            cVar.a((byte) 0);
        }
        if (g() != null) {
            cVar.b(g().longValue());
        }
        return cVar;
    }

    public void b(Integer num) {
        this.f15070c = num;
    }

    public void c(String str) {
        this.e = str;
    }

    public Long e() {
        return this.f;
    }

    public void b(Long l) {
        this.f = l;
    }

    public Integer c() {
        return this.f15069b;
    }

    public Integer d() {
        return this.f15070c;
    }

    public FriendSource b() {
        return FriendSource.friendSourceOfValue(this.d.byteValue());
    }

    public static final b a(com.netease.nimlib.push.packet.b.c cVar) {
        b bVar = new b();
        bVar.b(cVar.c(4));
        bVar.a(Integer.valueOf(cVar.d(5)));
        bVar.b(Integer.valueOf(cVar.d(6)));
        bVar.a(Byte.valueOf((byte) cVar.d(7)));
        bVar.c(cVar.c(8));
        bVar.b(Long.valueOf(cVar.e(9)));
        bVar.d(cVar.c(10));
        bVar.c(Long.valueOf(cVar.e(11)));
        bVar.a(Long.valueOf(cVar.e(12)));
        bVar.e(cVar.c(13));
        return bVar;
    }

    public void a(Long l) {
        this.j = l;
    }

    public void a(Integer num) {
        this.f15069b = num;
    }

    public void a(Byte b2) {
        this.d = b2;
    }

    public FriendRelationship a() {
        return FriendRelationship.RelationshipOfValue(this.f15069b.intValue());
    }

    public static String a(b bVar) {
        if (bVar == null) {
            return "FriendImpl{null}";
        }
        return "FriendImpl{account='" + bVar.f15068a + "', flag=" + bVar.f15069b + ", beFlag=" + bVar.f15070c + ", alias='" + bVar.e + "', bits=" + bVar.f + ", createTime=" + bVar.i + ", updateTime=" + bVar.j + ", serverExtension='" + bVar.k + "'}";
    }
}
