package xyz.adscope.common.network;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class FileBody extends BaseContent<FileBody> implements RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f28051b;

    public FileBody(File file) {
        this.f28051b = file;
    }

    @Override // xyz.adscope.common.network.BaseContent
    protected void a(OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(this.f28051b);
        IOUtils.write(fileInputStream, outputStream);
        IOUtils.closeQuietly(fileInputStream);
    }

    @Override // xyz.adscope.common.network.Content
    public long contentLength() {
        return this.f28051b.length();
    }

    @Override // xyz.adscope.common.network.Content
    public String contentType() {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(this.f28051b.getName()));
        return TextUtils.isEmpty(mimeTypeFromExtension) ? "application/octet-stream" : mimeTypeFromExtension;
    }
}
