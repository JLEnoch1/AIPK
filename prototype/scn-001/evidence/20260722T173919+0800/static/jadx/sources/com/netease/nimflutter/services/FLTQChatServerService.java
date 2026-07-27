package com.netease.nimflutter.services;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.qchat.QChatServerService;
import com.netease.nimlib.sdk.qchat.param.QChatGetUserServerPushConfigsParam;
import com.netease.nimlib.sdk.qchat.param.QChatServerMarkReadParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateServerMemberInfoParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateUserServerPushConfigParam;
import com.netease.nimlib.sdk.qchat.result.QChatApplyServerJoinResult;
import com.netease.nimlib.sdk.qchat.result.QChatCreateServerResult;
import com.netease.nimlib.sdk.qchat.result.QChatEnterServerAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatGenerateInviteCodeResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetBannedServerMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetInviteApplyRecordOfSelfResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetInviteApplyRecordOfServerResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetUserPushConfigsResult;
import com.netease.nimlib.sdk.qchat.result.QChatInviteServerMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatLeaveServerAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchServerByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchServerMemberByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatServerMarkReadResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeAllChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeServerAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeServerResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMyMemberInfoResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerMemberInfoResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerResult;
import defpackage.c31;
import defpackage.e31;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.ut1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatServerService extends FLTService {
    private final int paramErrorCode;
    private final String paramErrorTip;
    private final ut1 qChatServerService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatServerService$1", f = "FLTQChatServerService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C05351 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            C05351(Object obj) {
                super(2, obj, FLTQChatServerService.class, "acceptServerApply", "acceptServerApply(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).acceptServerApply(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$10, reason: invalid class name */
        /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatInviteServerMembersResult>>, Object> {
            AnonymousClass10(Object obj) {
                super(2, obj, FLTQChatServerService.class, "inviteServerMembers", "inviteServerMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatInviteServerMembersResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).inviteServerMembers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$11, reason: invalid class name */
        /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass11(Object obj) {
                super(2, obj, FLTQChatServerService.class, "kickServerMembers", "kickServerMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).kickServerMembers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$12, reason: invalid class name */
        /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass12(Object obj) {
                super(2, obj, FLTQChatServerService.class, "leaveServer", "leaveServer(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).leaveServer(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$13, reason: invalid class name */
        /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass13(Object obj) {
                super(2, obj, FLTQChatServerService.class, "rejectServerApply", "rejectServerApply(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).rejectServerApply(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$14, reason: invalid class name */
        /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass14(Object obj) {
                super(2, obj, FLTQChatServerService.class, "rejectServerInvite", "rejectServerInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).rejectServerInvite(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$15, reason: invalid class name */
        /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateServerResult>>, Object> {
            AnonymousClass15(Object obj) {
                super(2, obj, FLTQChatServerService.class, "updateServer", "updateServer(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).updateServer(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$16, reason: invalid class name */
        /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateMyMemberInfoResult>>, Object> {
            AnonymousClass16(Object obj) {
                super(2, obj, FLTQChatServerService.class, "updateMyMemberInfo", "updateMyMemberInfo(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateMyMemberInfoResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).updateMyMemberInfo(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$17, reason: invalid class name */
        /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSubscribeServerResult>>, Object> {
            AnonymousClass17(Object obj) {
                super(2, obj, FLTQChatServerService.class, "subscribeServer", "subscribeServer(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSubscribeServerResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).subscribeServer(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$18, reason: invalid class name */
        /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSearchServerByPageResult>>, Object> {
            AnonymousClass18(Object obj) {
                super(2, obj, FLTQChatServerService.class, "searchServerByPage", "searchServerByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSearchServerByPageResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).searchServerByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$19, reason: invalid class name */
        /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGenerateInviteCodeResult>>, Object> {
            AnonymousClass19(Object obj) {
                super(2, obj, FLTQChatServerService.class, "generateInviteCode", "generateInviteCode(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGenerateInviteCodeResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).generateInviteCode(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTQChatServerService.class, "acceptServerInvite", "acceptServerInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).acceptServerInvite(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$20, reason: invalid class name */
        /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass20(Object obj) {
                super(2, obj, FLTQChatServerService.class, "joinByInviteCode", "joinByInviteCode(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).joinByInviteCode(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$21, reason: invalid class name */
        /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateServerMemberInfoResult>>, Object> {
            AnonymousClass21(Object obj) {
                super(2, obj, FLTQChatServerService.class, "updateServerMemberInfo", "updateServerMemberInfo(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerMemberInfoResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).updateServerMemberInfo(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$22, reason: invalid class name */
        /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass22(Object obj) {
                super(2, obj, FLTQChatServerService.class, "banServerMember", "banServerMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).banServerMember(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$23, reason: invalid class name */
        /* synthetic */ class AnonymousClass23 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass23(Object obj) {
                super(2, obj, FLTQChatServerService.class, "unbanServerMember", "unbanServerMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).unbanServerMember(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$24, reason: invalid class name */
        /* synthetic */ class AnonymousClass24 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetBannedServerMembersByPageResult>>, Object> {
            AnonymousClass24(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getBannedServerMembersByPage", "getBannedServerMembersByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetBannedServerMembersByPageResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getBannedServerMembersByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$25, reason: invalid class name */
        /* synthetic */ class AnonymousClass25 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass25(Object obj) {
                super(2, obj, FLTQChatServerService.class, "updateUserServerPushConfig", "updateUserServerPushConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).updateUserServerPushConfig(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$26, reason: invalid class name */
        /* synthetic */ class AnonymousClass26 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetUserPushConfigsResult>>, Object> {
            AnonymousClass26(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getUserServerPushConfigs", "getUserServerPushConfigs(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetUserPushConfigsResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getUserServerPushConfigs(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$27, reason: invalid class name */
        /* synthetic */ class AnonymousClass27 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSearchServerMemberByPageResult>>, Object> {
            AnonymousClass27(Object obj) {
                super(2, obj, FLTQChatServerService.class, "searchServerMemberByPage", "searchServerMemberByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSearchServerMemberByPageResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).searchServerMemberByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$28, reason: invalid class name */
        /* synthetic */ class AnonymousClass28 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetInviteApplyRecordOfServerResult>>, Object> {
            AnonymousClass28(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getInviteApplyRecordOfServer", "getInviteApplyRecordOfServer(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetInviteApplyRecordOfServerResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getInviteApplyRecordOfServer(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$29, reason: invalid class name */
        /* synthetic */ class AnonymousClass29 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetInviteApplyRecordOfSelfResult>>, Object> {
            AnonymousClass29(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getInviteApplyRecordOfSelf", "getInviteApplyRecordOfSelf(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetInviteApplyRecordOfSelfResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getInviteApplyRecordOfSelf(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatApplyServerJoinResult>>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTQChatServerService.class, "applyServerJoin", "applyServerJoin(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatApplyServerJoinResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).applyServerJoin(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$30, reason: invalid class name */
        /* synthetic */ class AnonymousClass30 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatServerMarkReadResult>>, Object> {
            AnonymousClass30(Object obj) {
                super(2, obj, FLTQChatServerService.class, "markRead", "markRead(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatServerMarkReadResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).markRead(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$31, reason: invalid class name */
        /* synthetic */ class AnonymousClass31 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSubscribeAllChannelResult>>, Object> {
            AnonymousClass31(Object obj) {
                super(2, obj, FLTQChatServerService.class, "subscribeAllChannel", "subscribeAllChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSubscribeAllChannelResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).subscribeAllChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$32, reason: invalid class name */
        /* synthetic */ class AnonymousClass32 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSubscribeServerAsVisitorResult>>, Object> {
            AnonymousClass32(Object obj) {
                super(2, obj, FLTQChatServerService.class, "subscribeAsVisitor", "subscribeAsVisitor(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSubscribeServerAsVisitorResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).subscribeAsVisitor(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$33, reason: invalid class name */
        /* synthetic */ class AnonymousClass33 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatEnterServerAsVisitorResult>>, Object> {
            AnonymousClass33(Object obj) {
                super(2, obj, FLTQChatServerService.class, "enterAsVisitor", "enterAsVisitor(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatEnterServerAsVisitorResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).enterAsVisitor(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$34, reason: invalid class name */
        /* synthetic */ class AnonymousClass34 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatLeaveServerAsVisitorResult>>, Object> {
            AnonymousClass34(Object obj) {
                super(2, obj, FLTQChatServerService.class, "leaveAsVisitor", "leaveAsVisitor(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatLeaveServerAsVisitorResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).leaveAsVisitor(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$4, reason: invalid class name */
        /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatCreateServerResult>>, Object> {
            AnonymousClass4(Object obj) {
                super(2, obj, FLTQChatServerService.class, "createServer", "createServer(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatCreateServerResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).createServer(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$5, reason: invalid class name */
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass5(Object obj) {
                super(2, obj, FLTQChatServerService.class, "deleteServer", "deleteServer(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatServerService) this.receiver).deleteServer(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$6, reason: invalid class name */
        /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetServerMembersResult>>, Object> {
            AnonymousClass6(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getServerMembers", "getServerMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetServerMembersResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getServerMembers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$7, reason: invalid class name */
        /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetServerMembersByPageResult>>, Object> {
            AnonymousClass7(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getServerMembersByPage", "getServerMembersByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetServerMembersByPageResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getServerMembersByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$8, reason: invalid class name */
        /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetServersResult>>, Object> {
            AnonymousClass8(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getServers", "getServers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetServersResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getServers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatServerService$1$9, reason: invalid class name */
        /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetServersByPageResult>>, Object> {
            AnonymousClass9(Object obj) {
                super(2, obj, FLTQChatServerService.class, "getServersByPage", "getServersByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetServersByPageResult>> o40Var) {
                return ((FLTQChatServerService) this.receiver).getServersByPage(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatServerService.this.new AnonymousClass1(o40Var);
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
            FLTQChatServerService.this.registerFlutterMethodCalls(k14.a("acceptServerApply", new C05351(FLTQChatServerService.this)), k14.a("acceptServerInvite", new AnonymousClass2(FLTQChatServerService.this)), k14.a("applyServerJoin", new AnonymousClass3(FLTQChatServerService.this)), k14.a("createServer", new AnonymousClass4(FLTQChatServerService.this)), k14.a("deleteServer", new AnonymousClass5(FLTQChatServerService.this)), k14.a("getServerMembers", new AnonymousClass6(FLTQChatServerService.this)), k14.a("getServerMembersByPage", new AnonymousClass7(FLTQChatServerService.this)), k14.a("getServers", new AnonymousClass8(FLTQChatServerService.this)), k14.a("getServersByPage", new AnonymousClass9(FLTQChatServerService.this)), k14.a("inviteServerMembers", new AnonymousClass10(FLTQChatServerService.this)), k14.a("kickServerMembers", new AnonymousClass11(FLTQChatServerService.this)), k14.a("leaveServer", new AnonymousClass12(FLTQChatServerService.this)), k14.a("rejectServerApply", new AnonymousClass13(FLTQChatServerService.this)), k14.a("rejectServerInvite", new AnonymousClass14(FLTQChatServerService.this)), k14.a("updateServer", new AnonymousClass15(FLTQChatServerService.this)), k14.a("updateMyMemberInfo", new AnonymousClass16(FLTQChatServerService.this)), k14.a("subscribeServer", new AnonymousClass17(FLTQChatServerService.this)), k14.a("searchServerByPage", new AnonymousClass18(FLTQChatServerService.this)), k14.a("generateInviteCode", new AnonymousClass19(FLTQChatServerService.this)), k14.a("joinByInviteCode", new AnonymousClass20(FLTQChatServerService.this)), k14.a("updateServerMemberInfo", new AnonymousClass21(FLTQChatServerService.this)), k14.a("banServerMember", new AnonymousClass22(FLTQChatServerService.this)), k14.a("unbanServerMember", new AnonymousClass23(FLTQChatServerService.this)), k14.a("getBannedServerMembersByPage", new AnonymousClass24(FLTQChatServerService.this)), k14.a("updateUserServerPushConfig", new AnonymousClass25(FLTQChatServerService.this)), k14.a("getUserServerPushConfigs", new AnonymousClass26(FLTQChatServerService.this)), k14.a("searchServerMemberByPage", new AnonymousClass27(FLTQChatServerService.this)), k14.a("getInviteApplyRecordOfServer", new AnonymousClass28(FLTQChatServerService.this)), k14.a("getInviteApplyRecordOfSelf", new AnonymousClass29(FLTQChatServerService.this)), k14.a("markRead", new AnonymousClass30(FLTQChatServerService.this)), k14.a("subscribeAllChannel", new AnonymousClass31(FLTQChatServerService.this)), k14.a("subscribeAsVisitor", new AnonymousClass32(FLTQChatServerService.this)), k14.a("enterAsVisitor", new AnonymousClass33(FLTQChatServerService.this)), k14.a("leaveAsVisitor", new AnonymousClass34(FLTQChatServerService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatServerService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatServerService";
        this.qChatServerService$delegate = kotlin.b.a(new c31<QChatServerService>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$qChatServerService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final QChatServerService invoke() {
                return (QChatServerService) NIMClient.getService(QChatServerService.class);
            }
        });
        this.paramErrorCode = 414;
        this.paramErrorTip = "参数错误";
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acceptServerApply(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().acceptServerApply(QChatExtensionKt.toQChatAcceptServerApplyParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acceptServerInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().acceptServerInvite(QChatExtensionKt.toQChatAcceptServerInviteParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object applyServerJoin(Map<String, ?> map, o40<? super NimResult<QChatApplyServerJoinResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().applyServerJoin(QChatExtensionKt.toQChatApplyServerJoinParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatApplyServerJoinResult, NimResult<QChatApplyServerJoinResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$applyServerJoin$2$1
            @Override // defpackage.e31
            public final NimResult<QChatApplyServerJoinResult> invoke(QChatApplyServerJoinResult qChatApplyServerJoinResult) {
                return new NimResult<>(0, qChatApplyServerJoinResult, null, new e31<QChatApplyServerJoinResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$applyServerJoin$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatApplyServerJoinResult qChatApplyServerJoinResult2) {
                        pn1.f(qChatApplyServerJoinResult2, "it");
                        return QChatExtensionKt.toMap(qChatApplyServerJoinResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object banServerMember(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        if (QChatExtensionKt.toQChatBanServerMemberParam(map).getServerId() <= 0) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(this.paramErrorCode, null, this.paramErrorTip, null, 8, null)));
        } else {
            getQChatServerService().banServerMember(QChatExtensionKt.toQChatBanServerMemberParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createServer(Map<String, ?> map, o40<? super NimResult<QChatCreateServerResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().createServer(QChatExtensionKt.toQChatCreateServerParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatCreateServerResult, NimResult<QChatCreateServerResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$createServer$2$1
            @Override // defpackage.e31
            public final NimResult<QChatCreateServerResult> invoke(QChatCreateServerResult qChatCreateServerResult) {
                return new NimResult<>(0, qChatCreateServerResult, null, new e31<QChatCreateServerResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$createServer$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatCreateServerResult qChatCreateServerResult2) {
                        pn1.f(qChatCreateServerResult2, "it");
                        return QChatExtensionKt.toMap(qChatCreateServerResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteServer(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().deleteServer(QChatExtensionKt.toQChatDeleteServerParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enterAsVisitor(Map<String, ?> map, o40<? super NimResult<QChatEnterServerAsVisitorResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().enterAsVisitor(QChatExtensionKt.toQChatEnterServerAsVisitorParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatEnterServerAsVisitorResult, NimResult<QChatEnterServerAsVisitorResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$enterAsVisitor$2$1
            @Override // defpackage.e31
            public final NimResult<QChatEnterServerAsVisitorResult> invoke(QChatEnterServerAsVisitorResult qChatEnterServerAsVisitorResult) {
                return new NimResult<>(0, qChatEnterServerAsVisitorResult, null, new e31<QChatEnterServerAsVisitorResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$enterAsVisitor$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatEnterServerAsVisitorResult qChatEnterServerAsVisitorResult2) {
                        pn1.f(qChatEnterServerAsVisitorResult2, "it");
                        return QChatExtensionKt.toMap(qChatEnterServerAsVisitorResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generateInviteCode(Map<String, ?> map, o40<? super NimResult<QChatGenerateInviteCodeResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().generateInviteCode(QChatExtensionKt.toQChatGenerateInviteCodeParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGenerateInviteCodeResult, NimResult<QChatGenerateInviteCodeResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$generateInviteCode$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGenerateInviteCodeResult> invoke(QChatGenerateInviteCodeResult qChatGenerateInviteCodeResult) {
                return new NimResult<>(0, qChatGenerateInviteCodeResult, null, new e31<QChatGenerateInviteCodeResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$generateInviteCode$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGenerateInviteCodeResult qChatGenerateInviteCodeResult2) {
                        pn1.f(qChatGenerateInviteCodeResult2, "it");
                        return QChatExtensionKt.toMap(qChatGenerateInviteCodeResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBannedServerMembersByPage(Map<String, ?> map, o40<? super NimResult<QChatGetBannedServerMembersByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getBannedServerMembersByPage(QChatExtensionKt.toQChatGetBannedServerMembersByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetBannedServerMembersByPageResult, NimResult<QChatGetBannedServerMembersByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getBannedServerMembersByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetBannedServerMembersByPageResult> invoke(QChatGetBannedServerMembersByPageResult qChatGetBannedServerMembersByPageResult) {
                return new NimResult<>(0, qChatGetBannedServerMembersByPageResult, null, new e31<QChatGetBannedServerMembersByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getBannedServerMembersByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetBannedServerMembersByPageResult qChatGetBannedServerMembersByPageResult2) {
                        pn1.f(qChatGetBannedServerMembersByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetBannedServerMembersByPageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getInviteApplyRecordOfSelf(Map<String, ?> map, o40<? super NimResult<QChatGetInviteApplyRecordOfSelfResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getInviteApplyRecordOfSelf(QChatExtensionKt.toQChatGetInviteApplyRecordOfSelfParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetInviteApplyRecordOfSelfResult, NimResult<QChatGetInviteApplyRecordOfSelfResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getInviteApplyRecordOfSelf$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetInviteApplyRecordOfSelfResult> invoke(QChatGetInviteApplyRecordOfSelfResult qChatGetInviteApplyRecordOfSelfResult) {
                return new NimResult<>(0, qChatGetInviteApplyRecordOfSelfResult, null, new e31<QChatGetInviteApplyRecordOfSelfResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getInviteApplyRecordOfSelf$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetInviteApplyRecordOfSelfResult qChatGetInviteApplyRecordOfSelfResult2) {
                        pn1.f(qChatGetInviteApplyRecordOfSelfResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetInviteApplyRecordOfSelfResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getInviteApplyRecordOfServer(Map<String, ?> map, o40<? super NimResult<QChatGetInviteApplyRecordOfServerResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getInviteApplyRecordOfServer(QChatExtensionKt.toQChatGetInviteApplyRecordOfServerParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetInviteApplyRecordOfServerResult, NimResult<QChatGetInviteApplyRecordOfServerResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getInviteApplyRecordOfServer$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetInviteApplyRecordOfServerResult> invoke(QChatGetInviteApplyRecordOfServerResult qChatGetInviteApplyRecordOfServerResult) {
                return new NimResult<>(0, qChatGetInviteApplyRecordOfServerResult, null, new e31<QChatGetInviteApplyRecordOfServerResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getInviteApplyRecordOfServer$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetInviteApplyRecordOfServerResult qChatGetInviteApplyRecordOfServerResult2) {
                        pn1.f(qChatGetInviteApplyRecordOfServerResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetInviteApplyRecordOfServerResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatServerService getQChatServerService() {
        Object value = this.qChatServerService$delegate.getValue();
        pn1.e(value, "<get-qChatServerService>(...)");
        return (QChatServerService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getServerMembers(Map<String, ?> map, o40<? super NimResult<QChatGetServerMembersResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getServerMembers(QChatExtensionKt.toQChatGetServerMembersParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetServerMembersResult, NimResult<QChatGetServerMembersResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServerMembers$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetServerMembersResult> invoke(QChatGetServerMembersResult qChatGetServerMembersResult) {
                return new NimResult<>(0, qChatGetServerMembersResult, null, new e31<QChatGetServerMembersResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServerMembers$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetServerMembersResult qChatGetServerMembersResult2) {
                        pn1.f(qChatGetServerMembersResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetServerMembersResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getServerMembersByPage(Map<String, ?> map, o40<? super NimResult<QChatGetServerMembersByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getServerMembersByPage(QChatExtensionKt.toQChatGetServerMembersByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetServerMembersByPageResult, NimResult<QChatGetServerMembersByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServerMembersByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetServerMembersByPageResult> invoke(QChatGetServerMembersByPageResult qChatGetServerMembersByPageResult) {
                return new NimResult<>(0, qChatGetServerMembersByPageResult, null, new e31<QChatGetServerMembersByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServerMembersByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetServerMembersByPageResult qChatGetServerMembersByPageResult2) {
                        pn1.f(qChatGetServerMembersByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetServerMembersByPageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getServers(Map<String, ?> map, o40<? super NimResult<QChatGetServersResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getServers(QChatExtensionKt.toQChatGetServersParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetServersResult, NimResult<QChatGetServersResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServers$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetServersResult> invoke(QChatGetServersResult qChatGetServersResult) {
                return new NimResult<>(0, qChatGetServersResult, null, new e31<QChatGetServersResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServers$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetServersResult qChatGetServersResult2) {
                        pn1.f(qChatGetServersResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetServersResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getServersByPage(Map<String, ?> map, o40<? super NimResult<QChatGetServersByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().getServersByPage(QChatExtensionKt.toQChatGetServersByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetServersByPageResult, NimResult<QChatGetServersByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServersByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetServersByPageResult> invoke(QChatGetServersByPageResult qChatGetServersByPageResult) {
                return new NimResult<>(0, qChatGetServersByPageResult, null, new e31<QChatGetServersByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getServersByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetServersByPageResult qChatGetServersByPageResult2) {
                        pn1.f(qChatGetServersByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetServersByPageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getUserServerPushConfigs(Map<String, ?> map, o40<? super NimResult<QChatGetUserPushConfigsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        QChatGetUserServerPushConfigsParam qChatGetUserServerPushConfigsParam = QChatExtensionKt.toQChatGetUserServerPushConfigsParam(map);
        if (isValidServerIdListNotNull(qChatGetUserServerPushConfigsParam.getServerIdList())) {
            getQChatServerService().getUserServerPushConfigs(qChatGetUserServerPushConfigsParam).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetUserPushConfigsResult, NimResult<QChatGetUserPushConfigsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getUserServerPushConfigs$2$1
                @Override // defpackage.e31
                public final NimResult<QChatGetUserPushConfigsResult> invoke(QChatGetUserPushConfigsResult qChatGetUserPushConfigsResult) {
                    return new NimResult<>(0, qChatGetUserPushConfigsResult, null, new e31<QChatGetUserPushConfigsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$getUserServerPushConfigs$2$1.1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(QChatGetUserPushConfigsResult qChatGetUserPushConfigsResult2) {
                            pn1.f(qChatGetUserPushConfigsResult2, "it");
                            return QChatExtensionKt.toMap(qChatGetUserPushConfigsResult2);
                        }
                    }, 4, null);
                }
            }));
        } else {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(this.paramErrorCode, null, this.paramErrorTip, null, 8, null)));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object inviteServerMembers(Map<String, ?> map, o40<? super NimResult<QChatInviteServerMembersResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().inviteServerMembers(QChatExtensionKt.toQChatInviteServerMembersParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatInviteServerMembersResult, NimResult<QChatInviteServerMembersResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$inviteServerMembers$2$1
            @Override // defpackage.e31
            public final NimResult<QChatInviteServerMembersResult> invoke(QChatInviteServerMembersResult qChatInviteServerMembersResult) {
                return new NimResult<>(0, qChatInviteServerMembersResult, null, new e31<QChatInviteServerMembersResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$inviteServerMembers$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatInviteServerMembersResult qChatInviteServerMembersResult2) {
                        pn1.f(qChatInviteServerMembersResult2, "it");
                        return QChatExtensionKt.toMap(qChatInviteServerMembersResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidServerIdListNotNull(List<Long> list) {
        boolean z;
        if (list == null || !(!list.isEmpty())) {
            return false;
        }
        List<Long> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z = true;
        } else {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!(((Number) it.next()).longValue() > 0)) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object joinByInviteCode(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().joinByInviteCode(QChatExtensionKt.toQChatJoinByInviteCodeParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object kickServerMembers(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().kickServerMembers(QChatExtensionKt.toQChatKickServerMembersParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object leaveAsVisitor(Map<String, ?> map, o40<? super NimResult<QChatLeaveServerAsVisitorResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().leaveAsVisitor(QChatExtensionKt.toQChatLeaveServerAsVisitorParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatLeaveServerAsVisitorResult, NimResult<QChatLeaveServerAsVisitorResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$leaveAsVisitor$2$1
            @Override // defpackage.e31
            public final NimResult<QChatLeaveServerAsVisitorResult> invoke(QChatLeaveServerAsVisitorResult qChatLeaveServerAsVisitorResult) {
                return new NimResult<>(0, qChatLeaveServerAsVisitorResult, null, new e31<QChatLeaveServerAsVisitorResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$leaveAsVisitor$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatLeaveServerAsVisitorResult qChatLeaveServerAsVisitorResult2) {
                        pn1.f(qChatLeaveServerAsVisitorResult2, "it");
                        return QChatExtensionKt.toMap(qChatLeaveServerAsVisitorResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object leaveServer(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().leaveServer(QChatExtensionKt.toQChatLeaveServerParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markRead(Map<String, ?> map, o40<? super NimResult<QChatServerMarkReadResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        QChatServerMarkReadParam qChatServerMarkReadParam = QChatExtensionKt.toQChatServerMarkReadParam(map);
        if (isValidServerIdListNotNull(qChatServerMarkReadParam.getServerIds())) {
            getQChatServerService().markRead(qChatServerMarkReadParam).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatServerMarkReadResult, NimResult<QChatServerMarkReadResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$markRead$2$1
                @Override // defpackage.e31
                public final NimResult<QChatServerMarkReadResult> invoke(QChatServerMarkReadResult qChatServerMarkReadResult) {
                    return new NimResult<>(0, qChatServerMarkReadResult, null, new e31<QChatServerMarkReadResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$markRead$2$1.1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(QChatServerMarkReadResult qChatServerMarkReadResult2) {
                            pn1.f(qChatServerMarkReadResult2, "it");
                            return QChatExtensionKt.toMap(qChatServerMarkReadResult2);
                        }
                    }, 4, null);
                }
            }));
        } else {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(this.paramErrorCode, null, this.paramErrorTip, null, 8, null)));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object rejectServerApply(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().rejectServerApply(QChatExtensionKt.toQChatRejectServerApplyParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object rejectServerInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().rejectServerInvite(QChatExtensionKt.toQChatRejectServerInviteParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object searchServerByPage(Map<String, ?> map, o40<? super NimResult<QChatSearchServerByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().searchServerByPage(QChatExtensionKt.toQChatSearchServerByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSearchServerByPageResult, NimResult<QChatSearchServerByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$searchServerByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSearchServerByPageResult> invoke(QChatSearchServerByPageResult qChatSearchServerByPageResult) {
                return new NimResult<>(0, qChatSearchServerByPageResult, null, new e31<QChatSearchServerByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$searchServerByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSearchServerByPageResult qChatSearchServerByPageResult2) {
                        pn1.f(qChatSearchServerByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatSearchServerByPageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object searchServerMemberByPage(Map<String, ?> map, o40<? super NimResult<QChatSearchServerMemberByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().searchServerMemberByPage(QChatExtensionKt.toQChatSearchServerMemberByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSearchServerMemberByPageResult, NimResult<QChatSearchServerMemberByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$searchServerMemberByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSearchServerMemberByPageResult> invoke(QChatSearchServerMemberByPageResult qChatSearchServerMemberByPageResult) {
                return new NimResult<>(0, qChatSearchServerMemberByPageResult, null, new e31<QChatSearchServerMemberByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$searchServerMemberByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSearchServerMemberByPageResult qChatSearchServerMemberByPageResult2) {
                        pn1.f(qChatSearchServerMemberByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatSearchServerMemberByPageResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object subscribeAllChannel(Map<String, ?> map, o40<? super NimResult<QChatSubscribeAllChannelResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().subscribeAllChannel(QChatExtensionKt.toQChatSubscribeAllChannelParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSubscribeAllChannelResult, NimResult<QChatSubscribeAllChannelResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$subscribeAllChannel$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSubscribeAllChannelResult> invoke(QChatSubscribeAllChannelResult qChatSubscribeAllChannelResult) {
                return new NimResult<>(0, qChatSubscribeAllChannelResult, null, new e31<QChatSubscribeAllChannelResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$subscribeAllChannel$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSubscribeAllChannelResult qChatSubscribeAllChannelResult2) {
                        pn1.f(qChatSubscribeAllChannelResult2, "it");
                        return QChatExtensionKt.toMap(qChatSubscribeAllChannelResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object subscribeAsVisitor(Map<String, ?> map, o40<? super NimResult<QChatSubscribeServerAsVisitorResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().subscribeAsVisitor(QChatExtensionKt.toQChatSubscribeServerAsVisitorParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSubscribeServerAsVisitorResult, NimResult<QChatSubscribeServerAsVisitorResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$subscribeAsVisitor$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSubscribeServerAsVisitorResult> invoke(QChatSubscribeServerAsVisitorResult qChatSubscribeServerAsVisitorResult) {
                return new NimResult<>(0, qChatSubscribeServerAsVisitorResult, null, new e31<QChatSubscribeServerAsVisitorResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$subscribeAsVisitor$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSubscribeServerAsVisitorResult qChatSubscribeServerAsVisitorResult2) {
                        pn1.f(qChatSubscribeServerAsVisitorResult2, "it");
                        return QChatExtensionKt.toMap(qChatSubscribeServerAsVisitorResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object subscribeServer(Map<String, ?> map, o40<? super NimResult<QChatSubscribeServerResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().subscribeServer(QChatExtensionKt.toQChatSubscribeServerParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSubscribeServerResult, NimResult<QChatSubscribeServerResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$subscribeServer$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSubscribeServerResult> invoke(QChatSubscribeServerResult qChatSubscribeServerResult) {
                return new NimResult<>(0, qChatSubscribeServerResult, null, new e31<QChatSubscribeServerResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$subscribeServer$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSubscribeServerResult qChatSubscribeServerResult2) {
                        pn1.f(qChatSubscribeServerResult2, "it");
                        return QChatExtensionKt.toMap(qChatSubscribeServerResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object unbanServerMember(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        if (QChatExtensionKt.toQChatUnbanServerMemberParam(map).getServerId() <= 0) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(this.paramErrorCode, null, this.paramErrorTip, null, 8, null)));
        } else {
            getQChatServerService().unbanServerMember(QChatExtensionKt.toQChatUnbanServerMemberParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMyMemberInfo(Map<String, ?> map, o40<? super NimResult<QChatUpdateMyMemberInfoResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().updateMyMemberInfo(QChatExtensionKt.toQChatUpdateMyMemberInfoParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateMyMemberInfoResult, NimResult<QChatUpdateMyMemberInfoResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$updateMyMemberInfo$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateMyMemberInfoResult> invoke(QChatUpdateMyMemberInfoResult qChatUpdateMyMemberInfoResult) {
                return new NimResult<>(0, qChatUpdateMyMemberInfoResult, null, new e31<QChatUpdateMyMemberInfoResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$updateMyMemberInfo$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateMyMemberInfoResult qChatUpdateMyMemberInfoResult2) {
                        pn1.f(qChatUpdateMyMemberInfoResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateMyMemberInfoResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateServer(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatServerService().updateServer(QChatExtensionKt.toQChatUpdateServerParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateServerResult, NimResult<QChatUpdateServerResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$updateServer$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateServerResult> invoke(QChatUpdateServerResult qChatUpdateServerResult) {
                return new NimResult<>(0, qChatUpdateServerResult, null, new e31<QChatUpdateServerResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$updateServer$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateServerResult qChatUpdateServerResult2) {
                        pn1.f(qChatUpdateServerResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateServerResult2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateServerMemberInfo(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerMemberInfoResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        QChatUpdateServerMemberInfoParam qChatUpdateServerMemberInfoParam = QChatExtensionKt.toQChatUpdateServerMemberInfoParam(map);
        Long serverId = qChatUpdateServerMemberInfoParam.getServerId();
        pn1.e(serverId, "param.serverId");
        if (serverId.longValue() <= 0 || TextUtils.isEmpty(qChatUpdateServerMemberInfoParam.getAccid())) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(this.paramErrorCode, null, this.paramErrorTip, null, 8, null)));
        } else {
            getQChatServerService().updateServerMemberInfo(qChatUpdateServerMemberInfoParam).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateServerMemberInfoResult, NimResult<QChatUpdateServerMemberInfoResult>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$updateServerMemberInfo$2$1
                @Override // defpackage.e31
                public final NimResult<QChatUpdateServerMemberInfoResult> invoke(QChatUpdateServerMemberInfoResult qChatUpdateServerMemberInfoResult) {
                    return new NimResult<>(0, qChatUpdateServerMemberInfoResult, null, new e31<QChatUpdateServerMemberInfoResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatServerService$updateServerMemberInfo$2$1.1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(QChatUpdateServerMemberInfoResult qChatUpdateServerMemberInfoResult2) {
                            pn1.f(qChatUpdateServerMemberInfoResult2, "it");
                            return QChatExtensionKt.toMap(qChatUpdateServerMemberInfoResult2);
                        }
                    }, 4, null);
                }
            }));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateUserServerPushConfig(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        QChatUpdateUserServerPushConfigParam qChatUpdateUserServerPushConfigParam = QChatExtensionKt.toQChatUpdateUserServerPushConfigParam(map);
        Long serverId = qChatUpdateUserServerPushConfigParam.getServerId();
        pn1.e(serverId, "param.serverId");
        if (serverId.longValue() <= 0) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(this.paramErrorCode, null, this.paramErrorTip, null, 8, null)));
        } else {
            getQChatServerService().updateUserServerPushConfig(qChatUpdateUserServerPushConfigParam).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
