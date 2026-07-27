package com.netease.nimlib.chatroom.e;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.netease.nimlib.biz.b.b;
import com.netease.nimlib.c;
import com.netease.nimlib.chatroom.c.d;
import com.netease.nimlib.chatroom.c.h;
import com.netease.nimlib.chatroom.c.l;
import com.netease.nimlib.chatroom.c.m;
import com.netease.nimlib.chatroom.c.n;
import com.netease.nimlib.chatroom.c.o;
import com.netease.nimlib.chatroom.c.p;
import com.netease.nimlib.chatroom.c.s;
import com.netease.nimlib.chatroom.c.t;
import com.netease.nimlib.chatroom.c.u;
import com.netease.nimlib.chatroom.c.v;
import com.netease.nimlib.chatroom.c.w;
import com.netease.nimlib.chatroom.c.x;
import com.netease.nimlib.chatroom.c.y;
import com.netease.nimlib.chatroom.c.z;
import com.netease.nimlib.chatroom.g;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.i.i;
import com.netease.nimlib.i.k;
import com.netease.nimlib.push.packet.b.e;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.antispam.model.AntiSpamConfig;
import com.netease.nimlib.sdk.chatroom.ChatRoomService;
import com.netease.nimlib.sdk.chatroom.constant.ChatRoomModeEnum;
import com.netease.nimlib.sdk.chatroom.constant.MemberQueryType;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMember;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMemberUpdate;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomSpatialLocation;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTagsInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomUpdateInfo;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomResultData;
import com.netease.nimlib.sdk.chatroom.model.GetMessagesByTagsParam;
import com.netease.nimlib.sdk.chatroom.model.MemberOption;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.netease.nimlib.sdk.robot.model.NimRobotInfo;
import com.netease.nimlib.sdk.util.Entry;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.j;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a extends k implements ChatRoomService {

    /* JADX INFO: renamed from: com.netease.nimlib.chatroom.e.a$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14982a;

        static {
            int[] iArr = new int[ChatRoomModeEnum.values().length];
            f14982a = iArr;
            try {
                iArr[ChatRoomModeEnum.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14982a[ChatRoomModeEnum.DEPENDENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14982a[ChatRoomModeEnum.INDEPENDENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void a(boolean z, MemberOption memberOption, int i) {
        a(new s(memberOption.getAccount(), i, z, 0, j.a(memberOption.getNotifyExtension())), memberOption.getRoomId());
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<String>> batchUpdateQueue(String str, List<Entry<String, String>> list, boolean z, Map<String, Object> map) {
        e eVar = new e();
        for (Entry<String, String> entry : list) {
            eVar.a((String) entry.key, (String) entry.value);
        }
        a(new com.netease.nimlib.chatroom.c.a(eVar, z, a(map, 2048)), str);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public AbortableFuture<Void> downloadAttachment(ChatRoomMessage chatRoomMessage, boolean z) {
        com.netease.nimlib.net.a.a.e eVarA = g.a((IMMessageImpl) chatRoomMessage, z, b());
        if (eVarA == null) {
            return null;
        }
        return new i<com.netease.nimlib.net.a.a.e>(eVarA) { // from class: com.netease.nimlib.chatroom.e.a.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                if (b.a().b()) {
                    b.a().a((com.netease.nimlib.net.a.a.e) this.f15179c);
                    return false;
                }
                com.netease.nimlib.net.a.a.g.a().b((com.netease.nimlib.net.a.a.e) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> dropQueue(String str) {
        a(new d(), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public AbortableFuture<EnterChatRoomResultData> enterChatRoom(final EnterChatRoomData enterChatRoomData) {
        com.netease.nimlib.chatroom.d.e().a(b(), enterChatRoomData);
        return new i<EnterChatRoomData>(enterChatRoomData) { // from class: com.netease.nimlib.chatroom.e.a.1
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                a.this.exitChatRoom(enterChatRoomData.getRoomId());
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public AbortableFuture<EnterChatRoomResultData> enterChatRoomEx(EnterChatRoomData enterChatRoomData, int i) {
        if (i > 0) {
            b().d(i);
            com.netease.nimlib.log.b.g("set enter chat room retry count=" + i);
        }
        return enterChatRoom(enterChatRoomData);
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public void exitChatRoom(String str) {
        com.netease.nimlib.chatroom.d.e().a(str);
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public void exitChatRooms(ChatRoomModeEnum chatRoomModeEnum) {
        if (chatRoomModeEnum == null) {
            return;
        }
        int i = AnonymousClass3.f14982a[chatRoomModeEnum.ordinal()];
        if (i == 1) {
            com.netease.nimlib.chatroom.d.e().a();
            com.netease.nimlib.chatroom.d.e().a(c.b());
        } else if (i == 2) {
            com.netease.nimlib.chatroom.d.e().a(false);
        } else {
            if (i != 3) {
                return;
            }
            com.netease.nimlib.chatroom.d.e().a(true);
        }
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<Entry<String, String>>> fetchQueue(String str) {
        a(new n(), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<ChatRoomInfo> fetchRoomInfo(String str) {
        a(new l(), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMember>> fetchRoomMembers(String str, MemberQueryType memberQueryType, long j, int i) {
        a(new com.netease.nimlib.chatroom.c.g((byte) memberQueryType.getValue(), j, i), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMember>> fetchRoomMembersByIds(String str, List<String> list) {
        a(new com.netease.nimlib.chatroom.c.i(list), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMember>> fetchRoomMembersByTag(String str, String str2, long j, int i) {
        a(new h(str2, j, i), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public int getEnterErrorCode(String str) {
        if (com.netease.nimlib.chatroom.c.a().c(str)) {
            return com.netease.nimlib.chatroom.c.a().f(str);
        }
        return -1;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMessage>> getMessagesByTags(GetMessagesByTagsParam getMessagesByTagsParam) {
        if (getMessagesByTagsParam == null) {
            b().a(414).o();
            return null;
        }
        a(new com.netease.nimlib.chatroom.c.j(com.netease.nimlib.chatroom.k.a(getMessagesByTagsParam)), String.valueOf(getMessagesByTagsParam.getRoomId()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> kickMember(String str, String str2, Map<String, Object> map) {
        a(new m(str2, a(map, 1024)), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<ChatRoomMember> markChatRoomBlackList(boolean z, MemberOption memberOption) {
        a(z, memberOption, -1);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<ChatRoomMember> markChatRoomManager(boolean z, MemberOption memberOption) {
        a(z, memberOption, 1);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<ChatRoomMember> markChatRoomMutedList(boolean z, MemberOption memberOption) {
        a(z, memberOption, -2);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> markChatRoomTempMute(boolean z, long j, MemberOption memberOption) {
        a(new u(memberOption.getAccount(), j, z, j.a(memberOption.getNotifyExtension())), memberOption.getRoomId());
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> markChatRoomTempMuteByTag(String str, String str2, boolean z, long j, Map<String, Object> map, String str3) {
        a(new t(str2, j, z, j.a(map), str3), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<ChatRoomMember> markNormalMember(boolean z, MemberOption memberOption) {
        a(z, memberOption, 2);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Entry<String, String>> pollQueue(String str, String str2) {
        a(new o(str2), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<NimRobotInfo>> pullAllRobots(String str) {
        com.netease.nimlib.biz.d.m.a aVar = new com.netease.nimlib.biz.d.m.a(0L);
        aVar.a(b());
        a(aVar, str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMessage>> pullMessageHistory(String str, long j, int i) {
        a(new com.netease.nimlib.chatroom.c.k(j, i), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMessage>> pullMessageHistoryEx(String str, long j, int i, QueryDirectionEnum queryDirectionEnum) {
        a(new com.netease.nimlib.chatroom.c.k(j, i, queryDirectionEnum == QueryDirectionEnum.QUERY_NEW), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<List<ChatRoomMessage>> pullMessageHistoryExType(String str, long j, int i, QueryDirectionEnum queryDirectionEnum, MsgTypeEnum[] msgTypeEnumArr) {
        if (msgTypeEnumArr == null) {
            return pullMessageHistoryEx(str, j, i, queryDirectionEnum);
        }
        int[] iArr = new int[msgTypeEnumArr.length];
        for (int i2 = 0; i2 < msgTypeEnumArr.length; i2++) {
            MsgTypeEnum msgTypeEnum = msgTypeEnumArr[i2];
            if (msgTypeEnum == MsgTypeEnum.undef || msgTypeEnum == MsgTypeEnum.avchat) {
                throw new IllegalArgumentException("typeEnum params of this method have illegal value");
            }
            iArr[i2] = msgTypeEnum.getValue();
        }
        a(new com.netease.nimlib.chatroom.c.k(j, i, queryDirectionEnum == QueryDirectionEnum.QUERY_NEW, iArr), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Long> queryTagMembersCount(String str, String str2) {
        a(new p(str2), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> sendMessage(ChatRoomMessage chatRoomMessage, boolean z) {
        com.netease.nimlib.chatroom.h.a((ChatRoomMessageImpl) chatRoomMessage, z, b(), SystemClock.elapsedRealtime());
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateChatRoomTags(String str, ChatRoomTagsInfo chatRoomTagsInfo) {
        v vVar = new v(chatRoomTagsInfo);
        a(vVar, str);
        com.netease.nimlib.biz.g.b().a(vVar.b(), vVar.c(), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateLocation(String str, ChatRoomSpatialLocation chatRoomSpatialLocation) {
        a(new w(chatRoomSpatialLocation), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateMyRoomRole(String str, ChatRoomMemberUpdate chatRoomMemberUpdate, boolean z, Map<String, Object> map) {
        x xVar = new x(chatRoomMemberUpdate, z, a(map, 2048));
        com.netease.nimlib.chatroom.c.a().a(str, chatRoomMemberUpdate);
        a(xVar, str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateQueue(String str, String str2, String str3) {
        updateQueueEx(str, str2, str3, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateQueueEx(String str, String str2, String str3, boolean z) {
        updateQueue(str, str2, str3, z, null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateRoomInfo(String str, ChatRoomUpdateInfo chatRoomUpdateInfo, boolean z, Map<String, Object> map) {
        a(new z(chatRoomUpdateInfo, z, j.a(map)), str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateQueue(String str, String str2, String str3, boolean z, String str4) {
        a(new y(str2, str3, z, str4), str);
        return null;
    }

    private void a(com.netease.nimlib.biz.d.a aVar, String str) {
        a(aVar, str, (com.netease.nimlib.i.l) null);
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateRoomInfo(String str, ChatRoomUpdateInfo chatRoomUpdateInfo, boolean z, Map<String, Object> map, AntiSpamConfig antiSpamConfig) {
        a(new z(chatRoomUpdateInfo, z, j.a(map), antiSpamConfig), str);
        return null;
    }

    private void a(com.netease.nimlib.biz.d.a aVar, String str, @Nullable com.netease.nimlib.i.l lVar) {
        if (lVar == null) {
            lVar = b();
        }
        aVar.a(lVar);
        com.netease.nimlib.chatroom.d.e().a(new com.netease.nimlib.chatroom.o(str, aVar), str);
    }

    @Override // com.netease.nimlib.sdk.chatroom.ChatRoomService
    public InvocationFuture<Void> updateMyRoomRole(String str, ChatRoomMemberUpdate chatRoomMemberUpdate, boolean z, Map<String, Object> map, AntiSpamConfig antiSpamConfig) {
        x xVar = new x(chatRoomMemberUpdate, z, a(map, 2048), antiSpamConfig);
        com.netease.nimlib.chatroom.c.a().a(str, chatRoomMemberUpdate);
        a(xVar, str);
        return null;
    }

    private String a(Map<String, Object> map, int i) {
        String strA = j.a(map);
        if (TextUtils.isEmpty(strA) || strA.length() <= i) {
            return strA;
        }
        throw new IllegalArgumentException("length over limit " + i);
    }
}
