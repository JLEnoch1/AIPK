package xyz.adscope.common.v2.conn.http.exec;

import android.text.TextUtils;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.conn.http.HttpResponse;
import xyz.adscope.common.v2.conn.http.IRequest;
import xyz.adscope.common.v2.conn.http.NetworkError;
import xyz.adscope.common.v2.conn.http.pool.ConnectionFactory;
import xyz.adscope.common.v2.tool.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class PostStreamExecutor extends IBaseHttpExecutor {
    PostStreamExecutor(IRequest iRequest, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        super(iRequest, iBaseHttpResponseCallback);
    }

    private void postStream(HttpURLConnection httpURLConnection) throws Throwable {
        if (httpURLConnection == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_UNEXPECTED);
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            httpURLConnection.setDoOutput(true);
            DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
            try {
                dataOutputStream2.write(this.mRequest.getRequestBodyBytes());
                dataOutputStream2.flush();
                dataOutputStream2.close();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String contentEncoding = httpURLConnection.getContentEncoding();
                    callbackResult(new HttpResponse(responseCode, IOUtils.read((TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream()), "UTF-8")));
                } else if (responseCode == 302) {
                    redirected(httpURLConnection.getHeaderField("Location"), responseCode);
                } else {
                    callbackFailedResult(new NetworkError(responseCode, "request failed..."));
                }
                IOUtils.closeQuietly(dataOutputStream2);
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                IOUtils.closeQuietly(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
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
                postStream(httpURLConnectionCreateNewConnection);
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
