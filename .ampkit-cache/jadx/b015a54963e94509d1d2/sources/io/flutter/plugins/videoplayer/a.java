package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.videoplayer.Messages;
import io.flutter.plugins.videoplayer.a;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a {
    public static MessageCodec<Object> a() {
        return Messages.AndroidVideoPlayerApiCodec.INSTANCE;
    }

    public static /* synthetic */ void b(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            androidVideoPlayerApi.initialize();
            map.put("result", null);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        reply.reply(map);
    }

    public static /* synthetic */ void c(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.CreateMessage createMessage;
        HashMap map = new HashMap();
        try {
            createMessage = (Messages.CreateMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (createMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        map.put("result", androidVideoPlayerApi.create(createMessage));
        reply.reply(map);
    }

    public static /* synthetic */ void d(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.MixWithOthersMessage mixWithOthersMessage;
        HashMap map = new HashMap();
        try {
            mixWithOthersMessage = (Messages.MixWithOthersMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (mixWithOthersMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.setMixWithOthers(mixWithOthersMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void e(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.TextureMessage textureMessage;
        HashMap map = new HashMap();
        try {
            textureMessage = (Messages.TextureMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (textureMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.dispose(textureMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void f(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.LoopingMessage loopingMessage;
        HashMap map = new HashMap();
        try {
            loopingMessage = (Messages.LoopingMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (loopingMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.setLooping(loopingMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void g(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.VolumeMessage volumeMessage;
        HashMap map = new HashMap();
        try {
            volumeMessage = (Messages.VolumeMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (volumeMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.setVolume(volumeMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void h(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.PlaybackSpeedMessage playbackSpeedMessage;
        HashMap map = new HashMap();
        try {
            playbackSpeedMessage = (Messages.PlaybackSpeedMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (playbackSpeedMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.setPlaybackSpeed(playbackSpeedMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void i(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.TextureMessage textureMessage;
        HashMap map = new HashMap();
        try {
            textureMessage = (Messages.TextureMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (textureMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.play(textureMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void j(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.TextureMessage textureMessage;
        HashMap map = new HashMap();
        try {
            textureMessage = (Messages.TextureMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (textureMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        map.put("result", androidVideoPlayerApi.position(textureMessage));
        reply.reply(map);
    }

    public static /* synthetic */ void k(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.PositionMessage positionMessage;
        HashMap map = new HashMap();
        try {
            positionMessage = (Messages.PositionMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (positionMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.seekTo(positionMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void l(Messages.AndroidVideoPlayerApi androidVideoPlayerApi, Object obj, BasicMessageChannel.Reply reply) {
        Messages.TextureMessage textureMessage;
        HashMap map = new HashMap();
        try {
            textureMessage = (Messages.TextureMessage) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", Messages.wrapError(e));
        }
        if (textureMessage == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        androidVideoPlayerApi.pause(textureMessage);
        map.put("result", null);
        reply.reply(map);
    }

    public static void m(BinaryMessenger binaryMessenger, final Messages.AndroidVideoPlayerApi androidVideoPlayerApi) {
        BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.initialize", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: e82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.b(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.create", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: h82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.c(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel2.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.dispose", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: i82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.e(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel3.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.setLooping", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: j82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.f(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel4.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.setVolume", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: k82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.g(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel5.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.setPlaybackSpeed", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: l82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.h(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel6.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.play", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: m82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.i(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel7.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.position", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: n82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.j(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel8.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.seekTo", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.k(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel9.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.pause", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: f82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.l(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel10.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.AndroidVideoPlayerApi.setMixWithOthers", a());
        if (androidVideoPlayerApi != null) {
            basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: g82
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    a.d(androidVideoPlayerApi, obj, reply);
                }
            });
        } else {
            basicMessageChannel11.setMessageHandler(null);
        }
    }
}
