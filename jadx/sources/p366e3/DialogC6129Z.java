package p366e3;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.AsyncTaskC4329U;
import com.facebook.C4303A;
import com.facebook.C4305B;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4324O;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.C5080x;
import com.facebook.C5106z;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import p050E1.AbstractC0505b;
import p050E1.AbstractC0508e;
import p050E1.AbstractC0509f;
import p430j3.C7754a;
import p492o3.EnumC8407H;
import p532r4.C8874m;

/* JADX INFO: renamed from: e3.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class DialogC6129Z extends Dialog {

    /* JADX INFO: renamed from: s */
    public static final b f23197s = new b(null);

    /* JADX INFO: renamed from: t */
    private static final int f23198t = AbstractC0509f.f1662a;

    /* JADX INFO: renamed from: u */
    private static volatile int f23199u;

    /* JADX INFO: renamed from: a */
    private String f23200a;

    /* JADX INFO: renamed from: b */
    private String f23201b;

    /* JADX INFO: renamed from: c */
    private d f23202c;

    /* JADX INFO: renamed from: d */
    private WebView f23203d;

    /* JADX INFO: renamed from: e */
    private ProgressDialog f23204e;

    /* JADX INFO: renamed from: f */
    private ImageView f23205f;

    /* JADX INFO: renamed from: i */
    private FrameLayout f23206i;

    /* JADX INFO: renamed from: n */
    private e f23207n;

    /* JADX INFO: renamed from: o */
    private boolean f23208o;

    /* JADX INFO: renamed from: p */
    private boolean f23209p;

    /* JADX INFO: renamed from: q */
    private boolean f23210q;

    /* JADX INFO: renamed from: r */
    private WindowManager.LayoutParams f23211r;

    /* JADX INFO: renamed from: e3.Z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m26190a() {
            C6125V.m26151o();
            return DialogC6129Z.f23199u;
        }

        /* JADX INFO: renamed from: b */
        protected final void m26191b(Context context) {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo != null ? applicationInfo.metaData : null) != null && DialogC6129Z.f23199u == 0) {
                    m26194e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        /* JADX INFO: renamed from: c */
        public final DialogC6129Z m26192c(Context context, String str, Bundle bundle, int i10, d dVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            DialogC6129Z.m26171s(context);
            return new DialogC6129Z(context, str, bundle, i10, EnumC8407H.FACEBOOK, dVar, null);
        }

        /* JADX INFO: renamed from: d */
        public final DialogC6129Z m26193d(Context context, String str, Bundle bundle, int i10, EnumC8407H targetApp, d dVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(targetApp, "targetApp");
            DialogC6129Z.m26171s(context);
            return new DialogC6129Z(context, str, bundle, i10, targetApp, dVar, null);
        }

        /* JADX INFO: renamed from: e */
        public final void m26194e(int i10) {
            if (i10 == 0) {
                i10 = DialogC6129Z.f23198t;
            }
            DialogC6129Z.f23199u = i10;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: e3.Z$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            ProgressDialog progressDialog;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            if (!DialogC6129Z.this.f23209p && (progressDialog = DialogC6129Z.this.f23204e) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = DialogC6129Z.this.f23206i;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView webViewM26175r = DialogC6129Z.this.m26175r();
            if (webViewM26175r != null) {
                webViewM26175r.setVisibility(0);
            }
            ImageView imageView = DialogC6129Z.this.f23205f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            DialogC6129Z.this.f23210q = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bitmap) {
            ProgressDialog progressDialog;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            C6124U.m26105l0("FacebookSDK.WebDialog", "Webview loading URL: " + url);
            super.onPageStarted(view, url, bitmap);
            if (DialogC6129Z.this.f23209p || (progressDialog = DialogC6129Z.this.f23204e) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            super.onReceivedError(view, i10, description, failingUrl);
            DialogC6129Z.this.m26180y(new C5080x(description, i10, failingUrl));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedSslError(view, handler, error);
            handler.cancel();
            DialogC6129Z.this.m26180y(new C5080x(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            int i10;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            C6124U.m26105l0("FacebookSDK.WebDialog", "Redirect URL: " + url);
            Uri uri = Uri.parse(url);
            boolean z10 = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
            if (!StringsKt.m35015K(url, DialogC6129Z.this.f23201b, false, 2, null)) {
                if (StringsKt.m35015K(url, "fbconnect://cancel", false, 2, null)) {
                    DialogC6129Z.this.cancel();
                    return true;
                }
                if (!z10 && !StringsKt.m34864Q(url, "touch", false, 2, null)) {
                    try {
                        DialogC6129Z.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                return false;
            }
            Bundle bundleMo26178w = DialogC6129Z.this.mo26178w(url);
            String string = bundleMo26178w.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (string == null) {
                string = bundleMo26178w.getString("error_type");
            }
            String string2 = bundleMo26178w.getString("error_msg");
            if (string2 == null) {
                string2 = bundleMo26178w.getString("error_message");
            }
            if (string2 == null) {
                string2 = bundleMo26178w.getString("error_description");
            }
            String string3 = bundleMo26178w.getString("error_code");
            if (string3 == null || C6124U.m26091e0(string3)) {
                i10 = -1;
            } else {
                try {
                    i10 = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                    i10 = -1;
                }
            }
            if (C6124U.m26091e0(string) && C6124U.m26091e0(string2) && i10 == -1) {
                DialogC6129Z.this.m26181z(bundleMo26178w);
            } else if ((string == null || !(Intrinsics.m34617b(string, "access_denied") || Intrinsics.m34617b(string, "OAuthAccessDeniedException"))) && i10 != 4201) {
                DialogC6129Z.this.m26180y(new C4324O(new C4306C(i10, string, string2), string2));
            } else {
                DialogC6129Z.this.cancel();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: e3.Z$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo26195a(Bundle bundle, C5106z c5106z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e3.Z$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class e extends AsyncTask {

        /* JADX INFO: renamed from: a */
        private final String f23220a;

        /* JADX INFO: renamed from: b */
        private final Bundle f23221b;

        /* JADX INFO: renamed from: c */
        private Exception[] f23222c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ DialogC6129Z f23223d;

        public e(DialogC6129Z dialogC6129Z, String action, Bundle parameters) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f23223d = dialogC6129Z;
            this.f23220a = action;
            this.f23221b = parameters;
            this.f23222c = new Exception[0];
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m26197c(String[] results, int i10, e this$0, CountDownLatch latch, C4331W response) {
            Intrinsics.checkNotNullParameter(results, "$results");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(latch, "$latch");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                C4306C c4306cM19158b = response.m19158b();
                String str = "Error staging photo.";
                if (c4306cM19158b != null) {
                    String strM18946d = c4306cM19158b.m18946d();
                    if (strM18946d != null) {
                        str = strM18946d;
                    }
                    throw new C4303A(response, str);
                }
                JSONObject jSONObjectM19159c = response.m19159c();
                if (jSONObjectM19159c == null) {
                    throw new C5106z("Error staging photo.");
                }
                String strOptString = jSONObjectM19159c.optString("uri");
                if (strOptString == null) {
                    throw new C5106z("Error staging photo.");
                }
                results[i10] = strOptString;
                latch.countDown();
            } catch (Exception e10) {
                this$0.f23222c[i10] = e10;
            }
        }

        /* JADX INFO: renamed from: b */
        protected String[] m26198b(Void... p10) {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return null;
                }
                try {
                    Intrinsics.checkNotNullParameter(p10, "p0");
                    String[] stringArray = this.f23221b.getStringArray("media");
                    if (stringArray == null) {
                        return null;
                    }
                    final String[] strArr = new String[stringArray.length];
                    this.f23222c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    C4335a c4335aM19206e = C4335a.f17341r.m19206e();
                    try {
                        int length = stringArray.length;
                        for (final int i10 = 0; i10 < length; i10++) {
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((AsyncTaskC4329U) it.next()).cancel(true);
                                }
                                return null;
                            }
                            Uri uri = Uri.parse(stringArray[i10]);
                            if (C6124U.m26095g0(uri)) {
                                strArr[i10] = uri.toString();
                                countDownLatch.countDown();
                            } else {
                                C4326Q.b bVar = new C4326Q.b() { // from class: e3.a0
                                    @Override // com.facebook.C4326Q.b
                                    /* JADX INFO: renamed from: a */
                                    public final void mo19030a(C4331W c4331w) {
                                        DialogC6129Z.e.m26197c(strArr, i10, this, countDownLatch, c4331w);
                                    }
                                };
                                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                                concurrentLinkedQueue.add(C8874m.m37970u(c4335aM19206e, uri, bVar).m19060l());
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((AsyncTaskC4329U) it2.next()).cancel(true);
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        protected void m26199d(String[] strArr) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return;
                }
                try {
                    ProgressDialog progressDialog = this.f23223d.f23204e;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    for (Exception exc : this.f23222c) {
                        if (exc != null) {
                            this.f23223d.m26180y(exc);
                            return;
                        }
                    }
                    if (strArr == null) {
                        this.f23223d.m26180y(new C5106z("Failed to stage photos for web dialog"));
                        return;
                    }
                    List listD = AbstractC7967j.m34408d(strArr);
                    if (listD.contains(null)) {
                        this.f23223d.m26180y(new C5106z("Failed to stage photos for web dialog"));
                        return;
                    }
                    C6124U.m26119s0(this.f23221b, "media", new JSONArray((Collection) listD));
                    this.f23223d.f23200a = C6124U.m26094g(C6120P.m26032b(), C4322M.m19025x() + "/dialog/" + this.f23220a, this.f23221b).toString();
                    ImageView imageView = this.f23223d.f23205f;
                    if (imageView == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    this.f23223d.m26152C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String[]] */
        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return null;
                }
                try {
                    this = m26198b((Void[]) objArr);
                    return this;
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return;
                }
                try {
                    m26199d((String[]) obj);
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }
    }

    /* JADX INFO: renamed from: e3.Z$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23224a;

        static {
            int[] iArr = new int[EnumC8407H.values().length];
            try {
                iArr[EnumC8407H.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23224a = iArr;
        }
    }

    /* JADX INFO: renamed from: e3.Z$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends WebView {
        g(Context context) {
            super(context);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            try {
                super.onWindowFocusChanged(z10);
            } catch (NullPointerException unused) {
            }
        }
    }

    public /* synthetic */ DialogC6129Z(Context context, String str, Bundle bundle, int i10, EnumC8407H enumC8407H, d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, bundle, i10, enumC8407H, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m26152C(int i10) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        g gVar = new g(getContext());
        this.f23203d = gVar;
        gVar.setVerticalScrollBarEnabled(false);
        WebView webView = this.f23203d;
        if (webView != null) {
            webView.setHorizontalScrollBarEnabled(false);
        }
        WebView webView2 = this.f23203d;
        if (webView2 != null) {
            webView2.setWebViewClient(new c());
        }
        WebView webView3 = this.f23203d;
        WebSettings settings = webView3 != null ? webView3.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView4 = this.f23203d;
        if (webView4 != null) {
            String str = this.f23200a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            webView4.loadUrl(str);
        }
        WebView webView5 = this.f23203d;
        if (webView5 != null) {
            webView5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView6 = this.f23203d;
        if (webView6 != null) {
            webView6.setVisibility(4);
        }
        WebView webView7 = this.f23203d;
        WebSettings settings2 = webView7 != null ? webView7.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView8 = this.f23203d;
        WebSettings settings3 = webView8 != null ? webView8.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebView webView9 = this.f23203d;
        if (webView9 != null) {
            webView9.setFocusable(true);
        }
        WebView webView10 = this.f23203d;
        if (webView10 != null) {
            webView10.setFocusableInTouchMode(true);
        }
        WebView webView11 = this.f23203d;
        if (webView11 != null) {
            webView11.setOnTouchListener(new View.OnTouchListener() { // from class: e3.W
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return DialogC6129Z.m26153D(view, motionEvent);
                }
            });
        }
        linearLayout.setPadding(i10, i10, i10, i10);
        linearLayout.addView(this.f23203d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f23206i;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final boolean m26153D(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    /* JADX INFO: renamed from: o */
    private final void m26168o() {
        ImageView imageView = new ImageView(getContext());
        this.f23205f = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: e3.Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC6129Z.m26169p(this.f23196a, view);
            }
        });
        Drawable drawable = getContext().getResources().getDrawable(AbstractC0505b.f1644b);
        ImageView imageView2 = this.f23205f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f23205f;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m26169p(DialogC6129Z this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cancel();
    }

    /* JADX INFO: renamed from: q */
    private final int m26170q(int i10, float f10, int i11, int i12) {
        double d10;
        int i13 = (int) (i10 / f10);
        if (i13 <= i11) {
            d10 = 1.0d;
        } else {
            d10 = i13 >= i12 ? 0.5d : ((((double) (i12 - i13)) / ((double) (i12 - i11))) * 0.5d) + 0.5d;
        }
        return (int) (((double) i10) * d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s */
    public static final void m26171s(Context context) {
        f23197s.m26191b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final void m26172v(DialogC6129Z this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cancel();
    }

    /* JADX INFO: renamed from: A */
    protected final void m26173A(String expectedRedirectUrl) {
        Intrinsics.checkNotNullParameter(expectedRedirectUrl, "expectedRedirectUrl");
        this.f23201b = expectedRedirectUrl;
    }

    /* JADX INFO: renamed from: B */
    public final void m26174B(d dVar) {
        this.f23202c = dVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f23202c == null || this.f23208o) {
            return;
        }
        m26180y(new C4305B());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.f23203d;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.f23209p && (progressDialog = this.f23204e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f23209p = false;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (C6124U.m26113p0(context) && (layoutParams = this.f23211r) != null) {
            if ((layoutParams != null ? layoutParams.token : null) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Set token on onAttachedToWindow(): ");
                WindowManager.LayoutParams layoutParams2 = this.f23211r;
                sb2.append(layoutParams2 != null ? layoutParams2.token : null);
                C6124U.m26105l0("FacebookSDK.WebDialog", sb2.toString());
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f23204e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f23204e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(AbstractC0508e.f1658d));
        }
        ProgressDialog progressDialog3 = this.f23204e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f23204e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: e3.X
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    DialogC6129Z.m26172v(this.f23195a, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.f23206i = new FrameLayout(getContext());
        m26179x();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        m26168o();
        if (this.f23200a != null) {
            ImageView imageView = this.f23205f;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m26152C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f23206i;
        if (frameLayout != null) {
            frameLayout.addView(this.f23205f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f23206i;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f23209p = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i10 == 4) {
            WebView webView = this.f23203d;
            if (webView != null && webView != null && webView.canGoBack()) {
                WebView webView2 = this.f23203d;
                if (webView2 != null) {
                    webView2.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i10, event);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        e eVar = this.f23207n;
        if (eVar != null) {
            if ((eVar != null ? eVar.getStatus() : null) == AsyncTask.Status.PENDING) {
                e eVar2 = this.f23207n;
                if (eVar2 != null) {
                    eVar2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f23204e;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        m26179x();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        e eVar = this.f23207n;
        if (eVar != null) {
            eVar.cancel(true);
            ProgressDialog progressDialog = this.f23204e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.token == null) {
            this.f23211r = params;
        }
        super.onWindowAttributesChanged(params);
    }

    /* JADX INFO: renamed from: r */
    protected final WebView m26175r() {
        return this.f23203d;
    }

    /* JADX INFO: renamed from: t */
    protected final boolean m26176t() {
        return this.f23208o;
    }

    /* JADX INFO: renamed from: u */
    protected final boolean m26177u() {
        return this.f23210q;
    }

    /* JADX INFO: renamed from: w */
    public Bundle mo26178w(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleM26115q0 = C6124U.m26115q0(uri.getQuery());
        bundleM26115q0.putAll(C6124U.m26115q0(uri.getFragment()));
        return bundleM26115q0;
    }

    /* JADX INFO: renamed from: x */
    public final void m26179x() {
        Object systemService = getContext().getSystemService("window");
        Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int i12 = i10 < i11 ? i10 : i11;
        if (i10 < i11) {
            i10 = i11;
        }
        int iMin = Math.min(m26170q(i12, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int iMin2 = Math.min(m26170q(i10, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(iMin, iMin2);
        }
    }

    /* JADX INFO: renamed from: y */
    protected final void m26180y(Throwable th) {
        if (this.f23202c == null || this.f23208o) {
            return;
        }
        this.f23208o = true;
        C5106z c5106z = th instanceof C5106z ? (C5106z) th : new C5106z(th);
        d dVar = this.f23202c;
        if (dVar != null) {
            dVar.mo26195a(null, c5106z);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: z */
    protected final void m26181z(Bundle bundle) {
        d dVar = this.f23202c;
        if (dVar == null || this.f23208o) {
            return;
        }
        this.f23208o = true;
        if (dVar != null) {
            dVar.mo26195a(bundle, null);
        }
        dismiss();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    protected DialogC6129Z(Context context, String url) {
        this(context, url, f23197s.m26190a());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    private DialogC6129Z(Context context, String str, int i10) {
        super(context, i10 == 0 ? f23197s.m26190a() : i10);
        this.f23201b = "fbconnect://success";
        this.f23200a = str;
    }

    private DialogC6129Z(Context context, String str, Bundle bundle, int i10, EnumC8407H enumC8407H, d dVar) {
        Uri uriM26094g;
        super(context, i10 == 0 ? f23197s.m26190a() : i10);
        this.f23201b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = C6124U.m26080Y(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f23201b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
        bundle.putString("client_id", C4322M.m19015n());
        C8014J c8014j = C8014J.f30729a;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{C4322M.m18974E()}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
        bundle.putString("sdk", str3);
        this.f23202c = dVar;
        if (Intrinsics.m34617b(str, FirebaseAnalytics.Event.SHARE) && bundle.containsKey("media")) {
            this.f23207n = new e(this, str, bundle);
            return;
        }
        if (f.f23224a[enumC8407H.ordinal()] == 1) {
            uriM26094g = C6124U.m26094g(C6120P.m26041k(), "oauth/authorize", bundle);
        } else {
            uriM26094g = C6124U.m26094g(C6120P.m26032b(), C4322M.m19025x() + "/dialog/" + str, bundle);
        }
        this.f23200a = uriM26094g.toString();
    }

    /* JADX INFO: renamed from: e3.Z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Context f23212a;

        /* JADX INFO: renamed from: b */
        private String f23213b;

        /* JADX INFO: renamed from: c */
        private String f23214c;

        /* JADX INFO: renamed from: d */
        private int f23215d;

        /* JADX INFO: renamed from: e */
        private d f23216e;

        /* JADX INFO: renamed from: f */
        private Bundle f23217f;

        /* JADX INFO: renamed from: g */
        private C4335a f23218g;

        public a(Context context, String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            C4335a.c cVar = C4335a.f17341r;
            this.f23218g = cVar.m19206e();
            if (!cVar.m19208g()) {
                String strM26064K = C6124U.m26064K(context);
                if (strM26064K == null) {
                    throw new C5106z("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.f23213b = strM26064K;
            }
            m26182b(context, action, bundle);
        }

        /* JADX INFO: renamed from: b */
        private final void m26182b(Context context, String str, Bundle bundle) {
            this.f23212a = context;
            this.f23214c = str;
            if (bundle != null) {
                this.f23217f = bundle;
            } else {
                this.f23217f = new Bundle();
            }
        }

        /* JADX INFO: renamed from: a */
        public DialogC6129Z mo26183a() {
            C4335a c4335a = this.f23218g;
            if (c4335a != null) {
                Bundle bundle = this.f23217f;
                if (bundle != null) {
                    bundle.putString("app_id", c4335a != null ? c4335a.m19185c() : null);
                }
                Bundle bundle2 = this.f23217f;
                if (bundle2 != null) {
                    C4335a c4335a2 = this.f23218g;
                    bundle2.putString("access_token", c4335a2 != null ? c4335a2.m19194m() : null);
                }
            } else {
                Bundle bundle3 = this.f23217f;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.f23213b);
                }
            }
            b bVar = DialogC6129Z.f23197s;
            Context context = this.f23212a;
            if (context != null) {
                return bVar.m26192c(context, this.f23214c, this.f23217f, this.f23215d, this.f23216e);
            }
            throw new IllegalStateException("Required value was null.");
        }

        /* JADX INFO: renamed from: c */
        public final String m26184c() {
            return this.f23213b;
        }

        /* JADX INFO: renamed from: d */
        public final Context m26185d() {
            return this.f23212a;
        }

        /* JADX INFO: renamed from: e */
        public final d m26186e() {
            return this.f23216e;
        }

        /* JADX INFO: renamed from: f */
        public final Bundle m26187f() {
            return this.f23217f;
        }

        /* JADX INFO: renamed from: g */
        public final int m26188g() {
            return this.f23215d;
        }

        /* JADX INFO: renamed from: h */
        public final a m26189h(d dVar) {
            this.f23216e = dVar;
            return this;
        }

        public a(Context context, String str, String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            this.f23213b = C6125V.m26150n(str == null ? C6124U.m26064K(context) : str, "applicationId");
            m26182b(context, action, bundle);
        }
    }
}
