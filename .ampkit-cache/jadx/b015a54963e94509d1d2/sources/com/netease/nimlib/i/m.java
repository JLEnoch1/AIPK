package com.netease.nimlib.i;

import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.z;
import com.netease.nimlib.sdk.auth.AuthService;
import com.netease.nimlib.sdk.event.EventSubscribeService;
import com.netease.nimlib.sdk.friend.FriendService;
import com.netease.nimlib.sdk.generic.CustomizedAPIService;
import com.netease.nimlib.sdk.misc.MiscService;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.SystemMessageService;
import com.netease.nimlib.sdk.nos.NosService;
import com.netease.nimlib.sdk.passthrough.PassthroughService;
import com.netease.nimlib.sdk.redpacket.RedPacketService;
import com.netease.nimlib.sdk.robot.RobotService;
import com.netease.nimlib.sdk.settings.SettingsService;
import com.netease.nimlib.sdk.team.TeamService;
import com.netease.nimlib.sdk.test.MockTestService;
import com.netease.nimlib.sdk.uinfo.UserService;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginService;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriendService;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageService;
import com.netease.nimlib.sdk.v2.notification.V2NIMNotificationService;
import com.netease.nimlib.sdk.v2.setting.V2NIMSettingService;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageService;
import com.netease.nimlib.sdk.v2.team.V2NIMTeamService;
import com.netease.nimlib.sdk.v2.user.V2NIMUserService;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f15191a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<i> f15192b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f15193c = com.netease.nimlib.c.b.a.c().a("bk_executor");
    private final Handler d = com.netease.nimlib.c.b.a.c().a("bk_executor_high");

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Method> f15199a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k f15200b;

        public a(Class<?> cls, Class<? extends k> cls2) {
            for (Method method : cls.getDeclaredMethods()) {
                this.f15199a.put(a(method), method);
            }
            try {
                this.f15200b = cls2.newInstance();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        private String a(Method method) {
            StringBuilder sb = new StringBuilder();
            sb.append(method.getName());
            for (Class<?> cls : method.getParameterTypes()) {
                sb.append(HXBridgeUtil.UNDERLINE_STR);
                sb.append(cls.getSimpleName());
            }
            return sb.toString();
        }

        public Object a(l lVar) throws Throwable {
            return this.f15199a.get(a(lVar.g())).invoke(this.f15200b, lVar.h());
        }
    }

    m() {
        a(AuthService.class, com.netease.nimlib.biz.f.a.class);
        a(MsgService.class, com.netease.nimlib.biz.f.g.class);
        a(TeamService.class, com.netease.nimlib.biz.f.n.class);
        a(SystemMessageService.class, com.netease.nimlib.biz.f.m.class);
        a(UserService.class, com.netease.nimlib.biz.f.o.class);
        a(FriendService.class, com.netease.nimlib.biz.f.d.class);
        a(NosService.class, com.netease.nimlib.biz.f.h.class);
        a(SettingsService.class, com.netease.nimlib.biz.f.l.class);
        a(EventSubscribeService.class, com.netease.nimlib.biz.f.c.class);
        a(RobotService.class, com.netease.nimlib.biz.f.k.class);
        a(RedPacketService.class, com.netease.nimlib.biz.f.j.class);
        a(MockTestService.class, com.netease.nimlib.biz.f.f.class);
        a(MiscService.class, com.netease.nimlib.biz.f.e.class);
        a(PassthroughService.class, com.netease.nimlib.biz.f.i.class);
        a(CustomizedAPIService.class, com.netease.nimlib.biz.f.b.class);
        a(V2NIMLoginService.class, com.netease.nimlib.v2.m.d.class);
        a(V2NIMMessageService.class, com.netease.nimlib.v2.m.e.class);
        a(V2NIMNotificationService.class, com.netease.nimlib.v2.m.f.class);
        a(V2NIMStorageService.class, com.netease.nimlib.v2.m.h.class);
        a(V2NIMConversationService.class, com.netease.nimlib.v2.m.c.class);
        a(V2NIMConversationGroupService.class, com.netease.nimlib.v2.m.b.class);
        a(V2NIMTeamService.class, com.netease.nimlib.v2.m.i.class);
        a(V2NIMSettingService.class, com.netease.nimlib.v2.m.g.class);
        a(V2NIMUserService.class, com.netease.nimlib.v2.r.a.class);
        a(V2NIMFriendService.class, com.netease.nimlib.v2.d.b.class);
        for (Map.Entry<Class<?>, Class<? extends k>> entry : com.netease.nimlib.plugin.c.a().c().entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
        com.netease.nimlib.log.c.b.a.d("TransExec", "register service completed, total size=" + this.f15191a.size());
    }

    Handler b(l lVar) {
        return lVar.d() > 0 ? this.d : this.f15193c;
    }

    void c(final l lVar) {
        b(lVar).post(z.a(new Runnable() { // from class: com.netease.nimlib.i.m.2
            @Override // java.lang.Runnable
            public void run() {
                Object objA = m.this.a(lVar);
                if (lVar.b()) {
                    com.netease.nimlib.n.a.a().c(lVar);
                }
                if (objA instanceof i) {
                    synchronized (m.this.f15192b) {
                        m.this.f15192b.put(lVar.c(), (i) objA);
                    }
                }
            }
        }, 2147483647L, new z.a() { // from class: com.netease.nimlib.i.m.3
            @Override // com.netease.nimlib.o.z.a
            public void a(long j) {
                com.netease.nimlib.log.c.b.a.d("TransExec", "execute(elapse=" + j + ") " + lVar);
            }
        }));
    }

    public void d(l lVar) {
        i iVar;
        com.netease.nimlib.log.c.b.a.d("TransExec", "abort " + lVar);
        synchronized (this.f15192b) {
            iVar = this.f15192b.get(lVar.c());
            this.f15192b.remove(lVar.c());
        }
        if (iVar != null) {
            iVar.abort();
        }
        com.netease.nimlib.n.a.a().b(lVar);
    }

    void e(l lVar) {
        synchronized (this.f15192b) {
            this.f15192b.remove(lVar.c());
        }
    }

    public Object a(l lVar) {
        a aVar = this.f15191a.get(lVar.i());
        if (aVar == null) {
            return null;
        }
        k.a(lVar);
        try {
            com.netease.nimlib.log.c.b.a.d("TransExec", "execute " + lVar);
            long jA = z.a();
            if ((aVar.f15200b instanceof V2NIMMessageService) && !TextUtils.equals("addMessageListener", lVar.f()) && !TextUtils.equals("removeMessageListener", lVar.f()) && TextUtils.isEmpty(com.netease.nimlib.e.b())) {
                String str = lVar.g() + " called when no user";
                com.netease.nimlib.log.c.b.a.f("TransExec", str);
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), str).o();
                a(lVar, jA);
                return null;
            }
            if ((aVar.f15200b instanceof V2NIMNotificationService) && !TextUtils.equals("addNotificationListener", lVar.f()) && !TextUtils.equals("removeNotificationListener", lVar.f()) && TextUtils.isEmpty(com.netease.nimlib.e.b())) {
                String str2 = lVar.g() + " called when no user";
                com.netease.nimlib.log.c.b.a.f("TransExec", str2);
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), str2).o();
                a(lVar, jA);
                return null;
            }
            if ((aVar.f15200b instanceof V2NIMUserService) && !TextUtils.equals("addUserListener", lVar.f()) && !TextUtils.equals("removeUserListener", lVar.f()) && TextUtils.isEmpty(com.netease.nimlib.e.b())) {
                String str3 = lVar.g() + " called when no user";
                com.netease.nimlib.log.c.b.a.f("TransExec", str3);
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), str3).o();
                a(lVar, jA);
                return null;
            }
            if ((aVar.f15200b instanceof V2NIMFriendService) && !TextUtils.equals("addFriendListener", lVar.f()) && !TextUtils.equals("removeFriendListener", lVar.f()) && TextUtils.isEmpty(com.netease.nimlib.e.b())) {
                String str4 = lVar.g() + " called when no user";
                com.netease.nimlib.log.c.b.a.f("TransExec", str4);
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), str4).o();
                a(lVar, jA);
                return null;
            }
            if (!(aVar.f15200b instanceof V2NIMSettingService) || TextUtils.equals("addSettingListener", lVar.f()) || TextUtils.equals("removeSettingListener", lVar.f()) || !TextUtils.isEmpty(com.netease.nimlib.e.b())) {
                Object objA = aVar.a(lVar);
                a(lVar, jA);
                return objA;
            }
            String str5 = lVar.g() + " called when no user";
            com.netease.nimlib.log.c.b.a.f("TransExec", str5);
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), str5).o();
            a(lVar, jA);
            return null;
        } catch (Throwable th) {
            th = th;
            try {
                if ((th instanceof InvocationTargetException) && th.getCause() != null) {
                    th = th.getCause();
                }
                com.netease.nimlib.log.c.b.a.b("TransExec", "execute " + lVar + " exception", th);
                lVar.a(th, com.netease.nimlib.v2.f.a(aVar.f15200b)).o();
                return null;
            } finally {
                k.a();
            }
        }
    }

    private static void a(final l lVar, long j) {
        z.a(j, 2147483647L, new z.a() { // from class: com.netease.nimlib.i.m.1
            @Override // com.netease.nimlib.o.z.a
            public void a(long j2) {
                com.netease.nimlib.log.c.b.a.d("TransExec", "execute(cost=" + j2 + ") " + lVar);
            }
        });
    }

    private void a(Class<?> cls, Class<? extends k> cls2) {
        this.f15191a.put(cls.getSimpleName(), new a(cls, cls2));
    }
}
