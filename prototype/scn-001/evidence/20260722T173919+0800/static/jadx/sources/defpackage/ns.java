package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import defpackage.p82;
import io.flutter.FlutterInjector;
import io.flutter.Log;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.view.TextureRegistry;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ns implements FlutterPlugin, p82.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f24635b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LongSparseArray<ks> f24634a = new LongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h74 f24636c = new h74();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f24637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BinaryMessenger f24638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f24639c;
        private final b d;
        private final TextureRegistry e;

        a(Context context, BinaryMessenger binaryMessenger, c cVar, b bVar, TextureRegistry textureRegistry) {
            this.f24637a = context;
            this.f24638b = binaryMessenger;
            this.f24639c = cVar;
            this.d = bVar;
            this.e = textureRegistry;
        }

        void f(ns nsVar, BinaryMessenger binaryMessenger) {
            u92.l(binaryMessenger, nsVar);
        }

        void g(BinaryMessenger binaryMessenger) {
            u92.l(binaryMessenger, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        String get(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
        String get(String str);
    }

    private void k() {
        for (int i = 0; i < this.f24634a.size(); i++) {
            this.f24634a.valueAt(i).f();
        }
        this.f24634a.clear();
    }

    @Override // p82.g
    public void a(p82.b bVar) {
        this.f24634a.get(bVar.c().longValue()).o(bVar.b().booleanValue());
    }

    @Override // p82.g
    public void b(p82.e eVar) {
        this.f24634a.get(eVar.c().longValue()).k(eVar.b().intValue());
    }

    @Override // p82.g
    public void c(p82.f fVar) {
        this.f24634a.get(fVar.b().longValue()).j();
    }

    @Override // p82.g
    public void d(p82.d dVar) {
        this.f24634a.get(dVar.c().longValue()).p(dVar.b().doubleValue());
    }

    @Override // p82.g
    public void e(p82.h hVar) {
        this.f24634a.get(hVar.b().longValue()).q(hVar.c().doubleValue());
    }

    @Override // p82.g
    public void f(p82.f fVar) {
        this.f24634a.get(fVar.b().longValue()).f();
        this.f24634a.remove(fVar.b().longValue());
    }

    @Override // p82.g
    public p82.e g(p82.f fVar) {
        ks ksVar = this.f24634a.get(fVar.b().longValue());
        p82.e eVar = new p82.e();
        eVar.d(Long.valueOf(ksVar.g()));
        ksVar.l();
        return eVar;
    }

    @Override // p82.g
    public p82.f h(p82.a aVar) {
        ks ksVar;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = this.f24635b.e.createSurfaceTexture();
        EventChannel eventChannel = new EventChannel(this.f24635b.f24638b, "flutter.io/videoPlayer/videoEvents" + surfaceTextureEntryCreateSurfaceTexture.id());
        if (aVar.b() != null) {
            String str = aVar.e() != null ? this.f24635b.d.get(aVar.b(), aVar.e()) : this.f24635b.f24639c.get(aVar.b());
            ksVar = new ks(this.f24635b.f24637a, eventChannel, surfaceTextureEntryCreateSurfaceTexture, "asset:///" + str, null, null, this.f24636c);
        } else {
            ksVar = new ks(this.f24635b.f24637a, eventChannel, surfaceTextureEntryCreateSurfaceTexture, aVar.f(), aVar.c(), aVar.d(), this.f24636c);
        }
        this.f24634a.put(surfaceTextureEntryCreateSurfaceTexture.id(), ksVar);
        p82.f fVar = new p82.f();
        fVar.c(Long.valueOf(surfaceTextureEntryCreateSurfaceTexture.id()));
        return fVar;
    }

    @Override // p82.g
    public void i(p82.c cVar) {
        this.f24636c.f21767a = cVar.b().booleanValue();
    }

    @Override // p82.g
    public void initialize() {
        k();
    }

    @Override // p82.g
    public void j(p82.f fVar) {
        this.f24634a.get(fVar.b().longValue()).i();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        FlutterInjector flutterInjectorInstance = FlutterInjector.instance();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        final FlutterLoader flutterLoader = flutterInjectorInstance.flutterLoader();
        Objects.requireNonNull(flutterLoader);
        c cVar = new c() { // from class: ls
            @Override // ns.c
            public final String get(String str) {
                return flutterLoader.getLookupKeyForAsset(str);
            }
        };
        final FlutterLoader flutterLoader2 = flutterInjectorInstance.flutterLoader();
        Objects.requireNonNull(flutterLoader2);
        a aVar = new a(applicationContext, binaryMessenger, cVar, new b() { // from class: ms
            @Override // ns.b
            public final String get(String str, String str2) {
                return flutterLoader2.getLookupKeyForAsset(str, str2);
            }
        }, flutterPluginBinding.getTextureRegistry());
        this.f24635b = aVar;
        aVar.f(this, flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        if (this.f24635b == null) {
            Log.wtf("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        this.f24635b.g(flutterPluginBinding.getBinaryMessenger());
        this.f24635b = null;
        initialize();
    }
}
