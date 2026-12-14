package p366e3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.activity.result.AbstractC3314c;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.InterfaceC3313b;
import com.facebook.C4322M;
import com.facebook.C5106z;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookActivity;
import com.facebook.InterfaceC4473r;
import kotlin.Unit;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.Intrinsics;
import p362e.AbstractC6087a;

/* JADX INFO: renamed from: e3.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6140j {

    /* JADX INFO: renamed from: a */
    public static final C6140j f23281a = new C6140j();

    /* JADX INFO: renamed from: e3.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        Bundle mo22046a();

        Bundle getParameters();
    }

    /* JADX INFO: renamed from: e3.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC6087a {
        b() {
        }

        @Override // p362e.AbstractC6087a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo16130a(Context context, Intent input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            return input;
        }

        @Override // p362e.AbstractC6087a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Pair mo16131c(int i10, Intent intent) {
            Pair pairCreate = Pair.create(Integer.valueOf(i10), intent);
            Intrinsics.checkNotNullExpressionValue(pairCreate, "create(resultCode, intent)");
            return pairCreate;
        }
    }

    private C6140j() {
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m26260b(InterfaceC6138h feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return m26261c(feature).m26018d() != -1;
    }

    /* JADX INFO: renamed from: c */
    public static final C6117M.f m26261c(InterfaceC6138h feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        String strM19015n = C4322M.m19015n();
        String strMo26258b = feature.mo26258b();
        return C6117M.m26002w(strMo26258b, f23281a.m26262d(strM19015n, strMo26258b, feature));
    }

    /* JADX INFO: renamed from: d */
    private final int[] m26262d(String str, String str2, InterfaceC6138h interfaceC6138h) {
        int[] iArrM26366c;
        C6153w.b bVarM26363a = C6153w.f23377H.m26363a(str, str2, interfaceC6138h.name());
        return (bVarM26363a == null || (iArrM26366c = bVarM26363a.m26366c()) == null) ? new int[]{interfaceC6138h.mo26257a()} : iArrM26366c;
    }

    /* JADX INFO: renamed from: e */
    public static final void m26263e(C6130a appCall, Activity activity) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivityForResult(appCall.m26204e(), appCall.m26203d());
        appCall.m26205f();
    }

    /* JADX INFO: renamed from: f */
    public static final void m26264f(C6130a appCall, ActivityResultRegistry registry, InterfaceC4473r interfaceC4473r) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intent intentM26204e = appCall.m26204e();
        if (intentM26204e == null) {
            return;
        }
        m26272n(registry, interfaceC4473r, intentM26204e, appCall.m26203d());
        appCall.m26205f();
    }

    /* JADX INFO: renamed from: g */
    public static final void m26265g(C6130a appCall, C6106B fragmentWrapper) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        Intrinsics.checkNotNullParameter(fragmentWrapper, "fragmentWrapper");
        fragmentWrapper.m25922d(appCall.m26204e(), appCall.m26203d());
        appCall.m26205f();
    }

    /* JADX INFO: renamed from: h */
    public static final void m26266h(C6130a appCall) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        m26270l(appCall, new C5106z("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    /* JADX INFO: renamed from: i */
    public static final void m26267i(C6130a appCall, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        C6125V.m26141e(C4322M.m19014m(), C6137g.m26255b());
        C6125V.m26144h(C4322M.m19014m());
        Intent intent = new Intent(C4322M.m19014m(), (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f17224d, str);
        intent.putExtra(CustomTabMainActivity.f17225e, bundle);
        intent.putExtra(CustomTabMainActivity.f17226f, C6137g.m26254a());
        C6117M.m25975F(intent, appCall.m26202c().toString(), str, C6117M.m26005z(), null);
        appCall.m26206g(intent);
    }

    /* JADX INFO: renamed from: j */
    public static final void m26268j(C6130a appCall, C5106z c5106z) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        if (c5106z == null) {
            return;
        }
        C6125V.m26142f(C4322M.m19014m());
        Intent intent = new Intent();
        intent.setClass(C4322M.m19014m(), FacebookActivity.class);
        intent.setAction("PassThrough");
        C6117M.m25975F(intent, appCall.m26202c().toString(), null, C6117M.m26005z(), C6117M.m25989j(c5106z));
        appCall.m26206g(intent);
    }

    /* JADX INFO: renamed from: k */
    public static final void m26269k(C6130a appCall, a parameterProvider, InterfaceC6138h feature) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        Intrinsics.checkNotNullParameter(parameterProvider, "parameterProvider");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Context contextM19014m = C4322M.m19014m();
        String strMo26258b = feature.mo26258b();
        C6117M.f fVarM26261c = m26261c(feature);
        int iM26018d = fVarM26261c.m26018d();
        if (iM26018d == -1) {
            throw new C5106z("Cannot present this dialog. This likely means that the Facebook app is not installed.");
        }
        Bundle parameters = C6117M.m25974E(iM26018d) ? parameterProvider.getParameters() : parameterProvider.mo22046a();
        if (parameters == null) {
            parameters = new Bundle();
        }
        Intent intentM25993n = C6117M.m25993n(contextM19014m, appCall.m26202c().toString(), strMo26258b, fVarM26261c, parameters);
        if (intentM25993n == null) {
            throw new C5106z("Unable to create Intent; this likely means theFacebook app is not installed.");
        }
        appCall.m26206g(intentM25993n);
    }

    /* JADX INFO: renamed from: l */
    public static final void m26270l(C6130a appCall, C5106z c5106z) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        m26268j(appCall, c5106z);
    }

    /* JADX INFO: renamed from: m */
    public static final void m26271m(C6130a appCall, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        C6125V.m26142f(C4322M.m19014m());
        C6125V.m26144h(C4322M.m19014m());
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("params", bundle);
        Intent intent = new Intent();
        C6117M.m25975F(intent, appCall.m26202c().toString(), str, C6117M.m26005z(), bundle2);
        intent.setClass(C4322M.m19014m(), FacebookActivity.class);
        intent.setAction("FacebookDialogFragment");
        appCall.m26206g(intent);
    }

    /* JADX INFO: renamed from: n */
    public static final void m26272n(ActivityResultRegistry registry, final InterfaceC4473r interfaceC4473r, Intent intent, final int i10) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(intent, "intent");
        final C8009E c8009e = new C8009E();
        AbstractC3314c abstractC3314cM12720j = registry.m12720j("facebook-dialog-request-" + i10, new b(), new InterfaceC3313b() { // from class: e3.i
            @Override // androidx.activity.result.InterfaceC3313b
            /* JADX INFO: renamed from: a */
            public final void mo11081a(Object obj) {
                C6140j.m26273o(interfaceC4473r, i10, c8009e, (Pair) obj);
            }
        });
        c8009e.f30725a = abstractC3314cM12720j;
        if (abstractC3314cM12720j != null) {
            abstractC3314cM12720j.m12732b(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m26273o(InterfaceC4473r interfaceC4473r, int i10, C8009E launcher, Pair pair) {
        Intrinsics.checkNotNullParameter(launcher, "$launcher");
        if (interfaceC4473r == null) {
            interfaceC4473r = new C6135e();
        }
        Object obj = pair.first;
        Intrinsics.checkNotNullExpressionValue(obj, "result.first");
        interfaceC4473r.mo19980a(i10, ((Number) obj).intValue(), (Intent) pair.second);
        AbstractC3314c abstractC3314c = (AbstractC3314c) launcher.f30725a;
        if (abstractC3314c != null) {
            synchronized (abstractC3314c) {
                abstractC3314c.mo12724d();
                launcher.f30725a = null;
                Unit unit = Unit.f30640a;
            }
        }
    }
}
