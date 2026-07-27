package com.netease.nimlib.biz.d.l;

import com.netease.nimlib.sdk.v2.message.enums.V2NIMQueryDirection;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import com.netease.nimlib.sdk.v2.team.option.V2NIMTeamMemberQueryOption;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMTeamType f14556c;
    private com.netease.nimlib.push.packet.b.c d;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public h(String str, V2NIMTeamType v2NIMTeamType, V2NIMTeamMemberQueryOption v2NIMTeamMemberQueryOption) {
        this.f14555b = str;
        this.f14556c = v2NIMTeamType;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.d = cVar;
        cVar.a(1, str);
        this.d.a(2, v2NIMTeamType.getValue());
        this.d.a(3, v2NIMTeamMemberQueryOption.getRoleQueryType().getValue());
        if (v2NIMTeamMemberQueryOption.isOnlyChatBanned() != null) {
            this.d.a(4, Boolean.TRUE.equals(v2NIMTeamMemberQueryOption.isOnlyChatBanned()) ? 1 : 0);
        }
        this.d.a(5, v2NIMTeamMemberQueryOption.getNextToken());
        if (v2NIMTeamMemberQueryOption.getLimit() != null) {
            this.d.a(6, v2NIMTeamMemberQueryOption.getLimit().intValue());
        }
        this.d.a(7, v2NIMTeamMemberQueryOption.getDirection() == V2NIMQueryDirection.V2NIM_QUERY_DIRECTION_ASC ? 0 : 1);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************GetMemberListByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.d);
        com.netease.nimlib.log.b.J("************ GetMemberListByPageRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 36;
    }

    public String d() {
        return this.f14555b;
    }

    public V2NIMTeamType e() {
        return this.f14556c;
    }
}
