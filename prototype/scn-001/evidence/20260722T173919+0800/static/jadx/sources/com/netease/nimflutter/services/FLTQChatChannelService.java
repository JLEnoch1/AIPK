package com.netease.nimflutter.services;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.FLTQChatConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.qchat.QChatChannelService;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelCategory;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelBlackWhiteMembersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoriesByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelBlackWhiteMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetUserChannelPushConfigsParam;
import com.netease.nimlib.sdk.qchat.param.QChatSubscribeChannelAsVisitorParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateUserChannelPushConfigParam;
import com.netease.nimlib.sdk.qchat.result.QChatCreateChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelBlackWhiteMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelBlackWhiteRolesByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoriesByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelUnreadInfosResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelBlackWhiteMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelBlackWhiteRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetUserPushConfigsResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchChannelByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchChannelMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeChannelAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelResult;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatChannelService extends FLTService {
    private final ut1 qChatChannelService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatChannelService$1", f = "FLTQChatChannelService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C05311 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatCreateChannelResult>>, Object> {
            C05311(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "createChannel", "createChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatCreateChannelResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).createChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$10, reason: invalid class name */
        /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSearchChannelMembersResult>>, Object> {
            AnonymousClass10(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "searchChannelMembers", "searchChannelMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSearchChannelMembersResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).searchChannelMembers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$11, reason: invalid class name */
        /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass11(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "updateChannelBlackWhiteRoles", "updateChannelBlackWhiteRoles(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatChannelService) this.receiver).updateChannelBlackWhiteRoles(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$12, reason: invalid class name */
        /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelBlackWhiteRolesByPageResult>>, Object> {
            AnonymousClass12(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannelBlackWhiteRolesByPage", "getChannelBlackWhiteRolesByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelBlackWhiteRolesByPageResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannelBlackWhiteRolesByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$13, reason: invalid class name */
        /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetExistingChannelBlackWhiteRolesResult>>, Object> {
            AnonymousClass13(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getExistingChannelBlackWhiteRoles", "getExistingChannelBlackWhiteRoles(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetExistingChannelBlackWhiteRolesResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getExistingChannelBlackWhiteRoles(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$14, reason: invalid class name */
        /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass14(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "updateChannelBlackWhiteMembers", "updateChannelBlackWhiteMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatChannelService) this.receiver).updateChannelBlackWhiteMembers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$15, reason: invalid class name */
        /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelBlackWhiteMembersByPageResult>>, Object> {
            AnonymousClass15(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannelBlackWhiteMembersByPage", "getChannelBlackWhiteMembersByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelBlackWhiteMembersByPageResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannelBlackWhiteMembersByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$16, reason: invalid class name */
        /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetExistingChannelBlackWhiteMembersResult>>, Object> {
            AnonymousClass16(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getExistingChannelBlackWhiteMembers", "getExistingChannelBlackWhiteMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetExistingChannelBlackWhiteMembersResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getExistingChannelBlackWhiteMembers(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$17, reason: invalid class name */
        /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass17(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "updateUserChannelPushConfig", "updateUserChannelPushConfig(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatChannelService) this.receiver).updateUserChannelPushConfig(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$18, reason: invalid class name */
        /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetUserPushConfigsResult>>, Object> {
            AnonymousClass18(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getUserChannelPushConfigs", "getUserChannelPushConfigs(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetUserPushConfigsResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getUserChannelPushConfigs(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$19, reason: invalid class name */
        /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelCategoriesByPageResult>>, Object> {
            AnonymousClass19(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannelCategoriesByPage", "getChannelCategoriesByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelCategoriesByPageResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannelCategoriesByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "deleteChannel", "deleteChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatChannelService) this.receiver).deleteChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$20, reason: invalid class name */
        /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSubscribeChannelAsVisitorResult>>, Object> {
            AnonymousClass20(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "subscribeAsVisitor", "subscribeAsVisitor(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSubscribeChannelAsVisitorResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).subscribeAsVisitor(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateChannelResult>>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "updateChannel", "updateChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateChannelResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).updateChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$4, reason: invalid class name */
        /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelsResult>>, Object> {
            AnonymousClass4(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannels", "getChannels(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelsResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannels(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$5, reason: invalid class name */
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelsByPageResult>>, Object> {
            AnonymousClass5(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannelsByPage", "getChannelsByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelsByPageResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannelsByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$6, reason: invalid class name */
        /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelMembersByPageResult>>, Object> {
            AnonymousClass6(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannelMembersByPage", "getChannelMembersByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelMembersByPageResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannelMembersByPage(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$7, reason: invalid class name */
        /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelUnreadInfosResult>>, Object> {
            AnonymousClass7(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "getChannelUnreadInfos", "getChannelUnreadInfos(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelUnreadInfosResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).getChannelUnreadInfos(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$8, reason: invalid class name */
        /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSubscribeChannelResult>>, Object> {
            AnonymousClass8(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "subscribeChannel", "subscribeChannel(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSubscribeChannelResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).subscribeChannel(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatChannelService$1$9, reason: invalid class name */
        /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatSearchChannelByPageResult>>, Object> {
            AnonymousClass9(Object obj) {
                super(2, obj, FLTQChatChannelService.class, "searchChannelByPage", "searchChannelByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatSearchChannelByPageResult>> o40Var) {
                return ((FLTQChatChannelService) this.receiver).searchChannelByPage(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatChannelService.this.new AnonymousClass1(o40Var);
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
            FLTQChatChannelService.this.registerFlutterMethodCalls(k14.a("createChannel", new C05311(FLTQChatChannelService.this)), k14.a("deleteChannel", new AnonymousClass2(FLTQChatChannelService.this)), k14.a("updateChannel", new AnonymousClass3(FLTQChatChannelService.this)), k14.a("getChannels", new AnonymousClass4(FLTQChatChannelService.this)), k14.a("getChannelsByPage", new AnonymousClass5(FLTQChatChannelService.this)), k14.a("getChannelMembersByPage", new AnonymousClass6(FLTQChatChannelService.this)), k14.a("getChannelUnreadInfos", new AnonymousClass7(FLTQChatChannelService.this)), k14.a("subscribeChannel", new AnonymousClass8(FLTQChatChannelService.this)), k14.a("searchChannelByPage", new AnonymousClass9(FLTQChatChannelService.this)), k14.a("searchChannelMembers", new AnonymousClass10(FLTQChatChannelService.this)), k14.a("updateChannelBlackWhiteRoles", new AnonymousClass11(FLTQChatChannelService.this)), k14.a("getChannelBlackWhiteRolesByPage", new AnonymousClass12(FLTQChatChannelService.this)), k14.a("getExistingChannelBlackWhiteRoles", new AnonymousClass13(FLTQChatChannelService.this)), k14.a("updateChannelBlackWhiteMembers", new AnonymousClass14(FLTQChatChannelService.this)), k14.a("getChannelBlackWhiteMembersByPage", new AnonymousClass15(FLTQChatChannelService.this)), k14.a("getExistingChannelBlackWhiteMembers", new AnonymousClass16(FLTQChatChannelService.this)), k14.a("updateUserChannelPushConfig", new AnonymousClass17(FLTQChatChannelService.this)), k14.a("getUserChannelPushConfigs", new AnonymousClass18(FLTQChatChannelService.this)), k14.a("getChannelCategoriesByPage", new AnonymousClass19(FLTQChatChannelService.this)), k14.a("subscribeAsVisitor", new AnonymousClass20(FLTQChatChannelService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatChannelService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatChannelService";
        this.qChatChannelService$delegate = kotlin.b.a(new c31<QChatChannelService>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$qChatChannelService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final QChatChannelService invoke() {
                return (QChatChannelService) NIMClient.getService(QChatChannelService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createChannel(Map<String, ?> map, o40<? super NimResult<QChatCreateChannelResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().createChannel(QChatExtensionKt.toQChatCreateChannelParamParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatCreateChannelResult, NimResult<QChatCreateChannelResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$createChannel$2$1
            @Override // defpackage.e31
            public final NimResult<QChatCreateChannelResult> invoke(QChatCreateChannelResult qChatCreateChannelResult) {
                return new NimResult<>(0, qChatCreateChannelResult, null, new e31<QChatCreateChannelResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$createChannel$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatCreateChannelResult qChatCreateChannelResult2) {
                        pn1.f(qChatCreateChannelResult2, "it");
                        return QChatExtensionKt.toMap(qChatCreateChannelResult2);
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
    public final Object deleteChannel(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().deleteChannel(QChatExtensionKt.toQChatDeleteChannelParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getChannelBlackWhiteMembersByPage(Map<String, ?> map, o40<? super NimResult<QChatGetChannelBlackWhiteMembersByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannelBlackWhiteMembersByPage(toQChatGetChannelBlackWhiteMembersByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelBlackWhiteMembersByPageResult, NimResult<QChatGetChannelBlackWhiteMembersByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelBlackWhiteMembersByPage$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetChannelBlackWhiteMembersByPageResult> invoke(QChatGetChannelBlackWhiteMembersByPageResult qChatGetChannelBlackWhiteMembersByPageResult) {
                final FLTQChatChannelService fLTQChatChannelService = this.this$0;
                return new NimResult<>(0, qChatGetChannelBlackWhiteMembersByPageResult, null, new e31<QChatGetChannelBlackWhiteMembersByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelBlackWhiteMembersByPage$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelBlackWhiteMembersByPageResult qChatGetChannelBlackWhiteMembersByPageResult2) {
                        pn1.f(qChatGetChannelBlackWhiteMembersByPageResult2, "it");
                        return fLTQChatChannelService.toMap(qChatGetChannelBlackWhiteMembersByPageResult2);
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
    public final Object getChannelBlackWhiteRolesByPage(Map<String, ?> map, o40<? super NimResult<QChatGetChannelBlackWhiteRolesByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannelBlackWhiteRolesByPage(QChatExtensionKt.toQChatGetChannelBlackWhiteRolesByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelBlackWhiteRolesByPageResult, NimResult<QChatGetChannelBlackWhiteRolesByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelBlackWhiteRolesByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetChannelBlackWhiteRolesByPageResult> invoke(QChatGetChannelBlackWhiteRolesByPageResult qChatGetChannelBlackWhiteRolesByPageResult) {
                return new NimResult<>(0, qChatGetChannelBlackWhiteRolesByPageResult, null, new e31<QChatGetChannelBlackWhiteRolesByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelBlackWhiteRolesByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelBlackWhiteRolesByPageResult qChatGetChannelBlackWhiteRolesByPageResult2) {
                        pn1.f(qChatGetChannelBlackWhiteRolesByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetChannelBlackWhiteRolesByPageResult2);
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
    public final Object getChannelCategoriesByPage(Map<String, ?> map, o40<? super NimResult<QChatGetChannelCategoriesByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannelCategoriesByPage(toQChatGetChannelCategoriesByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelCategoriesByPageResult, NimResult<QChatGetChannelCategoriesByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelCategoriesByPage$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetChannelCategoriesByPageResult> invoke(QChatGetChannelCategoriesByPageResult qChatGetChannelCategoriesByPageResult) {
                final FLTQChatChannelService fLTQChatChannelService = this.this$0;
                return new NimResult<>(0, qChatGetChannelCategoriesByPageResult, null, new e31<QChatGetChannelCategoriesByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelCategoriesByPage$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelCategoriesByPageResult qChatGetChannelCategoriesByPageResult2) {
                        pn1.f(qChatGetChannelCategoriesByPageResult2, "it");
                        return fLTQChatChannelService.toMap(qChatGetChannelCategoriesByPageResult2);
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
    public final Object getChannelMembersByPage(Map<String, ?> map, o40<? super NimResult<QChatGetChannelMembersByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannelMembersByPage(QChatExtensionKt.toQChatGetChannelMembersByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelMembersByPageResult, NimResult<QChatGetChannelMembersByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelMembersByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetChannelMembersByPageResult> invoke(QChatGetChannelMembersByPageResult qChatGetChannelMembersByPageResult) {
                return new NimResult<>(0, qChatGetChannelMembersByPageResult, null, new e31<QChatGetChannelMembersByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelMembersByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelMembersByPageResult qChatGetChannelMembersByPageResult2) {
                        pn1.f(qChatGetChannelMembersByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetChannelMembersByPageResult2);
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
    public final Object getChannelUnreadInfos(Map<String, ?> map, o40<? super NimResult<QChatGetChannelUnreadInfosResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannelUnreadInfos(QChatExtensionKt.toQChatGetChannelUnreadInfosParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelUnreadInfosResult, NimResult<QChatGetChannelUnreadInfosResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelUnreadInfos$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetChannelUnreadInfosResult> invoke(QChatGetChannelUnreadInfosResult qChatGetChannelUnreadInfosResult) {
                return new NimResult<>(0, qChatGetChannelUnreadInfosResult, null, new e31<QChatGetChannelUnreadInfosResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelUnreadInfos$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelUnreadInfosResult qChatGetChannelUnreadInfosResult2) {
                        pn1.f(qChatGetChannelUnreadInfosResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetChannelUnreadInfosResult2);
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
    public final Object getChannels(Map<String, ?> map, o40<? super NimResult<QChatGetChannelsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannels(QChatExtensionKt.toQChatGetChannelsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelsResult, NimResult<QChatGetChannelsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannels$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetChannelsResult> invoke(QChatGetChannelsResult qChatGetChannelsResult) {
                return new NimResult<>(0, qChatGetChannelsResult, null, new e31<QChatGetChannelsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannels$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelsResult qChatGetChannelsResult2) {
                        pn1.f(qChatGetChannelsResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetChannelsResult2);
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
    public final Object getChannelsByPage(Map<String, ?> map, o40<? super NimResult<QChatGetChannelsByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getChannelsByPage(QChatExtensionKt.toQChatGetChannelsByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelsByPageResult, NimResult<QChatGetChannelsByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelsByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetChannelsByPageResult> invoke(QChatGetChannelsByPageResult qChatGetChannelsByPageResult) {
                return new NimResult<>(0, qChatGetChannelsByPageResult, null, new e31<QChatGetChannelsByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getChannelsByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelsByPageResult qChatGetChannelsByPageResult2) {
                        pn1.f(qChatGetChannelsByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetChannelsByPageResult2);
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
    public final Object getExistingChannelBlackWhiteMembers(Map<String, ?> map, o40<? super NimResult<QChatGetExistingChannelBlackWhiteMembersResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getExistingChannelBlackWhiteMembers(toQChatGetExistingChannelBlackWhiteMembersParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetExistingChannelBlackWhiteMembersResult, NimResult<QChatGetExistingChannelBlackWhiteMembersResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getExistingChannelBlackWhiteMembers$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatGetExistingChannelBlackWhiteMembersResult> invoke(QChatGetExistingChannelBlackWhiteMembersResult qChatGetExistingChannelBlackWhiteMembersResult) {
                final FLTQChatChannelService fLTQChatChannelService = this.this$0;
                return new NimResult<>(0, qChatGetExistingChannelBlackWhiteMembersResult, null, new e31<QChatGetExistingChannelBlackWhiteMembersResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getExistingChannelBlackWhiteMembers$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetExistingChannelBlackWhiteMembersResult qChatGetExistingChannelBlackWhiteMembersResult2) {
                        pn1.f(qChatGetExistingChannelBlackWhiteMembersResult2, "it");
                        return fLTQChatChannelService.toMap(qChatGetExistingChannelBlackWhiteMembersResult2);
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
    public final Object getExistingChannelBlackWhiteRoles(Map<String, ?> map, o40<? super NimResult<QChatGetExistingChannelBlackWhiteRolesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getExistingChannelBlackWhiteRoles(QChatExtensionKt.toQChatGetExistingChannelBlackWhiteRolesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetExistingChannelBlackWhiteRolesResult, NimResult<QChatGetExistingChannelBlackWhiteRolesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getExistingChannelBlackWhiteRoles$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetExistingChannelBlackWhiteRolesResult> invoke(QChatGetExistingChannelBlackWhiteRolesResult qChatGetExistingChannelBlackWhiteRolesResult) {
                return new NimResult<>(0, qChatGetExistingChannelBlackWhiteRolesResult, null, new e31<QChatGetExistingChannelBlackWhiteRolesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getExistingChannelBlackWhiteRoles$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetExistingChannelBlackWhiteRolesResult qChatGetExistingChannelBlackWhiteRolesResult2) {
                        pn1.f(qChatGetExistingChannelBlackWhiteRolesResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetExistingChannelBlackWhiteRolesResult2);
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
    public final QChatChannelService getQChatChannelService() {
        Object value = this.qChatChannelService$delegate.getValue();
        pn1.e(value, "<get-qChatChannelService>(...)");
        return (QChatChannelService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getUserChannelPushConfigs(Map<String, ?> map, o40<? super NimResult<QChatGetUserPushConfigsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().getUserChannelPushConfigs(toQChatGetUserChannelPushConfigsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetUserPushConfigsResult, NimResult<QChatGetUserPushConfigsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getUserChannelPushConfigs$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetUserPushConfigsResult> invoke(QChatGetUserPushConfigsResult qChatGetUserPushConfigsResult) {
                return new NimResult<>(0, qChatGetUserPushConfigsResult, null, new e31<QChatGetUserPushConfigsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$getUserChannelPushConfigs$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetUserPushConfigsResult qChatGetUserPushConfigsResult2) {
                        pn1.f(qChatGetUserPushConfigsResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetUserPushConfigsResult2);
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
    public final Object searchChannelByPage(Map<String, ?> map, o40<? super NimResult<QChatSearchChannelByPageResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().searchChannelByPage(QChatExtensionKt.toQChatSearchChannelByPageParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSearchChannelByPageResult, NimResult<QChatSearchChannelByPageResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$searchChannelByPage$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSearchChannelByPageResult> invoke(QChatSearchChannelByPageResult qChatSearchChannelByPageResult) {
                return new NimResult<>(0, qChatSearchChannelByPageResult, null, new e31<QChatSearchChannelByPageResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$searchChannelByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSearchChannelByPageResult qChatSearchChannelByPageResult2) {
                        pn1.f(qChatSearchChannelByPageResult2, "it");
                        return QChatExtensionKt.toMap(qChatSearchChannelByPageResult2);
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
    public final Object searchChannelMembers(Map<String, ?> map, o40<? super NimResult<QChatSearchChannelMembersResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().searchChannelMembers(QChatExtensionKt.toQChatSearchChannelMembersParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSearchChannelMembersResult, NimResult<QChatSearchChannelMembersResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$searchChannelMembers$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSearchChannelMembersResult> invoke(QChatSearchChannelMembersResult qChatSearchChannelMembersResult) {
                return new NimResult<>(0, qChatSearchChannelMembersResult, null, new e31<QChatSearchChannelMembersResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$searchChannelMembers$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSearchChannelMembersResult qChatSearchChannelMembersResult2) {
                        pn1.f(qChatSearchChannelMembersResult2, "it");
                        return QChatExtensionKt.toMap(qChatSearchChannelMembersResult2);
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
    public final Object subscribeAsVisitor(Map<String, ?> map, o40<? super NimResult<QChatSubscribeChannelAsVisitorResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().subscribeAsVisitor(toQChatSubscribeChannelAsVisitorParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSubscribeChannelAsVisitorResult, NimResult<QChatSubscribeChannelAsVisitorResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$subscribeAsVisitor$2$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public final NimResult<QChatSubscribeChannelAsVisitorResult> invoke(QChatSubscribeChannelAsVisitorResult qChatSubscribeChannelAsVisitorResult) {
                final FLTQChatChannelService fLTQChatChannelService = this.this$0;
                return new NimResult<>(0, qChatSubscribeChannelAsVisitorResult, null, new e31<QChatSubscribeChannelAsVisitorResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$subscribeAsVisitor$2$1.1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSubscribeChannelAsVisitorResult qChatSubscribeChannelAsVisitorResult2) {
                        pn1.f(qChatSubscribeChannelAsVisitorResult2, "it");
                        return fLTQChatChannelService.toMap(qChatSubscribeChannelAsVisitorResult2);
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
    public final Object subscribeChannel(Map<String, ?> map, o40<? super NimResult<QChatSubscribeChannelResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().subscribeChannel(QChatExtensionKt.toQChatSubscribeChannelParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatSubscribeChannelResult, NimResult<QChatSubscribeChannelResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$subscribeChannel$2$1
            @Override // defpackage.e31
            public final NimResult<QChatSubscribeChannelResult> invoke(QChatSubscribeChannelResult qChatSubscribeChannelResult) {
                return new NimResult<>(0, qChatSubscribeChannelResult, null, new e31<QChatSubscribeChannelResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$subscribeChannel$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatSubscribeChannelResult qChatSubscribeChannelResult2) {
                        pn1.f(qChatSubscribeChannelResult2, "it");
                        return QChatExtensionKt.toMap(qChatSubscribeChannelResult2);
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
    public final QChatGetChannelBlackWhiteMembersByPageParam toQChatGetChannelBlackWhiteMembersByPageParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue2 = ((Number) obj2).longValue();
        Object obj3 = map.get("type");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        QChatChannelBlackWhiteType qChatChannelBlackWhiteTypeStringToQChatChannelBlackWhiteType = FLTQChatConvertKt.stringToQChatChannelBlackWhiteType((String) obj3);
        pn1.c(qChatChannelBlackWhiteTypeStringToQChatChannelBlackWhiteType);
        Object obj4 = map.get("timeTag");
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
        QChatGetChannelBlackWhiteMembersByPageParam qChatGetChannelBlackWhiteMembersByPageParam = new QChatGetChannelBlackWhiteMembersByPageParam(Long.valueOf(jLongValue), Long.valueOf(jLongValue2), qChatChannelBlackWhiteTypeStringToQChatChannelBlackWhiteType, Long.valueOf(((Number) obj4).longValue()));
        Number number = (Number) map.get("limit");
        if (number != null) {
            qChatGetChannelBlackWhiteMembersByPageParam.setLimit(Integer.valueOf(number.intValue()));
        }
        return qChatGetChannelBlackWhiteMembersByPageParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetChannelCategoriesByPageParam toQChatGetChannelCategoriesByPageParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get("timeTag");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        QChatGetChannelCategoriesByPageParam qChatGetChannelCategoriesByPageParam = new QChatGetChannelCategoriesByPageParam(jLongValue, ((Number) obj2).longValue());
        Number number = (Number) map.get("limit");
        if (number != null) {
            qChatGetChannelCategoriesByPageParam.setLimit(Integer.valueOf(number.intValue()));
        }
        return qChatGetChannelCategoriesByPageParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetExistingChannelBlackWhiteMembersParam toQChatGetExistingChannelBlackWhiteMembersParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue2 = ((Number) obj2).longValue();
        Object obj3 = map.get("type");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        QChatChannelBlackWhiteType qChatChannelBlackWhiteTypeStringToQChatChannelBlackWhiteType = FLTQChatConvertKt.stringToQChatChannelBlackWhiteType((String) obj3);
        pn1.c(qChatChannelBlackWhiteTypeStringToQChatChannelBlackWhiteType);
        Object obj4 = map.get("accids");
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        return new QChatGetExistingChannelBlackWhiteMembersParam(Long.valueOf(jLongValue), Long.valueOf(jLongValue2), qChatChannelBlackWhiteTypeStringToQChatChannelBlackWhiteType, (List) obj4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatGetUserChannelPushConfigsParam toQChatGetUserChannelPushConfigsParam(Map<String, ?> map) {
        Object obj = map.get("channelIdInfos");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, *>?>");
        List<Map> list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        for (Map map2 : list) {
            arrayList.add(map2 != null ? QChatExtensionKt.toQChatChannelIdInfo(map2) : null);
        }
        return new QChatGetUserChannelPushConfigsParam(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatSubscribeChannelAsVisitorParam toQChatSubscribeChannelAsVisitorParam(Map<String, ?> map) {
        QChatSubscribeOperateType qChatSubscribeOperateTypeStringToQChatSubscribeOperateType = FLTQChatConvertKt.stringToQChatSubscribeOperateType((String) map.get("operateType"));
        Object obj = map.get("channelIdInfos");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, *>?>");
        List<Map> list = (List) obj;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        for (Map map2 : list) {
            arrayList.add(map2 != null ? QChatExtensionKt.toQChatChannelIdInfo(map2) : null);
        }
        if (qChatSubscribeOperateTypeStringToQChatSubscribeOperateType == null) {
            qChatSubscribeOperateTypeStringToQChatSubscribeOperateType = QChatSubscribeOperateType.SUB;
        }
        return new QChatSubscribeChannelAsVisitorParam(qChatSubscribeOperateTypeStringToQChatSubscribeOperateType, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QChatUpdateUserChannelPushConfigParam toQChatUpdateUserChannelPushConfigParam(Map<String, ?> map) {
        Object obj = map.get("serverId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = map.get(RemoteMessageConst.Notification.CHANNEL_ID);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue2 = ((Number) obj2).longValue();
        Object obj3 = map.get("pushMsgType");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        QChatPushMsgType qChatPushMsgType = QChatExtensionKt.toQChatPushMsgType((String) obj3);
        pn1.c(qChatPushMsgType);
        return new QChatUpdateUserChannelPushConfigParam(jLongValue, Long.valueOf(jLongValue2), qChatPushMsgType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateChannel(Map<String, ?> map, o40<? super NimResult<QChatUpdateChannelResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().updateChannel(QChatExtensionKt.toQChatUpdateChannelParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateChannelResult, NimResult<QChatUpdateChannelResult>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$updateChannel$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateChannelResult> invoke(QChatUpdateChannelResult qChatUpdateChannelResult) {
                return new NimResult<>(0, qChatUpdateChannelResult, null, new e31<QChatUpdateChannelResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatChannelService$updateChannel$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateChannelResult qChatUpdateChannelResult2) {
                        pn1.f(qChatUpdateChannelResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateChannelResult2);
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
    public final Object updateChannelBlackWhiteMembers(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().updateChannelBlackWhiteMembers(QChatExtensionKt.toQChatUpdateChannelBlackWhiteMembersParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateChannelBlackWhiteRoles(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().updateChannelBlackWhiteRoles(QChatExtensionKt.toQChatUpdateChannelBlackWhiteRolesParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateUserChannelPushConfig(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatChannelService().updateUserChannelPushConfig(toQChatUpdateUserChannelPushConfigParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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

    public final Map<String, Object> toMap(QChatGetChannelBlackWhiteMembersByPageResult qChatGetChannelBlackWhiteMembersByPageResult) {
        List listI0;
        pn1.f(qChatGetChannelBlackWhiteMembersByPageResult, "<this>");
        Pair[] pairArr = new Pair[3];
        List<QChatServerMember> memberList = qChatGetChannelBlackWhiteMembersByPageResult.getMemberList();
        if (memberList != null) {
            List<QChatServerMember> list = memberList;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatServerMember qChatServerMember : list) {
                pn1.e(qChatServerMember, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatServerMember));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[0] = k14.a("memberList", listI0);
        pairArr[1] = k14.a("hasMore", Boolean.valueOf(qChatGetChannelBlackWhiteMembersByPageResult.isHasMore()));
        pairArr[2] = k14.a("nextTimeTag", Long.valueOf(qChatGetChannelBlackWhiteMembersByPageResult.getNextTimeTag()));
        return b0.k(pairArr);
    }

    public final Map<String, Object> toMap(QChatGetExistingChannelBlackWhiteMembersResult qChatGetExistingChannelBlackWhiteMembersResult) {
        List listI0;
        pn1.f(qChatGetExistingChannelBlackWhiteMembersResult, "<this>");
        List<QChatServerMember> memberList = qChatGetExistingChannelBlackWhiteMembersResult.getMemberList();
        if (memberList != null) {
            List<QChatServerMember> list = memberList;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatServerMember qChatServerMember : list) {
                pn1.e(qChatServerMember, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatServerMember));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        return a0.f(k14.a("memberList", listI0));
    }

    public final Map<String, Object> toMap(QChatGetChannelCategoriesByPageResult qChatGetChannelCategoriesByPageResult) {
        List listI0;
        pn1.f(qChatGetChannelCategoriesByPageResult, "<this>");
        Pair[] pairArr = new Pair[3];
        List<QChatChannelCategory> categories = qChatGetChannelCategoriesByPageResult.getCategories();
        if (categories != null) {
            List<QChatChannelCategory> list = categories;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatChannelCategory qChatChannelCategory : list) {
                pn1.e(qChatChannelCategory, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatChannelCategory));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[0] = k14.a("categories", listI0);
        pairArr[1] = k14.a("hasMore", Boolean.valueOf(qChatGetChannelCategoriesByPageResult.isHasMore()));
        pairArr[2] = k14.a("nextTimeTag", Long.valueOf(qChatGetChannelCategoriesByPageResult.getNextTimeTag()));
        return b0.k(pairArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> toMap(QChatSubscribeChannelAsVisitorResult qChatSubscribeChannelAsVisitorResult) {
        List listI0;
        List<QChatChannelIdInfo> failedList = qChatSubscribeChannelAsVisitorResult.getFailedList();
        if (failedList != null) {
            List<QChatChannelIdInfo> list = failedList;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
            for (QChatChannelIdInfo qChatChannelIdInfo : list) {
                pn1.e(qChatChannelIdInfo, "it");
                arrayList.add(QChatExtensionKt.toMap(qChatChannelIdInfo));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        return a0.f(k14.a("failedList", listI0));
    }
}
