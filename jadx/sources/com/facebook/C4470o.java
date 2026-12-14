package com.facebook;

import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4470o {

    /* JADX INFO: renamed from: b */
    public static final a f18146b = new a(null);

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f18147a;

    /* JADX INFO: renamed from: com.facebook.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C4470o(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f18147a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public final void m19968a() {
        this.f18147a.edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
    }

    /* JADX INFO: renamed from: b */
    public final void m19969b(C4469n authenticationToken) {
        Intrinsics.checkNotNullParameter(authenticationToken, "authenticationToken");
        try {
            this.f18147a.edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", authenticationToken.m19964b().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4470o() {
        SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this(sharedPreferences);
    }
}
