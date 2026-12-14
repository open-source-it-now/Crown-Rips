package p385f8;

import android.webkit.JavascriptInterface;
import expo.modules.webview.DomWebView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6501e {

    /* JADX INFO: renamed from: a */
    private final DomWebView f25112a;

    public C6501e(DomWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.f25112a = webView;
    }

    @JavascriptInterface
    public final String eval(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.f25112a.evalSync(params);
    }
}
