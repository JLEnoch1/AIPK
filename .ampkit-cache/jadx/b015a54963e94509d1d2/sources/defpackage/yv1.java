package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.facebook.imagepipeline.request.ImageRequest;
import com.umeng.analytics.pro.bx;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class yv1 extends cw1 {
    private static final String[] d = {bx.d, "_data"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f28528c;

    public yv1(Executor executor, dy2 dy2Var, ContentResolver contentResolver) {
        super(executor, dy2Var);
        this.f28528c = contentResolver;
    }

    @Nullable
    private io0 f(Uri uri) throws IOException {
        Cursor cursorQuery = this.f28528c.query(uri, d, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (cursorQuery.getCount() == 0) {
                return null;
            }
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            if (string != null) {
                return d(new FileInputStream(string), g(string));
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    private static int g(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        io0 io0VarF;
        InputStream inputStreamCreateInputStream;
        Uri uriO = imageRequest.o();
        if (!r44.g(uriO)) {
            return (!r44.f(uriO) || (io0VarF = f(uriO)) == null) ? d(this.f28528c.openInputStream(uriO), -1) : io0VarF;
        }
        if (uriO.toString().endsWith("/photo")) {
            inputStreamCreateInputStream = this.f28528c.openInputStream(uriO);
        } else if (uriO.toString().endsWith("/display_photo")) {
            try {
                inputStreamCreateInputStream = this.f28528c.openAssetFileDescriptor(uriO, "r").createInputStream();
            } catch (IOException unused) {
                throw new IOException("Contact photo does not exist: " + uriO);
            }
        } else {
            InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.f28528c, uriO);
            if (inputStreamOpenContactPhotoInputStream == null) {
                throw new IOException("Contact photo does not exist: " + uriO);
            }
            inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
        }
        return d(inputStreamCreateInputStream, -1);
    }

    @Override // defpackage.cw1
    protected String e() {
        return "LocalContentUriFetchProducer";
    }
}
