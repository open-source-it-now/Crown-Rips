package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p366e3.C6125V;
import p454l0.C8143a;

/* JADX INFO: renamed from: com.facebook.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4468m {

    /* JADX INFO: renamed from: d */
    public static final a f18134d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final String f18135e = AbstractC4468m.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final BroadcastReceiver f18136a;

    /* JADX INFO: renamed from: b */
    private final C8143a f18137b;

    /* JADX INFO: renamed from: c */
    private boolean f18138c;

    /* JADX INFO: renamed from: com.facebook.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.m34617b("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", intent.getAction())) {
                C6124U.m26105l0(AbstractC4468m.f18135e, "AccessTokenChanged");
                AbstractC4468m.this.mo19936d((C4335a) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (C4335a) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public AbstractC4468m() {
        C6125V.m26151o();
        this.f18136a = new b();
        C8143a c8143aM35083b = C8143a.m35083b(C4322M.m19014m());
        Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(FacebookSdk.getApplicationContext())");
        this.f18137b = c8143aM35083b;
        m19961e();
    }

    /* JADX INFO: renamed from: b */
    private final void m19959b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.f18137b.m35085c(this.f18136a, intentFilter);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19960c() {
        return this.f18138c;
    }

    /* JADX INFO: renamed from: d */
    protected abstract void mo19936d(C4335a c4335a, C4335a c4335a2);

    /* JADX INFO: renamed from: e */
    public final void m19961e() {
        if (this.f18138c) {
            return;
        }
        m19959b();
        this.f18138c = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m19962f() {
        if (this.f18138c) {
            this.f18137b.m35087e(this.f18136a);
            this.f18138c = false;
        }
    }
}
