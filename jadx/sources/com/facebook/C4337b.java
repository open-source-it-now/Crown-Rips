package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p430j3.C7754a;

/* JADX INFO: renamed from: com.facebook.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4337b {

    /* JADX INFO: renamed from: d */
    public static final a f17369d = new a(null);

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f17370a;

    /* JADX INFO: renamed from: b */
    private final b f17371b;

    /* JADX INFO: renamed from: c */
    private C4333Y f17372c;

    /* JADX INFO: renamed from: com.facebook.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public final C4333Y m19242a() {
            return new C4333Y(C4322M.m19014m(), null, 2, null);
        }
    }

    public C4337b(SharedPreferences sharedPreferences, b tokenCachingStrategyFactory) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(tokenCachingStrategyFactory, "tokenCachingStrategyFactory");
        this.f17370a = sharedPreferences;
        this.f17371b = tokenCachingStrategyFactory;
    }

    /* JADX INFO: renamed from: b */
    private final C4335a m19234b() {
        String string = this.f17370a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return C4335a.f17341r.m19203b(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final C4335a m19235c() {
        Bundle bundleM19170c = m19236d().m19170c();
        if (bundleM19170c == null || !C4333Y.f17328c.m19177g(bundleM19170c)) {
            return null;
        }
        return C4335a.f17341r.m19204c(bundleM19170c);
    }

    /* JADX INFO: renamed from: d */
    private final C4333Y m19236d() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (this.f17372c == null) {
                synchronized (this) {
                    try {
                        if (this.f17372c == null) {
                            this.f17372c = this.f17371b.m19242a();
                        }
                        Unit unit = Unit.f30640a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C4333Y c4333y = this.f17372c;
            if (c4333y != null) {
                return c4333y;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m19237e() {
        return this.f17370a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    /* JADX INFO: renamed from: h */
    private final boolean m19238h() {
        return C4322M.m18980K();
    }

    /* JADX INFO: renamed from: a */
    public final void m19239a() {
        this.f17370a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (m19238h()) {
            m19236d().m19169a();
        }
    }

    /* JADX INFO: renamed from: f */
    public final C4335a m19240f() {
        if (m19237e()) {
            return m19234b();
        }
        if (!m19238h()) {
            return null;
        }
        C4335a c4335aM19235c = m19235c();
        if (c4335aM19235c != null) {
            m19241g(c4335aM19235c);
            m19236d().m19169a();
        }
        return c4335aM19235c;
    }

    /* JADX INFO: renamed from: g */
    public final void m19241g(C4335a accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        try {
            this.f17370a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.m19197r().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4337b() {
        SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this(sharedPreferences, new b());
    }
}
