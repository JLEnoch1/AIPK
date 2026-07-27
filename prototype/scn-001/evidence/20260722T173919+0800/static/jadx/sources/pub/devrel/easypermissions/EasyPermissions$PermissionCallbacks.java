package pub.devrel.easypermissions;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface EasyPermissions$PermissionCallbacks extends ActivityCompat.OnRequestPermissionsResultCallback {
    void b(int i, @NonNull List<String> list);
}
