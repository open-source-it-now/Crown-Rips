package p366e3;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: e3.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC6148r extends DialogC6129Z {

    /* JADX INFO: renamed from: w */
    public static final a f23307w = new a(null);

    /* JADX INFO: renamed from: x */
    private static final String f23308x = DialogC6148r.class.getName();

    /* JADX INFO: renamed from: v */
    private boolean f23309v;

    /* JADX INFO: renamed from: e3.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DialogC6148r m26306a(Context context, String url, String expectedRedirectUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(expectedRedirectUrl, "expectedRedirectUrl");
            DialogC6129Z.m26171s(context);
            return new DialogC6148r(context, url, expectedRedirectUrl, null);
        }

        private a() {
        }
    }

    public /* synthetic */ DialogC6148r(Context context, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final void m26305F(DialogC6148r this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.cancel();
    }

    @Override // p366e3.DialogC6129Z, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView webViewM26175r = m26175r();
        if (!m26177u() || m26176t() || webViewM26175r == null || !webViewM26175r.isShown()) {
            super.cancel();
            return;
        }
        if (this.f23309v) {
            return;
        }
        this.f23309v = true;
        webViewM26175r.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: e3.q
            @Override // java.lang.Runnable
            public final void run() {
                DialogC6148r.m26305F(this.f23306a);
            }
        }, 1500L);
    }

    @Override // p366e3.DialogC6129Z
    /* JADX INFO: renamed from: w */
    public Bundle mo26178w(String str) {
        Bundle bundleM26115q0 = C6124U.m26115q0(Uri.parse(str).getQuery());
        String string = bundleM26115q0.getString("bridge_args");
        bundleM26115q0.remove("bridge_args");
        if (!C6124U.m26091e0(string)) {
            try {
                bundleM26115q0.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", C6134d.m26240a(new JSONObject(string)));
            } catch (JSONException e10) {
                C6124U.m26107m0(f23308x, "Unable to parse bridge_args JSON", e10);
            }
        }
        String string2 = bundleM26115q0.getString("method_results");
        bundleM26115q0.remove("method_results");
        if (!C6124U.m26091e0(string2)) {
            try {
                bundleM26115q0.putBundle("com.facebook.platform.protocol.RESULT_ARGS", C6134d.m26240a(new JSONObject(string2)));
            } catch (JSONException e11) {
                C6124U.m26107m0(f23308x, "Unable to parse bridge_args JSON", e11);
            }
        }
        bundleM26115q0.remove("version");
        bundleM26115q0.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", C6117M.m26005z());
        return bundleM26115q0;
    }

    private DialogC6148r(Context context, String str, String str2) {
        super(context, str);
        m26173A(str2);
    }
}
