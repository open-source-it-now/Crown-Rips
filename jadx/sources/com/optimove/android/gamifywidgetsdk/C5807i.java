package com.optimove.android.gamifywidgetsdk;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.AbstractC2510i;
import p246U5.AbstractC2511j;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: com.optimove.android.gamifywidgetsdk.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5807i {

    /* JADX INFO: renamed from: a */
    private final Activity f22427a;

    /* JADX INFO: renamed from: b */
    private final String f22428b;

    /* JADX INFO: renamed from: c */
    private final String f22429c;

    /* JADX INFO: renamed from: d */
    private final String f22430d;

    /* JADX INFO: renamed from: e */
    private final Runnable f22431e;

    /* JADX INFO: renamed from: f */
    private final Dialog f22432f;

    /* JADX INFO: renamed from: g */
    private WebView f22433g;

    /* JADX INFO: renamed from: h */
    private ProgressBar f22434h;

    /* JADX INFO: renamed from: i */
    private TextView f22435i;

    /* JADX INFO: renamed from: com.optimove.android.gamifywidgetsdk.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C5807i.this.f22427a.runOnUiThread(new Runnable() { // from class: com.optimove.android.gamifywidgetsdk.g
                @Override // java.lang.Runnable
                public final void run() {
                    C5807i.this.f22434h.setVisibility(8);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceRequest.isForMainFrame()) {
                Activity activity = C5807i.this.f22427a;
                final C5807i c5807i = C5807i.this;
                activity.runOnUiThread(new Runnable() { // from class: com.optimove.android.gamifywidgetsdk.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        c5807i.m25031p();
                    }
                });
            }
        }
    }

    C5807i(Activity activity, String str, String str2, String str3, Runnable runnable) {
        this.f22427a = activity;
        this.f22428b = str;
        this.f22429c = str2;
        this.f22430d = str3;
        this.f22431e = runnable;
        Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        this.f22432f = dialog;
        dialog.setContentView(((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(AbstractC2511j.f8899a, (ViewGroup) null), new RelativeLayout.LayoutParams(-1, -1));
        this.f22433g = (WebView) dialog.findViewById(AbstractC2510i.f8896c);
        this.f22434h = (ProgressBar) dialog.findViewById(AbstractC2510i.f8895b);
        this.f22435i = (TextView) dialog.findViewById(AbstractC2510i.f8894a);
        m25026j();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25018b(C5807i c5807i, DialogInterface dialogInterface) {
        c5807i.m25027k();
        c5807i.f22431e.run();
    }

    /* JADX INFO: renamed from: i */
    private String m25025i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "INIT");
            String str = this.f22429c;
            if (str != null) {
                jSONObject.put("userId", str);
            }
            String str2 = this.f22430d;
            if (str2 != null) {
                jSONObject.put("token", str2);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{\"type\":\"INIT\"}";
        }
    }

    /* JADX INFO: renamed from: j */
    private void m25026j() {
        WebSettings settings = this.f22433g.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        this.f22433g.addJavascriptInterface(new C5799a(new Runnable() { // from class: com.optimove.android.gamifywidgetsdk.b
            @Override // java.lang.Runnable
            public final void run() {
                C5807i c5807i = this.f22420a;
                c5807i.f22427a.runOnUiThread(new Runnable() { // from class: com.optimove.android.gamifywidgetsdk.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        c5807i.m25028l();
                    }
                });
            }
        }, new Runnable() { // from class: com.optimove.android.gamifywidgetsdk.c
            @Override // java.lang.Runnable
            public final void run() {
                C5807i c5807i = this.f22421a;
                c5807i.f22427a.runOnUiThread(new Runnable() { // from class: com.optimove.android.gamifywidgetsdk.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        c5807i.m25030n();
                    }
                });
            }
        }), "AndroidBridge");
        this.f22433g.setWebViewClient(new a());
    }

    /* JADX INFO: renamed from: k */
    private void m25027k() {
        WebView webView = this.f22433g;
        if (webView != null) {
            webView.destroy();
            this.f22433g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m25028l() {
        if (this.f22432f.isShowing()) {
            this.f22432f.dismiss();
        }
    }

    /* JADX INFO: renamed from: m */
    private String m25029m(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("token")) {
                jSONObject.put("token", "[REDACTED]");
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "[unparseable]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m25030n() {
        String strM25025i = m25025i();
        Log.d("Optimove Gamify", "sending INIT: " + m25029m(strM25025i));
        this.f22433g.evaluateJavascript("window.postMessage(" + strM25025i + ", '*');", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m25031p() {
        this.f22434h.setVisibility(8);
        this.f22433g.setVisibility(8);
        this.f22435i.setVisibility(0);
    }

    /* JADX INFO: renamed from: o */
    void m25032o() {
        this.f22432f.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.optimove.android.gamifywidgetsdk.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C5807i.m25018b(this.f22422a, dialogInterface);
            }
        });
        this.f22433g.loadUrl(this.f22428b);
        this.f22432f.show();
    }
}
