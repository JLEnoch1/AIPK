package com.netease.nimlib.biz.d.j;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.biz.d.j.m;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.MsgFullKeywordSearchConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMSortOrder;
import com.netease.nimlib.sdk.v2.message.params.V2NIMMessageSearchParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final String f14506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14507c;
    private final long d;
    private final int e;
    private final int f;
    private final int g;

    @Nullable
    private final List<String> h;

    @Nullable
    private final List<String> i;

    @Nullable
    private final List<String> j;

    @Nullable
    private final List<MsgTypeEnum> k;

    @Nullable
    private final List<Integer> l;

    public m(@NonNull String str, long j, long j2, int i, int i2, int i3, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<MsgTypeEnum> list4, @Nullable List<Integer> list5) {
        this.f14506b = str;
        this.f14507c = j;
        this.d = j2;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = list;
        this.i = list2;
        this.j = list3;
        this.k = list4;
        this.l = list5;
    }

    public static m a(MsgFullKeywordSearchConfig msgFullKeywordSearchConfig) {
        if (msgFullKeywordSearchConfig == null) {
            return null;
        }
        return new m(w.b(msgFullKeywordSearchConfig.getKeyword()), Math.max(0L, msgFullKeywordSearchConfig.getFromTime()), Math.max(0L, msgFullKeywordSearchConfig.getToTime()), Math.max(0, msgFullKeywordSearchConfig.getSessionLimit()), Math.max(0, msgFullKeywordSearchConfig.getMsgLimit()), msgFullKeywordSearchConfig.isAsc() ? 1 : 2, msgFullKeywordSearchConfig.getP2pList(), msgFullKeywordSearchConfig.getTeamList(), msgFullKeywordSearchConfig.getSenderList(), msgFullKeywordSearchConfig.getMsgTypeList(), msgFullKeywordSearchConfig.getMsgSubtypeList());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 26;
    }

    public static m a(V2NIMMessageSearchParams v2NIMMessageSearchParams) {
        return new m(w.b(v2NIMMessageSearchParams.getKeyword()), Math.max(0L, v2NIMMessageSearchParams.getBeginTime()), Math.max(0L, v2NIMMessageSearchParams.getEndTime()), Math.max(0, v2NIMMessageSearchParams.getConversationLimit()), Math.max(0, v2NIMMessageSearchParams.getMessageLimit()), v2NIMMessageSearchParams.getSortOrder() == V2NIMSortOrder.V2NIM_SORT_ORDER_DESC ? 2 : 1, v2NIMMessageSearchParams.getP2pAccountIds(), v2NIMMessageSearchParams.getTeamIds(), v2NIMMessageSearchParams.getSenderAccountIds(), com.netease.nimlib.o.f.c(v2NIMMessageSearchParams.getMessageTypes(), new f.b<V2NIMMessageType, MsgTypeEnum>() { // from class: com.netease.nimlib.biz.d.j.m.1
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MsgTypeEnum transform(V2NIMMessageType v2NIMMessageType) {
                return MsgTypeEnum.typeOfValue(v2NIMMessageType.getValue());
            }
        }), v2NIMMessageSearchParams.getMessageSubtypes());
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14506b);
        cVar.a(2, this.f14507c);
        cVar.a(3, this.d);
        cVar.a(4, this.e);
        cVar.a(5, this.f);
        cVar.a(6, this.g);
        if (!com.netease.nimlib.o.f.c((Collection) this.h)) {
            cVar.a(7, com.netease.nimlib.o.f.a(this.h, Constants.ACCEPT_TIME_SEPARATOR_SP));
        }
        if (!com.netease.nimlib.o.f.c((Collection) this.i)) {
            cVar.a(8, com.netease.nimlib.o.f.a(this.i, Constants.ACCEPT_TIME_SEPARATOR_SP));
        }
        if (!com.netease.nimlib.o.f.c((Collection) this.j)) {
            cVar.a(9, com.netease.nimlib.o.f.a(this.j, Constants.ACCEPT_TIME_SEPARATOR_SP));
        }
        if (!com.netease.nimlib.o.f.c((Collection) this.k)) {
            cVar.a(10, com.netease.nimlib.o.f.a(this.k, Constants.ACCEPT_TIME_SEPARATOR_SP, new f.b() { // from class: hc5
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return m.a((MsgTypeEnum) obj);
                }
            }));
        }
        if (!com.netease.nimlib.o.f.c((Collection) this.l)) {
            cVar.a(11, com.netease.nimlib.o.f.a(this.l, Constants.ACCEPT_TIME_SEPARATOR_SP));
        }
        return new com.netease.nimlib.push.packet.c.b().a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(MsgTypeEnum msgTypeEnum) {
        return String.valueOf(msgTypeEnum == null ? null : Integer.valueOf(msgTypeEnum.getValue()));
    }
}
