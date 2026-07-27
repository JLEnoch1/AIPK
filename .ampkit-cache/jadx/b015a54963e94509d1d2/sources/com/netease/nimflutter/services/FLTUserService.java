package com.netease.nimflutter.services;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.ResultCallback;
import com.netease.nimflutter.SafeResult;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.friend.FriendService;
import com.netease.nimlib.sdk.friend.FriendServiceObserve;
import com.netease.nimlib.sdk.friend.constant.FriendFieldEnum;
import com.netease.nimlib.sdk.friend.constant.VerifyType;
import com.netease.nimlib.sdk.friend.model.AddFriendData;
import com.netease.nimlib.sdk.friend.model.BlackListChangedNotify;
import com.netease.nimlib.sdk.friend.model.Friend;
import com.netease.nimlib.sdk.friend.model.FriendChangedNotify;
import com.netease.nimlib.sdk.friend.model.MuteListChangedNotify;
import com.netease.nimlib.sdk.uinfo.UserService;
import com.netease.nimlib.sdk.uinfo.UserServiceObserve;
import com.netease.nimlib.sdk.uinfo.constant.GenderEnum;
import com.netease.nimlib.sdk.uinfo.constant.UserInfoFieldEnum;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.yunxin.kit.alog.ALog;
import com.taobao.accs.utl.UtilityImpl;
import defpackage.e31;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.o40;
import defpackage.ou0;
import defpackage.p83;
import defpackage.pn1;
import defpackage.pu0;
import defpackage.qu0;
import defpackage.ru0;
import defpackage.s14;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTUserService extends FLTService {
    private final Observer<BlackListChangedNotify> blackListChangedObserve;
    private final Observer<FriendChangedNotify> friendChangedObserver;
    private final Observer<MuteListChangedNotify> muteListChangedObserve;
    private final String serviceName;
    private final String tag;
    private final Observer<List<NimUserInfo>> userInfoChangedObserver;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTUserService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTUserService$1", f = "FLTUserService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTUserService.this.new AnonymousClass1(o40Var);
        }

        @Override // defpackage.e31
        public final Object invoke(o40<? super k34> o40Var) {
            return ((AnonymousClass1) create(o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            ((UserServiceObserve) NIMClient.getService(UserServiceObserve.class)).observeUserInfoUpdate(FLTUserService.this.userInfoChangedObserver, true);
            ((FriendServiceObserve) NIMClient.getService(FriendServiceObserve.class)).observeFriendChangedNotify(FLTUserService.this.friendChangedObserver, true);
            ((FriendServiceObserve) NIMClient.getService(FriendServiceObserve.class)).observeBlackListChangedNotify(FLTUserService.this.blackListChangedObserve, true);
            ((FriendServiceObserve) NIMClient.getService(FriendServiceObserve.class)).observeMuteListChangedNotify(FLTUserService.this.muteListChangedObserve, true);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTUserService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.tag = "FLTUserService";
        this.serviceName = "UserService";
        this.userInfoChangedObserver = new ou0(this);
        this.friendChangedObserver = new pu0(this);
        this.blackListChangedObserve = new qu0(this);
        this.muteListChangedObserve = new ru0(this);
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    private final void ackAddFriend(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("isAgree");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        ((FriendService) NIMClient.getService(FriendService.class)).ackAddFriendRequest(str, bool != null ? bool.booleanValue() : false).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.ackAddFriend.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("ackAddFriend", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("ackAddFriend", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                System.out.println((Object) (FLTUserService.this.tag + " ackAddFriend onSuccess"));
                ALog.d(FLTUserService.this.tag, "ackAddFriend onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    private final void addFriend(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("message");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("verifyType");
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        VerifyType verifyType = VerifyType.DIRECT_ADD;
        if ((num == null || num.intValue() != 0) && num != null && num.intValue() == 1) {
            verifyType = VerifyType.VERIFY_REQUEST;
        }
        ((FriendService) NIMClient.getService(FriendService.class)).addFriend(new AddFriendData(str, verifyType, str2)).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.addFriend.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("addFriend", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("addFriend", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                System.out.println((Object) (FLTUserService.this.tag + " addFriend onSuccess"));
                ALog.d(FLTUserService.this.tag, "addFriend onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    private final void addToBlackList(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        ((FriendService) NIMClient.getService(FriendService.class)).addToBlackList(obj instanceof String ? (String) obj : null).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.addToBlackList.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("addToBlackList", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("addToBlackList", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                ALog.d(FLTUserService.this.tag, "addToBlackList onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void blackListChangedObserve$lambda$5(FLTUserService fLTUserService, BlackListChangedNotify blackListChangedNotify) {
        pn1.f(fLTUserService, "this$0");
        FLTService.notifyEvent$default(fLTUserService, "onBlackListChanged", new HashMap(), null, 4, null);
    }

    private final void deleteFriend(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("includeAlias");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        ((FriendService) NIMClient.getService(FriendService.class)).deleteFriend(str, bool != null ? bool.booleanValue() : true).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.deleteFriend.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("deleteFriend", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("deleteFriend", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                ALog.d(FLTUserService.this.tag, "deleteFriend onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void fetchUserInfoList(Map<String, ?> map, final ResultCallback<List<NimUserInfo>> resultCallback) {
        Object obj = map.get("userIdList");
        List<String> list = obj instanceof List ? (List) obj : null;
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            resultCallback.result(new NimResult<>(-1, null, "fetchUserInfos but the userIds is empty!", null, 10, null));
        } else {
            ((UserService) NIMClient.getService(UserService.class)).fetchUserInfo(list).setCallback(new RequestCallback<List<? extends NimUserInfo>>() { // from class: com.netease.nimflutter.services.FLTUserService.fetchUserInfoList.1
                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onException(Throwable th) {
                    FLTUserService.this.onException("fetchUserInfo", th, resultCallback);
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onFailed(int i) {
                    FLTUserService.this.onFailed("fetchUserInfo", i, resultCallback);
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onSuccess(List<? extends NimUserInfo> list3) {
                    ALog.d(FLTUserService.this.tag, "fetchUserInfo onSuccess");
                    resultCallback.result(new NimResult<>(0, list3, null, new e31<List<? extends NimUserInfo>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService$fetchUserInfoList$1$onSuccess$1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(List<? extends NimUserInfo> list4) {
                            pn1.f(list4, "it");
                            Pair[] pairArr = new Pair[1];
                            List<? extends NimUserInfo> list5 = list4;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list5, 10));
                            for (NimUserInfo nimUserInfo : list5) {
                                arrayList.add(nimUserInfo != null ? ExtensionsKt.toMap(nimUserInfo) : null);
                            }
                            pairArr[0] = k14.a("userInfoList", CollectionsKt___CollectionsKt.i0(arrayList));
                            return b0.l(pairArr);
                        }
                    }, 4, null));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void friendChangedObserver$lambda$4(FLTUserService fLTUserService, FriendChangedNotify friendChangedNotify) {
        pn1.f(fLTUserService, "this$0");
        List<Friend> addedOrUpdatedFriends = friendChangedNotify.getAddedOrUpdatedFriends();
        List<String> deletedFriends = friendChangedNotify.getDeletedFriends();
        Pair[] pairArr = new Pair[1];
        pn1.e(addedOrUpdatedFriends, "addedOrUpdatedFriends");
        List<Friend> list = addedOrUpdatedFriends;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        for (Friend friend : list) {
            pn1.e(friend, "it");
            arrayList.add(ExtensionsKt.toMap(friend));
        }
        pairArr[0] = k14.a("addedOrUpdatedFriendList", CollectionsKt___CollectionsKt.i0(arrayList));
        FLTService.notifyEvent$default(fLTUserService, "onFriendAddedOrUpdated", b0.l(pairArr), null, 4, null);
        Pair[] pairArr2 = new Pair[1];
        pn1.e(deletedFriends, "deletedFriendAccounts");
        List<String> list2 = deletedFriends;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((String) it.next()).toString());
        }
        pairArr2[0] = k14.a("deletedFriendAccountList", CollectionsKt___CollectionsKt.i0(arrayList2));
        FLTService.notifyEvent$default(fLTUserService, "onFriendAccountDeleted", b0.l(pairArr2), null, 4, null);
    }

    private final void getAllUserInfo(ResultCallback<List<NimUserInfo>> resultCallback) {
        resultCallback.result(new NimResult<>(0, ((UserService) NIMClient.getService(UserService.class)).getAllUserInfo(), null, new e31<List<? extends NimUserInfo>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getAllUserInfo.1
            @Override // defpackage.e31
            public final Map<String, Object> invoke(List<? extends NimUserInfo> list) {
                pn1.f(list, "it");
                Pair[] pairArr = new Pair[1];
                List<? extends NimUserInfo> list2 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
                for (NimUserInfo nimUserInfo : list2) {
                    arrayList.add(nimUserInfo != null ? ExtensionsKt.toMap(nimUserInfo) : null);
                }
                pairArr[0] = k14.a("userInfoList", CollectionsKt___CollectionsKt.i0(arrayList));
                return b0.l(pairArr);
            }
        }, 4, null));
    }

    private final void getBlackList(ResultCallback<List<String>> resultCallback) {
        resultCallback.result(new NimResult<>(0, ((FriendService) NIMClient.getService(FriendService.class)).getBlackList(), null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getBlackList.1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list) {
                return invoke2((List<String>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Map<String, Object> invoke2(List<String> list) {
                pn1.f(list, "it");
                return b0.l(k14.a("userIdList", list));
            }
        }, 4, null));
    }

    private final void getFriend(Map<String, ?> map, ResultCallback<Friend> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(str)) {
            resultCallback.result(new NimResult<>(-1, null, "getFriend but the userId is empty!", null, 10, null));
        } else {
            resultCallback.result(new NimResult<>(0, ((FriendService) NIMClient.getService(FriendService.class)).getFriendByAccount(str), null, new e31<Friend, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getFriend.1
                @Override // defpackage.e31
                public final Map<String, Object> invoke(Friend friend) {
                    pn1.f(friend, "it");
                    return ExtensionsKt.toMap(friend);
                }
            }, 4, null));
        }
    }

    private final void getFriendAccounts(ResultCallback<List<String>> resultCallback) {
        resultCallback.result(new NimResult<>(0, ((FriendService) NIMClient.getService(FriendService.class)).getFriendAccounts(), null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getFriendAccounts.1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list) {
                return invoke2((List<String>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Map<String, Object> invoke2(List<String> list) {
                pn1.f(list, "it");
                return b0.l(k14.a("userIdList", list));
            }
        }, 4, null));
    }

    private final void getFriendList(ResultCallback<List<Friend>> resultCallback) {
        List<Friend> friends = ((FriendService) NIMClient.getService(FriendService.class)).getFriends();
        System.out.println((Object) (this.tag + " getFriendList result = " + friends));
        resultCallback.result(new NimResult<>(0, friends, null, new e31<List<? extends Friend>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getFriendList.1
            @Override // defpackage.e31
            public final Map<String, Object> invoke(List<? extends Friend> list) {
                pn1.f(list, "it");
                Pair[] pairArr = new Pair[1];
                List<? extends Friend> list2 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
                for (Friend friend : list2) {
                    arrayList.add(friend != null ? ExtensionsKt.toMap(friend) : null);
                }
                pairArr[0] = k14.a("friendList", CollectionsKt___CollectionsKt.i0(arrayList));
                return b0.l(pairArr);
            }
        }, 4, null));
    }

    private final void getMuteList(ResultCallback<List<String>> resultCallback) {
        resultCallback.result(new NimResult<>(0, ((FriendService) NIMClient.getService(FriendService.class)).getMuteList(), null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getMuteList.1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list) {
                return invoke2((List<String>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Map<String, Object> invoke2(List<String> list) {
                pn1.f(list, "it");
                return b0.l(k14.a("userIdList", list));
            }
        }, 4, null));
    }

    private final void getUserInfo(Map<String, ?> map, ResultCallback<NimUserInfo> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(str)) {
            resultCallback.result(new NimResult<>(-1, null, "getUserInfo but the userId is empty!", null, 10, null));
        } else {
            resultCallback.result(new NimResult<>(0, ((UserService) NIMClient.getService(UserService.class)).getUserInfo(str), null, new e31<NimUserInfo, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getUserInfo.1
                @Override // defpackage.e31
                public final Map<String, Object> invoke(NimUserInfo nimUserInfo) {
                    pn1.f(nimUserInfo, "it");
                    return ExtensionsKt.toMap(nimUserInfo);
                }
            }, 4, null));
        }
    }

    private static /* synthetic */ void getUserInfoChangedObserver$annotations() {
    }

    private final void getUserInfoList(Map<String, ?> map, ResultCallback<List<NimUserInfo>> resultCallback) {
        Object obj = map.get("userIdList");
        List<String> list = obj instanceof List ? (List) obj : null;
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            resultCallback.result(new NimResult<>(-1, null, "getUserInfoList but the userIds is empty!", null, 10, null));
        } else {
            resultCallback.result(new NimResult<>(0, ((UserService) NIMClient.getService(UserService.class)).getUserInfoList(list), null, new e31<List<? extends NimUserInfo>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService.getUserInfoList.1
                @Override // defpackage.e31
                public final Map<String, Object> invoke(List<? extends NimUserInfo> list3) {
                    pn1.f(list3, "it");
                    Pair[] pairArr = new Pair[1];
                    List<? extends NimUserInfo> list4 = list3;
                    ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list4, 10));
                    for (NimUserInfo nimUserInfo : list4) {
                        arrayList.add(nimUserInfo != null ? ExtensionsKt.toMap(nimUserInfo) : null);
                    }
                    pairArr[0] = k14.a("userInfoList", CollectionsKt___CollectionsKt.i0(arrayList));
                    return b0.l(pairArr);
                }
            }, 4, null));
        }
    }

    private final void isInBlackList(Map<String, ?> map, ResultCallback<Boolean> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        boolean zIsInBlackList = ((FriendService) NIMClient.getService(FriendService.class)).isInBlackList(str);
        ALog.d(this.tag, "user = " + str + " isInBlackList = " + zIsInBlackList);
        resultCallback.result(new NimResult<>(0, Boolean.valueOf(zIsInBlackList), null, null, 12, null));
    }

    private final void isMute(Map<String, ?> map, ResultCallback<Boolean> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        boolean zIsNeedMessageNotify = ((FriendService) NIMClient.getService(FriendService.class)).isNeedMessageNotify(str);
        String str2 = this.tag;
        StringBuilder sb = new StringBuilder();
        sb.append("userId = ");
        sb.append(str);
        sb.append(" isMute = ");
        sb.append(!zIsNeedMessageNotify);
        ALog.d(str2, sb.toString());
        resultCallback.result(new NimResult<>(0, Boolean.valueOf(!zIsNeedMessageNotify), null, null, 12, null));
    }

    private final void isMyFriend(Map<String, ?> map, ResultCallback<Boolean> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        boolean zIsMyFriend = ((FriendService) NIMClient.getService(FriendService.class)).isMyFriend(str);
        ALog.d(this.tag, "user = " + str + " isMyFriend = " + zIsMyFriend);
        resultCallback.result(new NimResult<>(0, Boolean.valueOf(zIsMyFriend), null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void muteListChangedObserve$lambda$6(FLTUserService fLTUserService, MuteListChangedNotify muteListChangedNotify) {
        pn1.f(fLTUserService, "this$0");
        pn1.e(muteListChangedNotify, "it");
        Map<String, Object> map = ExtensionsKt.toMap(muteListChangedNotify);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        FLTService.notifyEvent$default(fLTUserService, "onMuteListChanged", s14.c(map), null, 4, null);
    }

    private final void removeFromBlackList(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        ((FriendService) NIMClient.getService(FriendService.class)).removeFromBlackList(obj instanceof String ? (String) obj : null).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.removeFromBlackList.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("removeFromBlackList", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("removeFromBlackList", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                ALog.d(FLTUserService.this.tag, "removeFromBlackList onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void searchAccountByAlias(Map<String, ?> map, final ResultCallback<List<String>> resultCallback) {
        Object obj = map.get("alias");
        ((FriendService) NIMClient.getService(FriendService.class)).searchAccountByAlias(obj instanceof String ? (String) obj : null).setCallback(new RequestCallback<List<? extends String>>() { // from class: com.netease.nimflutter.services.FLTUserService.searchAccountByAlias.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("searchAccountByAlias onException", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("searchAccountByAlias onFailed", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> list) {
                onSuccess2((List<String>) list);
            }

            /* JADX INFO: renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(List<String> list) {
                ALog.d(FLTUserService.this.tag, "searchAccountByAlias onSuccess");
                resultCallback.result(new NimResult<>(0, list, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService$searchAccountByAlias$1$onSuccess$1
                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list2) {
                        return invoke2((List<String>) list2);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final Map<String, Object> invoke2(List<String> list2) {
                        pn1.f(list2, "it");
                        Pair[] pairArr = new Pair[1];
                        List<String> list3 = list2;
                        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) it.next());
                        }
                        pairArr[0] = k14.a("userIdList", CollectionsKt___CollectionsKt.i0(arrayList));
                        return b0.l(pairArr);
                    }
                }, 4, null));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void searchFriendsByKeyword(Map<String, ?> map, final ResultCallback<List<Friend>> resultCallback) {
        Object obj = map.get("keyword");
        ((FriendService) NIMClient.getService(FriendService.class)).searchFriendsByKeyword(obj instanceof String ? (String) obj : null).setCallback(new RequestCallback<List<? extends Friend>>() { // from class: com.netease.nimflutter.services.FLTUserService.searchFriendsByKeyword.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("searchFriendsByKeyword onException", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("searchFriendsByKeyword onFailed", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends Friend> list) {
                ALog.d(FLTUserService.this.tag, "searchFriendsByKeyword onSuccess");
                resultCallback.result(new NimResult<>(0, list, null, new e31<List<? extends Friend>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService$searchFriendsByKeyword$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends Friend> list2) {
                        pn1.f(list2, "it");
                        Pair[] pairArr = new Pair[1];
                        List<? extends Friend> list3 = list2;
                        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                        for (Friend friend : list3) {
                            arrayList.add(friend != null ? ExtensionsKt.toMap(friend) : null);
                        }
                        pairArr[0] = k14.a("friendList", CollectionsKt___CollectionsKt.i0(arrayList));
                        return b0.l(pairArr);
                    }
                }, 4, null));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void searchUserIdListByNick(Map<String, ?> map, final ResultCallback<List<String>> resultCallback) {
        Object obj = map.get("nick");
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(str)) {
            resultCallback.result(new NimResult<>(-1, null, "searchUserIdByNick by nick is empty", null, 10, null));
        } else {
            ((UserService) NIMClient.getService(UserService.class)).searchAccountByName(str).setCallback(new RequestCallback<List<? extends String>>() { // from class: com.netease.nimflutter.services.FLTUserService.searchUserIdListByNick.1
                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onException(Throwable th) {
                    FLTUserService.this.onException("searchUserIdListByNick", th, resultCallback);
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onFailed(int i) {
                    FLTUserService.this.onFailed("searchUserIdListByNick", i, resultCallback);
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> list) {
                    onSuccess2((List<String>) list);
                }

                /* JADX INFO: renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(List<String> list) {
                    ALog.d(FLTUserService.this.tag, "searchUserIdByNick onSuccess");
                    resultCallback.result(new NimResult<>(0, list, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService$searchUserIdListByNick$1$onSuccess$1
                        @Override // defpackage.e31
                        public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list2) {
                            return invoke2((List<String>) list2);
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final Map<String, Object> invoke2(List<String> list2) {
                            pn1.f(list2, "it");
                            Pair[] pairArr = new Pair[1];
                            List<String> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) it.next());
                            }
                            pairArr[0] = k14.a("userIdList", CollectionsKt___CollectionsKt.i0(arrayList));
                            return b0.l(pairArr);
                        }
                    }, 4, null));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void searchUserInfoListByKeyword(Map<String, ?> map, final ResultCallback<List<NimUserInfo>> resultCallback) {
        Object obj = map.get("keyword");
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(str)) {
            resultCallback.result(new NimResult<>(-1, null, "searchUserInfoByKeyword but keyword is empty", null, 10, null));
        } else {
            ((UserService) NIMClient.getService(UserService.class)).searchUserInfosByKeyword(str).setCallback(new RequestCallback<List<? extends NimUserInfo>>() { // from class: com.netease.nimflutter.services.FLTUserService.searchUserInfoListByKeyword.1
                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onException(Throwable th) {
                    FLTUserService.this.onException("searchUserInfoListByKeyword", th, resultCallback);
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onFailed(int i) {
                    FLTUserService.this.onFailed("searchUserInfoListByKeyword", i, resultCallback);
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onSuccess(List<? extends NimUserInfo> list) {
                    ALog.d(FLTUserService.this.tag, "searchUserInfoListByKeyword onSuccess");
                    resultCallback.result(new NimResult<>(0, list, null, new e31<List<? extends NimUserInfo>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTUserService$searchUserInfoListByKeyword$1$onSuccess$1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(List<? extends NimUserInfo> list2) {
                            pn1.f(list2, "it");
                            Pair[] pairArr = new Pair[1];
                            List<? extends NimUserInfo> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            for (NimUserInfo nimUserInfo : list3) {
                                arrayList.add(nimUserInfo != null ? ExtensionsKt.toMap(nimUserInfo) : null);
                            }
                            pairArr[0] = k14.a("userInfoList", CollectionsKt___CollectionsKt.i0(arrayList));
                            return b0.l(pairArr);
                        }
                    }, 4, null));
                }
            });
        }
    }

    private final void setMute(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("isMute");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        ((FriendService) NIMClient.getService(FriendService.class)).setMessageNotify(str, true ^ (bool != null ? bool.booleanValue() : true)).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.setMute.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("setMute", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("setMute", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                ALog.d(FLTUserService.this.tag, "setMute onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    private final void updateFriend(Map<String, ?> map, final ResultCallback<Void> resultCallback) {
        Object obj = map.get("userId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("alias");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "";
        }
        HashMap map2 = new HashMap();
        map2.put(FriendFieldEnum.ALIAS, str2);
        ((FriendService) NIMClient.getService(FriendService.class)).updateFriendFields(str, map2).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.updateFriend.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("updateFriend", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("updateFriend", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                ALog.d(FLTUserService.this.tag, "updateFriend onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    private final void updateMyUserInfo(Map<String, ?> map, final ResultCallback<List<NimUserInfo>> resultCallback) {
        HashMap map2 = new HashMap();
        Object obj = map.get("nick");
        String str = obj instanceof String ? (String) obj : null;
        if (!TextUtils.isEmpty(str)) {
            map2.put(UserInfoFieldEnum.Name, str);
        }
        Object obj2 = map.get("avatar");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (!TextUtils.isEmpty(str2)) {
            map2.put(UserInfoFieldEnum.AVATAR, str2);
        }
        Object obj3 = map.get("birthday");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (!TextUtils.isEmpty(str3)) {
            map2.put(UserInfoFieldEnum.BIRTHDAY, str3);
        }
        Object obj4 = map.get(NotificationCompat.CATEGORY_EMAIL);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        if (!TextUtils.isEmpty(str4)) {
            map2.put(UserInfoFieldEnum.EMAIL, str4);
        }
        Object obj5 = map.get("gender");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (!TextUtils.isEmpty(str5)) {
            map2.put(UserInfoFieldEnum.GENDER, (pn1.a(str5, MediationConfigUserInfoForSegment.GENDER_MALE) ? GenderEnum.MALE : pn1.a(str5, MediationConfigUserInfoForSegment.GENDER_FEMALE) ? GenderEnum.FEMALE : GenderEnum.UNKNOWN).getValue());
        }
        Object obj6 = map.get(UtilityImpl.NET_TYPE_MOBILE);
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        if (!TextUtils.isEmpty(str6)) {
            map2.put(UserInfoFieldEnum.MOBILE, str6);
        }
        Object obj7 = map.get(com.umeng.ccg.a.A);
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        if (!TextUtils.isEmpty(str7)) {
            map2.put(UserInfoFieldEnum.SIGNATURE, str7);
        }
        Object obj8 = map.get("extension");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        if (!TextUtils.isEmpty(str8)) {
            map2.put(UserInfoFieldEnum.EXTEND, str8);
        }
        ((UserService) NIMClient.getService(UserService.class)).updateUserInfo(map2).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTUserService.updateMyUserInfo.1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                FLTUserService.this.onException("updateMyUserInfo", th, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                FLTUserService.this.onFailed("updateMyUserInfo", i, resultCallback);
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                ALog.d(FLTUserService.this.tag, "updateMyUserInfo onSuccess");
                resultCallback.result(new NimResult<>(0, null, null, null, 14, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void userInfoChangedObserver$lambda$1(FLTUserService fLTUserService, List list) {
        pn1.f(fLTUserService, "this$0");
        Pair[] pairArr = new Pair[1];
        pn1.e(list, "userInfoListChangeNotify");
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ExtensionsKt.toMap((NimUserInfo) it.next()));
        }
        pairArr[0] = k14.a("changedUserInfoList", CollectionsKt___CollectionsKt.i0(arrayList));
        FLTService.notifyEvent$default(fLTUserService, "onUserInfoChanged", b0.l(pairArr), null, 4, null);
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.netease.nimflutter.FLTService
    public void onMethodCalled(String str, Map<String, ?> map, SafeResult safeResult) {
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        pn1.f(safeResult, "safeResult");
        switch (str.hashCode()) {
            case -2054657966:
                if (str.equals("getFriendList")) {
                    getFriendList(new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1974158668:
                if (str.equals("isMyFriend")) {
                    isMyFriend(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1348927539:
                if (str.equals("getMuteList")) {
                    getMuteList(new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1314540345:
                if (str.equals("updateFriend")) {
                    updateFriend(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1280011963:
                if (str.equals("searchFriendsByKeyword")) {
                    searchFriendsByKeyword(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1180291485:
                if (str.equals("isMute")) {
                    isMute(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1134342103:
                if (str.equals("deleteFriend")) {
                    deleteFriend(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -1089643890:
                if (str.equals("updateMyUserInfo")) {
                    updateMyUserInfo(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -997161165:
                if (str.equals("searchUserInfoListByKeyword")) {
                    searchUserInfoListByKeyword(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -807808369:
                if (str.equals("removeFromBlackList")) {
                    removeFromBlackList(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -733226332:
                if (str.equals("getAllUserInfo")) {
                    getAllUserInfo(new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -373443937:
                if (str.equals("addFriend")) {
                    addFriend(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -358086842:
                if (str.equals("searchUserIdListByNick")) {
                    searchUserIdListByNick(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -89988074:
                if (str.equals("ackAddFriend")) {
                    ackAddFriend(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case -29103311:
                if (str.equals("fetchUserInfoList")) {
                    fetchUserInfoList(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 429731220:
                if (str.equals("getFriend")) {
                    getFriend(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1036282317:
                if (str.equals("getUserInfoList")) {
                    getUserInfoList(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1322454663:
                if (str.equals("getBlackList")) {
                    getBlackList(new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1331100065:
                if (str.equals("addToBlackList")) {
                    addToBlackList(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1457034516:
                if (str.equals("searchAccountByAlias")) {
                    searchAccountByAlias(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1811096719:
                if (str.equals("getUserInfo")) {
                    getUserInfo(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1881700762:
                if (str.equals("getFriendAccounts")) {
                    getFriendAccounts(new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 1984790939:
                if (str.equals("setMute")) {
                    setMute(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
            case 2083014158:
                if (str.equals("isInBlackList")) {
                    isInBlackList(map, new ResultCallback<>(safeResult));
                    return;
                }
                break;
        }
        safeResult.notImplemented();
    }
}
