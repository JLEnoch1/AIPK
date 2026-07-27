package xyz.adscope.common.v2.conn.http.exec;

import android.text.TextUtils;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.conn.http.HttpResponse;
import xyz.adscope.common.v2.conn.http.IRequest;
import xyz.adscope.common.v2.conn.http.NetworkError;
import xyz.adscope.common.v2.conn.http.pool.ConnectionFactory;
import xyz.adscope.common.v2.tool.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ImageCacheExecutor extends IBaseHttpExecutor {
    private static final int DEFAULT_LOCAL_IO_TIMEOUT = 5000;

    ImageCacheExecutor(IRequest iRequest, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        super(iRequest, iBaseHttpResponseCallback);
    }

    private void cacheRequest(HttpURLConnection httpURLConnection) throws Throwable {
        if (httpURLConnection == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_UNEXPECTED);
            return;
        }
        InputStream inputStream = null;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                String contentEncoding = httpURLConnection.getContentEncoding();
                InputStream inputStream2 = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream());
                try {
                    callbackInputStream(inputStream2);
                    callbackResult(new HttpResponse(responseCode, null));
                    inputStream = inputStream2;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStream2;
                    IOUtils.closeQuietly(inputStream);
                    throw th;
                }
            } else if (responseCode == 302) {
                redirected(httpURLConnection.getHeaderField("Location"), responseCode);
            } else {
                callbackFailedResult(new NetworkError(responseCode, "request failed..."));
            }
            IOUtils.closeQuietly(inputStream);
        } catch (Throwable th2) {
            th = th2;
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
}
