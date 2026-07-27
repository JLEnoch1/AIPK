package com.netease.nimflutter.services;

import android.content.Context;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.QChatExtensionKt;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.qchat.QChatRoleService;
import com.netease.nimlib.sdk.qchat.result.QChatAddChannelRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatAddMemberRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatAddMembersToServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatCheckPermissionResult;
import com.netease.nimlib.sdk.qchat.result.QChatCheckPermissionsResult;
import com.netease.nimlib.sdk.qchat.result.QChatCreateServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingAccidsInServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingAccidsOfMemberRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelRolesByServerRoleIdsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingServerRolesByAccidsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMemberRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMembersFromServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerRolesByAccidResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatRemoveMembersFromServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMemberRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerRolePrioritiesResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerRoleResult;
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
import java.util.Map;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatRoleService extends FLTService {
    private final ut1 qChatRoleService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTQChatRoleService$1", f = "FLTQChatRoleService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C05341 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatCreateServerRoleResult>>, Object> {
            C05341(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "createServerRole", "createServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatCreateServerRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).createServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$10, reason: invalid class name */
        /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatAddMembersToServerRoleResult>>, Object> {
            AnonymousClass10(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "addMembersToServerRole", "addMembersToServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatAddMembersToServerRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).addMembersToServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$11, reason: invalid class name */
        /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatRemoveMembersFromServerRoleResult>>, Object> {
            AnonymousClass11(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "removeMembersFromServerRole", "removeMembersFromServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatRemoveMembersFromServerRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).removeMembersFromServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$12, reason: invalid class name */
        /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetMembersFromServerRoleResult>>, Object> {
            AnonymousClass12(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getMembersFromServerRole", "getMembersFromServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetMembersFromServerRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getMembersFromServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$13, reason: invalid class name */
        /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetServerRolesByAccidResult>>, Object> {
            AnonymousClass13(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getServerRolesByAccid", "getServerRolesByAccid(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetServerRolesByAccidResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getServerRolesByAccid(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$14, reason: invalid class name */
        /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetExistingServerRolesByAccidsResult>>, Object> {
            AnonymousClass14(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getExistingServerRolesByAccids", "getExistingServerRolesByAccids(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetExistingServerRolesByAccidsResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getExistingServerRolesByAccids(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$15, reason: invalid class name */
        /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetExistingAccidsInServerRoleResult>>, Object> {
            AnonymousClass15(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getExistingAccidsInServerRole", "getExistingAccidsInServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetExistingAccidsInServerRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getExistingAccidsInServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$16, reason: invalid class name */
        /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetExistingChannelRolesByServerRoleIdsResult>>, Object> {
            AnonymousClass16(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getExistingChannelRolesByServerRoleIds", "getExistingChannelRolesByServerRoleIds(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetExistingChannelRolesByServerRoleIdsResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getExistingChannelRolesByServerRoleIds(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$17, reason: invalid class name */
        /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetExistingAccidsOfMemberRolesResult>>, Object> {
            AnonymousClass17(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getExistingAccidsOfMemberRoles", "getExistingAccidsOfMemberRoles(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetExistingAccidsOfMemberRolesResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getExistingAccidsOfMemberRoles(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$18, reason: invalid class name */
        /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatAddMemberRoleResult>>, Object> {
            AnonymousClass18(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "addMemberRole", "addMemberRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatAddMemberRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).addMemberRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$19, reason: invalid class name */
        /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass19(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "removeMemberRole", "removeMemberRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatRoleService) this.receiver).removeMemberRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$2, reason: invalid class name */
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass2(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "deleteServerRole", "deleteServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatRoleService) this.receiver).deleteServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$20, reason: invalid class name */
        /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateMemberRoleResult>>, Object> {
            AnonymousClass20(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "updateMemberRole", "updateMemberRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateMemberRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).updateMemberRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$21, reason: invalid class name */
        /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetMemberRolesResult>>, Object> {
            AnonymousClass21(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getMemberRoles", "getMemberRoles(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetMemberRolesResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getMemberRoles(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$22, reason: invalid class name */
        /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatCheckPermissionResult>>, Object> {
            AnonymousClass22(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "checkPermission", "checkPermission(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatCheckPermissionResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).checkPermission(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$23, reason: invalid class name */
        /* synthetic */ class AnonymousClass23 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatCheckPermissionsResult>>, Object> {
            AnonymousClass23(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "checkPermissions", "checkPermissions(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatCheckPermissionsResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).checkPermissions(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$3, reason: invalid class name */
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateServerRoleResult>>, Object> {
            AnonymousClass3(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "updateServerRole", "updateServerRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).updateServerRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$4, reason: invalid class name */
        /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateServerRolePrioritiesResult>>, Object> {
            AnonymousClass4(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "updateServerRolePriorities", "updateServerRolePriorities(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerRolePrioritiesResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).updateServerRolePriorities(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$5, reason: invalid class name */
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetServerRolesResult>>, Object> {
            AnonymousClass5(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getServerRoles", "getServerRoles(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetServerRolesResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getServerRoles(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$6, reason: invalid class name */
        /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatAddChannelRoleResult>>, Object> {
            AnonymousClass6(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "addChannelRole", "addChannelRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatAddChannelRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).addChannelRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$7, reason: invalid class name */
        /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
            AnonymousClass7(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "removeChannelRole", "removeChannelRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
                return ((FLTQChatRoleService) this.receiver).removeChannelRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$8, reason: invalid class name */
        /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatUpdateChannelRoleResult>>, Object> {
            AnonymousClass8(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "updateChannelRole", "updateChannelRole(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatUpdateChannelRoleResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).updateChannelRole(map, o40Var);
            }
        }

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTQChatRoleService$1$9, reason: invalid class name */
        /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<QChatGetChannelRolesResult>>, Object> {
            AnonymousClass9(Object obj) {
                super(2, obj, FLTQChatRoleService.class, "getChannelRoles", "getChannelRoles(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // defpackage.s31
            public final Object invoke(Map<String, ?> map, o40<? super NimResult<QChatGetChannelRolesResult>> o40Var) {
                return ((FLTQChatRoleService) this.receiver).getChannelRoles(map, o40Var);
            }
        }

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTQChatRoleService.this.new AnonymousClass1(o40Var);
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
            FLTQChatRoleService.this.registerFlutterMethodCalls(k14.a("createServerRole", new C05341(FLTQChatRoleService.this)), k14.a("deleteServerRole", new AnonymousClass2(FLTQChatRoleService.this)), k14.a("updateServerRole", new AnonymousClass3(FLTQChatRoleService.this)), k14.a("updateServerRolePriorities", new AnonymousClass4(FLTQChatRoleService.this)), k14.a("getServerRoles", new AnonymousClass5(FLTQChatRoleService.this)), k14.a("addChannelRole", new AnonymousClass6(FLTQChatRoleService.this)), k14.a("removeChannelRole", new AnonymousClass7(FLTQChatRoleService.this)), k14.a("updateChannelRole", new AnonymousClass8(FLTQChatRoleService.this)), k14.a("getChannelRoles", new AnonymousClass9(FLTQChatRoleService.this)), k14.a("addMembersToServerRole", new AnonymousClass10(FLTQChatRoleService.this)), k14.a("removeMembersFromServerRole", new AnonymousClass11(FLTQChatRoleService.this)), k14.a("getMembersFromServerRole", new AnonymousClass12(FLTQChatRoleService.this)), k14.a("getServerRolesByAccid", new AnonymousClass13(FLTQChatRoleService.this)), k14.a("getExistingServerRolesByAccids", new AnonymousClass14(FLTQChatRoleService.this)), k14.a("getExistingAccidsInServerRole", new AnonymousClass15(FLTQChatRoleService.this)), k14.a("getExistingChannelRolesByServerRoleIds", new AnonymousClass16(FLTQChatRoleService.this)), k14.a("getExistingAccidsOfMemberRoles", new AnonymousClass17(FLTQChatRoleService.this)), k14.a("addMemberRole", new AnonymousClass18(FLTQChatRoleService.this)), k14.a("removeMemberRole", new AnonymousClass19(FLTQChatRoleService.this)), k14.a("updateMemberRole", new AnonymousClass20(FLTQChatRoleService.this)), k14.a("getMemberRoles", new AnonymousClass21(FLTQChatRoleService.this)), k14.a("checkPermission", new AnonymousClass22(FLTQChatRoleService.this)), k14.a("checkPermissions", new AnonymousClass23(FLTQChatRoleService.this)));
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTQChatRoleService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "QChatRoleService";
        this.qChatRoleService$delegate = kotlin.b.a(new c31<QChatRoleService>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$qChatRoleService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final QChatRoleService invoke() {
                return (QChatRoleService) NIMClient.getService(QChatRoleService.class);
            }
        });
        nimCore.onInitialized(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addChannelRole(Map<String, ?> map, o40<? super NimResult<QChatAddChannelRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().addChannelRole(QChatExtensionKt.toQChatAddChannelRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatAddChannelRoleResult, NimResult<QChatAddChannelRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$addChannelRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatAddChannelRoleResult> invoke(QChatAddChannelRoleResult qChatAddChannelRoleResult) {
                return new NimResult<>(0, qChatAddChannelRoleResult, null, new e31<QChatAddChannelRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$addChannelRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatAddChannelRoleResult qChatAddChannelRoleResult2) {
                        pn1.f(qChatAddChannelRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatAddChannelRoleResult2);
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
    public final Object addMemberRole(Map<String, ?> map, o40<? super NimResult<QChatAddMemberRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().addMemberRole(QChatExtensionKt.toQChatAddMemberRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatAddMemberRoleResult, NimResult<QChatAddMemberRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$addMemberRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatAddMemberRoleResult> invoke(QChatAddMemberRoleResult qChatAddMemberRoleResult) {
                return new NimResult<>(0, qChatAddMemberRoleResult, null, new e31<QChatAddMemberRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$addMemberRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatAddMemberRoleResult qChatAddMemberRoleResult2) {
                        pn1.f(qChatAddMemberRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatAddMemberRoleResult2);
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
    public final Object addMembersToServerRole(Map<String, ?> map, o40<? super NimResult<QChatAddMembersToServerRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().addMembersToServerRole(QChatExtensionKt.toQChatAddMembersToServerRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatAddMembersToServerRoleResult, NimResult<QChatAddMembersToServerRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$addMembersToServerRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatAddMembersToServerRoleResult> invoke(QChatAddMembersToServerRoleResult qChatAddMembersToServerRoleResult) {
                return new NimResult<>(0, qChatAddMembersToServerRoleResult, null, new e31<QChatAddMembersToServerRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$addMembersToServerRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatAddMembersToServerRoleResult qChatAddMembersToServerRoleResult2) {
                        pn1.f(qChatAddMembersToServerRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatAddMembersToServerRoleResult2);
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
    public final Object checkPermission(Map<String, ?> map, o40<? super NimResult<QChatCheckPermissionResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().checkPermission(QChatExtensionKt.toQChatCheckPermissionParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatCheckPermissionResult, NimResult<QChatCheckPermissionResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$checkPermission$2$1
            @Override // defpackage.e31
            public final NimResult<QChatCheckPermissionResult> invoke(QChatCheckPermissionResult qChatCheckPermissionResult) {
                return new NimResult<>(0, qChatCheckPermissionResult, null, new e31<QChatCheckPermissionResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$checkPermission$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatCheckPermissionResult qChatCheckPermissionResult2) {
                        pn1.f(qChatCheckPermissionResult2, "it");
                        return QChatExtensionKt.toMap(qChatCheckPermissionResult2);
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
    public final Object checkPermissions(Map<String, ?> map, o40<? super NimResult<QChatCheckPermissionsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().checkPermissions(QChatExtensionKt.toQChatCheckPermissionsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatCheckPermissionsResult, NimResult<QChatCheckPermissionsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$checkPermissions$2$1
            @Override // defpackage.e31
            public final NimResult<QChatCheckPermissionsResult> invoke(QChatCheckPermissionsResult qChatCheckPermissionsResult) {
                return new NimResult<>(0, qChatCheckPermissionsResult, null, new e31<QChatCheckPermissionsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$checkPermissions$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatCheckPermissionsResult qChatCheckPermissionsResult2) {
                        pn1.f(qChatCheckPermissionsResult2, "it");
                        return QChatExtensionKt.toMap(qChatCheckPermissionsResult2);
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
    public final Object createServerRole(Map<String, ?> map, o40<? super NimResult<QChatCreateServerRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().createServerRole(QChatExtensionKt.toQChatCreateServerRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatCreateServerRoleResult, NimResult<QChatCreateServerRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$createServerRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatCreateServerRoleResult> invoke(QChatCreateServerRoleResult qChatCreateServerRoleResult) {
                return new NimResult<>(0, qChatCreateServerRoleResult, null, new e31<QChatCreateServerRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$createServerRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatCreateServerRoleResult qChatCreateServerRoleResult2) {
                        pn1.f(qChatCreateServerRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatCreateServerRoleResult2);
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
    public final Object deleteServerRole(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().deleteServerRole(QChatExtensionKt.toQChatDeleteServerRoleParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getChannelRoles(Map<String, ?> map, o40<? super NimResult<QChatGetChannelRolesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getChannelRoles(QChatExtensionKt.toQChatGetChannelRolesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetChannelRolesResult, NimResult<QChatGetChannelRolesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getChannelRoles$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetChannelRolesResult> invoke(QChatGetChannelRolesResult qChatGetChannelRolesResult) {
                return new NimResult<>(0, qChatGetChannelRolesResult, null, new e31<QChatGetChannelRolesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getChannelRoles$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetChannelRolesResult qChatGetChannelRolesResult2) {
                        pn1.f(qChatGetChannelRolesResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetChannelRolesResult2);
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
    public final Object getExistingAccidsInServerRole(Map<String, ?> map, o40<? super NimResult<QChatGetExistingAccidsInServerRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getExistingAccidsInServerRole(QChatExtensionKt.toQChatGetExistingAccidsInServerRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetExistingAccidsInServerRoleResult, NimResult<QChatGetExistingAccidsInServerRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingAccidsInServerRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetExistingAccidsInServerRoleResult> invoke(QChatGetExistingAccidsInServerRoleResult qChatGetExistingAccidsInServerRoleResult) {
                return new NimResult<>(0, qChatGetExistingAccidsInServerRoleResult, null, new e31<QChatGetExistingAccidsInServerRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingAccidsInServerRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetExistingAccidsInServerRoleResult qChatGetExistingAccidsInServerRoleResult2) {
                        pn1.f(qChatGetExistingAccidsInServerRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetExistingAccidsInServerRoleResult2);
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
    public final Object getExistingAccidsOfMemberRoles(Map<String, ?> map, o40<? super NimResult<QChatGetExistingAccidsOfMemberRolesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getExistingAccidsOfMemberRoles(QChatExtensionKt.toQChatGetExistingAccidsOfMemberRolesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetExistingAccidsOfMemberRolesResult, NimResult<QChatGetExistingAccidsOfMemberRolesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingAccidsOfMemberRoles$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetExistingAccidsOfMemberRolesResult> invoke(QChatGetExistingAccidsOfMemberRolesResult qChatGetExistingAccidsOfMemberRolesResult) {
                return new NimResult<>(0, qChatGetExistingAccidsOfMemberRolesResult, null, new e31<QChatGetExistingAccidsOfMemberRolesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingAccidsOfMemberRoles$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetExistingAccidsOfMemberRolesResult qChatGetExistingAccidsOfMemberRolesResult2) {
                        pn1.f(qChatGetExistingAccidsOfMemberRolesResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetExistingAccidsOfMemberRolesResult2);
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
    public final Object getExistingChannelRolesByServerRoleIds(Map<String, ?> map, o40<? super NimResult<QChatGetExistingChannelRolesByServerRoleIdsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getExistingChannelRolesByServerRoleIds(QChatExtensionKt.toQChatGetExistingChannelRolesByServerRoleIdsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetExistingChannelRolesByServerRoleIdsResult, NimResult<QChatGetExistingChannelRolesByServerRoleIdsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingChannelRolesByServerRoleIds$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetExistingChannelRolesByServerRoleIdsResult> invoke(QChatGetExistingChannelRolesByServerRoleIdsResult qChatGetExistingChannelRolesByServerRoleIdsResult) {
                return new NimResult<>(0, qChatGetExistingChannelRolesByServerRoleIdsResult, null, new e31<QChatGetExistingChannelRolesByServerRoleIdsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingChannelRolesByServerRoleIds$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetExistingChannelRolesByServerRoleIdsResult qChatGetExistingChannelRolesByServerRoleIdsResult2) {
                        pn1.f(qChatGetExistingChannelRolesByServerRoleIdsResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetExistingChannelRolesByServerRoleIdsResult2);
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
    public final Object getExistingServerRolesByAccids(Map<String, ?> map, o40<? super NimResult<QChatGetExistingServerRolesByAccidsResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getExistingServerRolesByAccids(QChatExtensionKt.toQChatGetExistingServerRolesByAccidsParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetExistingServerRolesByAccidsResult, NimResult<QChatGetExistingServerRolesByAccidsResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingServerRolesByAccids$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetExistingServerRolesByAccidsResult> invoke(QChatGetExistingServerRolesByAccidsResult qChatGetExistingServerRolesByAccidsResult) {
                return new NimResult<>(0, qChatGetExistingServerRolesByAccidsResult, null, new e31<QChatGetExistingServerRolesByAccidsResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getExistingServerRolesByAccids$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetExistingServerRolesByAccidsResult qChatGetExistingServerRolesByAccidsResult2) {
                        pn1.f(qChatGetExistingServerRolesByAccidsResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetExistingServerRolesByAccidsResult2);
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
    public final Object getMemberRoles(Map<String, ?> map, o40<? super NimResult<QChatGetMemberRolesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getMemberRoles(QChatExtensionKt.toQChatGetMemberRolesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetMemberRolesResult, NimResult<QChatGetMemberRolesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getMemberRoles$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetMemberRolesResult> invoke(QChatGetMemberRolesResult qChatGetMemberRolesResult) {
                return new NimResult<>(0, qChatGetMemberRolesResult, null, new e31<QChatGetMemberRolesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getMemberRoles$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetMemberRolesResult qChatGetMemberRolesResult2) {
                        pn1.f(qChatGetMemberRolesResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetMemberRolesResult2);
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
    public final Object getMembersFromServerRole(Map<String, ?> map, o40<? super NimResult<QChatGetMembersFromServerRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getMembersFromServerRole(QChatExtensionKt.toQChatGetMembersFromServerRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetMembersFromServerRoleResult, NimResult<QChatGetMembersFromServerRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getMembersFromServerRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetMembersFromServerRoleResult> invoke(QChatGetMembersFromServerRoleResult qChatGetMembersFromServerRoleResult) {
                return new NimResult<>(0, qChatGetMembersFromServerRoleResult, null, new e31<QChatGetMembersFromServerRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getMembersFromServerRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetMembersFromServerRoleResult qChatGetMembersFromServerRoleResult2) {
                        pn1.f(qChatGetMembersFromServerRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetMembersFromServerRoleResult2);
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
    public final QChatRoleService getQChatRoleService() {
        Object value = this.qChatRoleService$delegate.getValue();
        pn1.e(value, "<get-qChatRoleService>(...)");
        return (QChatRoleService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getServerRoles(Map<String, ?> map, o40<? super NimResult<QChatGetServerRolesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getServerRoles(QChatExtensionKt.toQChatGetServerRolesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetServerRolesResult, NimResult<QChatGetServerRolesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getServerRoles$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetServerRolesResult> invoke(QChatGetServerRolesResult qChatGetServerRolesResult) {
                return new NimResult<>(0, qChatGetServerRolesResult, null, new e31<QChatGetServerRolesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getServerRoles$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetServerRolesResult qChatGetServerRolesResult2) {
                        pn1.f(qChatGetServerRolesResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetServerRolesResult2);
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
    public final Object getServerRolesByAccid(Map<String, ?> map, o40<? super NimResult<QChatGetServerRolesByAccidResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().getServerRolesByAccid(QChatExtensionKt.toQChatGetServerRolesByAccidParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatGetServerRolesByAccidResult, NimResult<QChatGetServerRolesByAccidResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getServerRolesByAccid$2$1
            @Override // defpackage.e31
            public final NimResult<QChatGetServerRolesByAccidResult> invoke(QChatGetServerRolesByAccidResult qChatGetServerRolesByAccidResult) {
                return new NimResult<>(0, qChatGetServerRolesByAccidResult, null, new e31<QChatGetServerRolesByAccidResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$getServerRolesByAccid$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatGetServerRolesByAccidResult qChatGetServerRolesByAccidResult2) {
                        pn1.f(qChatGetServerRolesByAccidResult2, "it");
                        return QChatExtensionKt.toMap(qChatGetServerRolesByAccidResult2);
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
    public final Object removeChannelRole(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().removeChannelRole(QChatExtensionKt.toQChatRemoveChannelRoleParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeMemberRole(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().removeMemberRole(QChatExtensionKt.toQChatRemoveMemberRoleParam(map)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeMembersFromServerRole(Map<String, ?> map, o40<? super NimResult<QChatRemoveMembersFromServerRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().removeMembersFromServerRole(QChatExtensionKt.toQChatRemoveMembersFromServerRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatRemoveMembersFromServerRoleResult, NimResult<QChatRemoveMembersFromServerRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$removeMembersFromServerRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatRemoveMembersFromServerRoleResult> invoke(QChatRemoveMembersFromServerRoleResult qChatRemoveMembersFromServerRoleResult) {
                return new NimResult<>(0, qChatRemoveMembersFromServerRoleResult, null, new e31<QChatRemoveMembersFromServerRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$removeMembersFromServerRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatRemoveMembersFromServerRoleResult qChatRemoveMembersFromServerRoleResult2) {
                        pn1.f(qChatRemoveMembersFromServerRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatRemoveMembersFromServerRoleResult2);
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
    public final Object updateChannelRole(Map<String, ?> map, o40<? super NimResult<QChatUpdateChannelRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().updateChannelRole(QChatExtensionKt.toQChatUpdateChannelRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateChannelRoleResult, NimResult<QChatUpdateChannelRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateChannelRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateChannelRoleResult> invoke(QChatUpdateChannelRoleResult qChatUpdateChannelRoleResult) {
                return new NimResult<>(0, qChatUpdateChannelRoleResult, null, new e31<QChatUpdateChannelRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateChannelRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateChannelRoleResult qChatUpdateChannelRoleResult2) {
                        pn1.f(qChatUpdateChannelRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateChannelRoleResult2);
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
    public final Object updateMemberRole(Map<String, ?> map, o40<? super NimResult<QChatUpdateMemberRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().updateMemberRole(QChatExtensionKt.toQChatUpdateMemberRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateMemberRoleResult, NimResult<QChatUpdateMemberRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateMemberRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateMemberRoleResult> invoke(QChatUpdateMemberRoleResult qChatUpdateMemberRoleResult) {
                return new NimResult<>(0, qChatUpdateMemberRoleResult, null, new e31<QChatUpdateMemberRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateMemberRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateMemberRoleResult qChatUpdateMemberRoleResult2) {
                        pn1.f(qChatUpdateMemberRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateMemberRoleResult2);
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
    public final Object updateServerRole(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerRoleResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().updateServerRole(QChatExtensionKt.toQChatUpdateServerRoleParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateServerRoleResult, NimResult<QChatUpdateServerRoleResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateServerRole$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateServerRoleResult> invoke(QChatUpdateServerRoleResult qChatUpdateServerRoleResult) {
                return new NimResult<>(0, qChatUpdateServerRoleResult, null, new e31<QChatUpdateServerRoleResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateServerRole$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateServerRoleResult qChatUpdateServerRoleResult2) {
                        pn1.f(qChatUpdateServerRoleResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateServerRoleResult2);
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
    public final Object updateServerRolePriorities(Map<String, ?> map, o40<? super NimResult<QChatUpdateServerRolePrioritiesResult>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getQChatRoleService().updateServerRolePriorities(QChatExtensionKt.toQChatUpdateServerRolePrioritiesParam(map)).setCallback(new NimResultContinuationCallback(muVar, new e31<QChatUpdateServerRolePrioritiesResult, NimResult<QChatUpdateServerRolePrioritiesResult>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateServerRolePriorities$2$1
            @Override // defpackage.e31
            public final NimResult<QChatUpdateServerRolePrioritiesResult> invoke(QChatUpdateServerRolePrioritiesResult qChatUpdateServerRolePrioritiesResult) {
                return new NimResult<>(0, qChatUpdateServerRolePrioritiesResult, null, new e31<QChatUpdateServerRolePrioritiesResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTQChatRoleService$updateServerRolePriorities$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(QChatUpdateServerRolePrioritiesResult qChatUpdateServerRolePrioritiesResult2) {
                        pn1.f(qChatUpdateServerRolePrioritiesResult2, "it");
                        return QChatExtensionKt.toMap(qChatUpdateServerRolePrioritiesResult2);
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

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
