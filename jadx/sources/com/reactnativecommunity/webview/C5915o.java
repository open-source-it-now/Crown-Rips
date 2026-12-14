package com.reactnativecommunity.webview;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.reactnativecommunity.webview.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5915o extends FrameLayout {

    /* JADX INFO: renamed from: b */
    public static final a f22692b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C5904d f22693a;

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m25334a(WebView webView) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Object parent = webView.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null) {
                return view.getId();
            }
            return -1;
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5915o(Context context, C5904d webView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.setBackgroundColor(0);
        addView(webView);
        View childAt = getChildAt(0);
        Intrinsics.m34620e(childAt, "null cannot be cast to non-null type com.reactnativecommunity.webview.RNCWebView");
        this.f22693a = (C5904d) childAt;
    }

    /* JADX INFO: renamed from: a */
    public static final int m25333a(WebView webView) {
        return f22692b.m25334a(webView);
    }

    public final C5904d getWebView() {
        return this.f22693a;
    }
}
