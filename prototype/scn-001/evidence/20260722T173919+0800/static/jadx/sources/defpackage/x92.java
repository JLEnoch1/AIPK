package defpackage;

import defpackage.y92;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x92 {
    public static MessageCodec<Object> a() {
        return y92.d.f28331a;
    }

    public static /* synthetic */ void b(y92.c cVar, Object obj, BasicMessageChannel.Reply reply) {
        y92.b bVar;
        HashMap map = new HashMap();
        try {
            bVar = (y92.b) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e) {
            map.put("error", y92.b(e));
        }
        if (bVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        cVar.a(bVar);
        map.put("result", null);
        reply.reply(map);
    }

    public static /* synthetic */ void c(y92.c cVar, Object obj, BasicMessageChannel.Reply reply) {
        HashMap map = new HashMap();
        try {
            map.put("result", cVar.isEnabled());
        } catch (Error | RuntimeException e) {
            map.put("error", y92.b(e));
        }
        reply.reply(map);
    }

    public static void d(BinaryMessenger binaryMessenger, final y92.c cVar) {
        BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.WakelockApi.toggle", a());
        if (cVar != null) {
            basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: v92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    x92.b(cVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.WakelockApi.isEnabled", a());
        if (cVar != null) {
            basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: w92
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    x92.c(cVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel2.setMessageHandler(null);
        }
    }
}
