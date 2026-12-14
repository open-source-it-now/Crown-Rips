package com.facebook;

import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4338b0 {

    /* JADX INFO: renamed from: b */
    public static final a f17373b = new a(null);

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f17374a;

    /* JADX INFO: renamed from: com.facebook.b0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C4338b0() {
        SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this.f17374a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public final void m19243a() {
        this.f17374a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }

    /* JADX INFO: renamed from: b */
    public final C4336a0 m19244b() {
        String string = this.f17374a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string != null) {
            try {
                return new C4336a0(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m19245c(C4336a0 profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        JSONObject jSONObjectM19220j = profile.m19220j();
        if (jSONObjectM19220j != null) {
            this.f17374a.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObjectM19220j.toString()).apply();
        }
    }
}
