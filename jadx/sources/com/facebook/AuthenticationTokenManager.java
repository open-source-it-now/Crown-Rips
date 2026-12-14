package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p454l0.C8143a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationTokenManager {

    /* JADX INFO: renamed from: d */
    public static final C4304a f17190d = new C4304a(null);

    /* JADX INFO: renamed from: e */
    private static AuthenticationTokenManager f17191e;

    /* JADX INFO: renamed from: a */
    private final C8143a f17192a;

    /* JADX INFO: renamed from: b */
    private final C4470o f17193b;

    /* JADX INFO: renamed from: c */
    private C4469n f17194c;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m34231d2 = {"Lcom/facebook/AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "facebook-core_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
    public static final class CurrentAuthenticationTokenChangedBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
        }
    }

    /* JADX INFO: renamed from: com.facebook.AuthenticationTokenManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4304a {
        public /* synthetic */ C4304a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AuthenticationTokenManager m18942a() {
            AuthenticationTokenManager authenticationTokenManager;
            AuthenticationTokenManager authenticationTokenManager2 = AuthenticationTokenManager.f17191e;
            if (authenticationTokenManager2 != null) {
                return authenticationTokenManager2;
            }
            synchronized (this) {
                authenticationTokenManager = AuthenticationTokenManager.f17191e;
                if (authenticationTokenManager == null) {
                    C8143a c8143aM35083b = C8143a.m35083b(C4322M.m19014m());
                    Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(applicationContext)");
                    AuthenticationTokenManager authenticationTokenManager3 = new AuthenticationTokenManager(c8143aM35083b, new C4470o());
                    AuthenticationTokenManager.f17191e = authenticationTokenManager3;
                    authenticationTokenManager = authenticationTokenManager3;
                }
            }
            return authenticationTokenManager;
        }

        private C4304a() {
        }
    }

    public AuthenticationTokenManager(C8143a localBroadcastManager, C4470o authenticationTokenCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(authenticationTokenCache, "authenticationTokenCache");
        this.f17192a = localBroadcastManager;
        this.f17193b = authenticationTokenCache;
    }

    /* JADX INFO: renamed from: d */
    private final void m18938d(C4469n c4469n, C4469n c4469n2) {
        Intent intent = new Intent(C4322M.m19014m(), (Class<?>) CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", c4469n);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", c4469n2);
        this.f17192a.m35086d(intent);
    }

    /* JADX INFO: renamed from: f */
    private final void m18939f(C4469n c4469n, boolean z10) {
        C4469n c4469nM18940c = m18940c();
        this.f17194c = c4469n;
        if (z10) {
            if (c4469n != null) {
                this.f17193b.m19969b(c4469n);
            } else {
                this.f17193b.m19968a();
                C6124U.m26098i(C4322M.m19014m());
            }
        }
        if (C6124U.m26090e(c4469nM18940c, c4469n)) {
            return;
        }
        m18938d(c4469nM18940c, c4469n);
    }

    /* JADX INFO: renamed from: c */
    public final C4469n m18940c() {
        return this.f17194c;
    }

    /* JADX INFO: renamed from: e */
    public final void m18941e(C4469n c4469n) {
        m18939f(c4469n, true);
    }
}
