package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import defpackage.ft4;
import defpackage.w35;
import defpackage.ww4;

/* JADX INFO: loaded from: classes4.dex */
public class a55 implements ServiceConnection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vn4 f1175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f1176c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1174a = new Object();
    public Handler d = null;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 1001) {
                return false;
            }
            Log.e("AIDLSrvConnection", "bind core service time out");
            b bVar = a55.this.f1176c;
            if (bVar == null) {
                return true;
            }
            ((f25) bVar).f20678a.b(8002003);
            return true;
        }
    }

    public interface b {
    }

    public a55(vn4 vn4Var) {
        this.f1175b = vn4Var;
    }

    public final void a() {
        synchronized (this.f1174a) {
            Handler handler = this.d;
            if (handler != null) {
                handler.removeMessages(1001);
                this.d = null;
            }
        }
    }

    public final void b(int i) {
        b bVar = this.f1176c;
        if (bVar != null) {
            ((f25) bVar).f20678a.b(i);
        }
    }

    public final void c(Looper looper) {
        synchronized (this.f1174a) {
            Handler handler = this.d;
            if (handler != null) {
                handler.removeMessages(1001, this.f1174a);
            } else {
                this.d = new Handler(looper, new a());
            }
            Message message = new Message();
            message.what = 1001;
            message.obj = this.f1174a;
            this.d.sendMessageDelayed(message, PushUIConfig.dismissTime);
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onBindingDied.");
        b(8002002);
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onNullBinding, than unBind.");
        a();
        b(8002005);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        w35 c0723a;
        Log.i("AIDLSrvConnection", "enter onServiceConnected.");
        a();
        b bVar = this.f1176c;
        if (bVar != null) {
            f25 f25Var = (f25) bVar;
            int i = w35.a.f27287a;
            if (iBinder == null) {
                c0723a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.push.framework.aidl.IPushInvoke");
                c0723a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof w35)) ? new w35.a.C0723a(iBinder) : (w35) iInterfaceQueryLocalInterface;
            }
            if (c0723a == null) {
                Log.e("PushConnectionClient", "failed to get service as interface, trying to unbind.");
                f25Var.f20678a.b(8002001);
                return;
            }
            f25Var.f20678a.c(c0723a);
            f25Var.f20678a.f24478a.set(3);
            ww4.a aVar = f25Var.f20678a.f24479b;
            if (aVar != null) {
                ft4.a aVar2 = (ft4.a) aVar;
                if (Looper.myLooper() == ft4.this.f21352a.getLooper()) {
                    aVar2.a();
                } else {
                    ft4.this.f21352a.post(new rn4(aVar2));
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onServiceDisconnected.");
        b(8002002);
    }
}
