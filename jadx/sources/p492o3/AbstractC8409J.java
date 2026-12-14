package p492o3;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.activity.result.AbstractC3314c;
import androidx.fragment.app.Fragment;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4324O;
import com.facebook.C5106z;
import com.facebook.EnumC4458l;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6120P;
import p366e3.C6124U;

/* JADX INFO: renamed from: o3.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8409J extends AbstractC8405F {

    /* JADX INFO: renamed from: d */
    private final EnumC4458l f31867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8409J(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f31867d = EnumC4458l.FACEBOOK_APPLICATION_WEB;
    }

    /* JADX INFO: renamed from: q */
    private final void m36369q(C8442v.f fVar) {
        if (fVar != null) {
            m36346d().m36520h(fVar);
        } else {
            m36346d().m36513B();
        }
    }

    /* JADX INFO: renamed from: x */
    private final boolean m36370x(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = C4322M.m19014m().getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)");
        return !listQueryIntentActivities.isEmpty();
    }

    /* JADX INFO: renamed from: y */
    private final void m36371y(final C8442v.e eVar, final Bundle bundle) {
        if (!bundle.containsKey("code") || C6124U.m26091e0(bundle.getString("code"))) {
            m36379w(eVar, bundle);
        } else {
            C4322M.m19022u().execute(new Runnable() { // from class: o3.I
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC8409J.m36372z(this.f31864a, eVar, bundle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final void m36372z(AbstractC8409J this$0, C8442v.e request, Bundle extras) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(extras, "$extras");
        try {
            this$0.m36379w(request, this$0.m36353k(request, extras));
        } catch (C4324O e10) {
            C4306C c4306cM19029c = e10.m19029c();
            this$0.m36378v(request, c4306cM19029c.m18947e(), c4306cM19029c.m18946d(), String.valueOf(c4306cM19029c.m18945c()));
        } catch (C5106z e11) {
            this$0.m36378v(request, null, e11.getMessage(), null);
        }
    }

    /* JADX INFO: renamed from: A */
    protected boolean m36373A(Intent intent, int i10) {
        AbstractC3314c abstractC3314cM36599m;
        if (intent == null || !m36370x(intent)) {
            return false;
        }
        Fragment fragmentM36523l = m36346d().m36523l();
        Unit unit = null;
        C8446z c8446z = fragmentM36523l instanceof C8446z ? (C8446z) fragmentM36523l : null;
        if (c8446z != null && (abstractC3314cM36599m = c8446z.m36599m()) != null) {
            abstractC3314cM36599m.m12732b(intent);
            unit = Unit.f30640a;
        }
        return unit != null;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: j */
    public boolean mo36352j(int i10, int i11, Intent intent) {
        C8442v.e eVarM36526p = m36346d().m36526p();
        if (intent == null) {
            m36369q(C8442v.f.f32102o.m36580a(eVarM36526p, "Operation canceled"));
        } else if (i11 == 0) {
            m36377u(eVarM36526p, intent);
        } else if (i11 != -1) {
            m36369q(C8442v.f.c.m36579d(C8442v.f.f32102o, eVarM36526p, "Unexpected resultCode from authorization.", null, null, 8, null));
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                m36369q(C8442v.f.c.m36579d(C8442v.f.f32102o, eVarM36526p, "Unexpected null from returned authorization data.", null, null, 8, null));
                return true;
            }
            String strM36374r = m36374r(extras);
            Object obj = extras.get("error_code");
            String string = obj != null ? obj.toString() : null;
            String strM36375s = m36375s(extras);
            String string2 = extras.getString("e2e");
            if (!C6124U.m26091e0(string2)) {
                m36350h(string2);
            }
            if (strM36374r == null && string == null && strM36375s == null && eVarM36526p != null) {
                m36371y(eVarM36526p, extras);
            } else {
                m36378v(eVarM36526p, strM36374r, strM36375s, string);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    protected String m36374r(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_type");
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    protected String m36375s(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("error_message")) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_description");
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public EnumC4458l mo36376t() {
        return this.f31867d;
    }

    /* JADX INFO: renamed from: u */
    protected void m36377u(C8442v.e eVar, Intent data) {
        Object obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Bundle extras = data.getExtras();
        String strM36374r = m36374r(extras);
        String string = (extras == null || (obj = extras.get("error_code")) == null) ? null : obj.toString();
        if (Intrinsics.m34617b(C6120P.m26033c(), string)) {
            m36369q(C8442v.f.f32102o.m36582c(eVar, strM36374r, m36375s(extras), string));
        } else {
            m36369q(C8442v.f.f32102o.m36580a(eVar, strM36374r));
        }
    }

    /* JADX INFO: renamed from: v */
    protected void m36378v(C8442v.e eVar, String str, String str2, String str3) {
        if (str != null && Intrinsics.m34617b(str, "logged_out")) {
            C8423c.f31977r = true;
            m36369q(null);
        } else if (CollectionsKt.m34271Y(C6120P.m26034d(), str)) {
            m36369q(null);
        } else if (CollectionsKt.m34271Y(C6120P.m26035e(), str)) {
            m36369q(C8442v.f.f32102o.m36580a(eVar, null));
        } else {
            m36369q(C8442v.f.f32102o.m36582c(eVar, str, str2, str3));
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m36379w(C8442v.e request, Bundle extras) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            AbstractC8405F.a aVar = AbstractC8405F.f31852c;
            m36369q(C8442v.f.f32102o.m36581b(request, aVar.m36359b(request.m36563q(), extras, mo36376t(), request.m36548b()), aVar.m36361d(extras, request.m36562p())));
        } catch (C5106z e10) {
            m36369q(C8442v.f.c.m36579d(C8442v.f.f32102o, request, null, e10.getMessage(), null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8409J(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f31867d = EnumC4458l.FACEBOOK_APPLICATION_WEB;
    }
}
