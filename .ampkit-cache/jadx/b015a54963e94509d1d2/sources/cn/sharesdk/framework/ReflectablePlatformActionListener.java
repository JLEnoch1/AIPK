package cn.sharesdk.framework;

import android.os.Handler;
import android.os.Message;
import com.mob.tools.utils.UIHandler;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ReflectablePlatformActionListener implements PlatformActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler.Callback f2644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2645c;
    private Handler.Callback d;
    private int e;
    private Handler.Callback f;

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onCancel(Platform platform, int i) {
        if (this.f != null) {
            Message message = new Message();
            message.what = this.e;
            message.obj = new Object[]{platform, Integer.valueOf(i)};
            UIHandler.sendMessage(message, this.f);
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onComplete(Platform platform, int i, HashMap<String, Object> map) {
        if (this.f2644b != null) {
            Message message = new Message();
            message.what = this.f2643a;
            message.obj = new Object[]{platform, Integer.valueOf(i), map};
            UIHandler.sendMessage(message, this.f2644b);
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onError(Platform platform, int i, Throwable th) {
        if (this.d != null) {
            Message message = new Message();
            message.what = this.f2645c;
            message.obj = new Object[]{platform, Integer.valueOf(i), th};
            UIHandler.sendMessage(message, this.d);
        }
    }

    public void setOnCancelCallback(int i, Handler.Callback callback) {
        this.e = i;
        this.f = callback;
    }

    public void setOnCompleteCallback(int i, Handler.Callback callback) {
        this.f2643a = i;
        this.f2644b = callback;
    }

    public void setOnErrorCallback(int i, Handler.Callback callback) {
        this.f2645c = i;
        this.d = callback;
    }
}
