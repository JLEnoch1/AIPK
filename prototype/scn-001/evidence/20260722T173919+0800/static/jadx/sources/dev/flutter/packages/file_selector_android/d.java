package dev.flutter.packages.file_selector_android;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi;
import dev.flutter.packages.file_selector_android.d;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d {

    /* JADX INFO: Access modifiers changed from: package-private */
    public class a implements GeneratedFileSelectorApi.e<GeneratedFileSelectorApi.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f20151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BasicMessageChannel.Reply f20152b;

        a(ArrayList arrayList, BasicMessageChannel.Reply reply) {
            this.f20151a = arrayList;
            this.f20152b = reply;
        }

        @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void success(GeneratedFileSelectorApi.a aVar) {
            this.f20151a.add(0, aVar);
            this.f20152b.reply(this.f20151a);
        }

        @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.e
        public void error(Throwable th) {
            this.f20152b.reply(GeneratedFileSelectorApi.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class b implements GeneratedFileSelectorApi.e<List<GeneratedFileSelectorApi.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f20153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BasicMessageChannel.Reply f20154b;

        b(ArrayList arrayList, BasicMessageChannel.Reply reply) {
            this.f20153a = arrayList;
            this.f20154b = reply;
        }

        @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void success(List<GeneratedFileSelectorApi.a> list) {
            this.f20153a.add(0, list);
            this.f20154b.reply(this.f20153a);
        }

        @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.e
        public void error(Throwable th) {
            this.f20154b.reply(GeneratedFileSelectorApi.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class c implements GeneratedFileSelectorApi.e<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f20155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BasicMessageChannel.Reply f20156b;

        c(ArrayList arrayList, BasicMessageChannel.Reply reply) {
            this.f20155a = arrayList;
            this.f20156b = reply;
        }

        @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void success(String str) {
            this.f20155a.add(0, str);
            this.f20156b.reply(this.f20155a);
        }

        @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.e
        public void error(Throwable th) {
            this.f20156b.reply(GeneratedFileSelectorApi.a(th));
        }
    }

    @NonNull
    public static MessageCodec<Object> a() {
        return GeneratedFileSelectorApi.c.f20134a;
    }

    public static /* synthetic */ void b(GeneratedFileSelectorApi.b bVar, Object obj, BasicMessageChannel.Reply reply) {
        ArrayList arrayList = (ArrayList) obj;
        bVar.c((String) arrayList.get(0), (GeneratedFileSelectorApi.d) arrayList.get(1), new a(new ArrayList(), reply));
    }

    public static /* synthetic */ void c(GeneratedFileSelectorApi.b bVar, Object obj, BasicMessageChannel.Reply reply) {
        ArrayList arrayList = (ArrayList) obj;
        bVar.a((String) arrayList.get(0), (GeneratedFileSelectorApi.d) arrayList.get(1), new b(new ArrayList(), reply));
    }

    public static void e(@NonNull BinaryMessenger binaryMessenger, @Nullable final GeneratedFileSelectorApi.b bVar) {
        BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FileSelectorApi.openFile", a());
        if (bVar != null) {
            basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: g91
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    d.b(bVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FileSelectorApi.openFiles", a());
        if (bVar != null) {
            basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: h91
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    d.c(bVar, obj, reply);
                }
            });
        } else {
            basicMessageChannel2.setMessageHandler(null);
        }
        BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.FileSelectorApi.getDirectoryPath", a());
        if (bVar != null) {
            basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: i91
                @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                    bVar.b((String) ((ArrayList) obj).get(0), new d.c(new ArrayList(), reply));
                }
            });
        } else {
            basicMessageChannel3.setMessageHandler(null);
        }
    }
}
