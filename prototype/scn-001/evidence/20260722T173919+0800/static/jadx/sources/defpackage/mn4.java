package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class mn4 implements cy4 {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oq4 f24284a;

        a(oq4 oq4Var) {
            this.f24284a = oq4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            mn4.this.b(this.f24284a, b25.o());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(oq4 oq4Var, b25 b25Var) {
        String str;
        if (oq4Var == null) {
            str = "message is null , please check param of parseCommandMessage(2)";
        } else if (b25Var == null) {
            str = "pushService is null , please check param of parseCommandMessage(2)";
        } else {
            if (b25Var.u() != null) {
                int iE = oq4Var.e();
                if (iE == 12289) {
                    if (oq4Var.i() == 0) {
                        b25Var.j(oq4Var.g());
                    }
                    b25Var.u().onRegister(oq4Var.i(), oq4Var.g());
                    return;
                } else {
                    if (iE == 12290) {
                        b25Var.u().onUnRegister(oq4Var.i());
                        return;
                    }
                    if (iE == 12298) {
                        b25Var.u().onSetPushTime(oq4Var.i(), oq4Var.g());
                        return;
                    } else if (iE == 12306) {
                        b25Var.u().onGetPushStatus(oq4Var.i(), p65.a(oq4Var.g()));
                        return;
                    } else {
                        if (iE != 12309) {
                            return;
                        }
                        b25Var.u().onGetNotificationStatus(oq4Var.i(), p65.a(oq4Var.g()));
                        return;
                    }
                }
            }
            str = "pushService.getPushCallback() is null , please check param of parseCommandMessage(2)";
        }
        dy4.b(str);
    }

    @Override // defpackage.cy4
    public void a(Context context, zk zkVar, bf1 bf1Var) {
        if (zkVar != null && zkVar.getType() == 4105) {
            oq4 oq4Var = (oq4) zkVar;
            dy4.a("mcssdk-CallBackResultProcessor:" + oq4Var.toString());
            h55.b(new a(oq4Var));
        }
    }
}
