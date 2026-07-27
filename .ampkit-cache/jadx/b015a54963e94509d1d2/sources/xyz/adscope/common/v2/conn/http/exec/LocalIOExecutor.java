package xyz.adscope.common.v2.conn.http.exec;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.conn.http.HttpResponse;
import xyz.adscope.common.v2.conn.http.IRequest;
import xyz.adscope.common.v2.conn.http.NetworkError;
import xyz.adscope.common.v2.conn.http.pool.ConnectionFactory;
import xyz.adscope.common.v2.tool.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class LocalIOExecutor extends IBaseHttpExecutor {
    private static final int DEFAULT_LOCAL_IO_TIMEOUT = 5000;
    private File save;

    LocalIOExecutor(IRequest iRequest, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        super(iRequest, iBaseHttpResponseCallback);
    }

    private void cacheIOFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null || outputStream == null) {
            return;
        }
        IOUtils.write(inputStream, outputStream);
    }

    private void cacheRequest(HttpURLConnection httpURLConnection) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (httpURLConnection == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_UNEXPECTED);
            return;
        }
        InputStream inputStream = null;
        try {
            System.currentTimeMillis();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                String contentEncoding = httpURLConnection.getContentEncoding();
                InputStream inputStream2 = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream());
                try {
                    File file = this.save;
                    if (file != null) {
                        if (!file.exists()) {
                            this.save.createNewFile();
                        }
                        if (this.save.canWrite()) {
                            fileOutputStream2 = new FileOutputStream(this.save);
                            try {
                                cacheIOFile(inputStream2, fileOutputStream2);
                                callbackResult(new HttpResponse(responseCode, this.save.getAbsolutePath()));
                            } catch (Throwable th) {
                                fileOutputStream = fileOutputStream2;
                                th = th;
                                inputStream = inputStream2;
                                IOUtils.closeQuietly(fileOutputStream);
                                IOUtils.closeQuietly(inputStream);
                                throw th;
                            }
                        }
                        inputStream = inputStream2;
                    } else {
                        callbackFailedResult(NetworkError.DEFAULT.ERROR_UNEXPECTED);
                    }
                    fileOutputStream2 = null;
                    inputStream = inputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } else {
                if (responseCode == 302) {
                    redirected(httpURLConnection.getHeaderField("Location"), responseCode);
                } else {
                    callbackFailedResult(new NetworkError(responseCode, "request failed..."));
                }
                fileOutputStream2 = null;
            }
            IOUtils.closeQuietly(fileOutputStream2);
            IOUtils.closeQuietly(inputStream);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mRequest == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_INVALID_URL);
            return;
        }
        HttpURLConnection httpURLConnectionCreateNewConnection = null;
        try {
            try {
                System.currentTimeMillis();
                httpURLConnectionCreateNewConnection = ConnectionFactory.createNewConnection(this.mRequest);
                recordConnectUrl(this.mRequest.getRequestURL());
                httpURLConnectionCreateNewConnection.setConnectTimeout(5000);
                httpURLConnectionCreateNewConnection.setReadTimeout(5000);
                cacheRequest(httpURLConnectionCreateNewConnection);
                httpURLConnectionCreateNewConnection.disconnect();
            } catch (Exception e) {
                callbackFailedResult(new NetworkError(-100, e.getMessage()));
                if (httpURLConnectionCreateNewConnection != null) {
                    httpURLConnectionCreateNewConnection.disconnect();
                }
            }
        } catch (Throwable th) {
            if (httpURLConnectionCreateNewConnection != null) {
                httpURLConnectionCreateNewConnection.disconnect();
            }
            throw th;
        }
    }

    public void setIOFile(File file) {
        this.save = file;
    }
}
