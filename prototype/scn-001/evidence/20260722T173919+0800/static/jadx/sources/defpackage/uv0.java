package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class uv0 implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    public static final int i = (in1.class.hashCode() + 43) & 65535;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f26898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f26899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MethodChannel.Result f26900c;
    private boolean d;
    private boolean e;
    private String f;
    private String[] g;
    private EventChannel.EventSink h;

    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26901a;

        a(Activity activity) {
            this.f26901a = activity;
        }

        @Override // uv0.d
        public void askForPermission(String str, int i) {
            ActivityCompat.requestPermissions(this.f26901a, new String[]{str}, i);
        }

        @Override // uv0.d
        public boolean isPermissionGranted(String str) {
            return ContextCompat.checkSelfPermission(this.f26901a, str) == 0;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f26902a;

        b(Intent intent) {
            this.f26902a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26902a == null) {
                uv0.this.j("unknown_activity", "Unknown activity error, please fill an issue.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (this.f26902a.getClipData() != null) {
                int itemCount = this.f26902a.getClipData().getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    Uri uri = this.f26902a.getClipData().getItemAt(i).getUri();
                    pv0 pv0VarH = lw0.h(uv0.this.f26898a, uri, uv0.this.e);
                    if (pv0VarH != null) {
                        arrayList.add(pv0VarH);
                        Log.d("FilePickerDelegate", "[MultiFilePick] File #" + i + " - URI: " + uri.getPath());
                    }
                }
                uv0.this.k(arrayList);
                return;
            }
            if (this.f26902a.getData() == null) {
                uv0.this.j("unknown_activity", "Unknown activity error, please fill an issue.");
                return;
            }
            Uri data = this.f26902a.getData();
            if (uv0.this.f.equals(MapBundleKey.MapObjKey.OBJ_DIR)) {
                Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(data, DocumentsContract.getTreeDocumentId(data));
                Log.d("FilePickerDelegate", "[SingleFilePick] File URI:" + uriBuildDocumentUriUsingTree.toString());
                String strD = lw0.d(uriBuildDocumentUriUsingTree, uv0.this.f26898a);
                if (strD != null) {
                    uv0.this.k(strD);
                    return;
                } else {
                    uv0.this.j("unknown_path", "Failed to retrieve directory path.");
                    return;
                }
            }
            pv0 pv0VarH2 = lw0.h(uv0.this.f26898a, data, uv0.this.e);
            if (pv0VarH2 != null) {
                arrayList.add(pv0VarH2);
            }
            if (arrayList.isEmpty()) {
                uv0.this.j("unknown_path", "Failed to retrieve path.");
                return;
            }
            Log.d("FilePickerDelegate", "File path:" + arrayList.toString());
            uv0.this.k(arrayList);
        }
    }

    class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f26904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Looper looper, boolean z) {
            super(looper);
            this.f26904a = z;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            uv0.this.h.success(Boolean.valueOf(this.f26904a));
        }
    }

    interface d {
        void askForPermission(String str, int i);

        boolean isPermissionGranted(String str);
    }

    public uv0(Activity activity) {
        this(activity, null, new a(activity));
    }

    private void g() {
        this.f26900c = null;
    }

    private void h(boolean z) {
        new c(Looper.getMainLooper(), z).obtainMessage().sendToTarget();
    }

    private static void i(MethodChannel.Result result) {
        result.error("already_active", "File picker is already active", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, String str2) {
        if (this.f26900c == null) {
            return;
        }
        if (this.h != null) {
            h(false);
        }
        this.f26900c.error(str, str2, null);
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Object obj) {
        if (this.h != null) {
            h(false);
        }
        if (this.f26900c != null) {
            if (obj != null && !(obj instanceof String)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(((pv0) it.next()).a());
                }
                obj = arrayList;
            }
            this.f26900c.success(obj);
            g();
        }
    }

    private boolean m(MethodChannel.Result result) {
        if (this.f26900c != null) {
            return false;
        }
        this.f26900c = result;
        return true;
    }

    private void n() {
        Intent intent;
        String str = this.f;
        if (str == null) {
            return;
        }
        if (str.equals(MapBundleKey.MapObjKey.OBJ_DIR)) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            Uri uri = Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator);
            Log.d("FilePickerDelegate", "Selected type " + this.f);
            intent.setDataAndType(uri, this.f);
            intent.setType(this.f);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", this.d);
            intent.addCategory("android.intent.category.OPENABLE");
            if (this.f.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                this.g = this.f.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String[] strArr = this.g;
            if (strArr != null) {
                intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
            }
        }
        if (intent.resolveActivity(this.f26898a.getPackageManager()) != null) {
            this.f26898a.startActivityForResult(intent, i);
        } else {
            Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
            j("invalid_format_type", "Can't handle the provided file type.");
        }
    }

    public void l(EventChannel.EventSink eventSink) {
        this.h = eventSink;
    }

    public void o(String str, boolean z, boolean z2, String[] strArr, MethodChannel.Result result) {
        if (!m(result)) {
            i(result);
            return;
        }
        this.f = str;
        this.d = z;
        this.e = z2;
        this.g = strArr;
        if (this.f26899b.isPermissionGranted("android.permission.READ_EXTERNAL_STORAGE")) {
            n();
        } else {
            this.f26899b.askForPermission("android.permission.READ_EXTERNAL_STORAGE", i);
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        if (this.f == null) {
            return false;
        }
        int i4 = i;
        if (i2 == i4 && i3 == -1) {
            EventChannel.EventSink eventSink = this.h;
            if (eventSink != null) {
                eventSink.success(Boolean.TRUE);
            }
            new Thread(new b(intent)).start();
            return true;
        }
        if (i2 == i4 && i3 == 0) {
            Log.i("FilePickerDelegate", "User cancelled the picker request");
            k(null);
            return true;
        }
        if (i2 == i4) {
            j("unknown_activity", "Unknown activity error, please fill an issue.");
        }
        return false;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        boolean z = false;
        if (i != i2) {
            return false;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            z = true;
        }
        if (z) {
            n();
        } else {
            j("read_external_storage_denied", "User did not allowed reading external storage");
        }
        return true;
    }

    @VisibleForTesting
    uv0(Activity activity, MethodChannel.Result result, d dVar) {
        this.d = false;
        this.e = false;
        this.f26898a = activity;
        this.f26900c = result;
        this.f26899b = dVar;
    }
}
