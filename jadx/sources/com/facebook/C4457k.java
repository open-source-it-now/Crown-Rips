package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6124U;
import p415i1.C6819n;
import p415i1.EnumC6794M;
import p454l0.C8143a;

/* JADX INFO: renamed from: com.facebook.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4457k {

    /* JADX INFO: renamed from: f */
    public static final a f18041f = new a(null);

    /* JADX INFO: renamed from: g */
    private static C4457k f18042g;

    /* JADX INFO: renamed from: a */
    private final C8143a f18043a;

    /* JADX INFO: renamed from: b */
    private final C4337b f18044b;

    /* JADX INFO: renamed from: c */
    private C4335a f18045c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f18046d;

    /* JADX INFO: renamed from: e */
    private Date f18047e;

    /* JADX INFO: renamed from: com.facebook.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final C4326Q m19868c(C4335a c4335a, C4326Q.b bVar) {
            e eVarM19870f = m19870f(c4335a);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", eVarM19870f.mo19872a());
            bundle.putString("client_id", c4335a.m19185c());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(c4335a, eVarM19870f.mo19873b(), bVar);
            c4326qM19111x.m19056J(bundle);
            c4326qM19111x.m19055I(EnumC4332X.GET);
            return c4326qM19111x;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final C4326Q m19869d(C4335a c4335a, C4326Q.b bVar) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(c4335a, "me/permissions", bVar);
            c4326qM19111x.m19056J(bundle);
            c4326qM19111x.m19055I(EnumC4332X.GET);
            return c4326qM19111x;
        }

        /* JADX INFO: renamed from: f */
        private final e m19870f(C4335a c4335a) {
            String strM19190i = c4335a.m19190i();
            if (strM19190i == null) {
                strM19190i = "facebook";
            }
            return Intrinsics.m34617b(strM19190i, "instagram") ? new c() : new b();
        }

        /* JADX INFO: renamed from: e */
        public final C4457k m19871e() {
            C4457k c4457k;
            C4457k c4457k2 = C4457k.f18042g;
            if (c4457k2 != null) {
                return c4457k2;
            }
            synchronized (this) {
                c4457k = C4457k.f18042g;
                if (c4457k == null) {
                    C8143a c8143aM35083b = C8143a.m35083b(C4322M.m19014m());
                    Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(applicationContext)");
                    C4457k c4457k3 = new C4457k(c8143aM35083b, new C4337b());
                    C4457k.f18042g = c4457k3;
                    c4457k = c4457k3;
                }
            }
            return c4457k;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements e {

        /* JADX INFO: renamed from: a */
        private final String f18048a = "oauth/access_token";

        /* JADX INFO: renamed from: b */
        private final String f18049b = "fb_extend_sso_token";

        @Override // com.facebook.C4457k.e
        /* JADX INFO: renamed from: a */
        public String mo19872a() {
            return this.f18049b;
        }

        @Override // com.facebook.C4457k.e
        /* JADX INFO: renamed from: b */
        public String mo19873b() {
            return this.f18048a;
        }
    }

    /* JADX INFO: renamed from: com.facebook.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements e {

        /* JADX INFO: renamed from: a */
        private final String f18050a = "refresh_access_token";

        /* JADX INFO: renamed from: b */
        private final String f18051b = "ig_refresh_token";

        @Override // com.facebook.C4457k.e
        /* JADX INFO: renamed from: a */
        public String mo19872a() {
            return this.f18051b;
        }

        @Override // com.facebook.C4457k.e
        /* JADX INFO: renamed from: b */
        public String mo19873b() {
            return this.f18050a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d {

        /* JADX INFO: renamed from: a */
        private String f18052a;

        /* JADX INFO: renamed from: b */
        private int f18053b;

        /* JADX INFO: renamed from: c */
        private int f18054c;

        /* JADX INFO: renamed from: d */
        private Long f18055d;

        /* JADX INFO: renamed from: e */
        private String f18056e;

        /* JADX INFO: renamed from: a */
        public final String m19874a() {
            return this.f18052a;
        }

        /* JADX INFO: renamed from: b */
        public final Long m19875b() {
            return this.f18055d;
        }

        /* JADX INFO: renamed from: c */
        public final int m19876c() {
            return this.f18053b;
        }

        /* JADX INFO: renamed from: d */
        public final int m19877d() {
            return this.f18054c;
        }

        /* JADX INFO: renamed from: e */
        public final String m19878e() {
            return this.f18056e;
        }

        /* JADX INFO: renamed from: f */
        public final void m19879f(String str) {
            this.f18052a = str;
        }

        /* JADX INFO: renamed from: g */
        public final void m19880g(Long l10) {
            this.f18055d = l10;
        }

        /* JADX INFO: renamed from: h */
        public final void m19881h(int i10) {
            this.f18053b = i10;
        }

        /* JADX INFO: renamed from: i */
        public final void m19882i(int i10) {
            this.f18054c = i10;
        }

        /* JADX INFO: renamed from: j */
        public final void m19883j(String str) {
            this.f18056e = str;
        }
    }

    /* JADX INFO: renamed from: com.facebook.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        String mo19872a();

        /* JADX INFO: renamed from: b */
        String mo19873b();
    }

    public C4457k(C8143a localBroadcastManager, C4337b accessTokenCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(accessTokenCache, "accessTokenCache");
        this.f18043a = localBroadcastManager;
        this.f18044b = accessTokenCache;
        this.f18046d = new AtomicBoolean(false);
        this.f18047e = new Date(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m19837A() {
        C6819n.m29811n(EnumC6794M.EAGER_FLUSHING_EVENT);
    }

    /* JADX INFO: renamed from: B */
    private final void m19838B() {
        Context contextM19014m = C4322M.m19014m();
        C4335a.c cVar = C4335a.f17341r;
        C4335a c4335aM19206e = cVar.m19206e();
        AlarmManager alarmManager = (AlarmManager) contextM19014m.getSystemService("alarm");
        if (cVar.m19208g()) {
            if ((c4335aM19206e != null ? c4335aM19206e.m19189h() : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextM19014m, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, c4335aM19206e.m19189h().getTime(), PendingIntent.getBroadcast(contextM19014m, 0, intent, 67108864));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private final boolean m19839C() {
        C4335a c4335aM19862m = m19862m();
        if (c4335aM19862m == null) {
            return false;
        }
        long time = new Date().getTime();
        return c4335aM19862m.m19193l().m19885b() && time - this.f18047e.getTime() > 3600000 && time - c4335aM19862m.m19191j().getTime() > 86400000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m19850p(C4457k this$0, C4335a.a aVar) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m19851q(aVar);
    }

    /* JADX INFO: renamed from: q */
    private final void m19851q(final C4335a.a aVar) {
        final C4335a c4335aM19862m = m19862m();
        if (c4335aM19862m == null) {
            if (aVar != null) {
                aVar.mo19198a(new C5106z("No current access token to refresh"));
                return;
            }
            return;
        }
        if (!this.f18046d.compareAndSet(false, true)) {
            if (aVar != null) {
                aVar.mo19198a(new C5106z("Refresh already in progress"));
                return;
            }
            return;
        }
        this.f18047e = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final d dVar = new d();
        final C4326Q.b bVar = new C4326Q.b() { // from class: com.facebook.e
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C4457k.m19852r(atomicBoolean, hashSet, hashSet2, hashSet3, c4331w);
            }
        };
        final C4326Q.b bVar2 = new C4326Q.b() { // from class: com.facebook.f
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C4457k.m19853s(dVar, c4331w);
            }
        };
        final Runnable runnable = new Runnable() { // from class: com.facebook.g
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C4457k.m19854t(dVar, c4335aM19862m, aVar, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            }
        };
        a aVar2 = f18041f;
        C4326Q c4326qM19869d = aVar2.m19869d(c4335aM19862m, bVar);
        C4326Q c4326qM19868c = aVar2.m19868c(c4335aM19862m, bVar2);
        if (!Intrinsics.m34617b(c4335aM19862m.m19190i(), "gaming")) {
            C4330V c4330v = new C4330V(c4326qM19869d, c4326qM19868c);
            c4330v.m19140d(new C4330V.a() { // from class: com.facebook.j
                @Override // com.facebook.C4330V.a
                /* JADX INFO: renamed from: a */
                public final void mo19156a(C4330V c4330v2) {
                    C4457k.m19857w(runnable, c4330v2);
                }
            });
            c4330v.m19143i();
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        C4326Q.b bVar3 = new C4326Q.b() { // from class: com.facebook.h
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C4457k.m19855u(bVar, atomicInteger, runnable, c4331w);
            }
        };
        C4326Q.b bVar4 = new C4326Q.b() { // from class: com.facebook.i
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C4457k.m19856v(bVar2, atomicInteger, runnable, c4331w);
            }
        };
        c4326qM19869d.m19051E(bVar3);
        c4326qM19868c.m19051E(bVar4);
        c4326qM19869d.m19060l();
        c4326qM19868c.m19060l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a1, please report this as an issue */
    /* JADX INFO: renamed from: r */
    public static final void m19852r(AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, C4331W response) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(permissionsCallSucceeded, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(declinedPermissions, "$declinedPermissions");
        Intrinsics.checkNotNullParameter(expiredPermissions, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectM19160d = response.m19160d();
        if (jSONObjectM19160d == null || (jSONArrayOptJSONArray = jSONObjectM19160d.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) {
            return;
        }
        permissionsCallSucceeded.set(true);
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("permission");
                String status = jSONObjectOptJSONObject.optString("status");
                if (!C6124U.m26091e0(strOptString) && !C6124U.m26091e0(status)) {
                    Intrinsics.checkNotNullExpressionValue(status, "status");
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    String status2 = status.toLowerCase(US);
                    Intrinsics.checkNotNullExpressionValue(status2, "this as java.lang.String).toLowerCase(locale)");
                    Intrinsics.checkNotNullExpressionValue(status2, "status");
                    int iHashCode = status2.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && status2.equals("declined")) {
                                declinedPermissions.add(strOptString);
                            } else {
                                Log.w("AccessTokenManager", "Unexpected status: " + status2);
                            }
                        } else if (status2.equals("granted")) {
                            permissions.add(strOptString);
                        } else {
                            Log.w("AccessTokenManager", "Unexpected status: " + status2);
                        }
                    } else if (status2.equals("expired")) {
                        expiredPermissions.add(strOptString);
                    } else {
                        Log.w("AccessTokenManager", "Unexpected status: " + status2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m19853s(d refreshResult, C4331W response) {
        Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectM19160d = response.m19160d();
        if (jSONObjectM19160d == null) {
            return;
        }
        refreshResult.m19879f(jSONObjectM19160d.optString("access_token"));
        refreshResult.m19881h(jSONObjectM19160d.optInt("expires_at"));
        refreshResult.m19882i(jSONObjectM19160d.optInt("expires_in"));
        refreshResult.m19880g(Long.valueOf(jSONObjectM19160d.optLong("data_access_expiration_time")));
        refreshResult.m19883j(jSONObjectM19160d.optString("graph_domain", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m19854t(d refreshResult, C4335a c4335a, C4335a.a aVar, AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, C4457k this$0) throws Throwable {
        boolean z10;
        C4335a c4335a2;
        a aVar2;
        Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
        Intrinsics.checkNotNullParameter(permissionsCallSucceeded, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(declinedPermissions, "$declinedPermissions");
        Intrinsics.checkNotNullParameter(expiredPermissions, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String strM19874a = refreshResult.m19874a();
        int iM19876c = refreshResult.m19876c();
        Long lM19875b = refreshResult.m19875b();
        String strM19878e = refreshResult.m19878e();
        try {
            a aVar3 = f18041f;
            if (aVar3.m19871e().m19862m() != null) {
                try {
                    C4335a c4335aM19862m = aVar3.m19871e().m19862m();
                    if ((c4335aM19862m != null ? c4335aM19862m.m19195n() : null) == c4335a.m19195n()) {
                        if (!permissionsCallSucceeded.get() && strM19874a == null && iM19876c == 0) {
                            if (aVar != null) {
                                aVar.mo19198a(new C5106z("Failed to refresh access token"));
                            }
                            this$0.f18046d.set(false);
                            return;
                        }
                        Date dateM19189h = c4335a.m19189h();
                        if (refreshResult.m19876c() != 0) {
                            aVar2 = aVar3;
                            dateM19189h = new Date(((long) refreshResult.m19876c()) * 1000);
                        } else {
                            aVar2 = aVar3;
                            if (refreshResult.m19877d() != 0) {
                                dateM19189h = new Date((((long) refreshResult.m19877d()) * 1000) + new Date().getTime());
                            }
                        }
                        Date date = dateM19189h;
                        if (strM19874a == null) {
                            strM19874a = c4335a.m19194m();
                        }
                        String str = strM19874a;
                        String strM19185c = c4335a.m19185c();
                        String strM19195n = c4335a.m19195n();
                        Set setM19192k = permissionsCallSucceeded.get() ? permissions : c4335a.m19192k();
                        Set setM19187f = permissionsCallSucceeded.get() ? declinedPermissions : c4335a.m19187f();
                        Set setM19188g = permissionsCallSucceeded.get() ? expiredPermissions : c4335a.m19188g();
                        EnumC4458l enumC4458lM19193l = c4335a.m19193l();
                        Date date2 = new Date();
                        Date date3 = lM19875b != null ? new Date(lM19875b.longValue() * 1000) : c4335a.m19186e();
                        if (strM19878e == null) {
                            strM19878e = c4335a.m19190i();
                        }
                        c4335a2 = new C4335a(str, strM19185c, strM19195n, setM19192k, setM19187f, setM19188g, enumC4458lM19193l, date, date2, date3, strM19878e);
                        try {
                            aVar2.m19871e().m19865y(c4335a2);
                            this$0.f18046d.set(false);
                            if (aVar != null) {
                                aVar.mo19199b(c4335a2);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z10 = false;
                            this$0.f18046d.set(z10);
                            if (aVar != null && c4335a2 != null) {
                                aVar.mo19199b(c4335a2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z10 = false;
                    c4335a2 = null;
                    this$0.f18046d.set(z10);
                    if (aVar != null) {
                        aVar.mo19199b(c4335a2);
                    }
                    throw th;
                }
            }
            if (aVar != null) {
                aVar.mo19198a(new C5106z("No current access token to refresh"));
            }
            this$0.f18046d.set(false);
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m19855u(C4326Q.b permissionsCallback, AtomicInteger completedCount, Runnable onAllCompleted, C4331W response) {
        Intrinsics.checkNotNullParameter(permissionsCallback, "$permissionsCallback");
        Intrinsics.checkNotNullParameter(completedCount, "$completedCount");
        Intrinsics.checkNotNullParameter(onAllCompleted, "$onAllCompleted");
        Intrinsics.checkNotNullParameter(response, "response");
        permissionsCallback.mo19030a(response);
        if (completedCount.incrementAndGet() == 2) {
            onAllCompleted.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final void m19856v(C4326Q.b extendCallback, AtomicInteger completedCount, Runnable onAllCompleted, C4331W response) {
        Intrinsics.checkNotNullParameter(extendCallback, "$extendCallback");
        Intrinsics.checkNotNullParameter(completedCount, "$completedCount");
        Intrinsics.checkNotNullParameter(onAllCompleted, "$onAllCompleted");
        Intrinsics.checkNotNullParameter(response, "response");
        extendCallback.mo19030a(response);
        if (completedCount.incrementAndGet() == 2) {
            onAllCompleted.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final void m19857w(Runnable onAllCompleted, C4330V it) {
        Intrinsics.checkNotNullParameter(onAllCompleted, "$onAllCompleted");
        Intrinsics.checkNotNullParameter(it, "it");
        onAllCompleted.run();
    }

    /* JADX INFO: renamed from: x */
    private final void m19858x(C4335a c4335a, C4335a c4335a2) {
        Intent intent = new Intent(C4322M.m19014m(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", c4335a);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", c4335a2);
        this.f18043a.m35086d(intent);
    }

    /* JADX INFO: renamed from: z */
    private final void m19859z(C4335a c4335a, boolean z10) {
        C4335a c4335a2 = this.f18045c;
        String strM19195n = c4335a2 != null ? c4335a2.m19195n() : null;
        String strM19195n2 = c4335a != null ? c4335a.m19195n() : null;
        if (strM19195n != null && !Intrinsics.m34617b(strM19195n, strM19195n2)) {
            C4322M.m19022u().execute(new Runnable() { // from class: com.facebook.c
                @Override // java.lang.Runnable
                public final void run() {
                    C4457k.m19837A();
                }
            });
        }
        this.f18045c = c4335a;
        this.f18046d.set(false);
        this.f18047e = new Date(0L);
        if (z10) {
            if (c4335a != null) {
                this.f18044b.m19241g(c4335a);
            } else {
                this.f18044b.m19239a();
                C6124U.m26098i(C4322M.m19014m());
            }
        }
        if (C6124U.m26090e(c4335a2, c4335a)) {
            return;
        }
        m19858x(c4335a2, c4335a);
        m19838B();
    }

    /* JADX INFO: renamed from: k */
    public final void m19860k() {
        m19858x(m19862m(), m19862m());
    }

    /* JADX INFO: renamed from: l */
    public final void m19861l() {
        if (m19839C()) {
            m19864o(null);
        }
    }

    /* JADX INFO: renamed from: m */
    public final C4335a m19862m() {
        return this.f18045c;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m19863n() {
        C4335a c4335aM19240f = this.f18044b.m19240f();
        if (c4335aM19240f == null) {
            return false;
        }
        m19859z(c4335aM19240f, false);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final void m19864o(final C4335a.a aVar) {
        if (Intrinsics.m34617b(Looper.getMainLooper(), Looper.myLooper())) {
            m19851q(aVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.d
                @Override // java.lang.Runnable
                public final void run() {
                    C4457k.m19850p(this.f17381a, aVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m19865y(C4335a c4335a) {
        m19859z(c4335a, true);
    }
}
