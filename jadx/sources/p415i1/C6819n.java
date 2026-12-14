package p415i1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.EnumC4334Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import p366e3.C6105A;
import p366e3.C6114J;
import p366e3.C6153w;
import p430j3.C7754a;
import p441k1.C7823d;
import p441k1.C7826g;
import p454l0.C8143a;

/* JADX INFO: renamed from: i1.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6819n {

    /* JADX INFO: renamed from: f */
    private static ScheduledFuture f27058f;

    /* JADX INFO: renamed from: a */
    public static final C6819n f27053a = new C6819n();

    /* JADX INFO: renamed from: b */
    private static final String f27054b = C6819n.class.getName();

    /* JADX INFO: renamed from: c */
    private static final int f27055c = 100;

    /* JADX INFO: renamed from: d */
    private static volatile C6811f f27056d = new C6811f();

    /* JADX INFO: renamed from: e */
    private static final ScheduledExecutorService f27057e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: g */
    private static final Runnable f27059g = new Runnable() { // from class: i1.i
        @Override // java.lang.Runnable
        public final void run() {
            C6819n.m29812o();
        }
    };

    private C6819n() {
    }

    /* JADX INFO: renamed from: g */
    public static final void m29804g(final C6806a accessTokenAppId, final C6810e appEvent) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvent, "appEvent");
            f27057e.execute(new Runnable() { // from class: i1.j
                @Override // java.lang.Runnable
                public final void run() {
                    C6819n.m29805h(accessTokenAppId, appEvent);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m29805h(C6806a accessTokenAppId, C6810e appEvent) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvent, "$appEvent");
            f27056d.m29791a(accessTokenAppId, appEvent);
            if (C6821p.f27062b.m29838d() != C6821p.b.EXPLICIT_ONLY && f27056d.m29794d() > f27055c) {
                m29811n(EnumC6794M.EVENT_THRESHOLD);
            } else if (f27058f == null) {
                f27058f = f27057e.schedule(f27059g, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final C4326Q m29806i(final C6806a accessTokenAppId, final C6802V appEvents, boolean z10, final C6796O flushState) {
        if (C7754a.m33777c(C6819n.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            String strM29770b = accessTokenAppId.m29770b();
            C6153w c6153wM25914v = C6105A.m25914v(strM29770b, false);
            C4326Q.c cVar = C4326Q.f17270n;
            C8014J c8014j = C8014J.f30729a;
            String str = String.format("%s/activities", Arrays.copyOf(new Object[]{strM29770b}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            final C4326Q c4326qM19097A = cVar.m19097A(null, str, null, null);
            c4326qM19097A.m19052F(true);
            Bundle bundleM19066u = c4326qM19097A.m19066u();
            if (bundleM19066u == null) {
                bundleM19066u = new Bundle();
            }
            String strM29769a = accessTokenAppId.m29769a();
            if (strM29769a == null) {
                C4335a c4335aM19206e = C4335a.f17341r.m19206e();
                strM29769a = c4335aM19206e != null ? c4335aM19206e.m19194m() : null;
            }
            if (strM29769a != null) {
                bundleM19066u.putString("access_token", strM29769a);
            }
            String strM29731e = C6797P.f26979b.m29731e();
            if (strM29731e != null) {
                bundleM19066u.putString("device_token", strM29731e);
            }
            String strM29897l = C6825t.f27080c.m29897l();
            if (strM29897l != null) {
                bundleM19066u.putString("install_referrer", strM29897l);
            }
            c4326qM19097A.m19056J(bundleM19066u);
            int iM29752e = appEvents.m29752e(c4326qM19097A, C4322M.m19014m(), c6153wM25914v != null ? c6153wM25914v.m26336B() : false, z10);
            if (iM29752e == 0) {
                return null;
            }
            flushState.m29715c(flushState.m29713a() + iM29752e);
            c4326qM19097A.m19051E(new C4326Q.b() { // from class: i1.l
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C6819n.m29807j(accessTokenAppId, c4326qM19097A, appEvents, flushState, c4331w);
                }
            });
            return c4326qM19097A;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m29807j(C6806a accessTokenAppId, C4326Q postRequest, C6802V appEvents, C6796O flushState, C4331W response) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(postRequest, "$postRequest");
            Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
            Intrinsics.checkNotNullParameter(flushState, "$flushState");
            Intrinsics.checkNotNullParameter(response, "response");
            m29814q(accessTokenAppId, postRequest, response, appEvents, flushState);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final List m29808k(C6811f appEventCollection, C6796O flushResults) {
        if (C7754a.m33777c(C6819n.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(appEventCollection, "appEventCollection");
            Intrinsics.checkNotNullParameter(flushResults, "flushResults");
            boolean zM18971B = C4322M.m18971B(C4322M.m19014m());
            ArrayList arrayList = new ArrayList();
            for (C6806a c6806a : appEventCollection.m29795f()) {
                C6802V c6802vM29793c = appEventCollection.m29793c(c6806a);
                if (c6802vM29793c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C4326Q c4326qM29806i = m29806i(c6806a, c6802vM29793c, zM18971B, flushResults);
                if (c4326qM29806i != null) {
                    arrayList.add(c4326qM29806i);
                    if (C7823d.f30244a.m33970f()) {
                        C7826g.m33997l(c4326qM29806i);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m29809l(final EnumC6794M reason) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            f27057e.execute(new Runnable() { // from class: i1.h
                @Override // java.lang.Runnable
                public final void run() {
                    C6819n.m29810m(reason);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m29810m(EnumC6794M reason) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "$reason");
            m29811n(reason);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m29811n(EnumC6794M reason) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            f27056d.m29792b(C6812g.m29796a());
            try {
                C6796O c6796oM29818u = m29818u(reason, f27056d);
                if (c6796oM29818u != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", c6796oM29818u.m29713a());
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", c6796oM29818u.m29714b());
                    C8143a.m35083b(C4322M.m19014m()).m35086d(intent);
                }
            } catch (Exception e10) {
                Log.w(f27054b, "Caught unexpected exception while flushing app events: ", e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m29812o() {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            f27058f = null;
            if (C6821p.f27062b.m29838d() != C6821p.b.EXPLICIT_ONLY) {
                m29811n(EnumC6794M.TIMER);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final Set m29813p() {
        if (C7754a.m33777c(C6819n.class)) {
            return null;
        }
        try {
            return f27056d.m29795f();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m29814q(final C6806a accessTokenAppId, C4326Q request, C4331W response, final C6802V appEvents, C6796O flushState) {
        String string;
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            C4306C c4306cM19158b = response.m19158b();
            String str = "Success";
            EnumC6795N enumC6795N = EnumC6795N.SUCCESS;
            if (c4306cM19158b != null) {
                if (c4306cM19158b.m18945c() == -1) {
                    str = "Failed: No Connectivity";
                    enumC6795N = EnumC6795N.NO_CONNECTIVITY;
                } else {
                    C8014J c8014j = C8014J.f30729a;
                    str = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), c4306cM19158b.toString()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    enumC6795N = EnumC6795N.SERVER_ERROR;
                }
            }
            if (C4322M.m18981L(EnumC4334Z.APP_EVENTS)) {
                try {
                    string = new JSONArray((String) request.m19068w()).toString(2);
                    Intrinsics.checkNotNullExpressionValue(string, "{\n            val jsonAr…y.toString(2)\n          }");
                } catch (JSONException unused) {
                    string = "<Can't encode events for debug logging>";
                }
                C6114J.a aVar = C6114J.f23131e;
                EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
                String TAG = f27054b;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                aVar.m25949c(enumC4334Z, TAG, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", String.valueOf(request.m19063q()), str, string);
            }
            appEvents.m29749b(c4306cM19158b != null);
            EnumC6795N enumC6795N2 = EnumC6795N.NO_CONNECTIVITY;
            if (enumC6795N == enumC6795N2) {
                C4322M.m19022u().execute(new Runnable() { // from class: i1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6819n.m29815r(accessTokenAppId, appEvents);
                    }
                });
            }
            if (enumC6795N == EnumC6795N.SUCCESS || flushState.m29714b() == enumC6795N2) {
                return;
            }
            flushState.m29716d(enumC6795N);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m29815r(C6806a accessTokenAppId, C6802V appEvents) {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
            C6820o.m29819a(accessTokenAppId, appEvents);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m29816s() {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            f27057e.execute(new Runnable() { // from class: i1.k
                @Override // java.lang.Runnable
                public final void run() {
                    C6819n.m29817t();
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m29817t() {
        if (C7754a.m33777c(C6819n.class)) {
            return;
        }
        try {
            C6820o.m29820b(f27056d);
            f27056d = new C6811f();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final C6796O m29818u(EnumC6794M reason, C6811f appEventCollection) {
        if (C7754a.m33777c(C6819n.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(appEventCollection, "appEventCollection");
            C6796O c6796o = new C6796O();
            List listM29808k = m29808k(appEventCollection, c6796o);
            if (listM29808k.isEmpty()) {
                return null;
            }
            C6114J.a aVar = C6114J.f23131e;
            EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
            String TAG = f27054b;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            aVar.m25949c(enumC4334Z, TAG, "Flushing %d events due to %s.", Integer.valueOf(c6796o.m29713a()), reason.toString());
            Iterator it = listM29808k.iterator();
            while (it.hasNext()) {
                ((C4326Q) it.next()).m19059k();
            }
            return c6796o;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6819n.class);
            return null;
        }
    }
}
