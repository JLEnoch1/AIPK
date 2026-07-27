package dev.flutter.packages.file_selector_android;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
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
import java.io.IOException;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    GeneratedFileSelectorApi.a h(@NonNull Uri uri) {
        String string;
        Integer numValueOf;
        ActivityPluginBinding activityPluginBinding = this.f20141c;
        if (activityPluginBinding == null) {
            Log.d("FileSelectorApiImpl", "Activity is not available.");
            return null;
        }
        ContentResolver contentResolver = activityPluginBinding.getActivity().getContentResolver();
        Cursor cursorQuery = contentResolver.query(uri, null, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : null;
                    int columnIndex2 = cursorQuery.getColumnIndex("_size");
                    numValueOf = !cursorQuery.isNull(columnIndex2) ? Integer.valueOf(cursorQuery.getInt(columnIndex2)) : null;
                } else {
                    string = null;
                    numValueOf = null;
                }
            } catch (Throwable th) {
                try {
                    cursorQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (numValueOf == null) {
            return null;
        }
        byte[] bArr = new byte[numValueOf.intValue()];
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                this.f20139a.a(inputStreamOpenInputStream).readFully(bArr);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return new GeneratedFileSelectorApi.a.C0666a().d(string).b(bArr).e(uri.toString()).c(contentResolver.getType(uri)).f(Long.valueOf(numValueOf.longValue())).a();
            } finally {
            }
        } catch (IOException e2) {
            Log.w("FileSelectorApiImpl", e2.getMessage());
            return null;
        }
    }

    @VisibleForTesting
    c(@NonNull ActivityPluginBinding activityPluginBinding, @NonNull f fVar, @NonNull e eVar) {
        this.f20141c = activityPluginBinding;
        this.f20139a = fVar;
        this.f20140b = eVar;
    }
}
