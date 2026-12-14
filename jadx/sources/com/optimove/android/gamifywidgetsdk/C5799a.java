package com.optimove.android.gamifywidgetsdk;

import android.util.Log;
import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.optimove.android.gamifywidgetsdk.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5799a {

    /* JADX INFO: renamed from: a */
    private final Runnable f22418a;

    /* JADX INFO: renamed from: b */
    private final Runnable f22419b;

    C5799a(Runnable runnable, Runnable runnable2) {
        this.f22418a = runnable;
        this.f22419b = runnable2;
    }

    @JavascriptInterface
    public void closeWidget() {
        this.f22418a.run();
    }

    @JavascriptInterface
    public void receiveMessage(String str) {
        try {
            if ("READY".equals(new JSONObject(str).getString("type"))) {
                this.f22419b.run();
            }
        } catch (JSONException unused) {
            Log.d("Optimove Gamify", "Incorrect message format: " + str);
        }
    }
}
