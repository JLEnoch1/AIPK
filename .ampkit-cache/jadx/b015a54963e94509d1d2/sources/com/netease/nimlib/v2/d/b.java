package com.netease.nimlib.v2.d;

import android.text.TextUtils;
import com.netease.nimlib.biz.d.b.d;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.e;
import com.netease.nimlib.friend.FriendDBHelper;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.friend.model.AddFriendNotify;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriend;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriendListener;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriendService;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendAddApplicationStatus;
import com.netease.nimlib.sdk.v2.friend.option.V2NIMFriendAddApplicationQueryOption;
import com.netease.nimlib.sdk.v2.friend.option.V2NIMFriendSearchOption;
import com.netease.nimlib.sdk.v2.friend.param.V2NIMFriendAddParams;
import com.netease.nimlib.sdk.v2.friend.param.V2NIMFriendDeleteParams;
import com.netease.nimlib.sdk.v2.friend.param.V2NIMFriendSetParams;
import com.netease.nimlib.sdk.v2.friend.result.V2NIMFriendAddApplicationResult;
import com.netease.nimlib.sdk.v2.user.V2NIMUser;
import com.netease.nimlib.sdk.v2.user.V2NIMUserService;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.v2.d.a.c;
import com.netease.nimlib.v2.d.b;
import com.netease.nimlib.v2.m.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class b extends j implements V2NIMFriendService {
    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void acceptAddApplication(V2NIMFriendAddApplication v2NIMFriendAddApplication, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (v2NIMFriendAddApplication instanceof com.netease.nimlib.v2.d.a.a) {
            com.netease.nimlib.biz.d.b.a aVar = new com.netease.nimlib.biz.d.b.a(v2NIMFriendAddApplication.getApplicantAccountId(), (byte) 3, null);
            aVar.a(b());
            aVar.b(true);
            i.a().a(aVar);
            return;
        }
        b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "application is invalid:" + v2NIMFriendAddApplication).o();
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void addFriend(String str, V2NIMFriendAddParams v2NIMFriendAddParams, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (TextUtils.isEmpty(str)) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "accountId isEmpty: " + str).o();
            return;
        }
        if (v2NIMFriendAddParams == null) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "params == null").o();
            return;
        }
        if (!TextUtils.equals(str, e.b())) {
            com.netease.nimlib.biz.d.b.a aVar = new com.netease.nimlib.biz.d.b.a(str, v2NIMFriendAddParams.getAddMode().getValue(), v2NIMFriendAddParams.getPostscript());
            aVar.a(b());
            aVar.b(true);
            i.a().a(aVar);
            return;
        }
        b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "add self: " + str).o();
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void addFriendListener(V2NIMFriendListener v2NIMFriendListener) {
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void checkFriend(List<String> list, V2NIMSuccessCallback<Map<String, Boolean>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (f.c((Collection) list)) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "accountIds isEmpty").o();
            return;
        }
        HashMap map = new HashMap();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            map.put(it.next(), Boolean.FALSE);
        }
        for (com.netease.nimlib.friend.b bVar : FriendDBHelper.queryFriendsBatch(list)) {
            String account = bVar.getAccount();
            boolean z = true;
            if (bVar.c().intValue() != 1 || bVar.d().intValue() != 1) {
                z = false;
            }
            map.put(account, Boolean.valueOf(z));
        }
        b().b(map).o();
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void deleteFriend(String str, V2NIMFriendDeleteParams v2NIMFriendDeleteParams, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (TextUtils.isEmpty(str)) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "accountId isEmpty: " + str).o();
            return;
        }
        if (TextUtils.equals(str, e.b())) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "delete self: " + str).o();
            return;
        }
        if (v2NIMFriendDeleteParams == null) {
            v2NIMFriendDeleteParams = V2NIMFriendDeleteParams.V2NIMFriendDeleteParamsBuilder.builder().build();
        }
        com.netease.nimlib.biz.d.b.b bVar = new com.netease.nimlib.biz.d.b.b(str, v2NIMFriendDeleteParams.isDeleteAlias());
        bVar.a(b());
        bVar.b(true);
        i.a().a(bVar);
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void getAddApplicationList(V2NIMFriendAddApplicationQueryOption v2NIMFriendAddApplicationQueryOption, V2NIMSuccessCallback<V2NIMFriendAddApplicationResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        ArrayList arrayListB;
        if (v2NIMFriendAddApplicationQueryOption == null) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "option == null").o();
            return;
        }
        boolean z = false;
        if (f.c((Collection) v2NIMFriendAddApplicationQueryOption.getStatus())) {
            arrayListB = new ArrayList();
            for (V2NIMFriendAddApplicationStatus v2NIMFriendAddApplicationStatus : V2NIMFriendAddApplicationStatus.values()) {
                arrayListB.add(a.a(v2NIMFriendAddApplicationStatus));
            }
        } else {
            arrayListB = f.b(v2NIMFriendAddApplicationQueryOption.getStatus(), true, new f.b<V2NIMFriendAddApplicationStatus, SystemMessageStatus>() { // from class: com.netease.nimlib.v2.d.b.11
                @Override // com.netease.nimlib.o.f.b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SystemMessageStatus transform(V2NIMFriendAddApplicationStatus v2NIMFriendAddApplicationStatus2) {
                    return a.a(v2NIMFriendAddApplicationStatus2);
                }
            });
        }
        ArrayList<SystemMessage> arrayListQuerySystemMessage = MsgDBHelper.querySystemMessage(f.a((Object[]) new SystemMessageType[]{SystemMessageType.AddFriend}), arrayListB, (int) v2NIMFriendAddApplicationQueryOption.getOffset(), v2NIMFriendAddApplicationQueryOption.getLimit() + 1);
        com.netease.nimlib.session.j.a(arrayListQuerySystemMessage);
        ArrayList arrayListC = f.c(arrayListQuerySystemMessage, new f.b() { // from class: as4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return b.a((SystemMessage) obj);
            }
        });
        if (arrayListQuerySystemMessage.size() <= v2NIMFriendAddApplicationQueryOption.getLimit()) {
            z = true;
        } else {
            arrayListC.remove(arrayListC.size() - 1);
        }
        b().b(new com.netease.nimlib.v2.d.a.b(arrayListC, z ? 0L : v2NIMFriendAddApplicationQueryOption.getOffset() + ((long) arrayListC.size()), z)).o();
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void getAddApplicationUnreadCount(V2NIMSuccessCallback<Integer> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        int iQuerySystemMessagesDistinctCount = MsgDBHelper.querySystemMessagesDistinctCount(SystemMessageType.AddFriend, SystemMessageStatus.init, true);
        if (iQuerySystemMessagesDistinctCount < 0) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_DATABASE_READ_FAILED).o();
        } else {
            b().b(Integer.valueOf(iQuerySystemMessagesDistinctCount)).o();
        }
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void getFriendByIds(List<String> list, V2NIMSuccessCallback<List<V2NIMFriend>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (f.c((Collection) list)) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "accountIds isEmpty").o();
            return;
        }
        ArrayList<c> arrayListB = f.b(FriendDBHelper.queryFriendsBatch(list), true, new f.b<com.netease.nimlib.friend.b, c>() { // from class: com.netease.nimlib.v2.d.b.9
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c transform(com.netease.nimlib.friend.b bVar) {
                return bVar.i();
            }
        });
        HashMap map = new HashMap();
        for (c cVar : arrayListB) {
            map.put(cVar.getAccountId(), cVar);
        }
        final ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (map.containsKey(str)) {
                arrayList.add(map.get(str));
            }
        }
        final l lVarB = b();
        a(arrayList, new y.a<Boolean>() { // from class: com.netease.nimlib.v2.d.b.10
            @Override // com.netease.nimlib.o.y.a
            public void a(Boolean bool) {
                b.this.a(lVarB, (List<c>) arrayList);
            }
        });
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void getFriendList(V2NIMSuccessCallback<List<V2NIMFriend>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        ArrayList<com.netease.nimlib.friend.b> friends = FriendDBHelper.getFriends();
        final l lVarB = b();
        final ArrayList arrayListC = f.c(friends, new f.b<com.netease.nimlib.friend.b, c>() { // from class: com.netease.nimlib.v2.d.b.1
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c transform(com.netease.nimlib.friend.b bVar) {
                return bVar.i();
            }
        });
        a(arrayListC, new y.a<Boolean>() { // from class: com.netease.nimlib.v2.d.b.4
            @Override // com.netease.nimlib.o.y.a
            public void a(Boolean bool) {
                b.this.a(lVarB, (List<c>) arrayListC);
            }
        });
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void rejectAddApplication(V2NIMFriendAddApplication v2NIMFriendAddApplication, String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (v2NIMFriendAddApplication instanceof com.netease.nimlib.v2.d.a.a) {
            com.netease.nimlib.biz.d.b.a aVar = new com.netease.nimlib.biz.d.b.a(v2NIMFriendAddApplication.getApplicantAccountId(), (byte) 4, str);
            aVar.a(b());
            aVar.b(true);
            i.a().a(aVar);
            return;
        }
        b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "application is invalid:" + v2NIMFriendAddApplication).o();
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void removeFriendListener(V2NIMFriendListener v2NIMFriendListener) {
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void searchFriendByOption(V2NIMFriendSearchOption v2NIMFriendSearchOption, V2NIMSuccessCallback<List<V2NIMFriend>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (v2NIMFriendSearchOption == null) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "option == null").o();
            return;
        }
        if (TextUtils.isEmpty(v2NIMFriendSearchOption.getKeyword())) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "getKeyword isEmpty: " + v2NIMFriendSearchOption).o();
            return;
        }
        if (v2NIMFriendSearchOption.isSearchAccountId() || v2NIMFriendSearchOption.isSearchAlias()) {
            final ArrayList arrayListC = f.c(FriendDBHelper.searchFriends(v2NIMFriendSearchOption.getKeyword(), v2NIMFriendSearchOption.isSearchAlias(), v2NIMFriendSearchOption.isSearchAccountId()), new f.b<com.netease.nimlib.friend.b, c>() { // from class: com.netease.nimlib.v2.d.b.2
                @Override // com.netease.nimlib.o.f.b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c transform(com.netease.nimlib.friend.b bVar) {
                    return bVar.i();
                }
            });
            final l lVarB = b();
            a(arrayListC, new y.a<Boolean>() { // from class: com.netease.nimlib.v2.d.b.3
                @Override // com.netease.nimlib.o.y.a
                public void a(Boolean bool) {
                    b.this.a(lVarB, (List<c>) arrayListC);
                }
            });
        } else {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "isSearchAccountId&isSearchAlias false: " + v2NIMFriendSearchOption).o();
        }
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void setAddApplicationRead(V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        MsgDBHelper.setAllSystemMessageRead(f.a((Object[]) new SystemMessageType[]{SystemMessageType.AddFriend}));
        b().b((Object) null).o();
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendService
    public void setFriendInfo(String str, V2NIMFriendSetParams v2NIMFriendSetParams, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (TextUtils.isEmpty(str)) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "accountId isEmpty: " + str).o();
            return;
        }
        if (Objects.equals(str, e.b())) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "accountId can not be self: " + str).o();
            return;
        }
        if (v2NIMFriendSetParams == null) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "params == null").o();
            return;
        }
        if (v2NIMFriendSetParams.getAlias() == null && v2NIMFriendSetParams.getServerExtension() == null) {
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "params is invalid: " + v2NIMFriendSetParams).o();
            return;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(4, str);
        if (v2NIMFriendSetParams.getAlias() != null) {
            cVar.a(8, v2NIMFriendSetParams.getAlias());
        }
        if (v2NIMFriendSetParams.getServerExtension() != null) {
            cVar.a(10, v2NIMFriendSetParams.getServerExtension());
        }
        d dVar = new d(cVar);
        dVar.a(b());
        i.a().a(dVar);
    }

    public static void a(final List<c> list, final y.a<Boolean> aVar) {
        if (f.c((Collection) list)) {
            aVar.a(Boolean.FALSE);
        } else {
            ((V2NIMUserService) NIMClient.getService(V2NIMUserService.class)).getUserList(f.c(list, new f.b<c, String>() { // from class: com.netease.nimlib.v2.d.b.5
                @Override // com.netease.nimlib.o.f.b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public String transform(c cVar) {
                    return cVar.getAccountId();
                }
            }), new V2NIMSuccessCallback<List<V2NIMUser>>() { // from class: com.netease.nimlib.v2.d.b.6
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<V2NIMUser> list2) {
                    if (f.c((Collection) list2)) {
                        aVar.a(Boolean.FALSE);
                        return;
                    }
                    HashMap map = new HashMap();
                    for (V2NIMUser v2NIMUser : list2) {
                        map.put(v2NIMUser.getAccountId(), v2NIMUser);
                    }
                    for (c cVar : list) {
                        cVar.a((V2NIMUser) map.get(cVar.getAccountId()));
                    }
                    aVar.a(Boolean.TRUE);
                }
            }, new V2NIMFailureCallback() { // from class: com.netease.nimlib.v2.d.b.7
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public void onFailure(V2NIMError v2NIMError) {
                    com.netease.nimlib.log.c.b.a.e("V2NIMFriendServiceRemote", "getUserList " + v2NIMError);
                    aVar.a(Boolean.FALSE);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l lVar, List<c> list) {
        lVar.b(f.c(list, new f.b<c, V2NIMFriend>() { // from class: com.netease.nimlib.v2.d.b.8
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V2NIMFriend transform(c cVar) {
                return cVar;
            }
        })).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ V2NIMFriendAddApplication a(SystemMessage systemMessage) {
        String strB;
        String strB2;
        String str;
        AddFriendNotify addFriendNotify = (AddFriendNotify) systemMessage.getAttachObject();
        if (addFriendNotify == null) {
            return null;
        }
        AddFriendNotify.Event event = addFriendNotify.getEvent();
        V2NIMFriendAddApplicationStatus v2NIMFriendAddApplicationStatusA = a.a(systemMessage.getStatus());
        String fromAccount = systemMessage.getFromAccount();
        if (event != AddFriendNotify.Event.RECV_ADD_FRIEND_DIRECT && event != AddFriendNotify.Event.RECV_ADD_FRIEND_VERIFY_REQUEST) {
            strB = e.b();
            str = fromAccount;
            strB2 = str;
        } else {
            String strB3 = e.b();
            if (event != AddFriendNotify.Event.RECV_ADD_FRIEND_VERIFY_REQUEST || v2NIMFriendAddApplicationStatusA == V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_INIT || v2NIMFriendAddApplicationStatusA == V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_DIRECT_ADD) {
                strB = fromAccount;
                strB2 = strB;
            } else {
                strB2 = e.b();
                strB = fromAccount;
            }
            str = strB3;
        }
        return new com.netease.nimlib.v2.d.a.a(strB, str, strB2, systemMessage.getContent(), v2NIMFriendAddApplicationStatusA, systemMessage.getTime(), (v2NIMFriendAddApplicationStatusA == V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_INIT && systemMessage.isUnread()) ? false : true, systemMessage.getMessageServerId(), systemMessage.getMessageId());
    }
}
