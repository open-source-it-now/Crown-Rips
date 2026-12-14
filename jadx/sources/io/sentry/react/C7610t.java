package io.sentry.react;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.sentry.C7410e;
import io.sentry.android.replay.C7266a;
import io.sentry.rrweb.AbstractC7616b;
import io.sentry.rrweb.C7615a;
import io.sentry.rrweb.C7623i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.react.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7610t extends C7266a {
    /* JADX INFO: renamed from: i */
    public static String m33099i(Object obj) {
        if (!(obj instanceof List)) {
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int iMin = Math.min(3, list.size() - 1); iMin >= 0; iMin--) {
            Object obj2 = list.get(iMin);
            if (!(obj2 instanceof Map)) {
                return null;
            }
            Map map = (Map) obj2;
            Object obj3 = map.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
            Object obj4 = map.get(Constants.ScionAnalytics.PARAM_LABEL);
            boolean z10 = obj4 instanceof String;
            if (!(obj3 instanceof String) && !z10) {
                return null;
            }
            if (z10) {
                sb2.append(obj4);
            } else {
                sb2.append(obj3);
            }
            Object obj5 = map.get("element");
            Object obj6 = map.get("file");
            boolean z11 = obj5 instanceof String;
            boolean z12 = obj6 instanceof String;
            if (z11 && z12) {
                sb2.append('(');
                sb2.append(obj5);
                sb2.append(", ");
                sb2.append(obj6);
                sb2.append(')');
            } else if (z11) {
                sb2.append('(');
                sb2.append(obj5);
                sb2.append(')');
            } else if (z12) {
                sb2.append('(');
                sb2.append(obj6);
                sb2.append(')');
            }
            if (iMin > 0) {
                sb2.append(" > ");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    private void m33100j(C7615a c7615a, C7410e c7410e) {
        c7615a.m33128w(c7410e.m32109o());
        c7615a.m33126u(c7410e.m32108n());
        c7615a.m33140f(c7410e.m32112r().getTime());
        c7615a.m33123r(c7410e.m32112r().getTime() / 1000.0d);
        c7615a.m33124s("default");
    }

    @Override // io.sentry.android.replay.C7266a, io.sentry.InterfaceC7733y1
    /* JADX INFO: renamed from: a */
    public AbstractC7616b mo30599a(C7410e c7410e) {
        if (c7410e.m32106l() == null || "sentry.event".equals(c7410e.m32106l()) || "sentry.transaction".equals(c7410e.m32106l()) || "http".equals(c7410e.m32106l())) {
            return null;
        }
        if ("touch".equals(c7410e.m32106l())) {
            return m33103h(c7410e);
        }
        if ("navigation".equals(c7410e.m32106l())) {
            return m33101f(c7410e);
        }
        if ("xhr".equals(c7410e.m32106l())) {
            return m33102g(c7410e);
        }
        AbstractC7616b abstractC7616bMo30599a = super.mo30599a(c7410e);
        if ((abstractC7616bMo30599a instanceof C7615a) && "navigation".equals(((C7615a) abstractC7616bMo30599a).m33121n())) {
            return null;
        }
        return abstractC7616bMo30599a;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC7616b m33101f(C7410e c7410e) {
        C7615a c7615a = new C7615a();
        c7615a.m33125t(c7410e.m32106l());
        m33100j(c7615a, c7410e);
        return c7615a;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC7616b m33102g(C7410e c7410e) {
        Double d10 = c7410e.m32107m("start_timestamp") instanceof Number ? (Double) c7410e.m32107m("start_timestamp") : null;
        Double d11 = c7410e.m32107m("end_timestamp") instanceof Number ? (Double) c7410e.m32107m("end_timestamp") : null;
        String str = c7410e.m32107m(ImagesContract.URL) instanceof String ? (String) c7410e.m32107m(ImagesContract.URL) : null;
        if (d10 == null || d11 == null || str == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (c7410e.m32107m(FirebaseAnalytics.Param.METHOD) instanceof String) {
            map.put(FirebaseAnalytics.Param.METHOD, c7410e.m32107m(FirebaseAnalytics.Param.METHOD));
        }
        if (c7410e.m32107m("status_code") instanceof Double) {
            Double d12 = (Double) c7410e.m32107m("status_code");
            if (d12.doubleValue() > 0.0d) {
                map.put("statusCode", Integer.valueOf(d12.intValue()));
            }
        }
        if (c7410e.m32107m("request_body_size") instanceof Double) {
            map.put("requestBodySize", c7410e.m32107m("request_body_size"));
        }
        if (c7410e.m32107m("response_body_size") instanceof Double) {
            map.put("responseBodySize", c7410e.m32107m("response_body_size"));
        }
        C7623i c7623i = new C7623i();
        c7623i.m33210s("resource.http");
        c7623i.m33212u(d10.doubleValue() / 1000.0d);
        c7623i.m33209r(d11.doubleValue() / 1000.0d);
        c7623i.m33208q(str);
        c7623i.m33206o(map);
        return c7623i;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC7616b m33103h(C7410e c7410e) {
        C7615a c7615a = new C7615a();
        c7615a.m33125t("ui.tap");
        c7615a.m33129x(m33099i(c7410e.m32107m("path")));
        m33100j(c7615a, c7410e);
        return c7615a;
    }
}
