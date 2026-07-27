package dev.flutter.packages.file_selector_android;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.PluginRegistry;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c implements GeneratedFileSelectorApi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final f f20139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final e f20140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    ActivityPluginBinding f20141c;

    class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GeneratedFileSelectorApi.e f20142a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(GeneratedFileSelectorApi.e eVar) {
            super(null);
            this.f20142a = eVar;
        }

        @Override // dev.flutter.packages.file_selector_android.c.g
        public void a(int i, @Nullable Intent intent) {
            if (i != -1 || intent == null) {
                this.f20142a.success(null);
                return;
            }
            Uri data = intent.getData();
            GeneratedFileSelectorApi.a aVarH = c.this.h(data);
            if (aVarH != null) {
                this.f20142a.success(aVarH);
                return;
            }
            this.f20142a.error(new Exception("Failed to read file: " + data));
        }
    }

    class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GeneratedFileSelectorApi.e f20144a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(GeneratedFileSelectorApi.e eVar) {
            super(null);
            this.f20144a = eVar;
        }

        @Override // dev.flutter.packages.file_selector_android.c.g
        public void a(int i, @Nullable Intent intent) {
            if (i != -1 || intent == null) {
                this.f20144a.success(new ArrayList());
                return;
            }
            Uri data = intent.getData();
            if (data != null) {
                GeneratedFileSelectorApi.a aVarH = c.this.h(data);
                if (aVarH != null) {
                    this.f20144a.success(Collections.singletonList(aVarH));
                } else {
                    this.f20144a.error(new Exception("Failed to read file: " + data));
                }
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                ArrayList arrayList = new ArrayList(clipData.getItemCount());
                for (int i2 = 0; i2 < clipData.getItemCount(); i2++) {
                    GeneratedFileSelectorApi.a aVarH2 = c.this.h(clipData.getItemAt(i2).getUri());
                    if (aVarH2 == null) {
                        this.f20144a.error(new Exception("Failed to read file: " + data));
                        return;
                    }
                    arrayList.add(aVarH2);
                }
                this.f20144a.success(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: dev.flutter.packages.file_selector_android.c$c, reason: collision with other inner class name */
    class C0667c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GeneratedFileSelectorApi.e f20146a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0667c(GeneratedFileSelectorApi.e eVar) {
            super(null);
            this.f20146a = eVar;
        }

        @Override // dev.flutter.packages.file_selector_android.c.g
        public void a(int i, @Nullable Intent intent) {
            if (i != -1 || intent == null) {
                this.f20146a.success(null);
            } else {
                this.f20146a.success(intent.getData().toString());
            }
        }
    }

    class d implements PluginRegistry.ActivityResultListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f20149b;

        d(int i, g gVar) {
            this.f20148a = i;
            this.f20149b = gVar;
        }

        @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
        public boolean onActivityResult(int i, int i2, @Nullable Intent intent) {
            if (i != this.f20148a) {
                return false;
            }
            this.f20149b.a(i2, intent);
            c.this.f20141c.removeActivityResultListener(this);
            return true;
        }
    }

    @VisibleForTesting
    interface e {
        @ChecksSdkIntAtLeast(parameter = 0)
        boolean sdkIsAtLeast(int i);
    }

    @VisibleForTesting
    static class f {
        f() {
        }

        @NonNull
        DataInputStream a(InputStream inputStream) {
            return new DataInputStream(inputStream);
        }

        @NonNull
        Intent b(@NonNull String str) {
            return new Intent(str);
        }
    }

    private static abstract class g {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        public abstract void a(int i, @Nullable Intent intent);
    }

    public c(@NonNull ActivityPluginBinding activityPluginBinding) {
        this(activityPluginBinding, new f(), new e() { // from class: dev.flutter.packages.file_selector_android.b
            @Override // dev.flutter.packages.file_selector_android.c.e
            public final boolean sdkIsAtLeast(int i) {
                return c.e(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(int i) {
        return Build.VERSION.SDK_INT >= i;
    }

    private void g(@NonNull Intent intent, @NonNull GeneratedFileSelectorApi.d dVar) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(dVar.c());
        hashSet.addAll(i(dVar.b()));
        if (hashSet.isEmpty()) {
            intent.setType("*/*");
        } else if (hashSet.size() == 1) {
            intent.setType((String) hashSet.iterator().next());
        } else {
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) hashSet.toArray(new String[0]));
        }
    }

    @NonNull
    private List<String> i(@NonNull List<String> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        HashSet hashSet = new HashSet();
        for (String str : list) {
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(str);
            if (mimeTypeFromExtension != null) {
                hashSet.add(mimeTypeFromExtension);
            } else {
                Log.w("FileSelectorApiImpl", "Extension not supported: " + str);
            }
        }
        return new ArrayList(hashSet);
    }

    private void j(@NonNull Intent intent, @Nullable String str) {
        if (Build.VERSION.SDK_INT < 26 || str == null) {
            return;
        }
        intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str));
    }

    private void startActivityForResult(@NonNull Intent intent, int i, @NonNull g gVar) throws Exception {
        ActivityPluginBinding activityPluginBinding = this.f20141c;
        if (activityPluginBinding == null) {
            throw new Exception("No activity is available.");
        }
        activityPluginBinding.addActivityResultListener(new d(i, gVar));
        this.f20141c.getActivity().startActivityForResult(intent, i);
    }

    @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.b
    public void a(@Nullable String str, @NonNull GeneratedFileSelectorApi.d dVar, @NonNull GeneratedFileSelectorApi.e<List<GeneratedFileSelectorApi.a>> eVar) {
        Intent intentB = this.f20139a.b("android.intent.action.OPEN_DOCUMENT");
        intentB.addCategory("android.intent.category.OPENABLE");
        intentB.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        g(intentB, dVar);
        j(intentB, str);
        try {
            startActivityForResult(intentB, 222, new b(eVar));
        } catch (Exception e2) {
            eVar.error(e2);
        }
    }

    @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.b
    public void b(@Nullable String str, @NonNull GeneratedFileSelectorApi.e<String> eVar) {
        if (!this.f20140b.sdkIsAtLeast(21)) {
            eVar.error(new UnsupportedOperationException("Selecting a directory is only supported on versions >= 21"));
            return;
        }
        Intent intentB = this.f20139a.b("android.intent.action.OPEN_DOCUMENT_TREE");
        j(intentB, str);
        try {
            startActivityForResult(intentB, MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, new C0667c(eVar));
        } catch (Exception e2) {
            eVar.error(e2);
        }
    }

    @Override // dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.b
    public void c(@Nullable String str, @NonNull GeneratedFileSelectorApi.d dVar, @NonNull GeneratedFileSelectorApi.e<GeneratedFileSelectorApi.a> eVar) {
        Intent intentB = this.f20139a.b("android.intent.action.OPEN_DOCUMENT");
        intentB.addCategory("android.intent.category.OPENABLE");
        g(intentB, dVar);
        j(intentB, str);
        try {
            startActivityForResult(intentB, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_ERROR, new a(eVar));
        } catch (Exception e2) {
            eVar.error(e2);
        }
    }

    public void f(@Nullable ActivityPluginBinding activityPluginBinding) {
        this.f20141c = activityPluginBinding;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi.a h(@androidx.annotation.NonNull android.net.Uri r11) {
        /*
            r10 = this;
            io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding r0 = r10.f20141c
            java.lang.String r1 = "FileSelectorApiImpl"
            r2 = 0
            if (r0 != 0) goto Ld
            java.lang.String r11 = "Activity is not available."
            android.util.Log.d(r1, r11)
            return r2
        Ld:
            android.app.Activity r0 = r0.getActivity()
            android.content.ContentResolver r0 = r0.getContentResolver()
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r3 = r0
            r4 = r11
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9)
            if (r3 == 0) goto L57
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L57
            java.lang.String r4 = "_display_name"
            int r4 = r3.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L4d
            if (r4 < 0) goto L35
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Throwable -> L4d
            goto L36
        L35:
            r4 = r2
        L36:
            java.lang.String r5 = "_size"
            int r5 = r3.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L4d
            boolean r6 = r3.isNull(r5)     // Catch: java.lang.Throwable -> L4d
            if (r6 != 0) goto L4b
            int r5 = r3.getInt(r5)     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L4d
            goto L59
        L4b:
            r5 = r2
            goto L59
        L4d:
            r11 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L52
            goto L56
        L52:
            r0 = move-exception
            r11.addSuppressed(r0)
        L56:
            throw r11
        L57:
            r4 = r2
            r5 = r4
        L59:
            if (r3 == 0) goto L5e
            r3.close()
        L5e:
            if (r5 != 0) goto L61
            return r2
        L61:
            int r3 = r5.intValue()
            byte[] r3 = new byte[r3]
            java.io.InputStream r6 = r0.openInputStream(r11)     // Catch: java.io.IOException -> Lb3
            dev.flutter.packages.file_selector_android.c$f r7 = r10.f20139a     // Catch: java.lang.Throwable -> La7
            java.io.DataInputStream r7 = r7.a(r6)     // Catch: java.lang.Throwable -> La7
            r7.readFully(r3)     // Catch: java.lang.Throwable -> La7
            if (r6 == 0) goto L79
            r6.close()     // Catch: java.io.IOException -> Lb3
        L79:
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a r1 = new dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a
            r1.<init>()
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a r1 = r1.d(r4)
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a r1 = r1.b(r3)
            java.lang.String r2 = r11.toString()
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a r1 = r1.e(r2)
            java.lang.String r11 = r0.getType(r11)
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a r11 = r1.c(r11)
            long r0 = r5.longValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a r11 = r11.f(r0)
            dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a r11 = r11.a()
            return r11
        La7:
            r11 = move-exception
            if (r6 == 0) goto Lb2
            r6.close()     // Catch: java.lang.Throwable -> Lae
            goto Lb2
        Lae:
            r0 = move-exception
            r11.addSuppressed(r0)     // Catch: java.io.IOException -> Lb3
        Lb2:
            throw r11     // Catch: java.io.IOException -> Lb3
        Lb3:
            r11 = move-exception
            java.lang.String r11 = r11.getMessage()
            android.util.Log.w(r1, r11)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: dev.flutter.packages.file_selector_android.c.h(android.net.Uri):dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a");
    }

    @VisibleForTesting
    c(@NonNull ActivityPluginBinding activityPluginBinding, @NonNull f fVar, @NonNull e eVar) {
        this.f20141c = activityPluginBinding;
        this.f20139a = fVar;
        this.f20140b = eVar;
    }
}
