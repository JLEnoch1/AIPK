package com.netease.nimlib.log;

import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.framework.common.ContainerUtils;
import com.netease.nimlib.e;
import com.netease.nimlib.j;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.taobao.accs.common.Constants;
import java.util.Collection;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.log.c.b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f15378b;

    public static void A(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q(Constants.KEY_MODE), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void B(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("api"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void C(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("api"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void D(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("room_net"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void E(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("room_net"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void F(String str) {
        com.netease.nimlib.log.c.b.a.c().c(com.netease.nimlib.log.c.b.a.Q("room_net"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void G(String str) {
        if (f15378b <= 3) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("statics"), com.netease.nimlib.log.c.b.a.R(str));
        }
    }

    public static void H(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("statics"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void I(String str) {
        if (f15378b <= 3) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("debug"), com.netease.nimlib.log.c.b.a.R(str));
        }
    }

    public static void J(String str) {
        if (f15378b <= 3) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("protocol"), com.netease.nimlib.log.c.b.a.R(str));
        }
    }

    public static void K(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("highAvailable"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void L(String str) {
        if (f15378b <= 2) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("syncOpt"), str);
        }
    }

    public static void M(String str) {
        if (f15378b <= 3) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("ABTest"), com.netease.nimlib.log.c.b.a.R(str));
        }
    }

    public static void a(boolean z, String str, int i, boolean z2) {
        f15377a = z;
        f15378b = i;
        String str2 = j.b() ? "ui" : j.a() ? "push" : null;
        String str3 = z ? j.b() ? "nim_sdk_ui.mlog" : "nim_sdk_push.mlog" : "nim_sdk.log";
        if (z) {
            com.netease.nimlib.log.c.b.b.b(str2, str, str3, i, j.b() ? 16777216 : 8388608, j.b() ? 8388608 : 4194304, z2, null);
        } else {
            com.netease.nimlib.log.c.b.b.a(str2, str, str3, i, 25165824, 8388608, z2, null);
        }
    }

    public static void b(String str, Throwable th) {
        com.netease.nimlib.log.c.b.a.c().c(com.netease.nimlib.log.c.b.a.Q("core"), com.netease.nimlib.log.c.b.a.R(str), th);
    }

    public static void c(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("cp"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void d(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q(AgooConstants.MESSAGE_LOCAL), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void e(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("remote"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void f(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("im_packet"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void g(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("room"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void h(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("QChat"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void i(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("room"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void j(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("room_packet"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void k(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q(AgooConstants.MESSAGE_NOTIFICATION), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void l(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("mix_push"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void m(String str) {
        com.netease.nimlib.log.c.b.a.c().c(com.netease.nimlib.log.c.b.a.Q("mix_push"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void n(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("qchat_mix_push"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void o(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("mix_push"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void p(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("qchat_push"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void q(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q(Constants.SEND_TYPE_RES), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void r(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q(Constants.SEND_TYPE_RES), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void s(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q(MediaFormat.KEY_AUDIO), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void t(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("network"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void u(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("db"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void v(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("db"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void w(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("stat"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void x(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("ipc"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void y(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("session_ack"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void z(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("framework"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void b(String str) {
        com.netease.nimlib.log.c.b.a.c().a(com.netease.nimlib.log.c.b.a.Q("cp"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void c(String str, Throwable th) {
        com.netease.nimlib.log.c.b.a.c().c(com.netease.nimlib.log.c.b.a.Q("QChat"), com.netease.nimlib.log.c.b.a.R(str), th);
    }

    public static void d(String str, Throwable th) {
        com.netease.nimlib.log.c.b.a.c().c(com.netease.nimlib.log.c.b.a.Q("db"), com.netease.nimlib.log.c.b.a.R(str), th);
    }

    public static boolean a() {
        return f15377a;
    }

    public static void a(String str) {
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("ui"), com.netease.nimlib.log.c.b.a.R(str));
    }

    public static void a(String str, Throwable th) {
        com.netease.nimlib.log.c.b.a.c().c(com.netease.nimlib.log.c.b.a.Q("ui"), com.netease.nimlib.log.c.b.a.R(str), th);
    }

    public static void a(String str, String str2) {
        if (f15378b <= 3) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q(str), com.netease.nimlib.log.c.b.a.R(str2));
        }
    }

    public static void a(IMMessage iMMessage) {
        if (f15378b <= 3) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("debug"), com.netease.nimlib.log.c.b.a.R("message = " + com.netease.nimlib.j.a.a(iMMessage, e.b())));
        }
    }

    public static void a(com.netease.nimlib.push.packet.a aVar) {
        if (f15378b > 3 || aVar == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("protocol"), aVar.toString());
    }

    public static void a(String str, int i, int i2, String str2) {
        String str3;
        if (f15378b <= 3) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                str3 = str + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            } else {
                str3 = "";
            }
            sb.append(str3);
            sb.append("[");
            sb.append(i);
            sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(i2);
            sb.append("],");
            sb.append(str2);
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("protocol"), com.netease.nimlib.log.c.b.a.R(sb.toString()));
        }
    }

    public static void a(int i, int i2, String str) {
        if (f15378b <= 3) {
            a((String) null, i, i2, str);
        }
    }

    public static void a(String str, int i, int i2, String str2, c cVar) {
        String str3;
        if (f15378b <= 3) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                str3 = str + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            } else {
                str3 = "";
            }
            sb.append(str3);
            sb.append("[");
            sb.append(i);
            sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(i2);
            sb.append("],");
            sb.append(str2);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(cVar);
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("protocol"), com.netease.nimlib.log.c.b.a.R(sb.toString()));
        }
    }

    public static void a(int i, int i2, String str, c cVar) {
        if (f15378b <= 3) {
            a((String) null, i, i2, str, cVar);
        }
    }

    public static void a(String str, int i, int i2, String str2, Collection<?> collection) {
        if (f15378b <= 3) {
            String str3 = "";
            if (collection == null) {
                StringBuilder sb = new StringBuilder();
                if (str != null) {
                    str3 = str + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                }
                sb.append(str3);
                sb.append("[");
                sb.append(i);
                sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(i2);
                sb.append("],");
                sb.append(str2);
                sb.append("= null");
                com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("protocol"), com.netease.nimlib.log.c.b.a.R(sb.toString()));
                return;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                jSONArray.put(next != null ? next.toString() : null);
            }
            StringBuilder sb2 = new StringBuilder();
            if (str != null) {
                str3 = str + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            }
            sb2.append(str3);
            sb2.append("[");
            sb2.append(i);
            sb2.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(i2);
            sb2.append("],");
            sb2.append(str2);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(jSONArray.toString());
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("protocol"), com.netease.nimlib.log.c.b.a.R(sb2.toString()));
        }
    }

    public static void a(int i, int i2, String str, Collection<?> collection) {
        if (f15378b <= 3) {
            a((String) null, i, i2, str, collection);
        }
    }

    public static int a(int i, String str, String str2, Throwable th) {
        if (f15378b > i) {
            return 0;
        }
        com.netease.nimlib.log.c.b.a.c().a(i, com.netease.nimlib.log.c.b.a.Q("highAvailable"), com.netease.nimlib.log.c.b.a.g(str, str2), th);
        return 0;
    }

    public static void a(String str, Collection<?> collection) {
        if (f15378b <= 3) {
            if (collection == null) {
                com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("syncOpt"), com.netease.nimlib.log.c.b.a.R(str + "= null"));
                return;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                jSONArray.put(next != null ? next.toString() : null);
            }
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("syncOpt"), com.netease.nimlib.log.c.b.a.R(str + ContainerUtils.KEY_VALUE_DELIMITER + jSONArray));
        }
    }

    public static void a(String str, Object... objArr) {
        if (f15378b <= 2) {
            com.netease.nimlib.log.c.b.a.c().d(com.netease.nimlib.log.c.b.a.Q("syncOpt"), String.format(str, objArr));
        }
    }
}
