package xyz.adscope.common.v2.conn.http.exec;

import android.text.TextUtils;
import java.io.Closeable;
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
public class PostExecutor extends IBaseHttpExecutor {
    PostExecutor(IRequest iRequest, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        super(iRequest, iBaseHttpResponseCallback);
    }

    private void post(HttpURLConnection httpURLConnection) throws Throwable {
        Closeable closeable;
        if (httpURLConnection == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_UNEXPECTED);
            return;
        }
        InputStream inputStream = null;
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(this.mRequest.getRequestBodyBytes());
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String contentEncoding = httpURLConnection.getContentEncoding();
                    inputStream = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream());
                    callbackResult(new HttpResponse(responseCode, IOUtils.read(inputStream, "UTF-8")));
                } else if (responseCode == 302) {
                    redirected(httpURLConnection.getHeaderField("Location"), responseCode);
                } else {
                    callbackFailedResult(new NetworkError(responseCode, "request failed..."));
                }
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly(outputStream);
            } catch (Throwable th) {
                th = th;
                closeable = null;
                inputStream = outputStream;
                IOUtils.closeQuietly(closeable);
                IOUtils.closeQuietly(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        IRequest iRequest = this.mRequest;
        if (iRequest == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_INVALID_URL);
            return;
        }
        HttpURLConnection httpURLConnectionCreateNewConnection = null;
        try {
            try {
                httpURLConnectionCreateNewConnection = ConnectionFactory.createNewConnection(iRequest);
                recordConnectUrl(this.mRequest.getRequestURL());
                post(httpURLConnectionCreateNewConnection);
                if (httpURLConnectionCreateNewConnection == null) {
                    return;
                }
            } catch (Exception e) {
                callbackFailedResult(new NetworkError(-100, e.getMessage()));
                if (httpURLConnectionCreateNewConnection == null) {
                    return;
                }
            }
            httpURLConnectionCreateNewConnection.disconnect();
        } catch (Throwable th) {
            if (httpURLConnectionCreateNewConnection != null) {
                httpURLConnectionCreateNewConnection.disconnect();
            }
            throw th;
        }
    }
}
