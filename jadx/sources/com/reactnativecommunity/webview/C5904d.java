package com.reactnativecommunity.webview;

import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.views.scroll.C4923g;
import com.facebook.react.views.scroll.C4931o;
import com.facebook.react.views.scroll.EnumC4932p;
import com.google.firebase.heartbeatinfo.AbstractC5595f;
import com.google.firebase.messaging.Constants;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p013B0.AbstractC0105a;
import p013B0.AbstractC0113i;
import p013B0.AbstractC0115k;
import p013B0.C0107c;
import p110J1.AbstractC1026a;
import p381f4.AbstractC6457e;
import p381f4.C6456d;
import p471m6.C8265b;
import p471m6.C8271h;

/* JADX INFO: renamed from: com.reactnativecommunity.webview.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5904d extends WebView implements LifecycleEventListener {

    /* JADX INFO: renamed from: a */
    protected String f22600a;

    /* JADX INFO: renamed from: b */
    protected String f22601b;

    /* JADX INFO: renamed from: c */
    protected e f22602c;

    /* JADX INFO: renamed from: d */
    protected AbstractC0113i.b f22603d;

    /* JADX INFO: renamed from: e */
    protected boolean f22604e;

    /* JADX INFO: renamed from: f */
    protected boolean f22605f;

    /* JADX INFO: renamed from: i */
    protected boolean f22606i;

    /* JADX INFO: renamed from: n */
    protected String f22607n;

    /* JADX INFO: renamed from: o */
    protected RNCWebViewMessagingModule f22608o;

    /* JADX INFO: renamed from: p */
    protected C5906f f22609p;

    /* JADX INFO: renamed from: q */
    protected boolean f22610q;

    /* JADX INFO: renamed from: r */
    private C4923g f22611r;

    /* JADX INFO: renamed from: s */
    protected boolean f22612s;

    /* JADX INFO: renamed from: t */
    protected boolean f22613t;

    /* JADX INFO: renamed from: u */
    protected d f22614u;

    /* JADX INFO: renamed from: v */
    protected List f22615v;

    /* JADX INFO: renamed from: w */
    WebChromeClient f22616w;

    /* JADX INFO: renamed from: x */
    protected String f22617x;

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements AbstractC0113i.b {
        b() {
        }

        @Override // p013B0.AbstractC0113i.b
        /* JADX INFO: renamed from: a */
        public void mo498a(WebView webView, C0107c c0107c, Uri uri, boolean z10, AbstractC0105a abstractC0105a) {
            C5904d.this.m25229j(c0107c.m481b(), uri.toString());
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f22625a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f22626b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f22627c;

        c(WebView webView, String str, String str2) {
            this.f22625a = webView;
            this.f22626b = str;
            this.f22627c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5906f c5906f = C5904d.this.f22609p;
            if (c5906f == null) {
                return;
            }
            WritableMap writableMapM25235a = c5906f.m25235a(this.f22625a, this.f22626b);
            writableMapM25235a.putString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, this.f22627c);
            C5904d c5904d = C5904d.this;
            if (c5904d.f22608o != null) {
                c5904d.m25225e(writableMapM25235a);
            } else {
                c5904d.m25227g(this.f22625a, new C8271h(C5915o.m25333a(this.f22625a), writableMapM25235a));
            }
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class d {

        /* JADX INFO: renamed from: a */
        private boolean f22629a = false;

        protected d() {
        }

        /* JADX INFO: renamed from: a */
        public boolean m25231a() {
            return this.f22629a;
        }

        /* JADX INFO: renamed from: b */
        public void m25232b(boolean z10) {
            this.f22629a = z10;
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected class e {

        /* JADX INFO: renamed from: a */
        private String f22630a = "RNCWebViewBridge";

        /* JADX INFO: renamed from: b */
        C5904d f22631b;

        e(C5904d c5904d) {
            this.f22631b = c5904d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m25234b(String str) {
            C5904d c5904d = this.f22631b;
            c5904d.m25229j(str, c5904d.getUrl());
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            if (this.f22631b.getMessagingEnabled()) {
                this.f22631b.post(new Runnable() { // from class: com.reactnativecommunity.webview.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f22633a.m25234b(str);
                    }
                });
            } else {
                AbstractC1026a.m3944F(this.f22630a, "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView.");
            }
        }
    }

    public C5904d(C4831X c4831x) {
        super(c4831x);
        this.f22603d = null;
        this.f22604e = true;
        this.f22605f = true;
        this.f22606i = false;
        this.f22610q = false;
        this.f22612s = false;
        this.f22613t = false;
        this.f22617x = null;
        this.f22608o = (RNCWebViewMessagingModule) ((C4831X) getContext()).m21061b().getJSModule(RNCWebViewMessagingModule.class);
        this.f22614u = new d();
    }

    /* JADX INFO: renamed from: i */
    private void m25220i() {
        String str;
        if (getSettings().getJavaScriptEnabled()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return ");
            if (this.f22617x == null) {
                str = null;
            } else {
                str = "`" + this.f22617x + "`";
            }
            sb2.append(str);
            sb2.append("; };\n})();");
            m25228h(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25221a() {
        String str;
        if (!getSettings().getJavaScriptEnabled() || (str = this.f22600a) == null || TextUtils.isEmpty(str)) {
            return;
        }
        m25228h("(function() {\n" + this.f22600a + ";\n})();");
        m25220i();
    }

    /* JADX INFO: renamed from: b */
    public void m25222b() {
        String str;
        if (!getSettings().getJavaScriptEnabled() || (str = this.f22601b) == null || TextUtils.isEmpty(str)) {
            return;
        }
        m25228h("(function() {\n" + this.f22601b + ";\n})();");
        m25220i();
    }

    /* JADX INFO: renamed from: c */
    protected void m25223c() {
        setWebViewClient(null);
        destroy();
    }

    /* JADX INFO: renamed from: d */
    protected void m25224d(C5904d c5904d) {
        if (AbstractC0115k.m499a("WEB_MESSAGE_LISTENER")) {
            if (this.f22603d == null) {
                this.f22603d = new b();
                AbstractC0113i.m490d(c5904d, "ReactNativeWebView", AbstractC5595f.m24262a(new Object[]{"*"}), this.f22603d);
            }
        } else if (this.f22602c == null) {
            e eVar = new e(c5904d);
            this.f22602c = eVar;
            addJavascriptInterface(eVar, "ReactNativeWebView");
        }
        m25220i();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        WebChromeClient webChromeClient = this.f22616w;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
        super.destroy();
    }

    /* JADX INFO: renamed from: e */
    protected void m25225e(WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMap);
        writableNativeMap.putString("messagingModuleName", this.f22607n);
        this.f22608o.onMessage(writableNativeMap);
    }

    /* JADX INFO: renamed from: f */
    protected boolean m25226f(WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMap);
        writableNativeMap.putString("messagingModuleName", this.f22607n);
        this.f22608o.onShouldStartLoadWithRequest(writableNativeMap);
        return true;
    }

    /* JADX INFO: renamed from: g */
    protected void m25227g(WebView webView, AbstractC6457e abstractC6457e) {
        C4837b0.m21110c(getThemedReactContext(), C5915o.m25333a(webView)).mo21136b(abstractC6457e);
    }

    public boolean getMessagingEnabled() {
        return this.f22606i;
    }

    public C5906f getRNCWebViewClient() {
        return this.f22609p;
    }

    public ReactApplicationContext getReactApplicationContext() {
        return getThemedReactContext().m21061b();
    }

    public C4831X getThemedReactContext() {
        return (C4831X) getContext();
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f22616w;
    }

    /* JADX INFO: renamed from: h */
    protected void m25228h(String str) {
        evaluateJavascript(str, null);
    }

    /* JADX INFO: renamed from: j */
    public void m25229j(String str, String str2) {
        getThemedReactContext();
        if (this.f22609p != null) {
            post(new c(this, str2, str));
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, str);
        if (this.f22608o != null) {
            m25225e(writableMapCreateMap);
        } else {
            m25227g(this, new C8271h(C5915o.m25333a(this), writableMapCreateMap));
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        m25223c();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        if (this.f22612s) {
            if (this.f22611r == null) {
                this.f22611r = new C4923g();
            }
            if (this.f22611r.m21411c(i10, i11)) {
                m25227g(this, C4931o.m21609y(C5915o.m25333a(this), EnumC4932p.SCROLL, i10, i11, this.f22611r.m21409a(), this.f22611r.m21410b(), computeHorizontalScrollRange(), computeVerticalScrollRange(), getWidth(), getHeight()));
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f22610q) {
            m25227g(this, new C6456d(C5915o.m25333a(this), i10, i11));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f22613t) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBasicAuthCredential(C5901a c5901a) {
        this.f22609p.m25238d(c5901a);
    }

    public void setHasScrollEvent(boolean z10) {
        this.f22612s = z10;
    }

    public void setInjectedJavaScriptObject(String str) {
        this.f22617x = str;
        m25220i();
    }

    public void setMenuCustomItems(List<Map<String, String>> list) {
        this.f22615v = list;
    }

    public void setMessagingEnabled(boolean z10) {
        if (this.f22606i == z10) {
            return;
        }
        this.f22606i = z10;
        if (z10) {
            m25224d(this);
        }
    }

    public void setNestedScrollEnabled(boolean z10) {
        this.f22613t = z10;
    }

    public void setSendContentSizeChangeEvents(boolean z10) {
        this.f22610q = z10;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f22616w = webChromeClient;
        super.setWebChromeClient(webChromeClient);
        if (webChromeClient instanceof AbstractC5903c) {
            ((AbstractC5903c) webChromeClient).m25219h(this.f22614u);
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C5906f) {
            C5906f c5906f = (C5906f) webViewClient;
            this.f22609p = c5906f;
            c5906f.m25239e(this.f22614u);
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i10) {
        return this.f22615v == null ? super.startActionMode(callback, i10) : super.startActionMode(new a(callback), i10);
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends ActionMode.Callback2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ActionMode.Callback f22618a;

        /* JADX INFO: renamed from: com.reactnativecommunity.webview.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9588a implements ValueCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ MenuItem f22620a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ WritableMap f22621b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ ActionMode f22622c;

            C9588a(MenuItem menuItem, WritableMap writableMap, ActionMode actionMode) {
                this.f22620a = menuItem;
                this.f22621b = writableMap;
                this.f22622c = actionMode;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                String string;
                Map map = (Map) C5904d.this.f22615v.get(this.f22620a.getItemId());
                this.f22621b.putString(Constants.ScionAnalytics.PARAM_LABEL, (String) map.get(Constants.ScionAnalytics.PARAM_LABEL));
                this.f22621b.putString("key", (String) map.get("key"));
                try {
                    string = new JSONObject(str).getString("selection");
                } catch (JSONException unused) {
                    string = "";
                }
                this.f22621b.putString("selectedText", string);
                C5904d c5904d = C5904d.this;
                c5904d.m25227g(c5904d, new C8265b(C5915o.m25333a(C5904d.this), this.f22621b));
                this.f22622c.finish();
            }
        }

        a(ActionMode.Callback callback) {
            this.f22618a = callback;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            C5904d.this.evaluateJavascript("(function(){return {selection: window.getSelection().toString()} })()", new C9588a(menuItem, Arguments.createMap(), actionMode));
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            for (int i10 = 0; i10 < C5904d.this.f22615v.size(); i10++) {
                menu.add(0, i10, i10, (CharSequence) ((Map) C5904d.this.f22615v.get(i10)).get(Constants.ScionAnalytics.PARAM_LABEL));
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback2
        public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            ActionMode.Callback callback = this.f22618a;
            if (callback instanceof ActionMode.Callback2) {
                ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
            } else {
                super.onGetContentRect(actionMode, view, rect);
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
