package p385f8;

import android.webkit.JavascriptInterface;
import expo.modules.webview.DomWebView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6504h {

    /* JADX INFO: renamed from: a */
    private final DomWebView f25148a;

    /* JADX INFO: renamed from: b */
    private String f25149b;

    public C6504h(DomWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.f25148a = webView;
        this.f25149b = "{}";
    }

    /* JADX INFO: renamed from: a */
    public final void m27650a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f25149b = str;
    }

    @JavascriptInterface
    public final String injectedObjectJson() {
        return this.f25149b;
    }

    @JavascriptInterface
    public final void postMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f25148a.dispatchMessageEvent(message);
    }
}
