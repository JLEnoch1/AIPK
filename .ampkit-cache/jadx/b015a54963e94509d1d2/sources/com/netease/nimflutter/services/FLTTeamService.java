package com.netease.nimflutter.services;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.team.TeamService;
import com.netease.nimlib.sdk.team.TeamServiceObserver;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import com.netease.nimlib.sdk.team.model.CreateTeamResult;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamMember;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.bw;
import defpackage.c31;
import defpackage.e31;
import defpackage.g13;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.lu;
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
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.ProduceKt;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTTeamService extends FLTService {
    private final String serviceName;
    private final String tag;
    private final ut1 teamService$delegate;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<CreateTeamResult>>, Object> {
        AnonymousClass1(Object obj) {
            super(2, obj, FLTTeamService.class, "createTeam", "createTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<CreateTeamResult>> o40Var) {
            return ((FLTTeamService) this.receiver).createTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$10, reason: invalid class name */
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass10(Object obj) {
            super(2, obj, FLTTeamService.class, "acceptInvite", "acceptInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).acceptInvite(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$11, reason: invalid class name */
    /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass11(Object obj) {
            super(2, obj, FLTTeamService.class, "declineInvite", "declineInvite(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).declineInvite(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$12, reason: invalid class name */
    /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Map<String, ? extends String>>>, Object> {
        AnonymousClass12(Object obj) {
            super(2, obj, FLTTeamService.class, "getMemberInvitor", "getMemberInvitor(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<Map<String, ? extends String>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<Map<String, String>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<Map<String, String>>> o40Var) {
            return ((FLTTeamService) this.receiver).getMemberInvitor(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$13, reason: invalid class name */
    /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass13(Object obj) {
            super(2, obj, FLTTeamService.class, "removeMembers", "removeMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).removeMembers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$14, reason: invalid class name */
    /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass14(Object obj) {
            super(2, obj, FLTTeamService.class, "quitTeam", "quitTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).quitTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$15, reason: invalid class name */
    /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends TeamMember>>>, Object> {
        AnonymousClass15(Object obj) {
            super(2, obj, FLTTeamService.class, "queryMemberList", "queryMemberList(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends TeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<TeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
            return ((FLTTeamService) this.receiver).queryMemberList(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$16, reason: invalid class name */
    /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<TeamMember>>, Object> {
        AnonymousClass16(Object obj) {
            super(2, obj, FLTTeamService.class, "queryTeamMember", "queryTeamMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<TeamMember>> o40Var) {
            return ((FLTTeamService) this.receiver).queryTeamMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$17, reason: invalid class name */
    /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass17(Object obj) {
            super(2, obj, FLTTeamService.class, "updateMemberNick", "updateMemberNick(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).updateMemberNick(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$18, reason: invalid class name */
    /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends TeamMember>>>, Object> {
        AnonymousClass18(Object obj) {
            super(2, obj, FLTTeamService.class, "transferTeam", "transferTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends TeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<TeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
            return ((FLTTeamService) this.receiver).transferTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$19, reason: invalid class name */
    /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends TeamMember>>>, Object> {
        AnonymousClass19(Object obj) {
            super(2, obj, FLTTeamService.class, "addManagers", "addManagers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends TeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<TeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
            return ((FLTTeamService) this.receiver).addManagers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends Team>>>, Object> {
        AnonymousClass2(Object obj) {
            super(2, obj, FLTTeamService.class, "queryTeamList", "queryTeamList(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends Team>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<Team>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<Team>>> o40Var) {
            return ((FLTTeamService) this.receiver).queryTeamList(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$20, reason: invalid class name */
    /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends TeamMember>>>, Object> {
        AnonymousClass20(Object obj) {
            super(2, obj, FLTTeamService.class, "removeManagers", "removeManagers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends TeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<TeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
            return ((FLTTeamService) this.receiver).removeManagers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$21, reason: invalid class name */
    /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass21(Object obj) {
            super(2, obj, FLTTeamService.class, "muteTeamMember", "muteTeamMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).muteTeamMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$22, reason: invalid class name */
    /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass22(Object obj) {
            super(2, obj, FLTTeamService.class, "muteAllTeamMember", "muteAllTeamMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).muteAllTeamMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$23, reason: invalid class name */
    /* synthetic */ class AnonymousClass23 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends TeamMember>>>, Object> {
        AnonymousClass23(Object obj) {
            super(2, obj, FLTTeamService.class, "queryMutedTeamMembers", "queryMutedTeamMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends TeamMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<TeamMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
            return ((FLTTeamService) this.receiver).queryMutedTeamMembers(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$24, reason: invalid class name */
    /* synthetic */ class AnonymousClass24 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass24(Object obj) {
            super(2, obj, FLTTeamService.class, "updateTeam", "updateTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).updateTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$25, reason: invalid class name */
    /* synthetic */ class AnonymousClass25 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass25(Object obj) {
            super(2, obj, FLTTeamService.class, "updateTeamFields", "updateTeamFields(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).updateTeamFields(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$26, reason: invalid class name */
    /* synthetic */ class AnonymousClass26 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass26(Object obj) {
            super(2, obj, FLTTeamService.class, "muteTeam", "muteTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).muteTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$27, reason: invalid class name */
    /* synthetic */ class AnonymousClass27 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends String>>>, Object> {
        AnonymousClass27(Object obj) {
            super(2, obj, FLTTeamService.class, "searchTeamIdByName", "searchTeamIdByName(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends String>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<String>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
            return ((FLTTeamService) this.receiver).searchTeamIdByName(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$28, reason: invalid class name */
    /* synthetic */ class AnonymousClass28 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends Team>>>, Object> {
        AnonymousClass28(Object obj) {
            super(2, obj, FLTTeamService.class, "searchTeamsByKeyword", "searchTeamsByKeyword(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends Team>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<Team>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<Team>>> o40Var) {
            return ((FLTTeamService) this.receiver).searchTeamsByKeyword(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$29, reason: invalid class name */
    /* synthetic */ class AnonymousClass29 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass29(Object obj) {
            super(2, obj, FLTTeamService.class, "updateMyMemberExtension", "updateMyMemberExtension(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).updateMyMemberExtension(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Team>>, Object> {
        AnonymousClass3(Object obj) {
            super(2, obj, FLTTeamService.class, "queryTeam", "queryTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Team>> o40Var) {
            return ((FLTTeamService) this.receiver).queryTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$30, reason: invalid class name */
    /* synthetic */ class AnonymousClass30 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass30(Object obj) {
            super(2, obj, FLTTeamService.class, "updateMyTeamNick", "updateMyTeamNick(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).updateMyTeamNick(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$31, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTTeamService$31", f = "FLTTeamService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass31 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass31(o40<? super AnonymousClass31> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTTeamService.this.new AnonymousClass31(o40Var);
        }

        @Override // defpackage.e31
        public final Object invoke(o40<? super k34> o40Var) {
            return ((AnonymousClass31) create(o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTTeamService.this.observeTeamUpdateEvent();
            FLTTeamService.this.observeTeamRemoveEvent();
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Team>>, Object> {
        AnonymousClass4(Object obj) {
            super(2, obj, FLTTeamService.class, "searchTeam", "searchTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Team>> o40Var) {
            return ((FLTTeamService) this.receiver).searchTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$5, reason: invalid class name */
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass5(Object obj) {
            super(2, obj, FLTTeamService.class, "dismissTeam", "dismissTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).dismissTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$6, reason: invalid class name */
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Team>>, Object> {
        AnonymousClass6(Object obj) {
            super(2, obj, FLTTeamService.class, "applyJoinTeam", "applyJoinTeam(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Team>> o40Var) {
            return ((FLTTeamService) this.receiver).applyJoinTeam(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$7, reason: invalid class name */
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass7(Object obj) {
            super(2, obj, FLTTeamService.class, "passApply", "passApply(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).passApply(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$8, reason: invalid class name */
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass8(Object obj) {
            super(2, obj, FLTTeamService.class, "rejectApply", "rejectApply(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTTeamService) this.receiver).rejectApply(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$9, reason: invalid class name */
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends String>>>, Object> {
        AnonymousClass9(Object obj) {
            super(2, obj, FLTTeamService.class, "addMembersEx", "addMembersEx(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends String>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<String>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
            return ((FLTTeamService) this.receiver).addMembersEx(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$observeTeamRemoveEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTTeamService$observeTeamRemoveEvent$1", f = "FLTTeamService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME}, m = "invokeSuspend")
    static final class C08021 extends SuspendLambda implements s31<g13<? super Team>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C08021(o40<? super C08021> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTTeamService fLTTeamService, g13 g13Var, Team team) {
            ALog.i(fLTTeamService.getServiceName(), "observeTeamUpdate: " + team);
            pn1.e(team, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(team);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTTeamService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C08021 c08021 = FLTTeamService.this.new C08021(o40Var);
            c08021.L$0 = obj;
            return c08021;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super Team> g13Var, o40<? super k34> o40Var) {
            return ((C08021) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final p pVar = new p(FLTTeamService.this, g13Var);
                Object service = NIMClient.getService(TeamServiceObserver.class);
                final TeamServiceObserver teamServiceObserver = (TeamServiceObserver) service;
                teamServiceObserver.observeTeamRemove(pVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTTeamService$observeTeamRemoveEvent$1$1$1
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
                        teamServiceObserver.observeTeamRemove(pVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$observeTeamRemoveEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTTeamService$observeTeamRemoveEvent$2", f = "FLTTeamService.kt", l = {}, m = "invokeSuspend")
    static final class C08032 extends SuspendLambda implements s31<Team, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C08032(o40<? super C08032> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C08032 c08032 = FLTTeamService.this.new C08032(o40Var);
            c08032.L$0 = obj;
            return c08032;
        }

        @Override // defpackage.s31
        public final Object invoke(Team team, o40<? super k34> o40Var) {
            return ((C08032) create(team, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTService.notifyEvent$default(FLTTeamService.this, "onTeamListRemove", b0.j(k14.a("team", ExtensionsKt.toMap((Team) this.L$0))), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$observeTeamUpdateEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTTeamService$observeTeamUpdateEvent$1", f = "FLTTeamService.kt", l = {113}, m = "invokeSuspend")
    static final class C08041 extends SuspendLambda implements s31<g13<? super List<? extends Team>>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C08041(o40<? super C08041> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTTeamService fLTTeamService, g13 g13Var, List list) {
            ALog.i(fLTTeamService.getServiceName(), "observeTeamUpdate: " + list);
            pn1.e(list, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(list);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTTeamService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C08041 c08041 = FLTTeamService.this.new C08041(o40Var);
            c08041.L$0 = obj;
            return c08041;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super List<? extends Team>> g13Var, o40<? super k34> o40Var) {
            return ((C08041) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final q qVar = new q(FLTTeamService.this, g13Var);
                Object service = NIMClient.getService(TeamServiceObserver.class);
                final TeamServiceObserver teamServiceObserver = (TeamServiceObserver) service;
                teamServiceObserver.observeTeamUpdate(qVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTTeamService$observeTeamUpdateEvent$1$1$1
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
                        teamServiceObserver.observeTeamUpdate(qVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTTeamService$observeTeamUpdateEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTTeamService$observeTeamUpdateEvent$2", f = "FLTTeamService.kt", l = {}, m = "invokeSuspend")
    static final class C08052 extends SuspendLambda implements s31<List<? extends Team>, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C08052(o40<? super C08052> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C08052 c08052 = FLTTeamService.this.new C08052(o40Var);
            c08052.L$0 = obj;
            return c08052;
        }

        @Override // defpackage.s31
        public final Object invoke(List<? extends Team> list, o40<? super k34> o40Var) {
            return ((C08052) create(list, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            List list = (List) this.L$0;
            FLTTeamService fLTTeamService = FLTTeamService.this;
            Pair[] pairArr = new Pair[1];
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(ExtensionsKt.toMap((Team) it.next()));
            }
            pairArr[0] = k14.a("teamList", CollectionsKt___CollectionsKt.i0(arrayList));
            FLTService.notifyEvent$default(fLTTeamService, "onTeamListUpdate", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTTeamService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.tag = "FLTTeamService";
        this.teamService$delegate = kotlin.b.a(new c31<TeamService>() { // from class: com.netease.nimflutter.services.FLTTeamService$teamService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final TeamService invoke() {
                return (TeamService) NIMClient.getService(TeamService.class);
            }
        });
        this.serviceName = "TeamService";
        registerFlutterMethodCalls(k14.a("createTeam", new AnonymousClass1(this)), k14.a("queryTeamList", new AnonymousClass2(this)), k14.a("queryTeam", new AnonymousClass3(this)), k14.a("searchTeam", new AnonymousClass4(this)), k14.a("dismissTeam", new AnonymousClass5(this)), k14.a("applyJoinTeam", new AnonymousClass6(this)), k14.a("passApply", new AnonymousClass7(this)), k14.a("rejectApply", new AnonymousClass8(this)), k14.a("addMembersEx", new AnonymousClass9(this)), k14.a("acceptInvite", new AnonymousClass10(this)), k14.a("declineInvite", new AnonymousClass11(this)), k14.a("getMemberInvitor", new AnonymousClass12(this)), k14.a("removeMembers", new AnonymousClass13(this)), k14.a("quitTeam", new AnonymousClass14(this)), k14.a("queryMemberList", new AnonymousClass15(this)), k14.a("queryTeamMember", new AnonymousClass16(this)), k14.a("updateMemberNick", new AnonymousClass17(this)), k14.a("transferTeam", new AnonymousClass18(this)), k14.a("addManagers", new AnonymousClass19(this)), k14.a("removeManagers", new AnonymousClass20(this)), k14.a("muteTeamMember", new AnonymousClass21(this)), k14.a("muteAllTeamMember", new AnonymousClass22(this)), k14.a("queryMutedTeamMembers", new AnonymousClass23(this)), k14.a("updateTeam", new AnonymousClass24(this)), k14.a("updateTeamFields", new AnonymousClass25(this)), k14.a("muteTeam", new AnonymousClass26(this)), k14.a("searchTeamIdByName", new AnonymousClass27(this)), k14.a("searchTeamsByKeyword", new AnonymousClass28(this)), k14.a("updateMyMemberExtension", new AnonymousClass29(this)), k14.a("updateMyTeamNick", new AnonymousClass30(this)));
        nimCore.onInitialized(new AnonymousClass31(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acceptInvite(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("inviter");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().acceptInvite(str, str2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object addManagers(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accounts");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        List<String> list2 = list;
        if ((list2 == null || list2.isEmpty()) || TextUtils.isEmpty(str)) {
            return new NimResult(414, null, "parameter is error", null, 10, null);
        }
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().addManagers(str, list).setCallback(new RequestCallback<List<? extends TeamMember>>() { // from class: com.netease.nimflutter.services.FLTTeamService$addManagers$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends TeamMember> list3) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list3 == null) {
                    list3 = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list3, null, new e31<List<? extends TeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$addManagers$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends TeamMember> list4) {
                        List listI0;
                        if (list4 != null) {
                            List<? extends TeamMember> list5 = list4;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list5, 10));
                            Iterator<T> it = list5.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((TeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object addMembersEx(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accounts");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        Object obj3 = map.get("msg");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("customInfo");
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().addMembersEx(str, list, str2, str3).setCallback(new RequestCallback<List<? extends String>>() { // from class: com.netease.nimflutter.services.FLTTeamService$addMembersEx$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> list2) {
                onSuccess2((List<String>) list2);
            }

            /* JADX INFO: renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(List<String> list2) {
                lu<NimResult<List<String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list2 == null) {
                    list2 = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list2, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$addMembersEx$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list3) {
                        return invoke2((List<String>) list3);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final Map<String, Object> invoke2(List<String> list3) {
                        return a0.f(k14.a("teamMemberExList", list3 != null ? CollectionsKt___CollectionsKt.i0(list3) : null));
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object applyJoinTeam(Map<String, ?> map, o40<? super NimResult<Team>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("postscript");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().applyJoinTeam(str, str2).setCallback(new NimResultContinuationCallback(muVar, new e31<Team, NimResult<Team>>() { // from class: com.netease.nimflutter.services.FLTTeamService$applyJoinTeam$2$1
            @Override // defpackage.e31
            public final NimResult<Team> invoke(Team team) {
                return new NimResult<>(0, team, null, new e31<Team, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$applyJoinTeam$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(Team team2) {
                        pn1.f(team2, "it");
                        return ExtensionsKt.toMap(team2);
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
    public final Object createTeam(Map<String, ?> map, o40<? super NimResult<CreateTeamResult>> o40Var) {
        String str;
        Object obj = map.get("createTeamOptions");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TeamTypeEnum teamTypeEnumStringToTeamTypeEnumMap = TeamTypeEnum.Normal;
        if (map2 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            str = null;
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                Object key = entry2.getKey();
                if (pn1.a(key, "extensionUpdateMode")) {
                    TeamFieldEnum teamFieldEnum = TeamFieldEnum.TeamExtensionUpdateMode;
                    Object value = entry2.getValue();
                    pn1.d(value, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnum, FLTConvertKt.stringToTeamExtensionUpdateModeEnumMap((String) value));
                } else if (pn1.a(key, "maxMemberCount")) {
                    TeamFieldEnum teamFieldEnum2 = TeamFieldEnum.MaxMemberCount;
                    Object value2 = entry2.getValue();
                    pn1.d(value2, "null cannot be cast to non-null type kotlin.Int");
                    linkedHashMap.put(teamFieldEnum2, (Integer) value2);
                } else if (pn1.a(key, "verifyType")) {
                    TeamFieldEnum teamFieldEnum3 = TeamFieldEnum.VerifyType;
                    Object value3 = entry2.getValue();
                    pn1.d(value3, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnum3, FLTConvertKt.stringToVerifyTypeEnumMap((String) value3));
                } else if (pn1.a(key, "inviteMode")) {
                    TeamFieldEnum teamFieldEnum4 = TeamFieldEnum.InviteMode;
                    Object value4 = entry2.getValue();
                    pn1.d(value4, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnum4, FLTConvertKt.stringToTeamInviteModeEnumMap((String) value4));
                } else if (pn1.a(key, "beInviteMode")) {
                    TeamFieldEnum teamFieldEnum5 = TeamFieldEnum.BeInviteMode;
                    Object value5 = entry2.getValue();
                    pn1.d(value5, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnum5, FLTConvertKt.stringToTeamBeInviteModeEnumMap((String) value5));
                } else if (pn1.a(key, "updateInfoMode")) {
                    TeamFieldEnum teamFieldEnum6 = TeamFieldEnum.TeamUpdateMode;
                    Object value6 = entry2.getValue();
                    pn1.d(value6, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnum6, FLTConvertKt.stringToTeamUpdateModeEnumMap((String) value6));
                } else if (pn1.a(key, "avatarUrl")) {
                    TeamFieldEnum teamFieldEnum7 = TeamFieldEnum.ICON;
                    Object value7 = entry2.getValue();
                    pn1.d(value7, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnum7, (String) value7);
                } else if (pn1.a(key, "name") ? true : pn1.a(key, "introduce") ? true : pn1.a(key, "announcement") ? true : pn1.a(key, "extension")) {
                    Object key2 = entry2.getKey();
                    pn1.d(key2, "null cannot be cast to non-null type kotlin.String");
                    TeamFieldEnum teamFieldEnumStringToTeamFieldEnumTypeMap = FLTConvertKt.stringToTeamFieldEnumTypeMap((String) key2);
                    Object value8 = entry2.getValue();
                    pn1.d(value8, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(teamFieldEnumStringToTeamFieldEnumTypeMap, (String) value8);
                } else if (pn1.a(key, "teamType")) {
                    Object value9 = entry2.getValue();
                    pn1.d(value9, "null cannot be cast to non-null type kotlin.String");
                    teamTypeEnumStringToTeamTypeEnumMap = FLTConvertKt.stringToTeamTypeEnumMap((String) value9);
                } else if (pn1.a(key, "postscript")) {
                    Object value10 = entry2.getValue();
                    pn1.d(value10, "null cannot be cast to non-null type kotlin.String");
                    str = (String) value10;
                } else {
                    ALog.i(getServiceName(), "createTeam fields not found key: " + entry2.getKey());
                }
            }
        } else {
            str = null;
        }
        Object obj2 = map.get("members");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        TeamService teamService = getTeamService();
        ALog.i(getServiceName(), "createTeam fields newFields: " + linkedHashMap + ' ');
        teamService.createTeam(linkedHashMap, teamTypeEnumStringToTeamTypeEnumMap, str, list).setCallback(new RequestCallback<CreateTeamResult>() { // from class: com.netease.nimflutter.services.FLTTeamService$createTeam$4$1$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<CreateTeamResult>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<CreateTeamResult>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(CreateTeamResult createTeamResult) {
                lu<NimResult<CreateTeamResult>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, createTeamResult, null, new e31<CreateTeamResult, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$createTeam$4$1$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(CreateTeamResult createTeamResult2) {
                        pn1.f(createTeamResult2, "it");
                        return ExtensionsKt.toMap(createTeamResult2);
                    }
                }, 4, null)));
            }
        });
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
        getTeamService().declineInvite(str, str2, str3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dismissTeam(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(str)) {
            return new NimResult(414, null, "parameter is error", null, 10, null);
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().dismissTeam(str).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object getMemberInvitor(Map<String, ?> map, o40<? super NimResult<Map<String, String>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("accids");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().getMemberInvitor(str, list).setCallback(new RequestCallback<Map<String, ? extends String>>() { // from class: com.netease.nimflutter.services.FLTTeamService$getMemberInvitor$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<Map<String, String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<Map<String, String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public /* bridge */ /* synthetic */ void onSuccess(Map<String, ? extends String> map2) {
                onSuccess2((Map<String, String>) map2);
            }

            /* JADX INFO: renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(Map<String, String> map2) {
                pn1.f(map2, RemoteMessageConst.MessageBody.PARAM);
                lu<NimResult<Map<String, String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, map2, null, null, 12, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TeamService getTeamService() {
        Object value = this.teamService$delegate.getValue();
        pn1.e(value, "<get-teamService>(...)");
        return (TeamService) value;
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
        getTeamService().muteAllTeamMember(str, zBooleanValue).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum = pn1.a(str2, "manager") ? TeamMessageNotifyTypeEnum.Manager : pn1.a(str2, MuteMemberAttachment.TAG_MUTE) ? TeamMessageNotifyTypeEnum.Mute : TeamMessageNotifyTypeEnum.All;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().muteTeam(str, teamMessageNotifyTypeEnum).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get(MuteMemberAttachment.TAG_MUTE);
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().muteTeamMember(str, str2, zBooleanValue).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeTeamRemoveEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C08021(null)), new C08032(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeTeamUpdateEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C08041(null)), new C08052(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object passApply(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().passApply(str, str2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object queryMemberList(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() <= 0) {
            return new NimResult(414, null, "parameter is error", null, 10, null);
        }
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().queryMemberList(str).setCallback(new RequestCallback<List<? extends TeamMember>>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryMemberList$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends TeamMember> list) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list == null) {
                    list = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list, null, new e31<List<? extends TeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryMemberList$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends TeamMember> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends TeamMember> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((TeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryMutedTeamMembers(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        return TextUtils.isEmpty(str) ? new NimResult(414, null, "parameter is error", null, 8, null) : new NimResult(0, getTeamService().queryMutedTeamMembers(str), null, new e31<List<? extends TeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService.queryMutedTeamMembers.2
            @Override // defpackage.e31
            public final Map<String, Object> invoke(List<? extends TeamMember> list) {
                List listI0;
                if (list != null) {
                    List<? extends TeamMember> list2 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(ExtensionsKt.toMap((TeamMember) it.next()));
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
    public final Object queryTeam(Map<String, ?> map, o40<? super NimResult<Team>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().queryTeam(str).setCallback(new RequestCallback<Team>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryTeam$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<Team>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<Team>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Team team) {
                pn1.f(team, RemoteMessageConst.MessageBody.PARAM);
                lu<NimResult<Team>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, team, null, new e31<Team, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryTeam$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(Team team2) {
                        pn1.f(team2, "it");
                        return ExtensionsKt.toMap(team2);
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object queryTeamList(Map<String, ?> map, o40<? super NimResult<List<Team>>> o40Var) {
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().queryTeamList().setCallback(new RequestCallback<List<? extends Team>>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryTeamList$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<? extends Team>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<? extends Team>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends Team> list) {
                lu<NimResult<List<? extends Team>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list == null) {
                    list = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list, null, new e31<List<? extends Team>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryTeamList$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends Team> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends Team> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((Team) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamList", listI0));
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryTeamMember(Map<String, ?> map, o40<? super NimResult<TeamMember>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().queryTeamMember(str, str2).setCallback(new RequestCallback<TeamMember>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryTeamMember$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<TeamMember>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<TeamMember>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(TeamMember teamMember) {
                lu<NimResult<TeamMember>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, teamMember, null, new e31<TeamMember, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$queryTeamMember$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(TeamMember teamMember2) {
                        pn1.f(teamMember2, "it");
                        return ExtensionsKt.toMap(teamMember2);
                    }
                }, 4, null)));
            }
        });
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
        getTeamService().quitTeam(str).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
        getTeamService().rejectApply(str, str2, str3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object removeManagers(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("managers");
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        List<String> list2 = list;
        if ((list2 == null || list2.isEmpty()) || TextUtils.isEmpty(str)) {
            return new NimResult(414, null, "parameter is error", null, 10, null);
        }
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().removeManagers(str, list).setCallback(new RequestCallback<List<? extends TeamMember>>() { // from class: com.netease.nimflutter.services.FLTTeamService$removeManagers$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends TeamMember> list3) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list3 == null) {
                    list3 = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list3, null, new e31<List<? extends TeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$removeManagers$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends TeamMember> list4) {
                        List listI0;
                        if (list4 != null) {
                            List<? extends TeamMember> list5 = list4;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list5, 10));
                            Iterator<T> it = list5.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((TeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
                    }
                }, 4, null)));
            }
        });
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
        List<String> list2 = list;
        if ((list2 == null || list2.isEmpty()) || TextUtils.isEmpty(str)) {
            return new NimResult(414, null, "parameter is error", null, 10, null);
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().removeMembers(str, list).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object searchTeam(Map<String, ?> map, o40<? super NimResult<Team>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().searchTeam(str).setCallback(new RequestCallback<Team>() { // from class: com.netease.nimflutter.services.FLTTeamService$searchTeam$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<Team>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<Team>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Team team) {
                pn1.f(team, RemoteMessageConst.MessageBody.PARAM);
                lu<NimResult<Team>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, team, null, new e31<Team, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$searchTeam$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(Team team2) {
                        pn1.f(team2, "it");
                        return ExtensionsKt.toMap(team2);
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object searchTeamIdByName(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
        Object obj = map.get("name");
        String str = obj instanceof String ? (String) obj : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().searchTeamIdByName(str).setCallback(new RequestCallback<List<? extends String>>() { // from class: com.netease.nimflutter.services.FLTTeamService$searchTeamIdByName$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> list) {
                onSuccess2((List<String>) list);
            }

            /* JADX INFO: renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(List<String> list) {
                lu<NimResult<List<String>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list == null) {
                    list = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$searchTeamIdByName$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list2) {
                        return invoke2((List<String>) list2);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final Map<String, Object> invoke2(List<String> list2) {
                        return a0.f(k14.a("teamNameList", list2 != null ? CollectionsKt___CollectionsKt.i0(list2) : null));
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object searchTeamsByKeyword(Map<String, ?> map, o40<? super NimResult<List<Team>>> o40Var) {
        Object obj = map.get("keyword");
        String str = obj instanceof String ? (String) obj : null;
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().searchTeamsByKeyword(str).setCallback(new RequestCallback<List<? extends Team>>() { // from class: com.netease.nimflutter.services.FLTTeamService$searchTeamsByKeyword$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<? extends Team>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<? extends Team>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends Team> list) {
                lu<NimResult<List<? extends Team>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list == null) {
                    list = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list, null, new e31<List<? extends Team>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$searchTeamsByKeyword$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends Team> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends Team> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((Team) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamList", listI0));
                    }
                }, 4, null)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object transferTeam(Map<String, ?> map, o40<? super NimResult<List<TeamMember>>> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("account");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("quit");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().transferTeam(str, str2, zBooleanValue).setCallback(new RequestCallback<List<? extends TeamMember>>() { // from class: com.netease.nimflutter.services.FLTTeamService$transferTeam$2$1
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(List<? extends TeamMember> list) {
                lu<NimResult<List<? extends TeamMember>>> luVar = muVar;
                Result.a aVar = Result.Companion;
                if (list == null) {
                    list = kotlin.collections.o.j();
                }
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, list, null, new e31<List<? extends TeamMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTTeamService$transferTeam$2$1$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends TeamMember> list2) {
                        List listI0;
                        if (list2 != null) {
                            List<? extends TeamMember> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(ExtensionsKt.toMap((TeamMember) it.next()));
                            }
                            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
                        } else {
                            listI0 = null;
                        }
                        return a0.f(k14.a("teamMemberList", listI0));
                    }
                }, 4, null)));
            }
        });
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
        getTeamService().updateMemberNick(str, str2, str3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMyMemberExtension(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("teamId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("extension");
        Map<String, Object> map2 = obj2 instanceof Map ? (Map) obj2 : null;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().updateMyMemberExtension(str, map2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
        getTeamService().updateMyTeamNick(str, str2).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
        getTeamService().updateTeam(str, teamFieldEnumStringToTeamFieldEnumTypeMap, (String) obj3).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
        if ((map2 == null || map2.isEmpty()) || TextUtils.isEmpty(str) || linkedHashMap.isEmpty()) {
            return new NimResult(414, null, "parameter is error", null, 8, null);
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        getTeamService().updateTeamFields(str, linkedHashMap).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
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
