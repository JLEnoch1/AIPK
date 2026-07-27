package com.netease.nimflutter.services;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.LocalError;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.superteam.SuperTeamMember;
import com.netease.nimlib.sdk.superteam.SuperTeamService;
import com.netease.nimlib.sdk.superteam.SuperTeamServiceObserver;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.bw;
import defpackage.c31;
import defpackage.e31;
import defpackage.g13;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.ProduceKt;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTSuperTeamService extends FLTService {
    private final String serviceName;
    private final ut1 superTeamService$delegate;
    private final String tag;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeam>>>, Object> {
        AnonymousClass1(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryTeamList", "queryTeamList(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeam>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeam>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeam>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryTeamList(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$10, reason: invalid class name */
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass10(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "declineInvite", "declineInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).declineInvite(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$11, reason: invalid class name */
    /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass11(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "removeMembers", "removeMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).removeMembers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$12, reason: invalid class name */
    /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass12(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "quitTeam", "quitTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).quitTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$13, reason: invalid class name */
    /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeamMember>>>, Object> {
        AnonymousClass13(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryMemberList", "queryMemberList(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryMemberList(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$14, reason: invalid class name */
    /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<SuperTeamMember>>, Object> {
        AnonymousClass14(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryTeamMember", "queryTeamMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<SuperTeamMember>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryTeamMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$15, reason: invalid class name */
    /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeamMember>>>, Object> {
        AnonymousClass15(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryMemberListByPage", "queryMemberListByPage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryMemberListByPage(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$16, reason: invalid class name */
    /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass16(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "updateMemberNick", "updateMemberNick(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).updateMemberNick(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$17, reason: invalid class name */
    /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass17(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "updateMyTeamNick", "updateMyTeamNick(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).updateMyTeamNick(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$18, reason: invalid class name */
    /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass18(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "updateMyMemberExtension", "updateMyMemberExtension(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).updateMyMemberExtension(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$19, reason: invalid class name */
    /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeamMember>>>, Object> {
        AnonymousClass19(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "transferTeam", "transferTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).transferTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeam>>>, Object> {
        AnonymousClass2(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryTeamListById", "queryTeamListById(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeam>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeam>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeam>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryTeamListById(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$20, reason: invalid class name */
    /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeamMember>>>, Object> {
        AnonymousClass20(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "addManagers", "addManagers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).addManagers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$21, reason: invalid class name */
    /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeamMember>>>, Object> {
        AnonymousClass21(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "removeManagers", "removeManagers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).removeManagers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$22, reason: invalid class name */
    /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass22(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "muteTeamMember", "muteTeamMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).muteTeamMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$23, reason: invalid class name */
    /* synthetic */ class AnonymousClass23 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass23(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "muteAllTeamMember", "muteAllTeamMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).muteAllTeamMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$24, reason: invalid class name */
    /* synthetic */ class AnonymousClass24 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeamMember>>>, Object> {
        AnonymousClass24(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryMutedTeamMembers", "queryMutedTeamMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryMutedTeamMembers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$25, reason: invalid class name */
    /* synthetic */ class AnonymousClass25 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass25(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "updateTeamFields", "updateTeamFields(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).updateTeamFields(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$26, reason: invalid class name */
    /* synthetic */ class AnonymousClass26 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass26(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "muteTeam", "muteTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).muteTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$27, reason: invalid class name */
    /* synthetic */ class AnonymousClass27 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends String>>>, Object> {
        AnonymousClass27(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "searchTeamIdByName", "searchTeamIdByName(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends String>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<String>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).searchTeamIdByName(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$28, reason: invalid class name */
    /* synthetic */ class AnonymousClass28 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends SuperTeam>>>, Object> {
        AnonymousClass28(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "searchTeamsByKeyword", "searchTeamsByKeyword(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends SuperTeam>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<SuperTeam>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<SuperTeam>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).searchTeamsByKeyword(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$29, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$29", f = "FLTSuperTeamService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass29 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass29(o40<? super AnonymousClass29> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTSuperTeamService.this.new AnonymousClass29(o40Var);
        }

        @Override // defpackage.e31
        public final Object invoke(o40<? super k34> o40Var) {
            return ((AnonymousClass29) create(o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTSuperTeamService.this.observeSuperTeamMemberUpdateEvent();
            FLTSuperTeamService.this.observeSuperTeamMemberRemoveEvent();
            FLTSuperTeamService.this.observeSuperTeamUpdateEvent();
            FLTSuperTeamService.this.observeSuperTeamRemoveEvent();
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<SuperTeam>>, Object> {
        AnonymousClass3(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "queryTeam", "queryTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<SuperTeam>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).queryTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<SuperTeam>>, Object> {
        AnonymousClass4(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "searchTeam", "searchTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<SuperTeam>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).searchTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$5, reason: invalid class name */
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<SuperTeam>>, Object> {
        AnonymousClass5(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "applyJoinTeam", "applyJoinTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<SuperTeam>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).applyJoinTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$6, reason: invalid class name */
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass6(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "passApply", "passApply(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).passApply(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$7, reason: invalid class name */
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass7(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "rejectApply", "rejectApply(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).rejectApply(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$8, reason: invalid class name */
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends String>>>, Object> {
        AnonymousClass8(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "addMembers", "addMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends String>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<String>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
            return ((FLTSuperTeamService) this.receiver).addMembers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$9, reason: invalid class name */
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass9(Object obj) {
            super(2, obj, FLTSuperTeamService.class, "acceptInvite", "acceptInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTSuperTeamService) this.receiver).acceptInvite(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberRemoveEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberRemoveEvent$1", f = "FLTSuperTeamService.kt", l = {129}, m = "invokeSuspend")
    static final class C07931 extends SuspendLambda implements s31<g13<? super List<? extends SuperTeamMember>>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07931(o40<? super C07931> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTSuperTeamService fLTSuperTeamService, g13 g13Var, List list) {
            ALog.i(fLTSuperTeamService.getServiceName(), "observeSuperTeamMemberRemoveEvent: " + list);
            pn1.e(list, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(list);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTSuperTeamService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07931 c07931 = FLTSuperTeamService.this.new C07931(o40Var);
            c07931.L$0 = obj;
            return c07931;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super List<? extends SuperTeamMember>> g13Var, o40<? super k34> o40Var) {
            return ((C07931) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final l lVar = new l(FLTSuperTeamService.this, g13Var);
                Object service = NIMClient.getService(SuperTeamServiceObserver.class);
                final SuperTeamServiceObserver superTeamServiceObserver = (SuperTeamServiceObserver) service;
                superTeamServiceObserver.observeMemberRemove(lVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberRemoveEvent$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        superTeamServiceObserver.observeMemberRemove(lVar, false);
                    }
                };
                this.L$0 = service;
                this.label = 1;
                if (ProduceKt.a(g13Var, c31Var, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberRemoveEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberRemoveEvent$2", f = "FLTSuperTeamService.kt", l = {}, m = "invokeSuspend")
    static final class C07942 extends SuspendLambda implements s31<List<? extends SuperTeamMember>, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07942(o40<? super C07942> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07942 c07942 = FLTSuperTeamService.this.new C07942(o40Var);
            c07942.L$0 = obj;
            return c07942;
        }

        @Override // defpackage.s31
        public final Object invoke(List<? extends SuperTeamMember> list, o40<? super k34> o40Var) {
            return ((C07942) create(list, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            List list = (List) this.L$0;
            FLTSuperTeamService fLTSuperTeamService = FLTSuperTeamService.this;
            Pair[] pairArr = new Pair[1];
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
            }
            pairArr[0] = k14.a("teamMemberList", CollectionsKt___CollectionsKt.i0(arrayList));
            FLTService.notifyEvent$default(fLTSuperTeamService, "onSuperTeamMemberRemove", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberUpdateEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberUpdateEvent$1", f = "FLTSuperTeamService.kt", l = {104}, m = "invokeSuspend")
    static final class C07951 extends SuspendLambda implements s31<g13<? super List<? extends SuperTeamMember>>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07951(o40<? super C07951> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTSuperTeamService fLTSuperTeamService, g13 g13Var, List list) {
            ALog.i(fLTSuperTeamService.getServiceName(), "observeSuperTeamMemberUpdateEvent: " + list);
            pn1.e(list, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(list);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTSuperTeamService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07951 c07951 = FLTSuperTeamService.this.new C07951(o40Var);
            c07951.L$0 = obj;
            return c07951;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super List<? extends SuperTeamMember>> g13Var, o40<? super k34> o40Var) {
            return ((C07951) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final m mVar = new m(FLTSuperTeamService.this, g13Var);
                Object service = NIMClient.getService(SuperTeamServiceObserver.class);
                final SuperTeamServiceObserver superTeamServiceObserver = (SuperTeamServiceObserver) service;
                superTeamServiceObserver.observeMemberUpdate(mVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberUpdateEvent$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        superTeamServiceObserver.observeMemberUpdate(mVar, false);
                    }
                };
                this.L$0 = service;
                this.label = 1;
                if (ProduceKt.a(g13Var, c31Var, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberUpdateEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamMemberUpdateEvent$2", f = "FLTSuperTeamService.kt", l = {}, m = "invokeSuspend")
    static final class C07962 extends SuspendLambda implements s31<List<? extends SuperTeamMember>, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07962(o40<? super C07962> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07962 c07962 = FLTSuperTeamService.this.new C07962(o40Var);
            c07962.L$0 = obj;
            return c07962;
        }

        @Override // defpackage.s31
        public final Object invoke(List<? extends SuperTeamMember> list, o40<? super k34> o40Var) {
            return ((C07962) create(list, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            List list = (List) this.L$0;
            FLTSuperTeamService fLTSuperTeamService = FLTSuperTeamService.this;
            Pair[] pairArr = new Pair[1];
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
            }
            pairArr[0] = k14.a("teamMemberList", CollectionsKt___CollectionsKt.i0(arrayList));
            FLTService.notifyEvent$default(fLTSuperTeamService, "onSuperTeamMemberUpdate", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamRemoveEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamRemoveEvent$1", f = "FLTSuperTeamService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT}, m = "invokeSuspend")
    static final class C07971 extends SuspendLambda implements s31<g13<? super SuperTeam>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07971(o40<? super C07971> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTSuperTeamService fLTSuperTeamService, g13 g13Var, SuperTeam superTeam) {
            ALog.i(fLTSuperTeamService.getServiceName(), "observeSuperTeamMemberRemoveEvent: " + superTeam);
            pn1.e(superTeam, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(superTeam);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTSuperTeamService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07971 c07971 = FLTSuperTeamService.this.new C07971(o40Var);
            c07971.L$0 = obj;
            return c07971;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super SuperTeam> g13Var, o40<? super k34> o40Var) {
            return ((C07971) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final n nVar = new n(FLTSuperTeamService.this, g13Var);
                Object service = NIMClient.getService(SuperTeamServiceObserver.class);
                final SuperTeamServiceObserver superTeamServiceObserver = (SuperTeamServiceObserver) service;
                superTeamServiceObserver.observeTeamRemove(nVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamRemoveEvent$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        superTeamServiceObserver.observeTeamRemove(nVar, false);
                    }
                };
                this.L$0 = service;
                this.label = 1;
                if (ProduceKt.a(g13Var, c31Var, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamRemoveEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamRemoveEvent$2", f = "FLTSuperTeamService.kt", l = {}, m = "invokeSuspend")
    static final class C07982 extends SuspendLambda implements s31<SuperTeam, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07982(o40<? super C07982> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07982 c07982 = FLTSuperTeamService.this.new C07982(o40Var);
            c07982.L$0 = obj;
            return c07982;
        }

        @Override // defpackage.s31
        public final Object invoke(SuperTeam superTeam, o40<? super k34> o40Var) {
            return ((C07982) create(superTeam, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTService.notifyEvent$default(FLTSuperTeamService.this, "onSuperTeamRemove", b0.j(k14.a("team", ExtensionsKt.toMap((SuperTeam) this.L$0))), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamUpdateEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamUpdateEvent$1", f = "FLTSuperTeamService.kt", l = {154}, m = "invokeSuspend")
    static final class C07991 extends SuspendLambda implements s31<g13<? super List<? extends SuperTeam>>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07991(o40<? super C07991> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTSuperTeamService fLTSuperTeamService, g13 g13Var, List list) {
            ALog.i(fLTSuperTeamService.getServiceName(), "observeSuperTeamMemberRemoveEvent: " + list);
            pn1.e(list, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(list);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTSuperTeamService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07991 c07991 = FLTSuperTeamService.this.new C07991(o40Var);
            c07991.L$0 = obj;
            return c07991;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super List<? extends SuperTeam>> g13Var, o40<? super k34> o40Var) {
            return ((C07991) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final o oVar = new o(FLTSuperTeamService.this, g13Var);
                Object service = NIMClient.getService(SuperTeamServiceObserver.class);
                final SuperTeamServiceObserver superTeamServiceObserver = (SuperTeamServiceObserver) service;
                superTeamServiceObserver.observeTeamUpdate(oVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamUpdateEvent$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        superTeamServiceObserver.observeTeamUpdate(oVar, false);
                    }
                };
                this.L$0 = service;
                this.label = 1;
                if (ProduceKt.a(g13Var, c31Var, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamUpdateEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTSuperTeamService$observeSuperTeamUpdateEvent$2", f = "FLTSuperTeamService.kt", l = {}, m = "invokeSuspend")
    static final class C08002 extends SuspendLambda implements s31<List<? extends SuperTeam>, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C08002(o40<? super C08002> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C08002 c08002 = FLTSuperTeamService.this.new C08002(o40Var);
            c08002.L$0 = obj;
            return c08002;
        }

        @Override // defpackage.s31
        public final Object invoke(List<? extends SuperTeam> list, o40<? super k34> o40Var) {
            return ((C08002) create(list, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            List list = (List) this.L$0;
            FLTSuperTeamService fLTSuperTeamService = FLTSuperTeamService.this;
            Pair[] pairArr = new Pair[1];
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(ExtensionsKt.toMap((SuperTeam) it.next()));
            }
            pairArr[0] = k14.a("teamList", CollectionsKt___CollectionsKt.i0(arrayList));
            FLTService.notifyEvent$default(fLTSuperTeamService, "onSuperTeamUpdate", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTSuperTeamService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.tag = "SuperTeamService";
        this.superTeamService$delegate = kotlin.b.a(new c31<SuperTeamService>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$superTeamService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final SuperTeamService invoke() {
                return (SuperTeamService) NIMClient.getService(SuperTeamService.class);
            }
        });
        this.serviceName = "SuperTeamService";
        registerFlutterMethodCalls(k14.a("queryTeamList", new AnonymousClass1(this)), k14.a("queryTeamListById", new AnonymousClass2(this)), k14.a("queryTeam", new AnonymousClass3(this)), k14.a("searchTeam", new AnonymousClass4(this)), k14.a("applyJoinTeam", new AnonymousClass5(this)), k14.a("passApply", new AnonymousClass6(this)), k14.a("rejectApply", new AnonymousClass7(this)), k14.a("addMembers", new AnonymousClass8(this)), k14.a("acceptInvite", new AnonymousClass9(this)), k14.a("declineInvite", new AnonymousClass10(this)), k14.a("removeMembers", new AnonymousClass11(this)), k14.a("quitTeam", new AnonymousClass12(this)), k14.a("queryMemberList", new AnonymousClass13(this)), k14.a("queryTeamMember", new AnonymousClass14(this)), k14.a("queryMemberListByPage", new AnonymousClass15(this)), k14.a("updateMemberNick", new AnonymousClass16(this)), k14.a("updateMyTeamNick", new AnonymousClass17(this)), k14.a("updateMyMemberExtension", new AnonymousClass18(this)), k14.a("transferTeam", new AnonymousClass19(this)), k14.a("addManagers", new AnonymousClass20(this)), k14.a("removeManagers", new AnonymousClass21(this)), k14.a("muteTeamMember", new AnonymousClass22(this)), k14.a("muteAllTeamMember", new AnonymousClass23(this)), k14.a("queryMutedTeamMembers", new AnonymousClass24(this)), k14.a("updateTeamFields", new AnonymousClass25(this)), k14.a("muteTeam", new AnonymousClass26(this)), k14.a("searchTeamIdByName", new AnonymousClass27(this)), k14.a("searchTeamsByKeyword", new AnonymousClass28(this)));
        nimCore.onInitialized(new AnonymousClass29(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acceptInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("inviter");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().acceptInvite(str, str2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addManagers(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accountList");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().addManagers(str, list).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeamMember>, NimResult<List<? extends SuperTeamMember>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$addManagers$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeamMember>> invoke(List<? extends SuperTeamMember> list2) {
                return new NimResult<>(0, list2, null, new e31<List<? extends SuperTeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$addManagers$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeamMember> list3) {
                        List listI0;
                        if (list3 != null) {
                            List<? extends SuperTeamMember> list4 = list3;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list4, 10));
                            Iterator<T> it = list4.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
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
    public final Object addMembers(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accountList");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        Object obj3 = map.get("msg");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().addMembers(str, list, str2).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends String>, NimResult<List<? extends String>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$addMembers$2$1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ NimResult<List<? extends String>> invoke(List<? extends String> list2) {
                return invoke2((List<String>) list2);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final NimResult<List<String>> invoke2(List<String> list2) {
                return new NimResult<>(0, list2, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$addMembers$2$1.1
                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list3) {
                        return invoke2((List<String>) list3);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final Map<String, Object> invoke2(List<String> list3) {
                        return a0.f(k14.a("teamMemberList", list3 != null ? CollectionsKt___CollectionsKt.i0(list3) : null));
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
    public final Object applyJoinTeam(Map<String, ?> map, o40<? super NimResult<SuperTeam>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("postscript");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().applyJoinTeam(str, str2).setCallback(new NimResultContinuationCallback(muVar, new e31<SuperTeam, NimResult<SuperTeam>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$applyJoinTeam$2$1
            @Override // defpackage.e31
            public final NimResult<SuperTeam> invoke(SuperTeam superTeam) {
                return new NimResult<>(0, superTeam, null, new e31<SuperTeam, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$applyJoinTeam$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(SuperTeam superTeam2) {
                        pn1.f(superTeam2, "it");
                        return ExtensionsKt.toMap(superTeam2);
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
    public final Object declineInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("inviter");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get(MediationConstant.KEY_REASON);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().declineInvite(str, str2, str3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SuperTeamService getSuperTeamService() {
        Object value = this.superTeamService$delegate.getValue();
        pn1.e(value, "<get-superTeamService>(...)");
        return (SuperTeamService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object muteAllTeamMember(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get(MuteMemberAttachment.TAG_MUTE);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().muteAllTeamMember(str, zBooleanValue).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object muteTeam(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("notifyType");
        TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnumStringToTeamMessageNotifyTypeEnumMap = FLTConvertKt.stringToTeamMessageNotifyTypeEnumMap(obj2 instanceof String ? (String) obj2 : null);
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().muteTeam(str, teamMessageNotifyTypeEnumStringToTeamMessageNotifyTypeEnumMap).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object muteTeamMember(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accountList");
        ArrayList<String> arrayList = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
        Object obj3 = map.get(MuteMemberAttachment.TAG_MUTE);
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean z = false;
        if (arrayList != null && (!arrayList.isEmpty())) {
            z = true;
        }
        if (!z) {
            return new NimResult(414, null, LocalError.paramErrorTip, null, 10, null);
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().muteTeamMembers(str, arrayList, zBooleanValue).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeSuperTeamMemberRemoveEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07931(null)), new C07942(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeSuperTeamMemberUpdateEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07951(null)), new C07962(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeSuperTeamRemoveEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07971(null)), new C07982(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeSuperTeamUpdateEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07991(null)), new C08002(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object passApply(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().passApply(str, str2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryMemberList(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().queryMemberList(str).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeamMember>, NimResult<List<? extends SuperTeamMember>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryMemberList$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeamMember>> invoke(List<? extends SuperTeamMember> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends SuperTeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryMemberList$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeamMember> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends SuperTeamMember> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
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
    public final Object queryMemberListByPage(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object orDefault = map.getOrDefault("offset", new c31<Integer>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryMemberListByPage$offset$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Integer invoke() {
                return 0;
            }
        });
        pn1.d(orDefault, "null cannot be cast to non-null type kotlin.Number");
        int iIntValue = ((Number) orDefault).intValue();
        Object orDefault2 = map.getOrDefault("limit", new c31<Integer>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryMemberListByPage$limit$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Integer invoke() {
                return 0;
            }
        });
        pn1.d(orDefault2, "null cannot be cast to non-null type kotlin.Number");
        int iIntValue2 = ((Number) orDefault2).intValue();
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().queryMemberListByPage(str, iIntValue, iIntValue2).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeamMember>, NimResult<List<? extends SuperTeamMember>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryMemberListByPage$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeamMember>> invoke(List<? extends SuperTeamMember> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends SuperTeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryMemberListByPage$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeamMember> list2) {
                        pn1.f(list2, "it");
                        List<? extends SuperTeamMember> list3 = list2;
                        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
                        }
                        return a0.f(k14.a("teamMemberList", CollectionsKt___CollectionsKt.i0(arrayList)));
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
    public final Object queryMutedTeamMembers(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return new NimResult(-1, null, null, null, 12, null);
        }
        final List<SuperTeamMember> listQueryMutedTeamMembers = getSuperTeamService().queryMutedTeamMembers(str);
        return new NimResult(0, listQueryMutedTeamMembers, null, new e31<List<? extends SuperTeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService.queryMutedTeamMembers.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final Map<String, Object> invoke(List<? extends SuperTeamMember> list) {
                List listI0;
                List<SuperTeamMember> list2 = listQueryMutedTeamMembers;
                if (list2 != null) {
                    List<SuperTeamMember> list3 = list2;
                    ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                    for (SuperTeamMember superTeamMember : list3) {
                        pn1.e(superTeamMember, "msg");
                        arrayList.add(ExtensionsKt.toMap(superTeamMember));
                    }
                    listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                } else {
                    listI0 = null;
                }
                return a0.f(k14.a("teamMemberList", listI0));
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryTeam(Map<String, ?> map, o40<? super NimResult<SuperTeam>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().queryTeam(str).setCallback(new NimResultContinuationCallback(muVar, new e31<SuperTeam, NimResult<SuperTeam>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeam$2$1
            @Override // defpackage.e31
            public final NimResult<SuperTeam> invoke(SuperTeam superTeam) {
                return new NimResult<>(0, superTeam, null, new e31<SuperTeam, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeam$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(SuperTeam superTeam2) {
                        pn1.f(superTeam2, "it");
                        return ExtensionsKt.toMap(superTeam2);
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
    public final Object queryTeamList(Map<String, ?> map, o40<? super NimResult<List<SuperTeam>>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().queryTeamList().setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeam>, NimResult<List<? extends SuperTeam>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeamList$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeam>> invoke(List<? extends SuperTeam> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends SuperTeam>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeamList$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeam> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends SuperTeam> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeam) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamList", listI0));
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
    public final Object queryTeamListById(Map<String, ?> map, o40<? super NimResult<List<SuperTeam>>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get("teamIdList");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        getSuperTeamService().queryTeamListById((List) obj).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeam>, NimResult<List<? extends SuperTeam>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeamListById$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeam>> invoke(List<? extends SuperTeam> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends SuperTeam>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeamListById$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeam> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends SuperTeam> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeam) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamList", listI0));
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
    public final Object queryTeamMember(Map<String, ?> map, o40<? super NimResult<SuperTeamMember>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().queryTeamMember(str, str2).setCallback(new NimResultContinuationCallback(muVar, new e31<SuperTeamMember, NimResult<SuperTeamMember>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeamMember$2$1
            @Override // defpackage.e31
            public final NimResult<SuperTeamMember> invoke(SuperTeamMember superTeamMember) {
                return new NimResult<>(0, superTeamMember, null, new e31<SuperTeamMember, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$queryTeamMember$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(SuperTeamMember superTeamMember2) {
                        pn1.f(superTeamMember2, "it");
                        return ExtensionsKt.toMap(superTeamMember2);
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
    public final Object quitTeam(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().quitTeam(str).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object rejectApply(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get(MediationConstant.KEY_REASON);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().rejectApply(str, str2, str3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeManagers(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accountList");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().removeManagers(str, list).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeamMember>, NimResult<List<? extends SuperTeamMember>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$removeManagers$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeamMember>> invoke(List<? extends SuperTeamMember> list2) {
                return new NimResult<>(0, list2, null, new e31<List<? extends SuperTeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$removeManagers$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeamMember> list3) {
                        List listI0;
                        if (list3 != null) {
                            List<? extends SuperTeamMember> list4 = list3;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list4, 10));
                            Iterator<T> it = list4.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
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
    public final Object removeMembers(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("members");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().removeMembers(str, list).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object searchTeam(Map<String, ?> map, o40<? super NimResult<SuperTeam>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().searchTeam(str).setCallback(new NimResultContinuationCallback(muVar, new e31<SuperTeam, NimResult<SuperTeam>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$searchTeam$2$1
            @Override // defpackage.e31
            public final NimResult<SuperTeam> invoke(SuperTeam superTeam) {
                return new NimResult<>(0, superTeam, null, new e31<SuperTeam, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$searchTeam$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(SuperTeam superTeam2) {
                        pn1.f(superTeam2, "it");
                        return ExtensionsKt.toMap(superTeam2);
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
    public final Object searchTeamIdByName(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
        Object obj = map.get("name");
        String str = obj instanceof String ? (String) obj : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().searchTeamIdByName(str).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends String>, NimResult<List<? extends String>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$searchTeamIdByName$2$1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ NimResult<List<? extends String>> invoke(List<? extends String> list) {
                return invoke2((List<String>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final NimResult<List<String>> invoke2(List<String> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$searchTeamIdByName$2$1.1
                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list2) {
                        return invoke2((List<String>) list2);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final Map<String, Object> invoke2(List<String> list2) {
                        return a0.f(k14.a("teamNameList", list2 != null ? CollectionsKt___CollectionsKt.i0(list2) : null));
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
    public final Object searchTeamsByKeyword(Map<String, ?> map, o40<? super NimResult<List<SuperTeam>>> o40Var) {
        Object obj = map.get("keyword");
        String str = obj instanceof String ? (String) obj : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().searchTeamsByKeyword(str).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeam>, NimResult<List<? extends SuperTeam>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$searchTeamsByKeyword$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeam>> invoke(List<? extends SuperTeam> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends SuperTeam>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$searchTeamsByKeyword$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeam> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends SuperTeam> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeam) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamList", listI0));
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
    public final Object transferTeam(Map<String, ?> map, o40<? super NimResult<List<SuperTeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("quit");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().transferTeam(str, str2, zBooleanValue).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends SuperTeamMember>, NimResult<List<? extends SuperTeamMember>>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$transferTeam$2$1
            @Override // defpackage.e31
            public final NimResult<List<SuperTeamMember>> invoke(List<? extends SuperTeamMember> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends SuperTeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTSuperTeamService$transferTeam$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends SuperTeamMember> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends SuperTeamMember> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((SuperTeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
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
    public final Object updateMemberNick(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("nick");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().updateMemberNick(str, str2, str3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMyMemberExtension(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String string = null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("extension");
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        SuperTeamService superTeamService = getSuperTeamService();
        if (map2 != null) {
            try {
                string = new JSONObject(map2).toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        superTeamService.updateMyMemberExtension(str, string).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMyTeamNick(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("nick");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().updateMyTeamNick(str, str2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateTeam(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("field");
        TeamFieldEnum teamFieldEnumStringToTeamFieldEnumTypeMap = FLTConvertKt.stringToTeamFieldEnumTypeMap(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = map.get("value");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().updateTeam(str, teamFieldEnumStringToTeamFieldEnumTypeMap, (String) obj3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object updateTeamFields(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Map map2 = (Map) map.get(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                switch (str2.hashCode()) {
                    case -1033001133:
                        if (str2.equals("verifyType")) {
                            TeamFieldEnum teamFieldEnum = TeamFieldEnum.VerifyType;
                            pn1.d(value, "null cannot be cast to non-null type kotlin.Int");
                            linkedHashMap.put(teamFieldEnum, VerifyTypeEnum.typeOfValue(((Integer) value).intValue()));
                        } else {
                            continue;
                        }
                        break;
                    case -771066354:
                        if (str2.equals("teamExtensionUpdateMode")) {
                            TeamFieldEnum teamFieldEnum2 = TeamFieldEnum.TeamExtensionUpdateMode;
                            pn1.d(value, "null cannot be cast to non-null type kotlin.Int");
                            linkedHashMap.put(teamFieldEnum2, TeamExtensionUpdateModeEnum.typeOfValue(((Integer) value).intValue()));
                        } else {
                            continue;
                        }
                        break;
                    case -625614191:
                        if (str2.equals("maxMemberCount")) {
                            TeamFieldEnum teamFieldEnum3 = TeamFieldEnum.MaxMemberCount;
                            pn1.d(value, "null cannot be cast to non-null type kotlin.Int");
                            linkedHashMap.put(teamFieldEnum3, (Integer) value);
                        } else {
                            continue;
                        }
                        break;
                    case -612557761:
                        if (str2.equals("extension")) {
                        }
                        break;
                    case 3226745:
                        if (str2.equals(RemoteMessageConst.Notification.ICON)) {
                        }
                        break;
                    case 3373707:
                        if (str2.equals("name")) {
                        }
                        break;
                    case 156781895:
                        if (str2.equals("announcement")) {
                        }
                        break;
                    case 655091785:
                        if (str2.equals("teamUpdateMode")) {
                            TeamFieldEnum teamFieldEnum4 = TeamFieldEnum.TeamUpdateMode;
                            pn1.d(value, "null cannot be cast to non-null type kotlin.Int");
                            linkedHashMap.put(teamFieldEnum4, TeamUpdateModeEnum.typeOfValue(((Integer) value).intValue()));
                        } else {
                            continue;
                        }
                        break;
                    case 871991583:
                        if (str2.equals("introduce")) {
                        }
                        break;
                    case 1197879372:
                        if (str2.equals("inviteMode")) {
                            TeamFieldEnum teamFieldEnum5 = TeamFieldEnum.InviteMode;
                            pn1.d(value, "null cannot be cast to non-null type kotlin.Int");
                            linkedHashMap.put(teamFieldEnum5, TeamInviteModeEnum.typeOfValue(((Integer) value).intValue()));
                        } else {
                            continue;
                        }
                        break;
                    case 1853087983:
                        if (str2.equals("beInviteMode")) {
                            TeamFieldEnum teamFieldEnum6 = TeamFieldEnum.BeInviteMode;
                            pn1.d(value, "null cannot be cast to non-null type kotlin.Int");
                            linkedHashMap.put(teamFieldEnum6, TeamBeInviteModeEnum.typeOfValue(((Integer) value).intValue()));
                        } else {
                            continue;
                        }
                        break;
                }
                linkedHashMap.put(FLTConvertKt.stringToTeamFieldEnumTypeMap(str2), (String) value);
            }
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getSuperTeamService().updateTeamFields(str, linkedHashMap).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
