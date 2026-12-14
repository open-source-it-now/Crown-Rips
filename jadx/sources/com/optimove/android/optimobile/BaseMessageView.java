package com.optimove.android.optimobile;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.net.http.SslError;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.google.firebase.messaging.Constants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.AbstractC2508g;
import p246U5.AbstractC2510i;
import p246U5.AbstractC2511j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class BaseMessageView extends WebViewClient {
    private static final String HOST_MESSAGE_TYPE_CLOSE_MESSAGE = "CLOSE_MESSAGE";
    private static final String HOST_MESSAGE_TYPE_PRESENT_MESSAGE = "PRESENT_MESSAGE";
    private static final String HOST_MESSAGE_TYPE_SET_NOTCH_INSETS = "SET_NOTCH_INSETS";
    private static final String JS_NAME = "Android";
    private static final String TAG = "com.optimove.android.optimobile.BaseMessageView";
    protected final Activity currentActivity;
    private Dialog dialog;
    private final boolean manageStatusBarColor;
    private boolean prevFlagDrawsSystemBarBackgrounds;
    private boolean prevFlagTranslucentStatus;
    private int prevStatusBarColor;
    private ProgressBar spinner;

    /* JADX INFO: renamed from: wv */
    private WebView f22461wv;
    private State state = State.INITIAL;
    private boolean pageFinished = false;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected enum MessageCloseSource {
        HARDWARE,
        CLIENT
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum State {
        INITIAL,
        LOADING,
        READY,
        DISPOSED
    }

    BaseMessageView(Activity activity, boolean z10) {
        this.currentActivity = activity;
        this.manageStatusBarColor = z10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m25090a(BaseMessageView baseMessageView, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        baseMessageView.getClass();
        if (i10 != 4 || keyEvent.getAction() == 0) {
            return true;
        }
        baseMessageView.closeCurrentMessage(MessageCloseSource.HARDWARE);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25091b(BaseMessageView baseMessageView) {
        if (baseMessageView.state == State.DISPOSED) {
            return;
        }
        baseMessageView.setSpinnerVisibility(8);
        baseMessageView.onMessageOpened();
    }

    private void closeDialog(Activity activity) {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.setOnKeyListener(null);
            this.dialog.dismiss();
            if (this.manageStatusBarColor) {
                unsetStatusBarColorForDialog(activity);
            }
        }
        WebView webView = this.f22461wv;
        if (webView != null) {
            webView.destroy();
        }
        this.dialog = null;
        this.f22461wv = null;
        this.spinner = null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m25093d(BaseMessageView baseMessageView) {
        if (baseMessageView.state == State.DISPOSED) {
            return;
        }
        baseMessageView.state = State.READY;
        baseMessageView.maybeSetNotchInsets(baseMessageView.currentActivity);
        baseMessageView.sendCurrentMessageToClient();
    }

    private Pair<Boolean, Boolean> determineNotchPositions(Window window, List<Rect> list) {
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        boolean z10 = false;
        boolean z11 = false;
        for (Rect rect : list) {
            if (rect.top == 0) {
                int i10 = rect.left;
                int i11 = displayMetrics.widthPixels;
                int i12 = rect.right;
                if (i10 > i11 - i12) {
                    z11 = true;
                } else if (i10 < i11 - i12) {
                    z10 = true;
                }
            } else if (rect.right >= displayMetrics.widthPixels) {
                z11 = true;
            } else if (rect.left == 0) {
                z10 = true;
            }
        }
        return new Pair<>(Boolean.valueOf(z10), Boolean.valueOf(z11));
    }

    private void maybeSetNotchInsets(Context context) {
        Window window;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        Dialog dialog = this.dialog;
        if (dialog == null || (window = dialog.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
            return;
        }
        List<Rect> boundingRects = displayCutout.getBoundingRects();
        if (boundingRects.isEmpty()) {
            return;
        }
        Pair<Boolean, Boolean> pairDetermineNotchPositions = determineNotchPositions(window, boundingRects);
        float f10 = context.getResources().getDisplayMetrics().density;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hasNotchOnTheLeft", pairDetermineNotchPositions.first);
            jSONObject.put("hasNotchOnTheRight", pairDetermineNotchPositions.second);
            jSONObject.put("insetTop", displayCutout.getSafeInsetTop() / f10);
            jSONObject.put("insetRight", displayCutout.getSafeInsetRight() / f10);
            jSONObject.put("insetBottom", displayCutout.getSafeInsetBottom() / f10);
            jSONObject.put("insetLeft", displayCutout.getSafeInsetLeft() / f10);
            sendToClient(HOST_MESSAGE_TYPE_SET_NOTCH_INSETS, jSONObject);
        } catch (JSONException e10) {
            Optimobile.log(TAG, e10.getMessage());
        }
    }

    private void setSpinnerVisibility(int i10) {
        ProgressBar progressBar = this.spinner;
        if (progressBar != null) {
            progressBar.setVisibility(i10);
        }
    }

    private void setStatusBarColorForDialog(Activity activity) {
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        this.prevStatusBarColor = window.getStatusBarColor();
        int i10 = window.getAttributes().flags;
        if (Build.VERSION.SDK_INT < 30) {
            this.prevFlagTranslucentStatus = (i10 & 67108864) != 0;
            window.clearFlags(67108864);
        }
        this.prevFlagDrawsSystemBarBackgrounds = (i10 & Integer.MIN_VALUE) != 0;
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(activity.getResources().getColor(AbstractC2508g.f8892a, null));
    }

    private void unsetStatusBarColorForDialog(Activity activity) {
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        window.setStatusBarColor(this.prevStatusBarColor);
        if (this.prevFlagTranslucentStatus) {
            window.addFlags(67108864);
        }
        if (this.prevFlagDrawsSystemBarBackgrounds) {
            return;
        }
        window.clearFlags(Integer.MIN_VALUE);
    }

    protected void closeCurrentMessage(MessageCloseSource messageCloseSource) {
        sendToClient(HOST_MESSAGE_TYPE_CLOSE_MESSAGE, null);
        onMessageCloseRequested(messageCloseSource);
    }

    void dispose() {
        State state = this.state;
        State state2 = State.DISPOSED;
        if (state == state2) {
            return;
        }
        closeDialog(this.currentActivity);
        this.state = state2;
    }

    protected abstract JSONObject getCurrentMessageContent();

    void handleViewError() {
        dispose();
        onViewError();
    }

    protected abstract void onCommand(JSONObject jSONObject);

    protected abstract void onExecuteActions(JSONObject jSONObject);

    protected abstract void onMessageCloseRequested(MessageCloseSource messageCloseSource);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void onMessageClosedByClient();

    protected abstract void onMessageOpened();

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        webView.setBackgroundColor(0);
        if (this.manageStatusBarColor) {
            setStatusBarColorForDialog(this.currentActivity);
        }
        this.pageFinished = true;
        sendCurrentMessageToClient();
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        Optimobile.log(TAG, "Error code: " + i10 + ". " + str + " " + str2);
        boolean zMatches = str2.substring(str2.length() + (-4)).matches(".mp4|.m4a|.m4p|.m4b|.m4r|.m4v");
        if (i10 == -1 && "net::ERR_FAILED".equals(str) && zMatches) {
            return;
        }
        handleViewError();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        try {
            if (webResourceRequest.getUrl().toString().startsWith(Optimobile.urlForService(UrlBuilder.Service.IAR, ""))) {
                if (404 == webResourceResponse.getStatusCode()) {
                    webView.clearCache(true);
                }
                handleViewError();
            }
        } catch (Optimobile.PartialInitialisationException unused) {
            Optimobile.log(TAG, "Cannot handle HTTP error: credentials not yet available");
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.cancel();
        handleViewError();
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        handleViewError();
        return true;
    }

    protected abstract void onViewError();

    @JavascriptInterface
    public void postClientMessage(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            string.getClass();
            switch (string) {
                case "READY":
                    this.currentActivity.runOnUiThread(new Runnable() { // from class: com.optimove.android.optimobile.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseMessageView.m25093d(this.f22487a);
                        }
                    });
                    break;
                case "EXECUTE_ACTIONS":
                    onExecuteActions(jSONObjectOptJSONObject);
                    break;
                case "MESSAGE_CLOSED":
                    this.currentActivity.runOnUiThread(new Runnable() { // from class: com.optimove.android.optimobile.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f22489a.onMessageClosedByClient();
                        }
                    });
                    break;
                case "MESSAGE_OPENED":
                    this.currentActivity.runOnUiThread(new Runnable() { // from class: com.optimove.android.optimobile.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseMessageView.m25091b(this.f22488a);
                        }
                    });
                    break;
                case "PRESENTATION_ERROR":
                    this.currentActivity.runOnUiThread(new Runnable() { // from class: com.optimove.android.optimobile.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f22490a.handleViewError();
                        }
                    });
                    break;
                case "COMMAND":
                    onCommand(jSONObjectOptJSONObject);
                    break;
                default:
                    Log.d(TAG, "Unknown message type: " + string);
                    break;
            }
        } catch (JSONException unused) {
            Log.d(TAG, "Incorrect message format: " + str);
        }
    }

    protected void sendCurrentMessageToClient() {
        if (this.state == State.READY && this.pageFinished) {
            sendToClient(HOST_MESSAGE_TYPE_PRESENT_MESSAGE, getCurrentMessageContent());
        }
    }

    protected void sendToClient(String str, JSONObject jSONObject) {
        if (this.f22461wv == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONObject);
            jSONObject2.put("type", str);
            this.f22461wv.evaluateJavascript("window.postHostMessage(" + jSONObject2.toString() + ")", null);
        } catch (JSONException unused) {
            Log.d(TAG, "Could not create client message");
        }
    }

    protected void showWebView(Activity activity, String str) {
        try {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
            this.dialog = dialog;
            Window window = dialog.getWindow();
            if (window != null) {
                this.dialog.getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
                window.getDecorView().setSystemUiVisibility(1280);
            }
            this.dialog.setContentView(((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(AbstractC2511j.f8900b, (ViewGroup) null), layoutParams);
            this.dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.optimove.android.optimobile.b
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return BaseMessageView.m25090a(this.f22486a, dialogInterface, i10, keyEvent);
                }
            });
            this.f22461wv = (WebView) this.dialog.findViewById(AbstractC2510i.f8898e);
            ProgressBar progressBar = (ProgressBar) this.dialog.findViewById(AbstractC2510i.f8897d);
            this.spinner = progressBar;
            WebView webView = this.f22461wv;
            if (webView != null && progressBar != null) {
                webView.getSettings().setCacheMode(-1);
                this.f22461wv.setBackgroundColor(0);
                WebSettings settings = this.f22461wv.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setAllowFileAccess(false);
                settings.setAllowContentAccess(false);
                settings.setMediaPlaybackRequiresUserGesture(false);
                this.f22461wv.addJavascriptInterface(this, JS_NAME);
                this.f22461wv.setWebViewClient(this);
                this.dialog.show();
                setSpinnerVisibility(0);
                this.f22461wv.loadUrl(str);
                this.state = State.LOADING;
                return;
            }
            dispose();
        } catch (Exception e10) {
            Optimobile.log(TAG, e10.getMessage());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }
}
