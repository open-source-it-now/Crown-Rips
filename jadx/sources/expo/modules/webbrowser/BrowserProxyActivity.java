package expo.modules.webbrowser;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.browser.customtabs.C3478d;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, m34231d2 = {"Lexpo/modules/webbrowser/BrowserProxyActivity;", "Landroid/app/Activity;", "<init>", "()V", "", "b", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "outState", "onSaveInstanceState", "onRestoreInstanceState", "", "a", "Z", "hasLaunchedCustomTab", "wasPaused", "c", "expo-web-browser_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class BrowserProxyActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static WeakReference f24231d = new WeakReference(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean hasLaunchedCustomTab;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean wasPaused;

    /* JADX INFO: renamed from: expo.modules.webbrowser.BrowserProxyActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final WeakReference m27277a() {
            return BrowserProxyActivity.f24231d;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m27276b() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(603979776);
            startActivity(launchIntentForPackage);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("expo.modules.webbrowser.EXTRA_URL");
        Intent intent = Build.VERSION.SDK_INT >= 33 ? (Intent) getIntent().getParcelableExtra("expo.modules.webbrowser.EXTRA_CUSTOM_TABS_INTENT_DATA", Intent.class) : (Intent) getIntent().getParcelableExtra("expo.modules.webbrowser.EXTRA_CUSTOM_TABS_INTENT_DATA");
        if (stringExtra == null || intent == null) {
            finish();
            return;
        }
        C3478d c3478dM14072a = new C3478d.b().m14072a();
        Intrinsics.checkNotNullExpressionValue(c3478dM14072a, "build(...)");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            c3478dM14072a.f12952a.putExtras(extras);
        }
        String str = intent.getPackage();
        if (str != null) {
            c3478dM14072a.f12952a.setPackage(str);
        }
        c3478dM14072a.m14068a(this, Uri.parse(stringExtra));
        f24231d = new WeakReference(this);
        this.hasLaunchedCustomTab = true;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.wasPaused = true;
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        this.hasLaunchedCustomTab = savedInstanceState.getBoolean("hasLaunchedCustomTab", false);
        this.wasPaused = savedInstanceState.getBoolean("wasPaused", false);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.hasLaunchedCustomTab && this.wasPaused) {
            m27276b();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("hasLaunchedCustomTab", this.hasLaunchedCustomTab);
        outState.putBoolean("wasPaused", this.wasPaused);
    }
}
