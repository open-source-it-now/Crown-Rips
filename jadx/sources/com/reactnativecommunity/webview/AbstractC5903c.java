package com.reactnativecommunity.webview;

import android.R;
import android.content.ComponentCallbacks2;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p208R3.InterfaceC2152f;
import p208R3.InterfaceC2153g;
import p471m6.C8269f;
import p471m6.C8272i;
import p605x3.C9327a;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: com.reactnativecommunity.webview.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5903c extends WebChromeClient implements LifecycleEventListener {

    /* JADX INFO: renamed from: t */
    protected static final FrameLayout.LayoutParams f22584t = new FrameLayout.LayoutParams(-1, -1, 17);

    /* JADX INFO: renamed from: a */
    protected C5904d f22585a;

    /* JADX INFO: renamed from: b */
    protected View f22586b;

    /* JADX INFO: renamed from: c */
    protected WebChromeClient.CustomViewCallback f22587c;

    /* JADX INFO: renamed from: d */
    protected PermissionRequest f22588d;

    /* JADX INFO: renamed from: e */
    protected List f22589e;

    /* JADX INFO: renamed from: f */
    protected GeolocationPermissions.Callback f22590f;

    /* JADX INFO: renamed from: i */
    protected String f22591i;

    /* JADX INFO: renamed from: n */
    protected boolean f22592n = false;

    /* JADX INFO: renamed from: o */
    protected List f22593o = new ArrayList();

    /* JADX INFO: renamed from: p */
    protected C5904d.d f22594p = null;

    /* JADX INFO: renamed from: q */
    protected boolean f22595q = false;

    /* JADX INFO: renamed from: r */
    protected boolean f22596r = false;

    /* JADX INFO: renamed from: s */
    private InterfaceC2153g f22597s = new InterfaceC2153g() { // from class: com.reactnativecommunity.webview.b
        @Override // p208R3.InterfaceC2153g
        public final boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
            return this.f22583a.m25214d(i10, strArr, iArr);
        }
    };

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends WebViewClient {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f22598a;

        a(WebView webView) {
            this.f22598a = webView;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("targetUrl", str);
            WebView webView2 = this.f22598a;
            ((C5904d) webView2).m25227g(webView2, new C8272i(C5915o.m25333a(this.f22598a), writableMapCreateMap));
            return true;
        }
    }

    public AbstractC5903c(C5904d c5904d) {
        this.f22585a = c5904d;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC2152f m25213b() {
        ComponentCallbacks2 currentActivity = this.f22585a.getThemedReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof InterfaceC2152f) {
            return (InterfaceC2152f) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ boolean m25214d(int i10, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        List list;
        List list2;
        List list3;
        List list4;
        GeolocationPermissions.Callback callback;
        String str;
        this.f22592n = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            String str2 = strArr[i11];
            boolean z11 = iArr[i11] == 0;
            if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = this.f22590f) != null && (str = this.f22591i) != null) {
                if (z11) {
                    callback.invoke(str, true, false);
                } else {
                    callback.invoke(str, false, false);
                }
                this.f22590f = null;
                this.f22591i = null;
            }
            if (str2.equals("android.permission.RECORD_AUDIO")) {
                if (z11 && (list4 = this.f22589e) != null) {
                    list4.add("android.webkit.resource.AUDIO_CAPTURE");
                }
                z10 = true;
            }
            if (str2.equals("android.permission.CAMERA")) {
                if (z11 && (list3 = this.f22589e) != null) {
                    list3.add("android.webkit.resource.VIDEO_CAPTURE");
                }
                z10 = true;
            }
            if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (z11 && (list2 = this.f22589e) != null) {
                    list2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                }
                z10 = true;
            }
        }
        if (z10 && (permissionRequest = this.f22588d) != null && (list = this.f22589e) != null) {
            permissionRequest.grant((String[]) list.toArray(new String[0]));
            this.f22588d = null;
            this.f22589e = null;
        }
        if (this.f22593o.isEmpty()) {
            return true;
        }
        m25215e(this.f22593o);
        return false;
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m25215e(List list) {
        if (this.f22592n) {
            this.f22593o.addAll(list);
            return;
        }
        InterfaceC2152f interfaceC2152fM25213b = m25213b();
        this.f22592n = true;
        interfaceC2152fM25213b.mo8223f((String[]) list.toArray(new String[0]), 3, this.f22597s);
        this.f22593o.clear();
    }

    /* JADX INFO: renamed from: c */
    protected ViewGroup m25216c() {
        return (ViewGroup) this.f22585a.getThemedReactContext().getCurrentActivity().findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: f */
    public void m25217f(boolean z10) {
        this.f22595q = z10;
    }

    /* JADX INFO: renamed from: g */
    public void m25218g(boolean z10) {
        this.f22596r = z10;
    }

    /* JADX INFO: renamed from: h */
    public void m25219h(C5904d.d dVar) {
        this.f22594p = dVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (C9327a.f34962b) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f22596r) {
            webView2.setWebViewClient(new a(webView));
        }
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (AbstractC9471b.m40252a(this.f22585a.getThemedReactContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            callback.invoke(str, true, false);
            return;
        }
        this.f22590f = callback;
        this.f22591i = str;
        m25215e(Collections.singletonList("android.permission.ACCESS_FINE_LOCATION"));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        View view = this.f22586b;
        if (view == null || view.getSystemUiVisibility() == 7942) {
            return;
        }
        this.f22586b.setSystemUiVisibility(7942);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        this.f22589e = new ArrayList();
        ArrayList arrayList = new ArrayList();
        String[] resources = permissionRequest.getResources();
        int length = resources.length;
        int i10 = 0;
        while (true) {
            String str = null;
            if (i10 >= length) {
                break;
            }
            String str2 = resources[i10];
            if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                str = "android.permission.RECORD_AUDIO";
            } else if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                str = "android.permission.CAMERA";
            } else if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (this.f22595q) {
                    this.f22589e.add(str2);
                } else {
                    str = "android.webkit.resource.PROTECTED_MEDIA_ID";
                }
            }
            if (str != null) {
                if (AbstractC9471b.m40252a(this.f22585a.getThemedReactContext(), str) == 0) {
                    this.f22589e.add(str2);
                } else {
                    arrayList.add(str);
                }
            }
            i10++;
        }
        if (arrayList.isEmpty()) {
            permissionRequest.grant((String[]) this.f22589e.toArray(new String[0]));
            this.f22589e = null;
        } else {
            this.f22588d = permissionRequest;
            m25215e(arrayList);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i10) {
        super.onProgressChanged(webView, i10);
        String url = webView.getUrl();
        if (this.f22594p.m25231a()) {
            return;
        }
        int iM25333a = C5915o.m25333a(webView);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", iM25333a);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putString(ImagesContract.URL, url);
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i10 / 100.0f);
        C4837b0.m21110c(this.f22585a.getThemedReactContext(), iM25333a).mo21136b(new C8269f(iM25333a, writableMapCreateMap));
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return ((RNCWebViewModule) this.f22585a.getThemedReactContext().getNativeModule(RNCWebViewModule.class)).startPhotoPickerIntent(valueCallback, fileChooserParams.getAcceptTypes(), fileChooserParams.getMode() == 1, fileChooserParams.isCaptureEnabled());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }
}
