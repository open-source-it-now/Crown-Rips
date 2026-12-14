package com.reactnativecommunity.webview;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.views.scroll.EnumC4932p;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p444k4.C7859p;
import p444k4.InterfaceC7860q;
import p555t3.C9037c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC1700a(name = "RNCWebView")
public class RNCWebViewManager extends ViewGroupManager<C5915o> implements InterfaceC7860q {
    private final InterfaceC4845f0 mDelegate = new C7859p(this);
    private final C5910j mRNCWebViewManagerImpl = new C5910j(true);

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return this.mRNCWebViewManagerImpl.m25285g();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = C9037c.m38745b();
        }
        exportedCustomDirectEventTypeConstants.put("topLoadingStart", C9037c.m38746c("registrationName", "onLoadingStart"));
        exportedCustomDirectEventTypeConstants.put("topLoadingFinish", C9037c.m38746c("registrationName", "onLoadingFinish"));
        exportedCustomDirectEventTypeConstants.put("topLoadingError", C9037c.m38746c("registrationName", "onLoadingError"));
        exportedCustomDirectEventTypeConstants.put("topLoadingSubResourceError", C9037c.m38746c("registrationName", "onLoadingSubResourceError"));
        exportedCustomDirectEventTypeConstants.put("topMessage", C9037c.m38746c("registrationName", "onMessage"));
        exportedCustomDirectEventTypeConstants.put("topLoadingProgress", C9037c.m38746c("registrationName", "onLoadingProgress"));
        exportedCustomDirectEventTypeConstants.put("topShouldStartLoadWithRequest", C9037c.m38746c("registrationName", "onShouldStartLoadWithRequest"));
        exportedCustomDirectEventTypeConstants.put(EnumC4932p.m21614b(EnumC4932p.SCROLL), C9037c.m38746c("registrationName", "onScroll"));
        exportedCustomDirectEventTypeConstants.put("topHttpError", C9037c.m38746c("registrationName", "onHttpError"));
        exportedCustomDirectEventTypeConstants.put("topRenderProcessGone", C9037c.m38746c("registrationName", "onRenderProcessGone"));
        exportedCustomDirectEventTypeConstants.put("topCustomMenuSelection", C9037c.m38746c("registrationName", "onCustomMenuSelection"));
        exportedCustomDirectEventTypeConstants.put("topOpenWindow", C9037c.m38746c("registrationName", "onOpenWindow"));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCWebView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C4831X c4831x, C5915o c5915o) {
        c5915o.getWebView().setWebViewClient(new C5906f());
    }

    @Override // p444k4.InterfaceC7860q
    public void clearCache(C5915o c5915o, boolean z10) {
        c5915o.getWebView().clearCache(z10);
    }

    @Override // p444k4.InterfaceC7860q
    public void clearFormData(C5915o c5915o) {
        c5915o.getWebView().clearFormData();
    }

    @Override // p444k4.InterfaceC7860q
    public void clearHistory(C5915o c5915o) {
        c5915o.getWebView().clearHistory();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C5915o createViewInstance(C4831X c4831x) {
        return this.mRNCWebViewManagerImpl.m25280d(c4831x);
    }

    @Override // p444k4.InterfaceC7860q
    public void goBack(C5915o c5915o) {
        c5915o.getWebView().goBack();
    }

    @Override // p444k4.InterfaceC7860q
    public void goForward(C5915o c5915o) {
        c5915o.getWebView().goForward();
    }

    @Override // p444k4.InterfaceC7860q
    public void injectJavaScript(C5915o c5915o, String str) {
        c5915o.getWebView().m25228h(str);
    }

    @Override // p444k4.InterfaceC7860q
    public void loadUrl(C5915o c5915o, String str) {
        c5915o.getWebView().loadUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C5915o c5915o) {
        super.onAfterUpdateTransaction(c5915o);
        this.mRNCWebViewManagerImpl.m25287l(c5915o);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(C5915o c5915o) {
        this.mRNCWebViewManagerImpl.m25288m(c5915o);
        super.onDropViewInstance(c5915o);
    }

    @Override // p444k4.InterfaceC7860q
    public void postMessage(C5915o c5915o, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, str);
            c5915o.getWebView().m25228h("(function () {var event;var data = " + jSONObject.toString() + ";try {event = new MessageEvent('message', data);} catch (e) {event = document.createEvent('MessageEvent');event.initMessageEvent('message', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();");
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C5915o c5915o, String str, ReadableArray readableArray) {
        super.receiveCommand(c5915o, str, readableArray);
    }

    @Override // p444k4.InterfaceC7860q
    public void reload(C5915o c5915o) {
        c5915o.getWebView().reload();
    }

    @Override // p444k4.InterfaceC7860q
    public void requestFocus(C5915o c5915o) {
        c5915o.requestFocus();
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "allowFileAccess")
    public void setAllowFileAccess(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25289n(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "allowFileAccessFromFileURLs")
    public void setAllowFileAccessFromFileURLs(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25290o(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "allowUniversalAccessFromFileURLs")
    public void setAllowUniversalAccessFromFileURLs(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25291p(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "allowsFullscreenVideo")
    public void setAllowsFullscreenVideo(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25292q(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "allowsProtectedMedia")
    public void setAllowsProtectedMedia(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25293r(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "androidLayerType")
    public void setAndroidLayerType(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25294s(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "applicationNameForUserAgent")
    public void setApplicationNameForUserAgent(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25295t(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "basicAuthCredential")
    public void setBasicAuthCredential(C5915o c5915o, ReadableMap readableMap) {
        this.mRNCWebViewManagerImpl.m25296u(c5915o, readableMap);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "cacheEnabled")
    public void setCacheEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25297v(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "cacheMode")
    public void setCacheMode(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25298w(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "domStorageEnabled")
    public void setDomStorageEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25299x(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "downloadingMessage")
    public void setDownloadingMessage(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25300y(str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "forceDarkOn")
    public void setForceDarkOn(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25301z(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "geolocationEnabled")
    public void setGeolocationEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25250A(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "hasOnOpenWindowEvent")
    public void setHasOnOpenWindowEvent(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25251B(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "hasOnScroll")
    public void setHasOnScroll(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25252C(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "incognito")
    public void setIncognito(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25253D(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "injectedJavaScript")
    public void setInjectedJavaScript(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25254E(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "injectedJavaScriptBeforeContentLoaded")
    public void setInjectedJavaScriptBeforeContentLoaded(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25255F(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25256G(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "injectedJavaScriptForMainFrameOnly")
    public void setInjectedJavaScriptForMainFrameOnly(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25257H(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "injectedJavaScriptObject")
    public void setInjectedJavaScriptObject(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25258I(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "javaScriptCanOpenWindowsAutomatically")
    public void setJavaScriptCanOpenWindowsAutomatically(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25259J(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25260K(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "lackPermissionToDownloadMessage")
    public void setLackPermissionToDownloadMessage(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25261L(str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "mediaPlaybackRequiresUserAction")
    public void setMediaPlaybackRequiresUserAction(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25262M(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "menuItems")
    public void setMenuItems(C5915o c5915o, ReadableArray readableArray) {
        this.mRNCWebViewManagerImpl.m25263N(c5915o, readableArray);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "messagingEnabled")
    public void setMessagingEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25264O(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "messagingModuleName")
    public void setMessagingModuleName(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25265P(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "minimumFontSize")
    public void setMinimumFontSize(C5915o c5915o, int i10) {
        this.mRNCWebViewManagerImpl.m25266Q(c5915o, i10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "mixedContentMode")
    public void setMixedContentMode(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25267R(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25268S(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "newSource")
    public void setNewSource(C5915o c5915o, ReadableMap readableMap) {
        this.mRNCWebViewManagerImpl.m25279c0(c5915o, readableMap);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "overScrollMode")
    public void setOverScrollMode(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25269T(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "paymentRequestEnabled")
    public void setPaymentRequestEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25270U(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "saveFormDataDisabled")
    public void setSaveFormDataDisabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25271V(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "scalesPageToFit")
    public void setScalesPageToFit(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25272W(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "setBuiltInZoomControls")
    public void setSetBuiltInZoomControls(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25273X(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "setDisplayZoomControls")
    public void setSetDisplayZoomControls(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25274Y(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "setSupportMultipleWindows")
    public void setSetSupportMultipleWindows(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25275Z(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25276a0(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25277b0(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "textZoom")
    public void setTextZoom(C5915o c5915o, int i10) {
        this.mRNCWebViewManagerImpl.m25281d0(c5915o, i10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25283e0(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "userAgent")
    public void setUserAgent(C5915o c5915o, String str) {
        this.mRNCWebViewManagerImpl.m25284f0(c5915o, str);
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "webviewDebuggingEnabled")
    public void setWebviewDebuggingEnabled(C5915o c5915o, boolean z10) {
        this.mRNCWebViewManagerImpl.m25286h0(c5915o, z10);
    }

    @Override // p444k4.InterfaceC7860q
    public void stopLoading(C5915o c5915o) {
        c5915o.getWebView().stopLoading();
    }

    @Override // p444k4.InterfaceC7860q
    public void setAllowingReadAccessToURL(C5915o c5915o, String str) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAllowsAirPlayForMediaPlayback(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAllowsBackForwardNavigationGestures(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAllowsInlineMediaPlayback(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAllowsLinkPreview(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAllowsPictureInPictureMediaPlayback(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAutoManageStatusBarEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setAutomaticallyAdjustContentInsets(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setBounces(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setContentInset(C5915o c5915o, ReadableMap readableMap) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setContentInsetAdjustmentBehavior(C5915o c5915o, String str) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setContentMode(C5915o c5915o, String str) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setDataDetectorTypes(C5915o c5915o, ReadableArray readableArray) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setDecelerationRate(C5915o c5915o, double d10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setDirectionalLockEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setEnableApplePay(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setFraudulentWebsiteWarningEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setHasOnFileDownload(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setHideKeyboardAccessoryView(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setIndicatorStyle(C5915o c5915o, String str) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setKeyboardDisplayRequiresUserAction(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setLimitsNavigationsToAppBoundDomains(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setMediaCapturePermissionGrantType(C5915o c5915o, String str) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setPagingEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setPullToRefreshEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setRefreshControlLightMode(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setScrollEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setSharedCookiesEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    @InterfaceC4073a(name = "suppressMenuItems")
    public void setSuppressMenuItems(C5915o c5915o, ReadableArray readableArray) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setTextInteractionEnabled(C5915o c5915o, boolean z10) {
    }

    @Override // p444k4.InterfaceC7860q
    public void setUseSharedProcessPool(C5915o c5915o, boolean z10) {
    }
}
