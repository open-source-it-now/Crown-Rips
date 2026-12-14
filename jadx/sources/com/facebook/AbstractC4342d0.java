package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6125V;
import p454l0.C8143a;

/* JADX INFO: renamed from: com.facebook.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4342d0 {

    /* JADX INFO: renamed from: a */
    private final BroadcastReceiver f17383a;

    /* JADX INFO: renamed from: b */
    private final C8143a f17384b;

    /* JADX INFO: renamed from: c */
    private boolean f17385c;

    /* JADX INFO: renamed from: com.facebook.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.m34617b("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED", intent.getAction())) {
                AbstractC4342d0.this.mo19255b((C4336a0) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_PROFILE"), (C4336a0) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_PROFILE"));
            }
        }
    }

    public AbstractC4342d0() {
        C6125V.m26151o();
        this.f17383a = new a();
        C8143a c8143aM35083b = C8143a.m35083b(C4322M.m19014m());
        Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(FacebookSdk.getApplicationContext())");
        this.f17384b = c8143aM35083b;
        m19256c();
    }

    /* JADX INFO: renamed from: a */
    private final void m19254a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        this.f17384b.m35085c(this.f17383a, intentFilter);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo19255b(C4336a0 c4336a0, C4336a0 c4336a1);

    /* JADX INFO: renamed from: c */
    public final void m19256c() {
        if (this.f17385c) {
            return;
        }
        m19254a();
        this.f17385c = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m19257d() {
        if (this.f17385c) {
            this.f17384b.m35087e(this.f17383a);
            this.f17385c = false;
        }
    }
}
