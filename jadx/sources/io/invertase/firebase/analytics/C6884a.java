package io.invertase.firebase.analytics;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p435j8.AbstractC7793p;

/* JADX INFO: renamed from: io.invertase.firebase.analytics.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6884a extends AbstractC7793p {
    C6884a(Context context, String str) {
        super(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ Void m30167n(String str, Bundle bundle) {
        FirebaseAnalytics.getInstance(m33892a()).logEvent(str, bundle);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ Void m30168o() {
        FirebaseAnalytics.getInstance(m33892a()).resetAnalyticsData();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Void m30169p(Boolean bool) {
        FirebaseAnalytics.getInstance(m33892a()).setAnalyticsCollectionEnabled(bool.booleanValue());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ Void m30170q(Bundle bundle) {
        EnumMap enumMap = new EnumMap(FirebaseAnalytics.ConsentType.class);
        m30176x(bundle, enumMap, "analytics_storage", FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE);
        m30176x(bundle, enumMap, "ad_storage", FirebaseAnalytics.ConsentType.AD_STORAGE);
        m30176x(bundle, enumMap, "ad_user_data", FirebaseAnalytics.ConsentType.AD_USER_DATA);
        m30176x(bundle, enumMap, "ad_personalization", FirebaseAnalytics.ConsentType.AD_PERSONALIZATION);
        FirebaseAnalytics.getInstance(m33892a()).setConsent(enumMap);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ Void m30171r(Bundle bundle) {
        FirebaseAnalytics.getInstance(m33892a()).setDefaultEventParameters(bundle);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ Void m30172s(long j10) {
        FirebaseAnalytics.getInstance(m33892a()).setSessionTimeoutDuration(j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ Void m30173t(String str) {
        FirebaseAnalytics.getInstance(m33892a()).setUserId(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ Void m30174u(Bundle bundle) {
        Set<String> setKeySet = bundle.keySet();
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(m33892a());
        for (String str : setKeySet) {
            firebaseAnalytics.setUserProperty(str, (String) bundle.get(str));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Void m30175v(String str, String str2) {
        FirebaseAnalytics.getInstance(m33892a()).setUserProperty(str, str2);
        return null;
    }

    /* JADX INFO: renamed from: x */
    private static void m30176x(Bundle bundle, Map map, String str, FirebaseAnalytics.ConsentType consentType) {
        if (bundle.containsKey(str)) {
            map.put(consentType, bundle.getBoolean(str) ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
        }
    }

    /* JADX INFO: renamed from: A */
    Task m30177A(final Bundle bundle) {
        return Tasks.call(new Callable() { // from class: i8.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27174a.m30170q(bundle);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    Task m30178B(final Bundle bundle) {
        return Tasks.call(new Callable() { // from class: i8.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27186a.m30171r(bundle);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    Task m30179C(final long j10) {
        return Tasks.call(new Callable() { // from class: i8.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27188a.m30172s(j10);
            }
        });
    }

    /* JADX INFO: renamed from: D */
    Task m30180D(final String str) {
        return Tasks.call(new Callable() { // from class: i8.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27178a.m30173t(str);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    Task m30181E(final Bundle bundle) {
        return Tasks.call(new Callable() { // from class: i8.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27171a.m30174u(bundle);
            }
        });
    }

    /* JADX INFO: renamed from: F */
    Task m30182F(final String str, final String str2) {
        return Tasks.call(new Callable() { // from class: i8.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27183a.m30175v(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    Task m30183l() {
        return FirebaseAnalytics.getInstance(m33892a()).getAppInstanceId();
    }

    /* JADX INFO: renamed from: m */
    Task m30184m() {
        return FirebaseAnalytics.getInstance(m33892a()).getSessionId();
    }

    /* JADX INFO: renamed from: w */
    Task m30185w(final String str, final Bundle bundle) {
        return Tasks.call(new Callable() { // from class: i8.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27180a.m30167n(str, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    Task m30186y() {
        return Tasks.call(new Callable() { // from class: i8.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27173a.m30168o();
            }
        });
    }

    /* JADX INFO: renamed from: z */
    Task m30187z(final Boolean bool) {
        return Tasks.call(new Callable() { // from class: i8.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27176a.m30169p(bool);
            }
        });
    }
}
