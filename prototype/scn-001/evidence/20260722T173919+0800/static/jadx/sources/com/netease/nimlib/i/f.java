package com.netease.nimlib.i;

import android.os.Handler;
import android.text.TextUtils;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.auth.AuthServiceObserver;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginService;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriendListener;
import com.netease.nimlib.sdk.v2.friend.V2NIMFriendService;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageListener;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageService;
import com.netease.nimlib.sdk.v2.notification.V2NIMNotificationListener;
import com.netease.nimlib.sdk.v2.notification.V2NIMNotificationService;
import com.netease.nimlib.sdk.v2.user.V2NIMUserListener;
import com.netease.nimlib.sdk.v2.user.V2NIMUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<Observer>> f15176a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f15177b;

    public f(Handler handler) {
        this.f15177b = new d(handler);
    }

    public boolean a(a aVar) {
        Object[] objArrH;
        String strF = aVar.f();
        if (com.netease.nimlib.c.n() && aVar.g().getDeclaringClass() == V2NIMLoginService.class) {
            if (TextUtils.equals(strF, "addLoginListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMLoginListener)) {
                c.a((V2NIMLoginListener) aVar.h()[0]);
                return true;
            }
            if (TextUtils.equals(strF, "removeLoginListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMLoginListener)) {
                c.b((V2NIMLoginListener) aVar.h()[0]);
                return true;
            }
            if (TextUtils.equals(strF, "addLoginDetailListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMLoginDetailListener)) {
                c.a((V2NIMLoginDetailListener) aVar.h()[0]);
                return true;
            }
            if (TextUtils.equals(strF, "removeLoginDetailListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMLoginDetailListener)) {
                c.b((V2NIMLoginDetailListener) aVar.h()[0]);
                return true;
            }
        }
        if (com.netease.nimlib.c.m()) {
            if (aVar.g().getDeclaringClass() == V2NIMMessageService.class) {
                if (TextUtils.equals(strF, "addMessageListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMMessageListener)) {
                    c.a((V2NIMMessageListener) aVar.h()[0]);
                    return true;
                }
                if (TextUtils.equals(strF, "removeMessageListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMMessageListener)) {
                    c.b((V2NIMMessageListener) aVar.h()[0]);
                    return true;
                }
            } else if (aVar.g().getDeclaringClass() == V2NIMNotificationService.class) {
                if (TextUtils.equals(strF, "addNotificationListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMNotificationListener)) {
                    c.a((V2NIMNotificationListener) aVar.h()[0]);
                    return true;
                }
                if (TextUtils.equals(strF, "removeNotificationListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMNotificationListener)) {
                    c.b((V2NIMNotificationListener) aVar.h()[0]);
                    return true;
                }
            } else if (aVar.g().getDeclaringClass() == V2NIMUserService.class) {
                if (TextUtils.equals(strF, "addUserListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMUserListener)) {
                    c.a((V2NIMUserListener) aVar.h()[0]);
                    return true;
                }
                if (TextUtils.equals(strF, "removeUserListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMUserListener)) {
                    c.b((V2NIMUserListener) aVar.h()[0]);
                    return true;
                }
            } else if (aVar.g().getDeclaringClass() == V2NIMFriendService.class) {
                if (TextUtils.equals(strF, "addFriendListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMFriendListener)) {
                    c.a((V2NIMFriendListener) aVar.h()[0]);
                    return true;
                }
                if (TextUtils.equals(strF, "removeFriendListener") && aVar.h().length == 1 && (aVar.h()[0] instanceof V2NIMFriendListener)) {
                    c.b((V2NIMFriendListener) aVar.h()[0]);
                    return true;
                }
            }
        }
        if ((aVar.g().getDeclaringClass().getAnnotation(e.class) != null || aVar.g().getAnnotation(e.class) != null) && (objArrH = aVar.h()) != null && objArrH.length == 2) {
            Object obj = objArrH[0];
            if (obj instanceof Observer) {
                Object obj2 = objArrH[1];
                if (obj2 instanceof Boolean) {
                    Observer observer = (Observer) obj;
                    Boolean bool = (Boolean) obj2;
                    if (com.netease.nimlib.c.n() && aVar.g().getDeclaringClass() == AuthServiceObserver.class) {
                        com.netease.nimlib.log.c.b.a.f("ObserverManager", String.format("register AuthServiceObserver %s %s in V2", observer, bool));
                        return false;
                    }
                    if (bool.booleanValue()) {
                        a(aVar.e(), observer);
                        this.f15177b.a(aVar.e(), observer);
                    } else {
                        b(aVar.e(), observer);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public boolean b(a aVar) {
        ArrayList arrayList;
        List<Observer> list = this.f15176a.get(aVar.e());
        if (list == null) {
            return false;
        }
        synchronized (list) {
            arrayList = new ArrayList(list);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onEvent(aVar.h()[0]);
        }
        return true;
    }

    private void b(String str, Observer observer) {
        List<Observer> list = this.f15176a.get(str);
        if (list != null) {
            synchronized (list) {
                list.remove(observer);
            }
            a(false, str);
        }
    }

    private void a(String str, Observer observer) {
        List<Observer> arrayList = this.f15176a.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f15176a.put(str, arrayList);
        }
        synchronized (arrayList) {
            if (arrayList.contains(observer)) {
                return;
            }
            arrayList.add(observer);
            a(true, str);
        }
    }

    private void a(boolean z, String str) {
        StringBuilder sb = new StringBuilder("ObserverManager ");
        sb.append(z ? "add " : "remove ");
        sb.append(str);
        com.netease.nimlib.log.c.b.a.N(sb.toString());
    }
}
