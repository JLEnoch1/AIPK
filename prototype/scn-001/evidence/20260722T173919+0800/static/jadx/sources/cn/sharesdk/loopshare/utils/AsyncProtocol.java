package cn.sharesdk.loopshare.utils;

import android.os.Handler;
import android.os.Message;
import cn.sharesdk.loopshare.beans.ConfigData;
import cn.sharesdk.loopshare.beans.LogData;
import cn.sharesdk.loopshare.beans.SceneData;
import cn.sharesdk.loopshare.utils.AsyncProtocol;
import com.mob.tools.RxMob;
import com.mob.tools.utils.UIHandler;

/* JADX INFO: loaded from: classes.dex */
public class AsyncProtocol {

    /* JADX INFO: renamed from: cn.sharesdk.loopshare.utils.AsyncProtocol$1, reason: invalid class name */
    static class AnonymousClass1 extends RxMob.QuickSubscribe<ConfigData> {
        AnonymousClass1() {
        }

        @Override // com.mob.tools.RxMob.QuickSubscribe
        protected void doNext(RxMob.Subscriber<ConfigData> subscriber) throws Throwable {
            subscriber.onNext(e.a());
        }
    }

    /* JADX INFO: renamed from: cn.sharesdk.loopshare.utils.AsyncProtocol$2, reason: invalid class name */
    static class AnonymousClass2 extends RxMob.Subscriber<ConfigData> {
        final /* synthetic */ DataListener val$l;

        AnonymousClass2(DataListener dataListener) {
            this.val$l = dataListener;
        }

        @Override // com.mob.tools.RxMob.Subscriber
        public void onNext(ConfigData configData) {
            DataListener dataListener = this.val$l;
            if (dataListener != null) {
                dataListener.onReceiveData(configData);
            }
        }
    }

    /* JADX INFO: renamed from: cn.sharesdk.loopshare.utils.AsyncProtocol$3, reason: invalid class name */
    static class AnonymousClass3 extends RxMob.QuickSubscribe<SceneData> {
        final /* synthetic */ String val$linkId;

        AnonymousClass3(String str) {
            this.val$linkId = str;
        }

        @Override // com.mob.tools.RxMob.QuickSubscribe
        protected void doNext(RxMob.Subscriber<SceneData> subscriber) {
            subscriber.onNext(e.a(this.val$linkId));
        }
    }

    /* JADX INFO: renamed from: cn.sharesdk.loopshare.utils.AsyncProtocol$4, reason: invalid class name */
    static class AnonymousClass4 extends RxMob.Subscriber<SceneData> {
        final /* synthetic */ DataListener val$l;

        AnonymousClass4(DataListener dataListener) {
            this.val$l = dataListener;
        }

        @Override // com.mob.tools.RxMob.Subscriber
        public void onNext(SceneData sceneData) {
            DataListener dataListener = this.val$l;
            if (dataListener != null) {
                dataListener.onReceiveData(sceneData);
            }
        }
    }

    public interface DataListener<T> {
        void onReceiveData(T t);
    }

    public interface OnGetConfigListener {
        void onConfig(int i, ConfigData configData);
    }

    public interface OnGetSceneListner {
        void onScene(int i, SceneData sceneData);
    }

    public static abstract class a<T> implements DataListener<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f2906a;

        public boolean a() {
            if (this.f2906a) {
                return false;
            }
            this.f2906a = true;
            return true;
        }

        public boolean b() {
            return this.f2906a;
        }

        @Override // cn.sharesdk.loopshare.utils.AsyncProtocol.DataListener
        public void onReceiveData(T t) {
            this.f2906a = false;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2907a = 3;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2909c;
        private String d;

        public b(String str, int i, int i2) {
            this.d = str;
            this.f2908b = i;
            this.f2909c = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (this.f2907a > 0) {
                UIHandler.sendEmptyMessageDelayed(1000, 30000L, new Handler.Callback() { // from class: cn.sharesdk.loopshare.utils.AsyncProtocol.b.1
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        b.this.a();
                        return false;
                    }
                });
            }
        }

        public void a() {
            int i = this.f2907a;
            if (i > 0) {
                this.f2907a = i - 1;
                RxMob.Subscribable subscribableCreate = RxMob.create(new RxMob.QuickSubscribe<LogData>() { // from class: cn.sharesdk.loopshare.utils.AsyncProtocol$UploadTask$1
                    @Override // com.mob.tools.RxMob.QuickSubscribe
                    protected void doNext(RxMob.Subscriber<LogData> subscriber) throws Throwable {
                        String str = this.this$0.d;
                        AsyncProtocol.b bVar = this.this$0;
                        subscriber.onNext(e.a(str, bVar.f2908b, bVar.f2909c));
                    }
                });
                subscribableCreate.subscribeOn(RxMob.Thread.NEW_THREAD);
                subscribableCreate.observeOn(RxMob.Thread.IMMEDIATE);
                subscribableCreate.subscribe(new RxMob.Subscriber<LogData>() { // from class: cn.sharesdk.loopshare.utils.AsyncProtocol$UploadTask$2
                    private void onEnd(LogData logData) {
                        if (logData == null || 200 != logData.h()) {
                            this.this$0.b();
                        }
                    }

                    @Override // com.mob.tools.RxMob.Subscriber
                    public void onError(Throwable th) {
                        onEnd(null);
                    }

                    @Override // com.mob.tools.RxMob.Subscriber
                    public void onNext(LogData logData) {
                        onEnd(logData);
                    }
                });
            }
        }
    }

    public static ConfigData a() {
        return e.b();
    }

    public static void b() {
        a(0, null);
    }

    public static void a(String str, int i, int i2) {
        new b(str, i, i2).a();
    }

    public static void a(final int i, final DataListener<SceneData> dataListener) {
        RxMob.Subscribable subscribableCreate = RxMob.create(new RxMob.QuickSubscribe<SceneData>() { // from class: cn.sharesdk.loopshare.utils.AsyncProtocol.5
            @Override // com.mob.tools.RxMob.QuickSubscribe
            protected void doNext(RxMob.Subscriber<SceneData> subscriber) {
                subscriber.onNext(e.a(i));
            }
        });
        subscribableCreate.subscribeOn(RxMob.Thread.NEW_THREAD);
        subscribableCreate.observeOn(RxMob.Thread.IMMEDIATE);
        subscribableCreate.subscribe(new RxMob.Subscriber<SceneData>() { // from class: cn.sharesdk.loopshare.utils.AsyncProtocol.6
            @Override // com.mob.tools.RxMob.Subscriber
            public void onNext(SceneData sceneData) {
                DataListener dataListener2 = dataListener;
                if (dataListener2 != null) {
                    dataListener2.onReceiveData(sceneData);
                }
            }
        });
    }
}
