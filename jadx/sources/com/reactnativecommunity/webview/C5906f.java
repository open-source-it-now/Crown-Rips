package com.reactnativecommunity.webview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4837b0;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.concurrent.atomic.AtomicReference;
import p110J1.AbstractC1026a;
import p144M.C1452c;
import p471m6.C8264a;
import p471m6.C8266c;
import p471m6.C8267d;
import p471m6.C8268e;
import p471m6.C8270g;
import p471m6.C8273j;
import p471m6.C8274k;

/* JADX INFO: renamed from: com.reactnativecommunity.webview.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5906f extends WebViewClient {

    /* JADX INFO: renamed from: d */
    private static String f22635d = "RNCWebViewClient";

    /* JADX INFO: renamed from: a */
    protected boolean f22636a = false;

    /* JADX INFO: renamed from: b */
    protected C5904d.d f22637b = null;

    /* JADX INFO: renamed from: c */
    protected C5901a f22638c = null;

    /* JADX INFO: renamed from: a */
    protected WritableMap m25235a(WebView webView, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", C5915o.m25333a(webView));
        writableMapCreateMap.putString(ImagesContract.URL, str);
        writableMapCreateMap.putBoolean("loading", (this.f22636a || webView.getProgress() == 100) ? false : true);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: b */
    protected void m25236b(WebView webView, String str) {
        int iM25333a = C5915o.m25333a(webView);
        C4837b0.m21110c((ReactContext) webView.getContext(), iM25333a).mo21136b(new C8268e(iM25333a, m25235a(webView, str)));
    }

    /* JADX INFO: renamed from: c */
    public void m25237c(WebView webView, int i10, String str, String str2) {
        WritableMap writableMapM25235a = m25235a(webView, str2);
        writableMapM25235a.putDouble("code", i10);
        writableMapM25235a.putString("description", str);
        int iM25333a = C5915o.m25333a(webView);
        C4837b0.m21110c((ReactContext) webView.getContext(), iM25333a).mo21136b(new C8264a(iM25333a, writableMapM25235a));
    }

    /* JADX INFO: renamed from: d */
    public void m25238d(C5901a c5901a) {
        this.f22638c = c5901a;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        super.doUpdateVisitedHistory(webView, str, z10);
        ((C5904d) webView).m25227g(webView, new C8270g(C5915o.m25333a(webView), m25235a(webView, str)));
    }

    /* JADX INFO: renamed from: e */
    public void m25239e(C5904d.d dVar) {
        this.f22637b = dVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (CookieManager.getInstance().getCookie(str) != null) {
            CookieManager.getInstance().flush();
        }
        if (this.f22636a) {
            return;
        }
        ((C5904d) webView).m25221a();
        m25236b(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f22636a = false;
        ((C5904d) webView).m25222b();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        this.f22636a = true;
        m25236b(webView, str2);
        WritableMap writableMapM25235a = m25235a(webView, str2);
        writableMapM25235a.putDouble("code", i10);
        writableMapM25235a.putString("description", str);
        int iM25333a = C5915o.m25333a(webView);
        C4837b0.m21110c((ReactContext) webView.getContext(), iM25333a).mo21136b(new C8267d(iM25333a, writableMapM25235a));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        C5901a c5901a = this.f22638c;
        if (c5901a != null) {
            httpAuthHandler.proceed(c5901a.f22581a, c5901a.f22582b);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            WritableMap writableMapM25235a = m25235a(webView, webResourceRequest.getUrl().toString());
            writableMapM25235a.putInt("statusCode", webResourceResponse.getStatusCode());
            writableMapM25235a.putString("description", webResourceResponse.getReasonPhrase());
            int iM25333a = C5915o.m25333a(webView);
            C4837b0.m21110c((ReactContext) webView.getContext(), iM25333a).mo21136b(new C8266c(iM25333a, writableMapM25235a));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String str;
        String url = webView.getUrl();
        String url2 = sslError.getUrl();
        sslErrorHandler.cancel();
        int primaryError = sslError.getPrimaryError();
        if (primaryError == 0) {
            str = "The certificate is not yet valid";
        } else if (primaryError == 1) {
            str = "The certificate has expired";
        } else if (primaryError == 2) {
            str = "Hostname mismatch";
        } else if (primaryError == 3) {
            str = "The certificate authority is not trusted";
        } else if (primaryError != 4) {
            str = primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred";
        } else {
            str = "The date of the certificate is invalid";
        }
        String str2 = "SSL error: " + str;
        if (url.equalsIgnoreCase(url2)) {
            onReceivedError(webView, primaryError, str2, url2);
            return;
        }
        Log.w(f22635d, "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
        m25237c(webView, primaryError, str2, url2);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (renderProcessGoneDetail.didCrash()) {
            Log.e(f22635d, "The WebView rendering process crashed.");
        } else {
            Log.w(f22635d, "The WebView rendering process was killed by the system.");
        }
        if (webView == null) {
            return true;
        }
        WritableMap writableMapM25235a = m25235a(webView, webView.getUrl());
        writableMapM25235a.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
        int iM25333a = C5915o.m25333a(webView);
        C4837b0.m21110c((ReactContext) webView.getContext(), iM25333a).mo21136b(new C8273j(iM25333a, writableMapM25235a));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C5904d c5904d = (C5904d) webView;
        if (c5904d.getReactApplicationContext().getJavaScriptContextHolder().getContext() == 0 || c5904d.f22608o == null) {
            AbstractC1026a.m3944F(f22635d, "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
            this.f22637b.m25232b(true);
            int iM25333a = C5915o.m25333a(webView);
            C4837b0.m21110c((ReactContext) webView.getContext(), iM25333a).mo21136b(new C8274k(iM25333a, m25235a(webView, str)));
            return true;
        }
        C1452c c1452cM25329b = C5912l.f22673i.m25329b();
        Double d10 = (Double) c1452cM25329b.f4707a;
        double dDoubleValue = d10.doubleValue();
        AtomicReference atomicReference = (AtomicReference) c1452cM25329b.f4708b;
        WritableMap writableMapM25235a = m25235a(webView, str);
        writableMapM25235a.putDouble("lockIdentifier", dDoubleValue);
        c5904d.m25226f(writableMapM25235a);
        try {
            synchronized (atomicReference) {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    while (atomicReference.get() == C5912l.c.a.UNDECIDED) {
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime > 250) {
                            AbstractC1026a.m3944F(f22635d, "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                            C5912l.f22673i.m25330c(d10);
                            return false;
                        }
                        atomicReference.wait(250L);
                    }
                    boolean z10 = atomicReference.get() == C5912l.c.a.SHOULD_OVERRIDE;
                    C5912l.f22673i.m25330c(d10);
                    return z10;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            AbstractC1026a.m3960k(f22635d, "shouldOverrideUrlLoading was interrupted while waiting for result.", e10);
            C5912l.f22673i.m25330c(d10);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
