package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class sw4 {

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f26330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f26331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ bf1 f26332c;

        a(Context context, Intent intent, bf1 bf1Var) {
            this.f26330a = context;
            this.f26331b = intent;
            this.f26332c = bf1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<zk> listB = by4.b(this.f26330a, this.f26331b);
            if (listB == null) {
                return;
            }
            for (zk zkVar : listB) {
                if (zkVar != null) {
                    for (cy4 cy4Var : b25.o().t()) {
                        if (cy4Var != null) {
                            cy4Var.a(this.f26330a, zkVar, this.f26332c);
                        }
                    }
                }
            }
        }
    }

    public static void a(Context context, Intent intent, bf1 bf1Var) {
        if (context == null) {
            dy4.b("context is null , please check param of parseIntent()");
            return;
        }
        if (intent == null) {
            dy4.b("intent is null , please check param of parseIntent()");
        } else if (bf1Var == null) {
            dy4.b("callback is null , please check param of parseIntent()");
        } else {
            h55.a(new a(context, intent, bf1Var));
        }
    }
}
