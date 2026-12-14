package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6109E;
import p366e3.C6117M;
import p366e3.C6124U;
import p366e3.C6136f;
import p454l0.C8143a;
import p492o3.EnumC8407H;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m34231d2 = {"Lcom/facebook/CustomTabMainActivity;", "Landroid/app/Activity;", "<init>", "()V", "", "resultCode", "Landroid/content/Intent;", "resultIntent", "", "a", "(ILandroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "", "Z", "shouldCloseCustomTab", "Landroid/content/BroadcastReceiver;", "b", "Landroid/content/BroadcastReceiver;", "redirectReceiver", "c", "facebook-common_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class CustomTabMainActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final String f17224d = CustomTabMainActivity.class.getSimpleName() + ".extra_action";

    /* JADX INFO: renamed from: e */
    public static final String f17225e = CustomTabMainActivity.class.getSimpleName() + ".extra_params";

    /* JADX INFO: renamed from: f */
    public static final String f17226f = CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";

    /* JADX INFO: renamed from: i */
    public static final String f17227i = CustomTabMainActivity.class.getSimpleName() + ".extra_url";

    /* JADX INFO: renamed from: n */
    public static final String f17228n = CustomTabMainActivity.class.getSimpleName() + ".extra_targetApp";

    /* JADX INFO: renamed from: o */
    public static final String f17229o = CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* JADX INFO: renamed from: p */
    public static final String f17230p = CustomTabMainActivity.class.getSimpleName() + ".no_activity_exception";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean shouldCloseCustomTab = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private BroadcastReceiver redirectReceiver;

    /* JADX INFO: renamed from: com.facebook.CustomTabMainActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Bundle m18964b(String str) {
            Uri uri = Uri.parse(str);
            Bundle bundleM26115q0 = C6124U.m26115q0(uri.getQuery());
            bundleM26115q0.putAll(C6124U.m26115q0(uri.getFragment()));
            return bundleM26115q0;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.CustomTabMainActivity$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4310b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17233a;

        static {
            int[] iArr = new int[EnumC8407H.values().length];
            try {
                iArr[EnumC8407H.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f17233a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.CustomTabMainActivity$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4311c extends BroadcastReceiver {
        C4311c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intent intent2 = new Intent(CustomTabMainActivity.this, (Class<?>) CustomTabMainActivity.class);
            intent2.setAction(CustomTabMainActivity.f17229o);
            String str = CustomTabMainActivity.f17227i;
            intent2.putExtra(str, intent.getStringExtra(str));
            intent2.addFlags(603979776);
            CustomTabMainActivity.this.startActivity(intent2);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m18962a(int resultCode, Intent resultIntent) {
        BroadcastReceiver broadcastReceiver = this.redirectReceiver;
        if (broadcastReceiver != null) {
            C8143a.m35083b(this).m35087e(broadcastReceiver);
        }
        if (resultIntent != null) {
            String stringExtra = resultIntent.getStringExtra(f17227i);
            Bundle bundleM18964b = stringExtra != null ? INSTANCE.m18964b(stringExtra) : new Bundle();
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "intent");
            Intent intentM25995p = C6117M.m25995p(intent, bundleM18964b, null);
            if (intentM25995p != null) {
                resultIntent = intentM25995p;
            }
            setResult(resultCode, resultIntent);
        } else {
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "intent");
            setResult(resultCode, C6117M.m25995p(intent2, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        String str = CustomTabActivity.f17219c;
        if (Intrinsics.m34617b(str, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (savedInstanceState != null || (stringExtra = getIntent().getStringExtra(f17224d)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f17225e);
        boolean zM26251a = (C4310b.f17233a[EnumC8407H.f31859b.m36367a(getIntent().getStringExtra(f17228n)).ordinal()] == 1 ? new C6109E(stringExtra, bundleExtra) : new C6136f(stringExtra, bundleExtra)).m26251a(this, getIntent().getStringExtra(f17226f));
        this.shouldCloseCustomTab = false;
        if (!zM26251a) {
            setResult(0, getIntent().putExtra(f17230p, true));
            finish();
        } else {
            C4311c c4311c = new C4311c();
            this.redirectReceiver = c4311c;
            C8143a.m35083b(this).m35085c(c4311c, new IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (Intrinsics.m34617b(f17229o, intent.getAction())) {
            C8143a.m35083b(this).m35086d(new Intent(CustomTabActivity.f17220d));
            m18962a(-1, intent);
        } else if (Intrinsics.m34617b(CustomTabActivity.f17219c, intent.getAction())) {
            m18962a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.shouldCloseCustomTab) {
            m18962a(0, null);
        }
        this.shouldCloseCustomTab = true;
    }
}
