package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.uimanager.C4831X;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.p502ws.WebSocketProtocol;
import p013B0.AbstractC0109e;
import p013B0.AbstractC0113i;
import p013B0.AbstractC0115k;
import p555t3.C9037c;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.reactnativecommunity.webview.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5910j {

    /* JADX INFO: renamed from: C */
    public static final a f22641C = new a(null);

    /* JADX INFO: renamed from: a */
    private final boolean f22644a;

    /* JADX INFO: renamed from: d */
    private boolean f22647d;

    /* JADX INFO: renamed from: e */
    private boolean f22648e;

    /* JADX INFO: renamed from: f */
    private String f22649f;

    /* JADX INFO: renamed from: g */
    private String f22650g;

    /* JADX INFO: renamed from: h */
    private boolean f22651h;

    /* JADX INFO: renamed from: i */
    private ReadableMap f22652i;

    /* JADX INFO: renamed from: j */
    private String f22653j;

    /* JADX INFO: renamed from: k */
    private String f22654k;

    /* JADX INFO: renamed from: b */
    private final String f22645b = "RNCWebViewManagerImpl";

    /* JADX INFO: renamed from: c */
    private InterfaceC5907g f22646c = new InterfaceC5907g() { // from class: com.reactnativecommunity.webview.h
        @Override // com.reactnativecommunity.webview.InterfaceC5907g
        /* JADX INFO: renamed from: a */
        public final void mo25240a(WebView webView) {
            C5910j.m25249k(webView);
        }
    };

    /* JADX INFO: renamed from: l */
    private final String f22655l = "UTF-8";

    /* JADX INFO: renamed from: m */
    private final String f22656m = "text/html";

    /* JADX INFO: renamed from: n */
    private final String f22657n = "POST";

    /* JADX INFO: renamed from: o */
    private final String f22658o = "about:blank";

    /* JADX INFO: renamed from: p */
    private final String f22659p = "Downloading";

    /* JADX INFO: renamed from: q */
    private final String f22660q = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files.";

    /* JADX INFO: renamed from: r */
    private final int f22661r = 1;

    /* JADX INFO: renamed from: s */
    private final int f22662s = 2;

    /* JADX INFO: renamed from: t */
    private final int f22663t = 3;

    /* JADX INFO: renamed from: u */
    private final int f22664u = 4;

    /* JADX INFO: renamed from: v */
    private final int f22665v = 5;

    /* JADX INFO: renamed from: w */
    private final int f22666w = 6;

    /* JADX INFO: renamed from: x */
    private final int f22667x = 7;

    /* JADX INFO: renamed from: y */
    private final int f22668y = 8;

    /* JADX INFO: renamed from: z */
    private final int f22669z = 1000;

    /* JADX INFO: renamed from: A */
    private final int f22642A = WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY;

    /* JADX INFO: renamed from: B */
    private final int f22643B = 1002;

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC5903c {
        b(C5904d c5904d) {
            super(c5904d);
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC5903c {

        /* JADX INFO: renamed from: u */
        final /* synthetic */ Activity f22670u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ int f22671v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C5904d c5904d, Activity activity, int i10) {
            super(c5904d);
            this.f22670u = activity;
            this.f22671v = i10;
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (this.f22586b == null) {
                return;
            }
            ViewGroup viewGroupM25216c = m25216c();
            if (viewGroupM25216c.getRootView() != this.f22585a.getRootView()) {
                this.f22585a.getRootView().setVisibility(0);
            } else {
                this.f22585a.setVisibility(0);
            }
            this.f22670u.getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_NONE);
            viewGroupM25216c.removeView(this.f22586b);
            this.f22587c.onCustomViewHidden();
            this.f22586b = null;
            this.f22587c = null;
            this.f22670u.setRequestedOrientation(this.f22671v);
            this.f22585a.getThemedReactContext().removeLifecycleEventListener(this);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (this.f22586b != null) {
                callback.onCustomViewHidden();
                return;
            }
            this.f22586b = view;
            this.f22587c = callback;
            this.f22670u.setRequestedOrientation(-1);
            this.f22586b.setSystemUiVisibility(7942);
            this.f22670u.getWindow().setFlags(UserVerificationMethods.USER_VERIFY_NONE, UserVerificationMethods.USER_VERIFY_NONE);
            this.f22586b.setBackgroundColor(-16777216);
            ViewGroup viewGroupM25216c = m25216c();
            viewGroupM25216c.addView(this.f22586b, AbstractC5903c.f22584t);
            if (viewGroupM25216c.getRootView() != this.f22585a.getRootView()) {
                this.f22585a.getRootView().setVisibility(8);
            } else {
                this.f22585a.setVisibility(8);
            }
            this.f22585a.getThemedReactContext().addLifecycleEventListener(this);
        }
    }

    public C5910j(boolean z10) {
        this.f22644a = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m25243f(C5904d c5904d, C5910j c5910j, String str, String str2, String str3, String str4, long j10) {
        RNCWebViewModule rNCWebViewModule = (RNCWebViewModule) c5904d.getReactApplicationContext().getNativeModule(RNCWebViewModule.class);
        if (rNCWebViewModule == null) {
            return;
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            String strM25335a = AbstractC5916p.m25335a(str, str3, str4);
            Intrinsics.m34619d(strM25335a);
            String strReplace = AbstractC5911k.m25302a().replace(strM25335a, "_");
            String str5 = "Downloading " + strReplace;
            try {
                URL url = new URL(str);
                request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
            } catch (MalformedURLException e10) {
                Log.w(c5910j.f22645b, "Error getting cookie for DownloadManager", e10);
            }
            request.addRequestHeader("User-Agent", str2);
            request.setTitle(strReplace);
            request.setDescription(str5);
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strReplace);
            rNCWebViewModule.setDownloadRequest(request);
            if (rNCWebViewModule.grantFileDownloaderPermissions(c5910j.m25245h(), c5910j.m25246i())) {
                rNCWebViewModule.downloadFile(c5910j.m25245h());
            }
        } catch (IllegalArgumentException e11) {
            Log.w(c5910j.f22645b, "Unsupported URI, aborting download", e11);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private final void m25244g0(C5915o c5915o) {
        C5904d webView = c5915o.getWebView();
        if (this.f22653j != null) {
            webView.getSettings().setUserAgentString(this.f22653j);
        } else if (this.f22654k != null) {
            webView.getSettings().setUserAgentString(this.f22654k);
        } else {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    /* JADX INFO: renamed from: h */
    private final String m25245h() {
        String str = this.f22649f;
        return str == null ? this.f22659p : str;
    }

    /* JADX INFO: renamed from: i */
    private final String m25246i() {
        String str = this.f22650g;
        return str == null ? this.f22660q : str;
    }

    /* JADX INFO: renamed from: i0 */
    private final void m25247i0(C5904d c5904d) {
        Activity currentActivity = c5904d.getThemedReactContext().getCurrentActivity();
        if (this.f22647d && currentActivity != null) {
            c cVar = new c(c5904d, currentActivity, currentActivity.getRequestedOrientation());
            cVar.m25217f(this.f22648e);
            cVar.m25218g(this.f22651h);
            c5904d.setWebChromeClient(cVar);
            return;
        }
        AbstractC5903c abstractC5903c = (AbstractC5903c) c5904d.getWebChromeClient();
        if (abstractC5903c != null) {
            abstractC5903c.onHideCustomView();
        }
        b bVar = new b(c5904d);
        bVar.m25217f(this.f22648e);
        bVar.m25218g(this.f22651h);
        c5904d.setWebChromeClient(bVar);
    }

    /* JADX INFO: renamed from: j */
    private final void m25248j(C5915o c5915o, ReadableMap readableMap) {
        byte[] bytes;
        C5904d webView = c5915o.getWebView();
        if (readableMap != null) {
            if (readableMap.hasKey("html")) {
                String string = readableMap.getString("html");
                String string2 = readableMap.hasKey("baseUrl") ? readableMap.getString("baseUrl") : "";
                Intrinsics.m34619d(string);
                webView.loadDataWithBaseURL(string2, string, this.f22656m, this.f22655l, null);
                return;
            }
            if (readableMap.hasKey("uri")) {
                String string3 = readableMap.getString("uri");
                String url = webView.getUrl();
                if (url == null || !Intrinsics.m34617b(url, string3)) {
                    if (readableMap.hasKey(FirebaseAnalytics.Param.METHOD) && StringsKt.m35022w(readableMap.getString(FirebaseAnalytics.Param.METHOD), this.f22657n, true)) {
                        if (readableMap.hasKey("body")) {
                            String string4 = readableMap.getString("body");
                            try {
                                Intrinsics.m34619d(string4);
                                Charset charsetForName = Charset.forName("UTF-8");
                                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                                bytes = string4.getBytes(charsetForName);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            } catch (UnsupportedEncodingException unused) {
                                Intrinsics.m34619d(string4);
                                bytes = string4.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            }
                        } else {
                            bytes = null;
                        }
                        if (bytes == null) {
                            bytes = new byte[0];
                        }
                        Intrinsics.m34619d(string3);
                        webView.postUrl(string3, bytes);
                        return;
                    }
                    HashMap map = new HashMap();
                    if (readableMap.hasKey("headers")) {
                        if (this.f22644a) {
                            ReadableArray array = readableMap.getArray("headers");
                            Intrinsics.m34619d(array);
                            Iterator<Object> it = array.toArrayList().iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                Object next = it.next();
                                Intrinsics.m34620e(next, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                                HashMap map2 = (HashMap) next;
                                String str = (String) map2.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = (String) map2.get("value");
                                if (str2 == null) {
                                    str2 = "";
                                }
                                Locale ENGLISH = Locale.ENGLISH;
                                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                                String lowerCase = str.toLowerCase(ENGLISH);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (Intrinsics.m34617b("user-agent", lowerCase)) {
                                    webView.getSettings().setUserAgentString(str2);
                                } else {
                                    map.put(str, str2);
                                }
                            }
                        } else {
                            ReadableMap map3 = readableMap.getMap("headers");
                            Intrinsics.m34619d(map3);
                            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map3.keySetIterator();
                            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                                Locale ENGLISH2 = Locale.ENGLISH;
                                Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
                                String lowerCase2 = strNextKey.toLowerCase(ENGLISH2);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                if (Intrinsics.m34617b("user-agent", lowerCase2)) {
                                    webView.getSettings().setUserAgentString(map3.getString(strNextKey));
                                } else {
                                    map.put(strNextKey, map3.getString(strNextKey));
                                }
                            }
                        }
                    }
                    Intrinsics.m34619d(string3);
                    webView.loadUrl(string3, map);
                    return;
                }
                return;
            }
        }
        webView.loadUrl(this.f22658o);
    }

    /* JADX INFO: renamed from: A */
    public final void m25250A(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setGeolocationEnabled(z10);
    }

    /* JADX INFO: renamed from: B */
    public final void m25251B(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        this.f22651h = z10;
        m25247i0(webView);
    }

    /* JADX INFO: renamed from: C */
    public final void m25252C(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHasScrollEvent(z10);
    }

    /* JADX INFO: renamed from: D */
    public final void m25253D(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        if (z10) {
            CookieManager.getInstance().removeAllCookies(null);
            webView.getSettings().setCacheMode(2);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m25254E(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f22600a = str;
    }

    /* JADX INFO: renamed from: F */
    public final void m25255F(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f22601b = str;
    }

    /* JADX INFO: renamed from: G */
    public final void m25256G(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f22605f = z10;
    }

    /* JADX INFO: renamed from: H */
    public final void m25257H(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f22604e = z10;
    }

    /* JADX INFO: renamed from: I */
    public final void m25258I(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setInjectedJavaScriptObject(str);
    }

    /* JADX INFO: renamed from: J */
    public final void m25259J(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptCanOpenWindowsAutomatically(z10);
    }

    /* JADX INFO: renamed from: K */
    public final void m25260K(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptEnabled(z10);
    }

    /* JADX INFO: renamed from: L */
    public final void m25261L(String str) {
        this.f22650g = str;
    }

    /* JADX INFO: renamed from: M */
    public final void m25262M(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMediaPlaybackRequiresUserGesture(z10);
    }

    /* JADX INFO: renamed from: N */
    public final void m25263N(C5915o viewWrapper, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        if (readableArray == null) {
            webView.setMenuCustomItems(null);
            return;
        }
        ArrayList<Object> arrayList = readableArray.toArrayList();
        Intrinsics.m34620e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
        webView.setMenuCustomItems(arrayList);
    }

    /* JADX INFO: renamed from: O */
    public final void m25264O(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setMessagingEnabled(z10);
    }

    /* JADX INFO: renamed from: P */
    public final void m25265P(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f22607n = str;
    }

    /* JADX INFO: renamed from: Q */
    public final void m25266Q(C5915o viewWrapper, int i10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMinimumFontSize(i10);
    }

    /* JADX INFO: renamed from: R */
    public final void m25267R(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        if (str == null || Intrinsics.m34617b("never", str)) {
            webView.getSettings().setMixedContentMode(1);
        } else if (Intrinsics.m34617b("always", str)) {
            webView.getSettings().setMixedContentMode(0);
        } else if (Intrinsics.m34617b("compatibility", str)) {
            webView.getSettings().setMixedContentMode(2);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m25268S(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f22613t = z10;
    }

    /* JADX INFO: renamed from: T */
    public final void m25269T(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        int i10 = 0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1414557169) {
                str.equals("always");
            } else if (iHashCode != 104712844) {
                if (iHashCode == 951530617 && str.equals(FirebaseAnalytics.Param.CONTENT)) {
                    i10 = 1;
                }
            } else if (str.equals("never")) {
                i10 = 2;
            }
        }
        webView.setOverScrollMode(i10);
    }

    /* JADX INFO: renamed from: U */
    public final void m25270U(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        if (AbstractC0115k.m499a("PAYMENT_REQUEST")) {
            AbstractC0109e.m485d(webView.getSettings(), z10);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m25271V(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSaveFormData(!z10);
    }

    /* JADX INFO: renamed from: W */
    public final void m25272W(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        webView.getSettings().setLoadWithOverviewMode(z10);
        webView.getSettings().setUseWideViewPort(z10);
    }

    /* JADX INFO: renamed from: X */
    public final void m25273X(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setBuiltInZoomControls(z10);
    }

    /* JADX INFO: renamed from: Y */
    public final void m25274Y(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDisplayZoomControls(z10);
    }

    /* JADX INFO: renamed from: Z */
    public final void m25275Z(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSupportMultipleWindows(z10);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m25276a0(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHorizontalScrollBarEnabled(z10);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m25277b0(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setVerticalScrollBarEnabled(z10);
    }

    /* JADX INFO: renamed from: c */
    public final C5904d m25278c(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C5904d(context);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m25279c0(C5915o viewWrapper, ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        this.f22652i = readableMap;
    }

    /* JADX INFO: renamed from: d */
    public final C5915o m25280d(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m25282e(context, m25278c(context));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m25281d0(C5915o viewWrapper, int i10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setTextZoom(i10);
    }

    /* JADX INFO: renamed from: e */
    public final C5915o m25282e(C4831X context, final C5904d webView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        m25247i0(webView);
        context.addLifecycleEventListener(webView);
        this.f22646c.mo25240a(webView);
        WebSettings settings = webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        if (AbstractC0115k.m499a("DOCUMENT_START_SCRIPT")) {
            AbstractC0113i.m489c(webView, "(function(){try{var P=window.Navigator&&window.Navigator.prototype;if(P&&'vibrate' in P){P.vibrate=function(){return false;};}}catch(e){}})();", AbstractC7953V.m34363d("*"));
        }
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (C9327a.f34962b) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        webView.setDownloadListener(new DownloadListener() { // from class: com.reactnativecommunity.webview.i
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                C5910j.m25243f(webView, this, str, str2, str3, str4, j10);
            }
        });
        return new C5915o(context, webView);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m25283e0(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        CookieManager.getInstance().setAcceptThirdPartyCookies(viewWrapper.getWebView(), z10);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m25284f0(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        this.f22653j = str;
        m25244g0(viewWrapper);
    }

    /* JADX INFO: renamed from: g */
    public final Map m25285g() {
        return C9037c.m38744a().m38750b("goBack", Integer.valueOf(this.f22661r)).m38750b("goForward", Integer.valueOf(this.f22662s)).m38750b("reload", Integer.valueOf(this.f22663t)).m38750b("stopLoading", Integer.valueOf(this.f22664u)).m38750b("postMessage", Integer.valueOf(this.f22665v)).m38750b("injectJavaScript", Integer.valueOf(this.f22666w)).m38750b("loadUrl", Integer.valueOf(this.f22667x)).m38750b("requestFocus", Integer.valueOf(this.f22668y)).m38750b("clearFormData", Integer.valueOf(this.f22669z)).m38750b("clearCache", Integer.valueOf(this.f22642A)).m38750b("clearHistory", Integer.valueOf(this.f22643B)).m38749a();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m25286h0(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        WebView.setWebContentsDebuggingEnabled(z10);
    }

    /* JADX INFO: renamed from: l */
    public final void m25287l(C5915o viewWrapper) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        ReadableMap readableMap = this.f22652i;
        if (readableMap != null) {
            m25248j(viewWrapper, readableMap);
        }
        this.f22652i = null;
    }

    /* JADX INFO: renamed from: m */
    public final void m25288m(C5915o viewWrapper) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        webView.getThemedReactContext().removeLifecycleEventListener(webView);
        webView.m25223c();
        webView.f22616w = null;
    }

    /* JADX INFO: renamed from: n */
    public final void m25289n(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccess(z10);
    }

    /* JADX INFO: renamed from: o */
    public final void m25290o(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccessFromFileURLs(z10);
    }

    /* JADX INFO: renamed from: p */
    public final void m25291p(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowUniversalAccessFromFileURLs(z10);
    }

    /* JADX INFO: renamed from: q */
    public final void m25292q(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        this.f22647d = z10;
        m25247i0(webView);
    }

    /* JADX INFO: renamed from: r */
    public final void m25293r(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        this.f22648e = z10;
        WebChromeClient webChromeClient = webView.getWebChromeClient();
        if (webChromeClient == null || !(webChromeClient instanceof AbstractC5903c)) {
            return;
        }
        ((AbstractC5903c) webChromeClient).m25217f(z10);
    }

    /* JADX INFO: renamed from: s */
    public final void m25294s(C5915o viewWrapper, String str) {
        int i10;
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        if (Intrinsics.m34617b(str, "hardware")) {
            i10 = 2;
        } else {
            i10 = Intrinsics.m34617b(str, "software") ? 1 : 0;
        }
        webView.setLayerType(i10, null);
    }

    /* JADX INFO: renamed from: t */
    public final void m25295t(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        if (str != null) {
            this.f22654k = WebSettings.getDefaultUserAgent(viewWrapper.getWebView().getContext()) + " " + str;
        } else {
            this.f22654k = null;
        }
        m25244g0(viewWrapper);
    }

    /* JADX INFO: renamed from: u */
    public final void m25296u(C5915o viewWrapper, ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setBasicAuthCredential((readableMap != null && readableMap.hasKey("username") && readableMap.hasKey("password")) ? new C5901a(readableMap.getString("username"), readableMap.getString("password")) : null);
    }

    /* JADX INFO: renamed from: v */
    public final void m25297v(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setCacheMode(z10 ? -1 : 2);
    }

    /* JADX INFO: renamed from: w */
    public final void m25298w(C5915o viewWrapper, String str) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        WebSettings settings = viewWrapper.getWebView().getSettings();
        int i10 = -1;
        if (str != null) {
            switch (str.hashCode()) {
                case -2059164003:
                    if (str.equals("LOAD_NO_CACHE")) {
                        i10 = 2;
                    }
                    break;
                case -1215135800:
                    str.equals("LOAD_DEFAULT");
                    break;
                case -873877826:
                    if (str.equals("LOAD_CACHE_ELSE_NETWORK")) {
                        i10 = 1;
                    }
                    break;
                case 1548620642:
                    if (str.equals("LOAD_CACHE_ONLY")) {
                        i10 = 3;
                    }
                    break;
            }
        }
        settings.setCacheMode(i10);
    }

    /* JADX INFO: renamed from: x */
    public final void m25299x(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDomStorageEnabled(z10);
    }

    /* JADX INFO: renamed from: y */
    public final void m25300y(String str) {
        this.f22649f = str;
    }

    /* JADX INFO: renamed from: z */
    public final void m25301z(C5915o viewWrapper, boolean z10) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        C5904d webView = viewWrapper.getWebView();
        if (AbstractC0115k.m499a("FORCE_DARK")) {
            AbstractC0109e.m483b(webView.getSettings(), z10 ? 2 : 0);
        }
        if (z10 && AbstractC0115k.m499a("FORCE_DARK_STRATEGY")) {
            AbstractC0109e.m484c(webView.getSettings(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m25249k(WebView webView) {
    }
}
