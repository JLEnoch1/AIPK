package defpackage;

import defpackage.p82;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u92 {
    public static /* synthetic */ void a(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.initialize();
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void b(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            map.put("result", gVar.h(p82.a.a((HashMap) obj)).d());
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void c(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.i(p82.c.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void d(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.f(p82.f.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void e(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.a(p82.b.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void f(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.e(p82.h.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void g(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.d(p82.d.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void h(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.c(p82.f.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void i(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            map.put("result", gVar.g(p82.f.a((HashMap) obj)).e());
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void j(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.b(p82.e.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void k(p82.g gVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            gVar.j(p82.f.a((HashMap) obj));
            map.put("result", null);
        } catch (Exception e) {
            map.put("error", p82.b(e));
        }
        reply.reply(map);
    }

    public static void l(BinaryMessenger binaryMessenger, final p82.g gVar) {
        BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.initialize", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: j92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.a(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.create", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: m92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.b(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel2.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.dispose", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: n92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.d(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel3.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.setLooping", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.e(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel4.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.setVolume", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: p92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.f(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel5.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.setPlaybackSpeed", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: q92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.g(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel6.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.play", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: r92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.h(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel7.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.position", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: s92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.i(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel8.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.seekTo", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.j(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel9.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.pause", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: k92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.k(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel10.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.VideoPlayerApi.setMixWithOthers", new StandardMessageCodec());
        if (gVar != null) {
            basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: l92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    u92.c(gVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel11.setMessageHandler(null);
        }
    }
}
