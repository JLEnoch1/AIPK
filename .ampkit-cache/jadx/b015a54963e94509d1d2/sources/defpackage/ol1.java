package defpackage;

import com.luck.picture.lib.entity.LocalMedia;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface ol1 {
    LocalMedia a();

    void close();

    String getPath();

    InputStream open() throws IOException;
}
