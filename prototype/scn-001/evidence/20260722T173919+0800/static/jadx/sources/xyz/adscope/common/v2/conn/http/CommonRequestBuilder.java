package xyz.adscope.common.v2.conn.http;

import android.content.Context;
import java.io.File;
import java.util.Map;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.conn.IHttpRequestError;
import xyz.adscope.common.v2.conn.http.NetworkError;
import xyz.adscope.common.v2.conn.http.exec.HttpExecutorCreator;
import xyz.adscope.common.v2.conn.http.exec.IBaseHttpExecutor;
import xyz.adscope.common.v2.conn.http.exec.LocalIOExecutor;
import xyz.adscope.common.v2.thread.pool.IBaseThreadPool;
import xyz.adscope.common.v2.thread.pool.ScopeThreadPoolManager;

/* JADX INFO: loaded from: classes6.dex */
public class CommonRequestBuilder {
    private byte[] mReqBody;
    private RequestMethod mReqMethod;
    private String mReqUrl;
    private IBaseHttpResponseCallback mResponseCallback;
    private File mSaveFile;
    private final CommonHeader mHeader = CommonHeader.obtainBasicHeader();
    private boolean isAutoRedirected = true;

    private void callbackFailedResult(IHttpRequestError iHttpRequestError) {
        IBaseHttpResponseCallback iBaseHttpResponseCallback = this.mResponseCallback;
        if (iBaseHttpResponseCallback != null) {
            iBaseHttpResponseCallback.failCallback(iHttpRequestError);
        }
    }

    public CommonRequestBuilder appendHeader(Map<String, String> map) {
        this.mHeader.putAll(map);
        return this;
    }

    public CommonRequestBuilder autoRedirected(boolean z) {
        this.isAutoRedirected = z;
        return this;
    }

    public CommonRequestBuilder body(byte[] bArr) {
        this.mReqBody = bArr;
        return this;
    }

    public void cacheImage(String str) {
        this.mReqMethod = RequestMethod.CACHE_IMAGE;
        this.mReqUrl = str;
    }

    public CommonRequestBuilder concern(IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        this.mResponseCallback = iBaseHttpResponseCallback;
        return this;
    }

    public void download(String str, File file) {
        this.mReqMethod = RequestMethod.DOWNLOAD;
        this.mReqUrl = str;
        this.mSaveFile = file;
    }

    public void get(String str) {
        this.mReqMethod = RequestMethod.GET;
        this.mReqUrl = str;
    }

    public void perform(Context context) {
        IBaseThreadPool orCreateImplement = ScopeThreadPoolManager.getInstance().getOrCreateImplement(context);
        IBaseHttpExecutor iBaseHttpExecutorCreateHttpExecutor = HttpExecutorCreator.createHttpExecutor(new HttpRequest(this.mReqUrl, this.mReqMethod, this.mReqBody, this.mHeader, this.isAutoRedirected), this.mResponseCallback);
        if (iBaseHttpExecutorCreateHttpExecutor == null) {
            callbackFailedResult(NetworkError.DEFAULT.ERROR_METHOD);
            return;
        }
        if (iBaseHttpExecutorCreateHttpExecutor instanceof LocalIOExecutor) {
            ((LocalIOExecutor) iBaseHttpExecutorCreateHttpExecutor).setIOFile(this.mSaveFile);
        }
        orCreateImplement.executeRequestAsyncTask(iBaseHttpExecutorCreateHttpExecutor);
    }

    public IBaseHttpExecutor performLocalIO() {
        IBaseHttpExecutor iBaseHttpExecutorCreateHttpExecutor = HttpExecutorCreator.createHttpExecutor(new HttpRequest(this.mReqUrl, this.mReqMethod, this.mReqBody, this.mHeader, this.isAutoRedirected), this.mResponseCallback);
        if (iBaseHttpExecutorCreateHttpExecutor instanceof LocalIOExecutor) {
            ((LocalIOExecutor) iBaseHttpExecutorCreateHttpExecutor).setIOFile(this.mSaveFile);
        }
        return iBaseHttpExecutorCreateHttpExecutor;
    }

    public void post(String str) {
        this.mReqMethod = RequestMethod.POST;
        this.mReqUrl = str;
    }

    public void postStream(String str) {
        this.mReqMethod = RequestMethod.STREAM;
        this.mReqUrl = str;
    }

    public void appendHeader(String str, String str2) {
        this.mHeader.put(str, str2);
    }
}
