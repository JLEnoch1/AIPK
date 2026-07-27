package com.netease.nimflutter.services;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.idl.face.platform.utils.FileUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.litepal_n.parser.LitePalParser;
import com.netease.nimflutter.EnumTypeMappingRegistry;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.LocalError;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimflutter.NimResultContinuationCallback;
import com.netease.nimflutter.NimResultContinuationCallbackOfNothing;
import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.chatroom.ChatRoomMessageBuilder;
import com.netease.nimlib.sdk.chatroom.ChatRoomService;
import com.netease.nimlib.sdk.chatroom.ChatRoomServiceObserver;
import com.netease.nimlib.sdk.chatroom.constant.MemberQueryType;
import com.netease.nimlib.sdk.chatroom.constant.MemberType;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomIndependentCallback;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomKickOutEvent;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMember;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMemberUpdate;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomStatusChangeData;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomUpdateInfo;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomResultData;
import com.netease.nimlib.sdk.chatroom.model.MemberOption;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.AttachmentProgress;
import com.netease.nimlib.sdk.util.Entry;
import com.netease.yunxin.kit.alog.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import com.umeng.analytics.AnalyticsConfig;
import defpackage.bw;
import defpackage.c31;
import defpackage.e31;
import defpackage.g13;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.kq;
import defpackage.lu;
import defpackage.ly0;
import defpackage.m90;
import defpackage.mu;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s31;
import defpackage.t43;
import defpackage.ut1;
import defpackage.ws1;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.channels.ProduceKt;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTChatroomService extends FLTService {
    static final /* synthetic */ ws1<Object>[] $$delegatedProperties = {t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#0>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "filePath", "<v#1>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "displayName", "<v#2>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "duration", "<v#3>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "text", "<v#4>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "content", "<v#5>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "target", "<v#6>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "params", "<v#7>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#8>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, AnalyticsConfig.RTD_START_TIME, "<v#9>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "limit", "<v#10>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#11>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "needNotify", "<v#12>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST, "<v#13>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#14>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "queryType", "<v#15>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "limit", "<v#16>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "lastMemberAccount", "<v#17>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#18>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "accountList", "<v#19>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#20>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST, "<v#21>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "needNotify", "<v#22>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "notifyExtension", "<v#23>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#24>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "account", "<v#25>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "notifyExtension", "<v#26>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "needNotify", "<v#27>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "duration", "<v#28>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "options", "<v#29>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "isAdd", "<v#30>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "options", "<v#31>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#32>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "account", "<v#33>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "notifyExtension", "<v#34>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#35>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "entryList", "<v#36>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "needNotify", "<v#37>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "notifyExtension", "<v#38>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#39>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "key", "<v#40>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "roomId", "<v#41>", 0)), t43.g(new PropertyReference0Impl(FLTChatroomService.class, "entry", "<v#42>", 0))};
    private final ut1 chatroomService$delegate;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<EnterChatRoomResultData>>, Object> {
        AnonymousClass1(Object obj) {
            super(2, obj, FLTChatroomService.class, "enterChatroom", "enterChatroom(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<EnterChatRoomResultData>> o40Var) {
            return ((FLTChatroomService) this.receiver).enterChatroom(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$10, reason: invalid class name */
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends ChatRoomMember>>>, Object> {
        AnonymousClass10(Object obj) {
            super(2, obj, FLTChatroomService.class, "fetchChatroomMembersByAccount", "fetchChatroomMembersByAccount(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends ChatRoomMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<ChatRoomMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<ChatRoomMember>>> o40Var) {
            return ((FLTChatroomService) this.receiver).fetchChatroomMembersByAccount(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$11, reason: invalid class name */
    /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass11(Object obj) {
            super(2, obj, FLTChatroomService.class, "updateChatroomMyMemberInfo", "updateChatroomMyMemberInfo(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).updateChatroomMyMemberInfo(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$12, reason: invalid class name */
    /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass12(Object obj) {
            super(2, obj, FLTChatroomService.class, "kickChatroomMember", "kickChatroomMember(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).kickChatroomMember(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$13, reason: invalid class name */
    /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomMember>>, Object> {
        AnonymousClass13(Object obj) {
            super(2, obj, FLTChatroomService.class, "markChatroomMemberBeManager", "markChatroomMemberBeManager(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
            return ((FLTChatroomService) this.receiver).markChatroomMemberBeManager(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$14, reason: invalid class name */
    /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomMember>>, Object> {
        AnonymousClass14(Object obj) {
            super(2, obj, FLTChatroomService.class, "markChatroomMemberBeNormal", "markChatroomMemberBeNormal(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
            return ((FLTChatroomService) this.receiver).markChatroomMemberBeNormal(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$15, reason: invalid class name */
    /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomMember>>, Object> {
        AnonymousClass15(Object obj) {
            super(2, obj, FLTChatroomService.class, "markChatroomMemberInBlackList", "markChatroomMemberInBlackList(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
            return ((FLTChatroomService) this.receiver).markChatroomMemberInBlackList(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$16, reason: invalid class name */
    /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomMember>>, Object> {
        AnonymousClass16(Object obj) {
            super(2, obj, FLTChatroomService.class, "markChatroomMemberMuted", "markChatroomMemberMuted(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
            return ((FLTChatroomService) this.receiver).markChatroomMemberMuted(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$17, reason: invalid class name */
    /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass17(Object obj) {
            super(2, obj, FLTChatroomService.class, "markChatroomMemberTempMuted", "markChatroomMemberTempMuted(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).markChatroomMemberTempMuted(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$18, reason: invalid class name */
    /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends Entry<String, String>>>>, Object> {
        AnonymousClass18(Object obj) {
            super(2, obj, FLTChatroomService.class, "fetchChatroomQueue", "fetchChatroomQueue(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends Entry<String, String>>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<Entry<String, String>>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<Entry<String, String>>>> o40Var) {
            return ((FLTChatroomService) this.receiver).fetchChatroomQueue(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$19, reason: invalid class name */
    /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass19(Object obj) {
            super(2, obj, FLTChatroomService.class, "clearChatroomQueue", "clearChatroomQueue(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).clearChatroomQueue(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass2(Object obj) {
            super(2, obj, FLTChatroomService.class, "exitChatroom", "exitChatroom(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).exitChatroom(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$20, reason: invalid class name */
    /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends String>>>, Object> {
        AnonymousClass20(Object obj) {
            super(2, obj, FLTChatroomService.class, "batchUpdateChatroomQueue", "batchUpdateChatroomQueue(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends String>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<String>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
            return ((FLTChatroomService) this.receiver).batchUpdateChatroomQueue(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$21, reason: invalid class name */
    /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Entry<String, String>>>, Object> {
        AnonymousClass21(Object obj) {
            super(2, obj, FLTChatroomService.class, "pollChatroomQueueEntry", "pollChatroomQueueEntry(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Entry<String, String>>> o40Var) {
            return ((FLTChatroomService) this.receiver).pollChatroomQueueEntry(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$22, reason: invalid class name */
    /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass22(Object obj) {
            super(2, obj, FLTChatroomService.class, "updateChatroomQueueEntry", "updateChatroomQueueEntry(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).updateChatroomQueueEntry(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$23, reason: invalid class name */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$23", f = "FLTChatroomService.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass23 extends SuspendLambda implements e31<o40<? super k34>, Object> {
        int label;

        AnonymousClass23(o40<? super AnonymousClass23> o40Var) {
            super(1, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(o40<?> o40Var) {
            return FLTChatroomService.this.new AnonymousClass23(o40Var);
        }

        @Override // defpackage.e31
        public final Object invoke(o40<? super k34> o40Var) {
            return ((AnonymousClass23) create(o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTChatroomService.this.observeOnlineStatusEvent();
            FLTChatroomService.this.observeKickOutEvent();
            FLTChatroomService.this.observeChatroomMessage();
            FLTChatroomService.this.observeChatroomMessageStatus();
            FLTChatroomService.this.observeChatroomMessageAttachmentProgress();
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomMessage>>, Object> {
        AnonymousClass3(Object obj) {
            super(2, obj, FLTChatroomService.class, "createMessage", "createMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomMessage>> o40Var) {
            return ((FLTChatroomService) this.receiver).createMessage(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomMessage>>, Object> {
        AnonymousClass4(Object obj) {
            super(2, obj, FLTChatroomService.class, "sendMessage", "sendMessage(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomMessage>> o40Var) {
            return ((FLTChatroomService) this.receiver).sendMessage(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$5, reason: invalid class name */
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass5(Object obj) {
            super(2, obj, FLTChatroomService.class, "downloadAttachment", "downloadAttachment(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).downloadAttachment(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$6, reason: invalid class name */
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends ChatRoomMessage>>>, Object> {
        AnonymousClass6(Object obj) {
            super(2, obj, FLTChatroomService.class, "fetchMessageHistory", "fetchMessageHistory(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends ChatRoomMessage>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<ChatRoomMessage>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<ChatRoomMessage>>> o40Var) {
            return ((FLTChatroomService) this.receiver).fetchMessageHistory(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$7, reason: invalid class name */
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<ChatRoomInfo>>, Object> {
        AnonymousClass7(Object obj) {
            super(2, obj, FLTChatroomService.class, "fetchChatroomInfo", "fetchChatroomInfo(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<ChatRoomInfo>> o40Var) {
            return ((FLTChatroomService) this.receiver).fetchChatroomInfo(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$8, reason: invalid class name */
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass8(Object obj) {
            super(2, obj, FLTChatroomService.class, "updateChatroomInfo", "updateChatroomInfo(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTChatroomService) this.receiver).updateChatroomInfo(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$9, reason: invalid class name */
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<List<? extends ChatRoomMember>>>, Object> {
        AnonymousClass9(Object obj) {
            super(2, obj, FLTChatroomService.class, "fetchChatroomMembers", "fetchChatroomMembers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ?> map, o40<? super NimResult<List<? extends ChatRoomMember>>> o40Var) {
            return invoke2(map, (o40<? super NimResult<List<ChatRoomMember>>>) o40Var);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, ?> map, o40<? super NimResult<List<ChatRoomMember>>> o40Var) {
            return ((FLTChatroomService) this.receiver).fetchChatroomMembers(map, o40Var);
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MsgTypeEnum.values().length];
            try {
                iArr[MsgTypeEnum.text.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MsgTypeEnum.image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MsgTypeEnum.audio.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MsgTypeEnum.video.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MsgTypeEnum.file.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MsgTypeEnum.location.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MsgTypeEnum.tip.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MsgTypeEnum.robot.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MsgTypeEnum.custom.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MemberType.values().length];
            try {
                iArr2[MemberType.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[MemberType.GUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[MemberType.ANONYMOUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessage$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessage$1", f = "FLTChatroomService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND}, m = "invokeSuspend")
    static final class C07731 extends SuspendLambda implements s31<g13<? super List<? extends ChatRoomMessage>>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07731(o40<? super C07731> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTChatroomService fLTChatroomService, g13 g13Var, List list) {
            String serviceName = fLTChatroomService.getServiceName();
            StringBuilder sb = new StringBuilder();
            sb.append("onChatroomMessages: ");
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            ALog.i(serviceName, sb.toString());
            pn1.e(list, "messages");
            Object objF = g13Var.f(list);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName2 = fLTChatroomService.getServiceName();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("send message list fail: ");
                sb2.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName2, sb2.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07731 c07731 = FLTChatroomService.this.new C07731(o40Var);
            c07731.L$0 = obj;
            return c07731;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super List<? extends ChatRoomMessage>> g13Var, o40<? super k34> o40Var) {
            return ((C07731) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final b bVar = new b(FLTChatroomService.this, g13Var);
                Object service = NIMClient.getService(ChatRoomServiceObserver.class);
                final ChatRoomServiceObserver chatRoomServiceObserver = (ChatRoomServiceObserver) service;
                chatRoomServiceObserver.observeReceiveMessage(bVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessage$1$1$1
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
                        chatRoomServiceObserver.observeReceiveMessage(bVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessage$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessage$2", f = "FLTChatroomService.kt", l = {}, m = "invokeSuspend")
    static final class C07742 extends SuspendLambda implements s31<List<? extends ChatRoomMessage>, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07742(o40<? super C07742> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07742 c07742 = FLTChatroomService.this.new C07742(o40Var);
            c07742.L$0 = obj;
            return c07742;
        }

        @Override // defpackage.s31
        public final Object invoke(List<? extends ChatRoomMessage> list, o40<? super k34> o40Var) {
            return ((C07742) create(list, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            List list = (List) this.L$0;
            FLTChatroomService fLTChatroomService = FLTChatroomService.this;
            Pair[] pairArr = new Pair[1];
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(ExtensionsKt.toMap((ChatRoomMessage) it.next()));
            }
            pairArr[0] = k14.a("messageList", CollectionsKt___CollectionsKt.i0(arrayList));
            HashMap mapJ = b0.j(pairArr);
            final FLTChatroomService fLTChatroomService2 = FLTChatroomService.this;
            fLTChatroomService.notifyEvent("onMessageReceived", mapJ, new MethodChannel.Result() { // from class: com.netease.nimflutter.services.FLTChatroomService.observeChatroomMessage.2.2
                @Override // io.flutter.plugin.common.MethodChannel.Result
                public void error(String str, String str2, Object obj2) {
                    pn1.f(str, "errorCode");
                    ALog.e(fLTChatroomService2.getServiceName(), "onMessageReceived invoke error code = " + str + " errorMessage = " + str2 + " errorDetails = " + obj2);
                }

                @Override // io.flutter.plugin.common.MethodChannel.Result
                public void notImplemented() {
                    ALog.e(fLTChatroomService2.getServiceName(), "onMessageReceived invoke notImplemented");
                }

                @Override // io.flutter.plugin.common.MethodChannel.Result
                public void success(Object obj2) {
                }
            });
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageAttachmentProgress$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageAttachmentProgress$1", f = "FLTChatroomService.kt", l = {474}, m = "invokeSuspend")
    static final class C07751 extends SuspendLambda implements s31<g13<? super AttachmentProgress>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07751(o40<? super C07751> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTChatroomService fLTChatroomService, g13 g13Var, AttachmentProgress attachmentProgress) {
            ALog.i(fLTChatroomService.getServiceName(), "onChatroomMessageAttachmentProgressUpdate: " + attachmentProgress.getUuid() + ' ' + attachmentProgress.getTotal() + ' ' + attachmentProgress.getTransferred());
            pn1.e(attachmentProgress, NotificationCompat.CATEGORY_PROGRESS);
            Object objF = g13Var.f(attachmentProgress);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTChatroomService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send message list fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07751 c07751 = FLTChatroomService.this.new C07751(o40Var);
            c07751.L$0 = obj;
            return c07751;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super AttachmentProgress> g13Var, o40<? super k34> o40Var) {
            return ((C07751) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final c cVar = new c(FLTChatroomService.this, g13Var);
                Object service = NIMClient.getService(ChatRoomServiceObserver.class);
                final ChatRoomServiceObserver chatRoomServiceObserver = (ChatRoomServiceObserver) service;
                chatRoomServiceObserver.observeAttachmentProgress(cVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageAttachmentProgress$1$1$1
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
                        chatRoomServiceObserver.observeAttachmentProgress(cVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageAttachmentProgress$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageAttachmentProgress$2", f = "FLTChatroomService.kt", l = {}, m = "invokeSuspend")
    static final class C07762 extends SuspendLambda implements s31<AttachmentProgress, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07762(o40<? super C07762> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07762 c07762 = FLTChatroomService.this.new C07762(o40Var);
            c07762.L$0 = obj;
            return c07762;
        }

        @Override // defpackage.s31
        public final Object invoke(AttachmentProgress attachmentProgress, o40<? super k34> o40Var) {
            return ((C07762) create(attachmentProgress, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTService.notifyEvent$default(FLTChatroomService.this, "onMessageAttachmentProgressUpdate", b0.v(ExtensionsKt.toMap((AttachmentProgress) this.L$0)), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageStatus$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageStatus$1", f = "FLTChatroomService.kt", l = {FileUtils.S_IRWXU}, m = "invokeSuspend")
    static final class C07771 extends SuspendLambda implements s31<g13<? super ChatRoomMessage>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07771(o40<? super C07771> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTChatroomService fLTChatroomService, g13 g13Var, ChatRoomMessage chatRoomMessage) {
            if (chatRoomMessage != null) {
                ALog.i(fLTChatroomService.getServiceName(), "onChatroomMessagesStatusChanged: " + chatRoomMessage.getUuid() + ' ' + chatRoomMessage.getStatus());
                Object objF = g13Var.f(chatRoomMessage);
                if (objF instanceof bw.c) {
                    Throwable thE = bw.e(objF);
                    String serviceName = fLTChatroomService.getServiceName();
                    StringBuilder sb = new StringBuilder();
                    sb.append("send message status fail: ");
                    sb.append(thE != null ? thE.getMessage() : null);
                    ALog.i(serviceName, sb.toString());
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07771 c07771 = FLTChatroomService.this.new C07771(o40Var);
            c07771.L$0 = obj;
            return c07771;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super ChatRoomMessage> g13Var, o40<? super k34> o40Var) {
            return ((C07771) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final d dVar = new d(FLTChatroomService.this, g13Var);
                Object service = NIMClient.getService(ChatRoomServiceObserver.class);
                final ChatRoomServiceObserver chatRoomServiceObserver = (ChatRoomServiceObserver) service;
                chatRoomServiceObserver.observeMsgStatus(dVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageStatus$1$1$1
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
                        chatRoomServiceObserver.observeMsgStatus(dVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageStatus$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeChatroomMessageStatus$2", f = "FLTChatroomService.kt", l = {}, m = "invokeSuspend")
    static final class C07782 extends SuspendLambda implements s31<ChatRoomMessage, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C07782(o40<? super C07782> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07782 c07782 = FLTChatroomService.this.new C07782(o40Var);
            c07782.L$0 = obj;
            return c07782;
        }

        @Override // defpackage.s31
        public final Object invoke(ChatRoomMessage chatRoomMessage, o40<? super k34> o40Var) {
            return ((C07782) create(chatRoomMessage, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            FLTService.notifyEvent$default(FLTChatroomService.this, "onMessageStatusChanged", b0.v(ExtensionsKt.toMap((ChatRoomMessage) this.L$0)), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeKickOutEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeKickOutEvent$1", f = "FLTChatroomService.kt", l = {226}, m = "invokeSuspend")
    static final class C07791 extends SuspendLambda implements s31<g13<? super ChatRoomKickOutEvent>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07791(o40<? super C07791> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTChatroomService fLTChatroomService, g13 g13Var, ChatRoomKickOutEvent chatRoomKickOutEvent) {
            ALog.i(fLTChatroomService.getServiceName(), "onKickOutEvent: " + chatRoomKickOutEvent.getRoomId() + '#' + chatRoomKickOutEvent.getReason());
            pn1.e(chatRoomKickOutEvent, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(chatRoomKickOutEvent);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTChatroomService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send kick out event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07791 c07791 = FLTChatroomService.this.new C07791(o40Var);
            c07791.L$0 = obj;
            return c07791;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super ChatRoomKickOutEvent> g13Var, o40<? super k34> o40Var) {
            return ((C07791) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final e eVar = new e(FLTChatroomService.this, g13Var);
                Object service = NIMClient.getService(ChatRoomServiceObserver.class);
                final ChatRoomServiceObserver chatRoomServiceObserver = (ChatRoomServiceObserver) service;
                chatRoomServiceObserver.observeKickOutEvent(eVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTChatroomService$observeKickOutEvent$1$1$1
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
                        chatRoomServiceObserver.observeKickOutEvent(eVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeKickOutEvent$2, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeKickOutEvent$2", f = "FLTChatroomService.kt", l = {}, m = "invokeSuspend")
    static final class C07802 extends SuspendLambda implements s31<ChatRoomKickOutEvent, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeKickOutEvent$2$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ChatRoomKickOutEvent.ChatRoomKickOutReason.values().length];
                try {
                    iArr[ChatRoomKickOutEvent.ChatRoomKickOutReason.CHAT_ROOM_INVALID.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChatRoomKickOutEvent.ChatRoomKickOutReason.KICK_OUT_BY_MANAGER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChatRoomKickOutEvent.ChatRoomKickOutReason.KICK_OUT_BY_CONFLICT_LOGIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChatRoomKickOutEvent.ChatRoomKickOutReason.BE_BLACKLISTED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C07802(o40<? super C07802> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07802 c07802 = FLTChatroomService.this.new C07802(o40Var);
            c07802.L$0 = obj;
            return c07802;
        }

        @Override // defpackage.s31
        public final Object invoke(ChatRoomKickOutEvent chatRoomKickOutEvent, o40<? super k34> o40Var) {
            return ((C07802) create(chatRoomKickOutEvent, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            ChatRoomKickOutEvent chatRoomKickOutEvent = (ChatRoomKickOutEvent) this.L$0;
            FLTChatroomService fLTChatroomService = FLTChatroomService.this;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = k14.a("roomId", chatRoomKickOutEvent.getRoomId());
            ChatRoomKickOutEvent.ChatRoomKickOutReason reason = chatRoomKickOutEvent.getReason();
            int i = reason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
            pairArr[1] = k14.a(MediationConstant.KEY_REASON, i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unknown" : "blacklisted" : "byConflictLogin" : "byManager" : "dismissed");
            pairArr[2] = k14.a("extension", chatRoomKickOutEvent.getExtension());
            FLTService.notifyEvent$default(fLTChatroomService, "onKickOut", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$1", f = "FLTChatroomService.kt", l = {178}, m = "invokeSuspend")
    static final class C07811 extends SuspendLambda implements s31<g13<? super ChatRoomStatusChangeData>, o40<? super k34>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07811(o40<? super C07811> o40Var) {
            super(2, o40Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(FLTChatroomService fLTChatroomService, g13 g13Var, ChatRoomStatusChangeData chatRoomStatusChangeData) {
            ALog.i(fLTChatroomService.getServiceName(), "onStatusEvent: " + chatRoomStatusChangeData.roomId + '#' + chatRoomStatusChangeData.status);
            pn1.e(chatRoomStatusChangeData, NotificationCompat.CATEGORY_EVENT);
            Object objF = g13Var.f(chatRoomStatusChangeData);
            if (objF instanceof bw.c) {
                Throwable thE = bw.e(objF);
                String serviceName = fLTChatroomService.getServiceName();
                StringBuilder sb = new StringBuilder();
                sb.append("send online status event fail: ");
                sb.append(thE != null ? thE.getMessage() : null);
                ALog.i(serviceName, sb.toString());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07811 c07811 = FLTChatroomService.this.new C07811(o40Var);
            c07811.L$0 = obj;
            return c07811;
        }

        @Override // defpackage.s31
        public final Object invoke(g13<? super ChatRoomStatusChangeData> g13Var, o40<? super k34> o40Var) {
            return ((C07811) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                g13 g13Var = (g13) this.L$0;
                final f fVar = new f(FLTChatroomService.this, g13Var);
                Object service = NIMClient.getService(ChatRoomServiceObserver.class);
                final ChatRoomServiceObserver chatRoomServiceObserver = (ChatRoomServiceObserver) service;
                chatRoomServiceObserver.observeOnlineStatus(fVar, true);
                c31<k34> c31Var = new c31<k34>() { // from class: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$1$1$1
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
                        chatRoomServiceObserver.observeOnlineStatus(fVar, false);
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

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$3, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$3", f = "FLTChatroomService.kt", l = {}, m = "invokeSuspend")
    static final class C07823 extends SuspendLambda implements s31<ChatRoomStatusChangeData, o40<? super k34>, Object> {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$3$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StatusCode.values().length];
                try {
                    iArr[StatusCode.CONNECTING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StatusCode.LOGINING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StatusCode.LOGINED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StatusCode.NET_BROKEN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StatusCode.UNLOGIN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[StatusCode.FORBIDDEN.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[StatusCode.VER_ERROR.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[StatusCode.PWD_ERROR.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C07823(o40<? super C07823> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C07823 c07823 = FLTChatroomService.this.new C07823(o40Var);
            c07823.L$0 = obj;
            return c07823;
        }

        @Override // defpackage.s31
        public final Object invoke(ChatRoomStatusChangeData chatRoomStatusChangeData, o40<? super k34> o40Var) {
            return ((C07823) create(chatRoomStatusChangeData, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            ChatRoomStatusChangeData chatRoomStatusChangeData = (ChatRoomStatusChangeData) this.L$0;
            FLTChatroomService fLTChatroomService = FLTChatroomService.this;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = k14.a("roomId", chatRoomStatusChangeData.roomId);
            pairArr[1] = k14.a("code", rp.b(FLTChatroomService.this.getChatroomService().getEnterErrorCode(chatRoomStatusChangeData.roomId)));
            StatusCode statusCode = chatRoomStatusChangeData.status;
            switch (statusCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[statusCode.ordinal()]) {
                case 1:
                case 2:
                    obj2 = "connecting";
                    break;
                case 3:
                    obj2 = "connected";
                    break;
                case 4:
                    obj2 = NetworkUtil.NETWORK_CLASS_DISCONNECTED;
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                    obj2 = "failure";
                    break;
                default:
                    obj2 = k34.f23233a;
                    break;
            }
            pairArr[2] = k14.a("status", obj2);
            FLTService.notifyEvent$default(fLTChatroomService, "onStatusChanged", b0.j(pairArr), null, 4, null);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTChatroomService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.serviceName = "ChatroomService";
        this.chatroomService$delegate = kotlin.b.a(new c31<ChatRoomService>() { // from class: com.netease.nimflutter.services.FLTChatroomService$chatroomService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final ChatRoomService invoke() {
                return (ChatRoomService) NIMClient.getService(ChatRoomService.class);
            }
        });
        registerFlutterMethodCalls(k14.a("enterChatroom", new AnonymousClass1(this)), k14.a("exitChatroom", new AnonymousClass2(this)), k14.a("createMessage", new AnonymousClass3(this)), k14.a("sendMessage", new AnonymousClass4(this)), k14.a("downloadAttachment", new AnonymousClass5(this)), k14.a("fetchMessageHistory", new AnonymousClass6(this)), k14.a("fetchChatroomInfo", new AnonymousClass7(this)), k14.a("updateChatroomInfo", new AnonymousClass8(this)), k14.a("fetchChatroomMembers", new AnonymousClass9(this)), k14.a("fetchChatroomMembersByAccount", new AnonymousClass10(this)), k14.a("updateChatroomMyMemberInfo", new AnonymousClass11(this)), k14.a("kickChatroomMember", new AnonymousClass12(this)), k14.a("markChatroomMemberBeManager", new AnonymousClass13(this)), k14.a("markChatroomMemberBeNormal", new AnonymousClass14(this)), k14.a("markChatroomMemberInBlackList", new AnonymousClass15(this)), k14.a("markChatroomMemberMuted", new AnonymousClass16(this)), k14.a("markChatroomMemberTempMuted", new AnonymousClass17(this)), k14.a("fetchChatroomQueue", new AnonymousClass18(this)), k14.a("clearChatroomQueue", new AnonymousClass19(this)), k14.a("batchUpdateChatroomQueue", new AnonymousClass20(this)), k14.a("pollChatroomQueueEntry", new AnonymousClass21(this)), k14.a("updateChatroomQueueEntry", new AnonymousClass22(this)));
        nimCore.onInitialized(new AnonymousClass23(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object batchUpdateChatroomQueue(Map<String, ?> map, o40<? super NimResult<List<String>>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$batchUpdateChatroomQueue$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        if (TextUtils.isEmpty(batchUpdateChatroomQueue$lambda$70$lambda$65(mapB)) || batchUpdateChatroomQueue$lambda$70$lambda$66(mapB).isEmpty()) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(414, null, LocalError.paramErrorTip, null, 8, null)));
        } else {
            ChatRoomService chatroomService = getChatroomService();
            String strBatchUpdateChatroomQueue$lambda$70$lambda$65 = batchUpdateChatroomQueue$lambda$70$lambda$65(mapB);
            List<Map> listBatchUpdateChatroomQueue$lambda$70$lambda$66 = batchUpdateChatroomQueue$lambda$70$lambda$66(mapB);
            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(listBatchUpdateChatroomQueue$lambda$70$lambda$66, 10));
            for (Map map2 : listBatchUpdateChatroomQueue$lambda$70$lambda$66) {
                Object obj = map2.get("key");
                pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
                arrayList.add(new Entry((String) obj, (String) map2.get("value")));
            }
            chatroomService.batchUpdateQueue(strBatchUpdateChatroomQueue$lambda$70$lambda$65, CollectionsKt___CollectionsKt.i0(arrayList), batchUpdateChatroomQueue$lambda$70$lambda$67(mapB), batchUpdateChatroomQueue$lambda$70$lambda$68(mapB)).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends String>, NimResult<List<? extends String>>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$batchUpdateChatroomQueue$2$2
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ NimResult<List<? extends String>> invoke(List<? extends String> list) {
                    return invoke2((List<String>) list);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final NimResult<List<String>> invoke2(List<String> list) {
                    return new NimResult<>(0, list, null, new e31<List<? extends String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$batchUpdateChatroomQueue$2$2.1
                        @Override // defpackage.e31
                        public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(List<? extends String> list2) {
                            return invoke2((List<String>) list2);
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final Map<String, Object> invoke2(List<String> list2) {
                            pn1.f(list2, "it");
                            return a0.f(k14.a("missingKeys", list2));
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
    public static final String batchUpdateChatroomQueue$lambda$70$lambda$65(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[35].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Map<String, Object>> batchUpdateChatroomQueue$lambda$70$lambda$66(Map<String, ? extends Object> map) {
        return (List) z.a(map, $$delegatedProperties[36].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean batchUpdateChatroomQueue$lambda$70$lambda$67(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[37].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> batchUpdateChatroomQueue$lambda$70$lambda$68(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[38].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearChatroomQueue(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get("roomId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        getChatroomService().dropQueue((String) obj).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createMessage(Map<String, ?> map, o40<? super NimResult<ChatRoomMessage>> o40Var) {
        ChatRoomMessage chatRoomMessageCreateChatRoomTextMessage;
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$createMessage$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        Object obj = map.get("nosScene");
        String strStringToNimNosSceneKeyConstant = FLTConvertKt.stringToNimNosSceneKeyConstant(obj instanceof String ? (String) obj : null);
        Object obj2 = map.get("messageType");
        switch (WhenMappings.$EnumSwitchMapping$0[FLTConvertKt.stringToMsgTypeEnum(obj2 instanceof String ? (String) obj2 : null).ordinal()]) {
            case 1:
                String strCreateMessage$lambda$6 = createMessage$lambda$6(mapB);
                Object obj3 = map.get("text");
                pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomTextMessage(strCreateMessage$lambda$6, (String) obj3);
                break;
            case 2:
                String strCreateMessage$lambda$7 = createMessage$lambda$7(mapB);
                if (!(!(strCreateMessage$lambda$7 == null || strCreateMessage$lambda$7.length() == 0))) {
                    throw new IllegalArgumentException("create message error: file path is empty".toString());
                }
                String strCreateMessage$lambda$62 = createMessage$lambda$6(mapB);
                String strCreateMessage$lambda$72 = createMessage$lambda$7(mapB);
                pn1.c(strCreateMessage$lambda$72);
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomImageMessage(strCreateMessage$lambda$62, new File(strCreateMessage$lambda$72), createMessage$lambda$8(mapB), strStringToNimNosSceneKeyConstant);
                break;
                break;
            case 3:
                String strCreateMessage$lambda$73 = createMessage$lambda$7(mapB);
                if (!(!(strCreateMessage$lambda$73 == null || strCreateMessage$lambda$73.length() == 0))) {
                    throw new IllegalArgumentException("create message error: file path is empty".toString());
                }
                String strCreateMessage$lambda$63 = createMessage$lambda$6(mapB);
                String strCreateMessage$lambda$74 = createMessage$lambda$7(mapB);
                pn1.c(strCreateMessage$lambda$74);
                File file = new File(strCreateMessage$lambda$74);
                Number numberCreateMessage$lambda$9 = createMessage$lambda$9(mapB);
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomAudioMessage(strCreateMessage$lambda$63, file, numberCreateMessage$lambda$9 != null ? numberCreateMessage$lambda$9.longValue() : 0L, strStringToNimNosSceneKeyConstant);
                break;
                break;
            case 4:
                String strCreateMessage$lambda$75 = createMessage$lambda$7(mapB);
                if (!(!(strCreateMessage$lambda$75 == null || strCreateMessage$lambda$75.length() == 0))) {
                    throw new IllegalArgumentException("create message error: file path is empty".toString());
                }
                String strCreateMessage$lambda$64 = createMessage$lambda$6(mapB);
                String strCreateMessage$lambda$76 = createMessage$lambda$7(mapB);
                pn1.c(strCreateMessage$lambda$76);
                File file2 = new File(strCreateMessage$lambda$76);
                Number numberCreateMessage$lambda$92 = createMessage$lambda$9(mapB);
                long jLongValue = numberCreateMessage$lambda$92 != null ? numberCreateMessage$lambda$92.longValue() : 0L;
                Object obj4 = map.get(MediaFormat.KEY_WIDTH);
                pn1.d(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = map.get(MediaFormat.KEY_HEIGHT);
                pn1.d(obj5, "null cannot be cast to non-null type kotlin.Int");
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomVideoMessage(strCreateMessage$lambda$64, file2, jLongValue, iIntValue, ((Integer) obj5).intValue(), createMessage$lambda$8(mapB), strStringToNimNosSceneKeyConstant);
                break;
                break;
            case 5:
                String strCreateMessage$lambda$77 = createMessage$lambda$7(mapB);
                if (!(!(strCreateMessage$lambda$77 == null || strCreateMessage$lambda$77.length() == 0))) {
                    throw new IllegalArgumentException("create message error: file path is empty".toString());
                }
                String strCreateMessage$lambda$65 = createMessage$lambda$6(mapB);
                String strCreateMessage$lambda$78 = createMessage$lambda$7(mapB);
                pn1.c(strCreateMessage$lambda$78);
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomFileMessage(strCreateMessage$lambda$65, new File(strCreateMessage$lambda$78), createMessage$lambda$8(mapB), strStringToNimNosSceneKeyConstant);
                break;
                break;
            case 6:
                String strCreateMessage$lambda$66 = createMessage$lambda$6(mapB);
                Object obj6 = map.get("latitude");
                pn1.d(obj6, "null cannot be cast to non-null type kotlin.Number");
                double dDoubleValue = ((Number) obj6).doubleValue();
                Object obj7 = map.get("longitude");
                pn1.d(obj7, "null cannot be cast to non-null type kotlin.Number");
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomLocationMessage(strCreateMessage$lambda$66, dDoubleValue, ((Number) obj7).doubleValue(), (String) map.get("address"));
                break;
            case 7:
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createTipMessage(createMessage$lambda$6(mapB));
                break;
            case 8:
                String strCreateMessage$lambda$67 = createMessage$lambda$6(mapB);
                Object obj8 = map.get("robotAccount");
                pn1.d(obj8, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj8;
                String strCreateMessage$lambda$14 = createMessage$lambda$14(mapB);
                EnumTypeMappingRegistry enumTypeMappingRegistry = EnumTypeMappingRegistry.INSTANCE;
                Object obj9 = map.get("robotMessageType");
                Map<?, Object> map2 = enumTypeMappingRegistry.getEnumTypeMappingRegistry().get(String.class);
                Map<?, Object> map3 = map2 instanceof Map ? map2 : null;
                Object obj10 = "01";
                if (map3 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<?, Object> entry : map3.entrySet()) {
                        if (pn1.a(entry.getValue(), obj9)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Object objN = CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
                    if (objN != null) {
                        obj10 = objN;
                    }
                }
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createRobotMessage(strCreateMessage$lambda$67, str, strCreateMessage$lambda$14, (String) obj10, createMessage$lambda$15(mapB), createMessage$lambda$16(mapB), createMessage$lambda$17(mapB));
                break;
            case 9:
                Object obj11 = map.get("attachment");
                Map<String, ?> map4 = obj11 instanceof Map ? (Map) obj11 : null;
                chatRoomMessageCreateChatRoomTextMessage = ChatRoomMessageBuilder.createChatRoomCustomMessage(createMessage$lambda$6(mapB), map4 != null ? AttachmentHelper.INSTANCE.attachmentFromMap(MsgTypeEnum.custom, map4) : null);
                break;
            default:
                chatRoomMessageCreateChatRoomTextMessage = null;
                break;
        }
        boolean z = chatRoomMessageCreateChatRoomTextMessage != null;
        return new NimResult(z ? 0 : -1, chatRoomMessageCreateChatRoomTextMessage, z ? null : "create message error!", z ? new e31<ChatRoomMessage, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$createMessage$6$1
            @Override // defpackage.e31
            public final Map<String, Object> invoke(ChatRoomMessage chatRoomMessage) {
                pn1.f(chatRoomMessage, "it");
                return ExtensionsKt.toMap(chatRoomMessage);
            }
        } : null);
    }

    private static final String createMessage$lambda$14(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[4].getName());
    }

    private static final String createMessage$lambda$15(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[5].getName());
    }

    private static final String createMessage$lambda$16(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[6].getName());
    }

    private static final String createMessage$lambda$17(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[7].getName());
    }

    private static final String createMessage$lambda$6(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[0].getName());
    }

    private static final String createMessage$lambda$7(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[1].getName());
    }

    private static final String createMessage$lambda$8(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[2].getName());
    }

    private static final Number createMessage$lambda$9(Map<String, ? extends Object> map) {
        return (Number) z.a(map, $$delegatedProperties[3].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadAttachment(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ChatRoomService chatroomService = getChatroomService();
        MessageHelper messageHelper = MessageHelper.INSTANCE;
        Object obj = map.get("message");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        ChatRoomMessage chatRoomMessageConvertChatroomMessage = messageHelper.convertChatroomMessage((Map) obj);
        Object objA = map.get("thumb");
        if (objA == null) {
            objA = rp.a(false);
        }
        pn1.d(objA, "null cannot be cast to non-null type kotlin.Boolean");
        chatroomService.downloadAttachment(chatRoomMessageConvertChatroomMessage, ((Boolean) objA).booleanValue()).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object enterChatroom(Map<String, ?> map, o40<? super NimResult<EnterChatRoomResultData>> o40Var) {
        Object obj = map.get("roomId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        EnterChatRoomData enterChatRoomData = new EnterChatRoomData((String) obj);
        Object obj2 = map.get("nickname");
        enterChatRoomData.setNick(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = map.get("avatar");
        enterChatRoomData.setAvatar(obj3 instanceof String ? (String) obj3 : null);
        Object obj4 = map.get("extension");
        enterChatRoomData.setExtension(obj4 instanceof Map ? (Map) obj4 : null);
        Object obj5 = map.get("tags");
        List list = obj5 instanceof List ? (List) obj5 : null;
        enterChatRoomData.setTags(list != null ? CollectionsKt___CollectionsKt.U(list, null, "[", "]", 0, null, new e31<String, CharSequence>() { // from class: com.netease.nimflutter.services.FLTChatroomService$enterChatroom$2$1
            @Override // defpackage.e31
            public final CharSequence invoke(String str) {
                pn1.f(str, "it");
                return '\"' + str + '\"';
            }
        }, 25, null) : null);
        Object obj6 = map.get("notifyExtension");
        enterChatRoomData.setNotifyExtension(obj6 instanceof Map ? (Map) obj6 : null);
        Object obj7 = map.get("notifyTargetTags");
        enterChatRoomData.setNotifyTargetTags(obj7 instanceof String ? (String) obj7 : null);
        Object obj8 = map.get("independentModeConfig");
        Map map2 = obj8 instanceof Map ? (Map) obj8 : null;
        if (map2 != null) {
            enterChatRoomData.setAppKey((String) map2.get(Constants.KEY_APP_KEY));
            enterChatRoomData.setIndependentMode(new ChatRoomIndependentCallback() { // from class: ct0
                @Override // com.netease.nimlib.sdk.chatroom.model.ChatRoomIndependentCallback
                public final List getChatRoomLinkAddresses(String str, String str2) {
                    return FLTChatroomService.enterChatroom$lambda$1$lambda$0(this.f19929a, str, str2);
                }
            }, (String) map2.get("account"), (String) map2.get("token"));
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ChatRoomService chatroomService = getChatroomService();
        Object objB = map.get("retryCount");
        if (objB == null) {
            objB = rp.b(0);
        }
        pn1.d(objB, "null cannot be cast to non-null type kotlin.Number");
        chatroomService.enterChatRoomEx(enterChatRoomData, ((Number) objB).intValue()).setCallback(new NimResultContinuationCallback(muVar, new e31<EnterChatRoomResultData, NimResult<EnterChatRoomResultData>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$enterChatroom$3$1$2
            @Override // defpackage.e31
            public final NimResult<EnterChatRoomResultData> invoke(EnterChatRoomResultData enterChatRoomResultData) {
                return new NimResult<>(0, enterChatRoomResultData, null, new e31<EnterChatRoomResultData, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$enterChatroom$3$1$2.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(EnterChatRoomResultData enterChatRoomResultData2) {
                        pn1.f(enterChatRoomResultData2, "it");
                        return ExtensionsKt.toMap(enterChatRoomResultData2);
                    }
                }, 4, null);
            }
        }));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : (NimResult) objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List enterChatroom$lambda$1$lambda$0(FLTChatroomService fLTChatroomService, String str, String str2) {
        pn1.f(fLTChatroomService, "this$0");
        return str != null ? (List) kq.b(null, new FLTChatroomService$enterChatroom$2$callback$1$1(fLTChatroomService, str, str2, null), 1, null) : kotlin.collections.o.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object exitChatroom(Map<String, ?> map, o40<? super NimResult> o40Var) {
        Object obj = map.get("roomId");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return NimResult.Companion.getFAILURE();
        }
        getChatroomService().exitChatRoom(str);
        return NimResult.Companion.getSUCCESS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchChatroomInfo(Map<String, ?> map, o40<? super NimResult<ChatRoomInfo>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get("roomId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        getChatroomService().fetchRoomInfo((String) obj).setCallback(new NimResultContinuationCallback(muVar, new e31<ChatRoomInfo, NimResult<ChatRoomInfo>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomInfo$2$1
            @Override // defpackage.e31
            public final NimResult<ChatRoomInfo> invoke(ChatRoomInfo chatRoomInfo) {
                return new NimResult<>(chatRoomInfo != null ? 0 : -1, chatRoomInfo, null, new e31<ChatRoomInfo, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomInfo$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChatRoomInfo chatRoomInfo2) {
                        pn1.f(chatRoomInfo2, "it");
                        return ExtensionsKt.toMap(chatRoomInfo2);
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
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchChatroomMembers(java.util.Map<java.lang.String, ?> r10, defpackage.o40<? super com.netease.nimflutter.NimResult<java.util.List<com.netease.nimlib.sdk.chatroom.model.ChatRoomMember>>> r11) {
        /*
            r9 = this;
            mu r7 = new mu
            o40 r0 = kotlin.coroutines.intrinsics.a.c(r11)
            r1 = 1
            r7.<init>(r0, r1)
            r7.A()
            com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1 r0 = new defpackage.e31<java.lang.String, java.lang.Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1
                static {
                    /*
                        com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1 r0 = new com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1) com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1.INSTANCE com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1.<init>():void");
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.String r1) {
                    /*
                        r0 = this;
                        java.lang.String r1 = (java.lang.String) r1
                        java.lang.Object r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1.invoke(java.lang.Object):java.lang.Object");
                }

                @Override // defpackage.e31
                public final java.lang.Object invoke(java.lang.String r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        defpackage.pn1.f(r2, r0)
                        r2 = 0
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$args$1.invoke(java.lang.String):java.lang.Object");
                }
            }
            java.util.Map r6 = kotlin.collections.y.b(r10, r0)
            r10 = 4
            com.netease.nimlib.sdk.chatroom.constant.MemberQueryType[] r10 = new com.netease.nimlib.sdk.chatroom.constant.MemberQueryType[r10]
            com.netease.nimlib.sdk.chatroom.constant.MemberQueryType r0 = com.netease.nimlib.sdk.chatroom.constant.MemberQueryType.NORMAL
            r2 = 0
            r10[r2] = r0
            com.netease.nimlib.sdk.chatroom.constant.MemberQueryType r0 = com.netease.nimlib.sdk.chatroom.constant.MemberQueryType.ONLINE_NORMAL
            r10[r1] = r0
            r0 = 2
            com.netease.nimlib.sdk.chatroom.constant.MemberQueryType r3 = com.netease.nimlib.sdk.chatroom.constant.MemberQueryType.GUEST_DESC
            r10[r0] = r3
            r0 = 3
            com.netease.nimlib.sdk.chatroom.constant.MemberQueryType r3 = com.netease.nimlib.sdk.chatroom.constant.MemberQueryType.GUEST_ASC
            r10[r0] = r3
            java.util.List r3 = kotlin.collections.m.m(r10)
            java.lang.String r10 = access$fetchChatroomMembers$lambda$38$lambda$37(r6)
            if (r10 != 0) goto L40
            r10 = 0
            r0 = r9
            r1 = r3
            r2 = r7
            r3 = r6
            r4 = r6
            r5 = r6
            r6 = r10
            access$fetchChatroomMembers$lambda$38$realFetchMembers(r0, r1, r2, r3, r4, r5, r6)
            goto La3
        L40:
            java.lang.String r10 = access$fetchChatroomMembers$lambda$38$lambda$37(r6)
            if (r10 == 0) goto L53
            int r10 = r10.length()
            if (r10 != 0) goto L4e
            r10 = 1
            goto L4f
        L4e:
            r10 = 0
        L4f:
            if (r10 != r1) goto L53
            r10 = 1
            goto L54
        L53:
            r10 = 0
        L54:
            if (r10 != 0) goto L8c
            java.lang.String r10 = access$fetchChatroomMembers$lambda$38$lambda$37(r6)
            if (r10 == 0) goto L63
            boolean r10 = kotlin.text.h.p(r10)
            if (r10 != r1) goto L63
            goto L64
        L63:
            r1 = 0
        L64:
            if (r1 == 0) goto L67
            goto L8c
        L67:
            com.netease.nimlib.sdk.chatroom.ChatRoomService r10 = access$getChatroomService(r9)
            java.lang.String r0 = access$fetchChatroomMembers$lambda$38$lambda$34(r6)
            java.lang.String r1 = access$fetchChatroomMembers$lambda$38$lambda$37(r6)
            defpackage.pn1.c(r1)
            java.util.List r1 = kotlin.collections.m.e(r1)
            com.netease.nimlib.sdk.InvocationFuture r10 = r10.fetchRoomMembersByIds(r0, r1)
            com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$1 r8 = new com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$1
            r0 = r8
            r1 = r7
            r2 = r9
            r4 = r6
            r5 = r6
            r0.<init>()
            r10.setCallback(r8)
            goto La3
        L8c:
            kotlin.Result$a r10 = kotlin.Result.Companion
            com.netease.nimflutter.NimResult r10 = new com.netease.nimflutter.NimResult
            r1 = -1
            r2 = 0
            java.lang.String r3 = "last member account empty"
            r4 = 0
            r5 = 10
            r6 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.Object r10 = kotlin.Result.m788constructorimpl(r10)
            r7.resumeWith(r10)
        La3:
            java.lang.Object r10 = r7.x()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            if (r10 != r0) goto Lb0
            defpackage.m90.c(r11)
        Lb0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService.fetchChatroomMembers(java.util.Map, o40):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fetchChatroomMembers$lambda$38$lambda$34(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[14].getName());
    }

    private static final int fetchChatroomMembers$lambda$38$lambda$35(Map<String, ? extends Object> map) {
        return ((Number) z.a(map, $$delegatedProperties[15].getName())).intValue();
    }

    private static final int fetchChatroomMembers$lambda$38$lambda$36(Map<String, ? extends Object> map) {
        return ((Number) z.a(map, $$delegatedProperties[16].getName())).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fetchChatroomMembers$lambda$38$lambda$37(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[17].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchChatroomMembers$lambda$38$realFetchMembers(FLTChatroomService fLTChatroomService, List<? extends MemberQueryType> list, lu<? super NimResult<List<ChatRoomMember>>> luVar, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, ChatRoomMember chatRoomMember) {
        String serviceName = fLTChatroomService.getServiceName();
        StringBuilder sb = new StringBuilder();
        sb.append("real fetchRoomMembers with last member: ");
        sb.append(chatRoomMember != null ? chatRoomMember.getAccount() : null);
        sb.append(' ');
        sb.append(chatRoomMember != null ? chatRoomMember.getMemberType() : null);
        ALog.i(serviceName, sb.toString());
        MemberType memberType = chatRoomMember != null ? chatRoomMember.getMemberType() : null;
        int i = memberType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[memberType.ordinal()];
        fLTChatroomService.getChatroomService().fetchRoomMembers(fetchChatroomMembers$lambda$38$lambda$34(map), list.get(fetchChatroomMembers$lambda$38$lambda$35(map2)), (i == -1 || i == 1) ? 0L : (i == 2 || i == 3) ? chatRoomMember.getEnterTime() : chatRoomMember.getUpdateTime(), fetchChatroomMembers$lambda$38$lambda$36(map3)).setCallback(new NimResultContinuationCallback(luVar, new e31<List<? extends ChatRoomMember>, NimResult<List<? extends ChatRoomMember>>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$realFetchMembers$1
            @Override // defpackage.e31
            public final NimResult<List<ChatRoomMember>> invoke(List<? extends ChatRoomMember> list2) {
                return new NimResult<>(0, list2, null, new e31<List<? extends ChatRoomMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembers$2$realFetchMembers$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends ChatRoomMember> list3) {
                        pn1.f(list3, LitePalParser.NODE_LIST);
                        List<? extends ChatRoomMember> list4 = list3;
                        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list4, 10));
                        Iterator<T> it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ExtensionsKt.toMap((ChatRoomMember) it.next()));
                        }
                        return a0.f(k14.a("memberList", CollectionsKt___CollectionsKt.i0(arrayList)));
                    }
                }, 4, null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchChatroomMembersByAccount(Map<String, ?> map, o40<? super NimResult<List<ChatRoomMember>>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembersByAccount$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        getChatroomService().fetchRoomMembersByIds(fetchChatroomMembersByAccount$lambda$41$lambda$39(mapB), fetchChatroomMembersByAccount$lambda$41$lambda$40(mapB)).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends ChatRoomMember>, NimResult<List<? extends ChatRoomMember>>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembersByAccount$2$1
            @Override // defpackage.e31
            public final NimResult<List<ChatRoomMember>> invoke(List<? extends ChatRoomMember> list) {
                return new NimResult<>(0, list, null, new e31<List<? extends ChatRoomMember>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomMembersByAccount$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(List<? extends ChatRoomMember> list2) {
                        pn1.f(list2, LitePalParser.NODE_LIST);
                        List<? extends ChatRoomMember> list3 = list2;
                        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ExtensionsKt.toMap((ChatRoomMember) it.next()));
                        }
                        return a0.f(k14.a("memberList", CollectionsKt___CollectionsKt.i0(arrayList)));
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
    public static final String fetchChatroomMembersByAccount$lambda$41$lambda$39(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[18].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> fetchChatroomMembersByAccount$lambda$41$lambda$40(Map<String, ? extends Object> map) {
        return (List) z.a(map, $$delegatedProperties[19].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchChatroomQueue(Map<String, ?> map, o40<? super NimResult<List<Entry<String, String>>>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Object obj = map.get("roomId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(414, null, LocalError.paramErrorTip, null, 8, null)));
        } else {
            getChatroomService().fetchQueue(str).setCallback(new NimResultContinuationCallback(muVar, new e31<List<? extends Entry<String, String>>, NimResult<List<? extends Entry<String, String>>>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomQueue$2$1
                @Override // defpackage.e31
                public final NimResult<List<Entry<String, String>>> invoke(List<? extends Entry<String, String>> list) {
                    return new NimResult<>(0, list, null, new e31<List<? extends Entry<String, String>>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchChatroomQueue$2$1.1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(List<? extends Entry<String, String>> list2) {
                            pn1.f(list2, "entryList");
                            List<? extends Entry<String, String>> list3 = list2;
                            ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                Entry entry = (Entry) it.next();
                                arrayList.add(b0.k(k14.a("key", entry.key), k14.a("value", entry.value)));
                            }
                            return a0.f(k14.a("entryList", CollectionsKt___CollectionsKt.i0(arrayList)));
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchMessageHistory(java.util.Map<java.lang.String, ?> r12, defpackage.o40<? super com.netease.nimflutter.NimResult<java.util.List<com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage>>> r13) {
        /*
            r11 = this;
            mu r0 = new mu
            o40 r1 = kotlin.coroutines.intrinsics.a.c(r13)
            r2 = 1
            r0.<init>(r1, r2)
            r0.A()
            com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1 r1 = new defpackage.e31<java.lang.String, java.lang.Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1
                static {
                    /*
                        com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1 r0 = new com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1) com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1.INSTANCE com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1.<init>():void");
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.String r1) {
                    /*
                        r0 = this;
                        java.lang.String r1 = (java.lang.String) r1
                        java.lang.Object r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1.invoke(java.lang.Object):java.lang.Object");
                }

                @Override // defpackage.e31
                public final java.lang.Object invoke(java.lang.String r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        defpackage.pn1.f(r2, r0)
                        r2 = 0
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$args$1.invoke(java.lang.String):java.lang.Object");
                }
            }
            java.util.Map r1 = kotlin.collections.y.b(r12, r1)
            java.lang.String r3 = "direction"
            java.lang.Object r3 = r12.get(r3)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Int"
            defpackage.pn1.d(r3, r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.netease.nimlib.sdk.msg.model.QueryDirectionEnum r9 = com.netease.nimflutter.FLTConvertKt.convertToQueryDirectionEnum(r3)
            java.lang.String r3 = "messageTypeList"
            java.lang.Object r12 = r12.get(r3)
            boolean r3 = r12 instanceof java.util.List
            r4 = 0
            if (r3 == 0) goto L36
            java.util.List r12 = (java.util.List) r12
            goto L37
        L36:
            r12 = r4
        L37:
            r3 = 0
            if (r12 == 0) goto L74
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.m.s(r12, r6)
            r5.<init>(r6)
            java.util.Iterator r12 = r12.iterator()
        L4b:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L5f
            java.lang.Object r6 = r12.next()
            java.lang.String r6 = (java.lang.String) r6
            com.netease.nimlib.sdk.msg.constant.MsgTypeEnum r6 = com.netease.nimflutter.FLTConvertKt.stringToMsgTypeEnum(r6)
            r5.add(r6)
            goto L4b
        L5f:
            java.util.Set r12 = kotlin.collections.m.m0(r5)
            if (r12 == 0) goto L74
            com.netease.nimlib.sdk.msg.constant.MsgTypeEnum[] r4 = new com.netease.nimlib.sdk.msg.constant.MsgTypeEnum[r3]
            java.lang.Object[] r12 = r12.toArray(r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            defpackage.pn1.d(r12, r4)
            com.netease.nimlib.sdk.msg.constant.MsgTypeEnum[] r12 = (com.netease.nimlib.sdk.msg.constant.MsgTypeEnum[]) r12
            r10 = r12
            goto L75
        L74:
            r10 = r4
        L75:
            if (r10 == 0) goto L94
            int r12 = r10.length
            if (r12 != 0) goto L7b
            goto L7c
        L7b:
            r2 = 0
        L7c:
            if (r2 == 0) goto L7f
            goto L94
        L7f:
            com.netease.nimlib.sdk.chatroom.ChatRoomService r4 = access$getChatroomService(r11)
            java.lang.String r5 = access$fetchMessageHistory$lambda$27$lambda$23(r1)
            long r6 = access$fetchMessageHistory$lambda$27$lambda$24(r1)
            int r8 = access$fetchMessageHistory$lambda$27$lambda$25(r1)
            com.netease.nimlib.sdk.InvocationFuture r12 = r4.pullMessageHistoryExType(r5, r6, r8, r9, r10)
            goto La8
        L94:
            com.netease.nimlib.sdk.chatroom.ChatRoomService r4 = access$getChatroomService(r11)
            java.lang.String r5 = access$fetchMessageHistory$lambda$27$lambda$23(r1)
            long r6 = access$fetchMessageHistory$lambda$27$lambda$24(r1)
            int r8 = access$fetchMessageHistory$lambda$27$lambda$25(r1)
            com.netease.nimlib.sdk.InvocationFuture r12 = r4.pullMessageHistoryEx(r5, r6, r8, r9)
        La8:
            com.netease.nimflutter.NimResultContinuationCallback r1 = new com.netease.nimflutter.NimResultContinuationCallback
            com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1 r2 = new defpackage.e31<java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage>, com.netease.nimflutter.NimResult<java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage>>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1


                static {
                    /*
                        com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1 r0 = new com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1) com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.INSTANCE com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.<init>():void");
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ com.netease.nimflutter.NimResult<java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage>> invoke(java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage> r1) {
                    /*
                        r0 = this;
                        java.util.List r1 = (java.util.List) r1
                        com.netease.nimflutter.NimResult r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.invoke(java.lang.Object):java.lang.Object");
                }

                @Override // defpackage.e31
                public final com.netease.nimflutter.NimResult<java.util.List<com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage>> invoke(java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage> r9) {
                    /*
                        r8 = this;
                        com.netease.nimflutter.NimResult r7 = new com.netease.nimflutter.NimResult
                        r1 = 0
                        if (r9 != 0) goto L9
                        java.util.List r9 = kotlin.collections.m.j()
                    L9:
                        r2 = r9
                        r3 = 0
                        com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1$1 r4 = new defpackage.e31<java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage>, java.util.Map<java.lang.String, ? extends java.lang.Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.1
                            static {
                                /*
                                    com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1$1 r0 = new com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1$1
                                    r0.<init>()
                                    
                                    // error: 0x0005: SPUT (r0 I:com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1$1) com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.1.INSTANCE com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1$1
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.AnonymousClass1.<clinit>():void");
                            }

                            {
                                /*
                                    r1 = this;
                                    r0 = 1
                                    r1.<init>(r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.AnonymousClass1.<init>():void");
                            }

                            @Override // defpackage.e31
                            public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, ? extends java.lang.Object> invoke(java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage> r1) {
                                /*
                                    r0 = this;
                                    java.util.List r1 = (java.util.List) r1
                                    java.util.Map r1 = r0.invoke(r1)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                            }

                            @Override // defpackage.e31
                            public final java.util.Map<java.lang.String, java.lang.Object> invoke(java.util.List<? extends com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage> r3) {
                                /*
                                    r2 = this;
                                    java.lang.String r0 = "it"
                                    defpackage.pn1.f(r3, r0)
                                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                                    java.util.ArrayList r0 = new java.util.ArrayList
                                    r1 = 10
                                    int r1 = kotlin.collections.m.s(r3, r1)
                                    r0.<init>(r1)
                                    java.util.Iterator r3 = r3.iterator()
                                L16:
                                    boolean r1 = r3.hasNext()
                                    if (r1 == 0) goto L2a
                                    java.lang.Object r1 = r3.next()
                                    com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage r1 = (com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage) r1
                                    java.util.Map r1 = com.netease.nimflutter.ExtensionsKt.toMap(r1)
                                    r0.add(r1)
                                    goto L16
                                L2a:
                                    java.util.List r3 = kotlin.collections.m.i0(r0)
                                    java.lang.String r0 = "messageList"
                                    kotlin.Pair r3 = defpackage.k14.a(r0, r3)
                                    java.util.Map r3 = kotlin.collections.y.f(r3)
                                    return r3
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.AnonymousClass1.invoke(java.util.List):java.util.Map");
                            }
                        }
                        r5 = 4
                        r6 = 0
                        r0 = r7
                        r0.<init>(r1, r2, r3, r4, r5, r6)
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$fetchMessageHistory$2$1.invoke(java.util.List):com.netease.nimflutter.NimResult");
                }
            }
            r1.<init>(r0, r2)
            r12.setCallback(r1)
            java.lang.Object r12 = r0.x()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            if (r12 != r0) goto Lbf
            defpackage.m90.c(r13)
        Lbf:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService.fetchMessageHistory(java.util.Map, o40):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fetchMessageHistory$lambda$27$lambda$23(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[8].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long fetchMessageHistory$lambda$27$lambda$24(Map<String, ? extends Object> map) {
        return ((Number) z.a(map, $$delegatedProperties[9].getName())).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int fetchMessageHistory$lambda$27$lambda$25(Map<String, ? extends Object> map) {
        return ((Number) z.a(map, $$delegatedProperties[10].getName())).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChatRoomService getChatroomService() {
        Object value = this.chatroomService$delegate.getValue();
        pn1.e(value, "<get-chatroomService>(...)");
        return (ChatRoomService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object kickChatroomMember(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$kickChatroomMember$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        getChatroomService().kickMember(kickChatroomMember$lambda$51$lambda$48(mapB), kickChatroomMember$lambda$51$lambda$49(mapB), kickChatroomMember$lambda$51$lambda$50(mapB)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String kickChatroomMember$lambda$51$lambda$48(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[24].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String kickChatroomMember$lambda$51$lambda$49(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[25].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> kickChatroomMember$lambda$51$lambda$50(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[26].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markChatroomMemberBeManager(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
        return markChatroomMemberWithAction(map, new s31<Boolean, MemberOption, InvocationFuture<ChatRoomMember>>() { // from class: com.netease.nimflutter.services.FLTChatroomService.markChatroomMemberBeManager.2
            {
                super(2);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ InvocationFuture<ChatRoomMember> invoke(Boolean bool, MemberOption memberOption) {
                return invoke(bool.booleanValue(), memberOption);
            }

            public final InvocationFuture<ChatRoomMember> invoke(boolean z, MemberOption memberOption) {
                pn1.f(memberOption, "option");
                InvocationFuture<ChatRoomMember> invocationFutureMarkChatRoomManager = FLTChatroomService.this.getChatroomService().markChatRoomManager(z, memberOption);
                pn1.e(invocationFutureMarkChatRoomManager, "chatroomService.markChatRoomManager(isAdd, option)");
                return invocationFutureMarkChatRoomManager;
            }
        }, o40Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markChatroomMemberBeNormal(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
        return markChatroomMemberWithAction(map, new s31<Boolean, MemberOption, InvocationFuture<ChatRoomMember>>() { // from class: com.netease.nimflutter.services.FLTChatroomService.markChatroomMemberBeNormal.2
            {
                super(2);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ InvocationFuture<ChatRoomMember> invoke(Boolean bool, MemberOption memberOption) {
                return invoke(bool.booleanValue(), memberOption);
            }

            public final InvocationFuture<ChatRoomMember> invoke(boolean z, MemberOption memberOption) {
                pn1.f(memberOption, "option");
                InvocationFuture<ChatRoomMember> invocationFutureMarkNormalMember = FLTChatroomService.this.getChatroomService().markNormalMember(z, memberOption);
                pn1.e(invocationFutureMarkNormalMember, "chatroomService.markNormalMember(isAdd, option)");
                return invocationFutureMarkNormalMember;
            }
        }, o40Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markChatroomMemberInBlackList(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
        return markChatroomMemberWithAction(map, new s31<Boolean, MemberOption, InvocationFuture<ChatRoomMember>>() { // from class: com.netease.nimflutter.services.FLTChatroomService.markChatroomMemberInBlackList.2
            {
                super(2);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ InvocationFuture<ChatRoomMember> invoke(Boolean bool, MemberOption memberOption) {
                return invoke(bool.booleanValue(), memberOption);
            }

            public final InvocationFuture<ChatRoomMember> invoke(boolean z, MemberOption memberOption) {
                pn1.f(memberOption, "option");
                InvocationFuture<ChatRoomMember> invocationFutureMarkChatRoomBlackList = FLTChatroomService.this.getChatroomService().markChatRoomBlackList(z, memberOption);
                pn1.e(invocationFutureMarkChatRoomBlackList, "chatroomService.markChat…mBlackList(isAdd, option)");
                return invocationFutureMarkChatRoomBlackList;
            }
        }, o40Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markChatroomMemberMuted(Map<String, ?> map, o40<? super NimResult<ChatRoomMember>> o40Var) {
        return markChatroomMemberWithAction(map, new s31<Boolean, MemberOption, InvocationFuture<ChatRoomMember>>() { // from class: com.netease.nimflutter.services.FLTChatroomService.markChatroomMemberMuted.2
            {
                super(2);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ InvocationFuture<ChatRoomMember> invoke(Boolean bool, MemberOption memberOption) {
                return invoke(bool.booleanValue(), memberOption);
            }

            public final InvocationFuture<ChatRoomMember> invoke(boolean z, MemberOption memberOption) {
                pn1.f(memberOption, "option");
                InvocationFuture<ChatRoomMember> invocationFutureMarkChatRoomMutedList = FLTChatroomService.this.getChatroomService().markChatRoomMutedList(z, memberOption);
                pn1.e(invocationFutureMarkChatRoomMutedList, "chatroomService.markChat…mMutedList(isAdd, option)");
                return invocationFutureMarkChatRoomMutedList;
            }
        }, o40Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markChatroomMemberTempMuted(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$markChatroomMemberTempMuted$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        getChatroomService().markChatRoomTempMute(markChatroomMemberTempMuted$lambda$55$lambda$52(mapB), markChatroomMemberTempMuted$lambda$55$lambda$53(mapB).longValue() / ((long) 1000), memberOptionFromMap(markChatroomMemberTempMuted$lambda$55$lambda$54(mapB))).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean markChatroomMemberTempMuted$lambda$55$lambda$52(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[27].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number markChatroomMemberTempMuted$lambda$55$lambda$53(Map<String, ? extends Object> map) {
        return (Number) z.a(map, $$delegatedProperties[28].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> markChatroomMemberTempMuted$lambda$55$lambda$54(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[29].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object markChatroomMemberWithAction(Map<String, ?> map, s31<? super Boolean, ? super MemberOption, ? extends InvocationFuture<ChatRoomMember>> s31Var, o40<? super NimResult<ChatRoomMember>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$markChatroomMemberWithAction$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        s31Var.invoke(rp.a(markChatroomMemberWithAction$lambda$58$lambda$56(mapB)), memberOptionFromMap(markChatroomMemberWithAction$lambda$58$lambda$57(mapB))).setCallback(new NimResultContinuationCallback(muVar, new e31<ChatRoomMember, NimResult<ChatRoomMember>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$markChatroomMemberWithAction$2$1
            @Override // defpackage.e31
            public final NimResult<ChatRoomMember> invoke(ChatRoomMember chatRoomMember) {
                return new NimResult<>(chatRoomMember != null ? 0 : -1, chatRoomMember, null, new e31<ChatRoomMember, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$markChatroomMemberWithAction$2$1.1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChatRoomMember chatRoomMember2) {
                        pn1.f(chatRoomMember2, "it");
                        return ExtensionsKt.toMap(chatRoomMember2);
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
    public static final boolean markChatroomMemberWithAction$lambda$58$lambda$56(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[30].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> markChatroomMemberWithAction$lambda$58$lambda$57(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[31].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MemberOption memberOptionFromMap(Map<String, ?> map) {
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$memberOptionFromMap$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        MemberOption memberOption = new MemberOption(memberOptionFromMap$lambda$59(mapB), memberOptionFromMap$lambda$60(mapB));
        memberOption.setNotifyExtension(memberOptionFromMap$lambda$61(mapB));
        return memberOption;
    }

    private static final String memberOptionFromMap$lambda$59(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[32].getName());
    }

    private static final String memberOptionFromMap$lambda$60(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[33].getName());
    }

    private static final Map<String, Object> memberOptionFromMap$lambda$61(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[34].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeChatroomMessage() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07731(null)), new C07742(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeChatroomMessageAttachmentProgress() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07751(null)), new C07762(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeChatroomMessageStatus() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07771(null)), new C07782(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeKickOutEvent() {
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(kotlinx.coroutines.flow.c.d(new C07791(null)), new C07802(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeOnlineStatusEvent() {
        final ly0 ly0VarD = kotlinx.coroutines.flow.c.d(new C07811(null));
        kotlinx.coroutines.flow.c.y(kotlinx.coroutines.flow.c.A(new ly0<ChatRoomStatusChangeData>() { // from class: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1

            /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements my0<ChatRoomStatusChangeData> {
                final /* synthetic */ my0 $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1$2$1, reason: invalid class name */
                @j90(c = "com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1$2", f = "FLTChatroomService.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(o40 o40Var) {
                        super(o40Var);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(my0 my0Var) {
                    this.$this_unsafeFlow$inlined = my0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.my0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(com.netease.nimlib.sdk.chatroom.model.ChatRoomStatusChangeData r8, defpackage.o40 r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1$2$1 r0 = (com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1$2$1 r0 = new com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        defpackage.p83.b(r9)
                        goto L79
                    L29:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L31:
                        defpackage.p83.b(r9)
                        my0 r9 = r7.$this_unsafeFlow$inlined
                        r2 = r8
                        com.netease.nimlib.sdk.chatroom.model.ChatRoomStatusChangeData r2 = (com.netease.nimlib.sdk.chatroom.model.ChatRoomStatusChangeData) r2
                        r4 = 8
                        com.netease.nimlib.sdk.StatusCode[] r4 = new com.netease.nimlib.sdk.StatusCode[r4]
                        r5 = 0
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.CONNECTING
                        r4[r5] = r6
                        com.netease.nimlib.sdk.StatusCode r5 = com.netease.nimlib.sdk.StatusCode.LOGINING
                        r4[r3] = r5
                        r5 = 2
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.LOGINED
                        r4[r5] = r6
                        r5 = 3
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.NET_BROKEN
                        r4[r5] = r6
                        r5 = 4
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.UNLOGIN
                        r4[r5] = r6
                        r5 = 5
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.FORBIDDEN
                        r4[r5] = r6
                        r5 = 6
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.VER_ERROR
                        r4[r5] = r6
                        r5 = 7
                        com.netease.nimlib.sdk.StatusCode r6 = com.netease.nimlib.sdk.StatusCode.PWD_ERROR
                        r4[r5] = r6
                        java.util.List r4 = kotlin.collections.m.m(r4)
                        com.netease.nimlib.sdk.StatusCode r2 = r2.status
                        boolean r2 = r4.contains(r2)
                        if (r2 == 0) goto L79
                        r0.label = r3
                        java.lang.Object r8 = r9.emit(r8, r0)
                        if (r8 != r1) goto L79
                        return r1
                    L79:
                        k34 r8 = defpackage.k34.f23233a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.services.FLTChatroomService$observeOnlineStatusEvent$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, o40):java.lang.Object");
                }
            }

            @Override // defpackage.ly0
            public Object collect(my0<? super ChatRoomStatusChangeData> my0Var, o40 o40Var) {
                Object objCollect = ly0VarD.collect(new AnonymousClass2(my0Var), o40Var);
                return objCollect == kotlin.coroutines.intrinsics.b.d() ? objCollect : k34.f23233a;
            }
        }, new C07823(null)), getNimCore().getLifeCycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object pollChatroomQueueEntry(Map<String, ?> map, o40<? super NimResult<Entry<String, String>>> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$pollChatroomQueueEntry$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        if (TextUtils.isEmpty(pollChatroomQueueEntry$lambda$73$lambda$71(mapB))) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(414, null, LocalError.paramErrorTip, null, 8, null)));
        } else {
            getChatroomService().pollQueue(pollChatroomQueueEntry$lambda$73$lambda$71(mapB), pollChatroomQueueEntry$lambda$73$lambda$72(mapB)).setCallback(new NimResultContinuationCallback(muVar, new e31<Entry<String, String>, NimResult<Entry<String, String>>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$pollChatroomQueueEntry$2$1
                @Override // defpackage.e31
                public final NimResult<Entry<String, String>> invoke(Entry<String, String> entry) {
                    return new NimResult<>(0, entry, null, new e31<Entry<String, String>, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$pollChatroomQueueEntry$2$1.1
                        @Override // defpackage.e31
                        public final Map<String, Object> invoke(Entry<String, String> entry2) {
                            pn1.f(entry2, "it");
                            return b0.k(k14.a("key", entry2.key), k14.a("value", entry2.value));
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
    public static final String pollChatroomQueueEntry$lambda$73$lambda$71(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[39].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pollChatroomQueueEntry$lambda$73$lambda$72(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[40].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendMessage(Map<String, ?> map, o40<? super NimResult<ChatRoomMessage>> o40Var) {
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        MessageHelper messageHelper = MessageHelper.INSTANCE;
        Object obj = map.get("message");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        final ChatRoomMessage chatRoomMessageConvertChatroomMessage = messageHelper.convertChatroomMessage((Map) obj);
        ChatRoomService chatroomService = getChatroomService();
        Object objA = map.get(BaseMonitor.COUNT_POINT_RESEND);
        if (objA == null) {
            objA = rp.a(false);
        }
        pn1.d(objA, "null cannot be cast to non-null type kotlin.Boolean");
        chatroomService.sendMessage(chatRoomMessageConvertChatroomMessage, ((Boolean) objA).booleanValue()).setCallback(new RequestCallback<Void>() { // from class: com.netease.nimflutter.services.FLTChatroomService$sendMessage$2$2
            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onException(Throwable th) {
                lu<NimResult<ChatRoomMessage>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onFailed(int i) {
                lu<NimResult<ChatRoomMessage>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
            }

            @Override // com.netease.nimlib.sdk.RequestCallback
            public void onSuccess(Void r9) {
                chatRoomMessageConvertChatroomMessage.setStatus(MsgStatusEnum.success);
                lu<NimResult<ChatRoomMessage>> luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(new NimResult(0, chatRoomMessageConvertChatroomMessage, null, new e31<ChatRoomMessage, Map<String, ? extends Object>>() { // from class: com.netease.nimflutter.services.FLTChatroomService$sendMessage$2$2$onSuccess$1
                    @Override // defpackage.e31
                    public final Map<String, Object> invoke(ChatRoomMessage chatRoomMessage) {
                        pn1.f(chatRoomMessage, "it");
                        return ExtensionsKt.toMap(chatRoomMessage);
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
    public final Object updateChatroomInfo(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$updateChatroomInfo$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        ChatRoomUpdateInfo chatRoomUpdateInfo = new ChatRoomUpdateInfo();
        Object obj = updateChatroomInfo$lambda$33$lambda$31(mapB).get("name");
        chatRoomUpdateInfo.setName(obj instanceof String ? (String) obj : null);
        Object obj2 = updateChatroomInfo$lambda$33$lambda$31(mapB).get("announcement");
        chatRoomUpdateInfo.setAnnouncement(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = updateChatroomInfo$lambda$33$lambda$31(mapB).get("broadcastUrl");
        chatRoomUpdateInfo.setBroadcastUrl(obj3 instanceof String ? (String) obj3 : null);
        Object obj4 = updateChatroomInfo$lambda$33$lambda$31(mapB).get("extension");
        chatRoomUpdateInfo.setExtension(obj4 instanceof Map ? (Map) obj4 : null);
        Object obj5 = updateChatroomInfo$lambda$33$lambda$31(mapB).get("queueModificationLevel");
        chatRoomUpdateInfo.setQueueLevel(pn1.a("manager", obj5 instanceof String ? (String) obj5 : null) ? 1 : 0);
        ChatRoomService chatroomService = getChatroomService();
        String strUpdateChatroomInfo$lambda$33$lambda$29 = updateChatroomInfo$lambda$33$lambda$29(mapB);
        boolean zUpdateChatroomInfo$lambda$33$lambda$30 = updateChatroomInfo$lambda$33$lambda$30(mapB);
        Object obj6 = map.get("notifyExtension");
        chatroomService.updateRoomInfo(strUpdateChatroomInfo$lambda$33$lambda$29, chatRoomUpdateInfo, zUpdateChatroomInfo$lambda$33$lambda$30, obj6 instanceof Map ? (Map) obj6 : null).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updateChatroomInfo$lambda$33$lambda$29(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[11].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateChatroomInfo$lambda$33$lambda$30(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[12].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> updateChatroomInfo$lambda$33$lambda$31(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[13].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateChatroomMyMemberInfo(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$updateChatroomMyMemberInfo$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        ChatRoomMemberUpdate chatRoomMemberUpdate = new ChatRoomMemberUpdate();
        chatRoomMemberUpdate.setNick((String) updateChatroomMyMemberInfo$lambda$47$lambda$43(mapB).get("nickname"));
        chatRoomMemberUpdate.setAvatar((String) updateChatroomMyMemberInfo$lambda$47$lambda$43(mapB).get("avatar"));
        chatRoomMemberUpdate.setExtension((Map) updateChatroomMyMemberInfo$lambda$47$lambda$43(mapB).get("extension"));
        Boolean bool = (Boolean) updateChatroomMyMemberInfo$lambda$47$lambda$43(mapB).get("needSave");
        chatRoomMemberUpdate.setNeedSave(bool != null ? bool.booleanValue() : false);
        getChatroomService().updateMyRoomRole(updateChatroomMyMemberInfo$lambda$47$lambda$42(mapB), chatRoomMemberUpdate, updateChatroomMyMemberInfo$lambda$47$lambda$45(mapB), updateChatroomMyMemberInfo$lambda$47$lambda$46(mapB)).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updateChatroomMyMemberInfo$lambda$47$lambda$42(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[20].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> updateChatroomMyMemberInfo$lambda$47$lambda$43(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[21].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateChatroomMyMemberInfo$lambda$47$lambda$45(Map<String, ? extends Object> map) {
        return ((Boolean) z.a(map, $$delegatedProperties[22].getName())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> updateChatroomMyMemberInfo$lambda$47$lambda$46(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[23].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateChatroomQueueEntry(Map<String, ?> map, o40<? super NimResult> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.services.FLTChatroomService$updateChatroomQueueEntry$2$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        Object obj = updateChatroomQueueEntry$lambda$77$lambda$75(mapB).get("key");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        String str2 = (String) updateChatroomQueueEntry$lambda$77$lambda$75(mapB).get("value");
        Object objA = map.get("isTransient");
        if (objA == null) {
            objA = rp.a(false);
        }
        pn1.d(objA, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        if (TextUtils.isEmpty(updateChatroomQueueEntry$lambda$77$lambda$74(mapB))) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(new NimResult(414, null, LocalError.paramErrorTip, null, 8, null)));
        } else {
            getChatroomService().updateQueueEx(updateChatroomQueueEntry$lambda$77$lambda$74(mapB), str, str2, zBooleanValue).setCallback(new NimResultContinuationCallbackOfNothing(muVar));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updateChatroomQueueEntry$lambda$77$lambda$74(Map<String, ? extends Object> map) {
        return (String) z.a(map, $$delegatedProperties[41].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> updateChatroomQueueEntry$lambda$77$lambda$75(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[42].getName());
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
