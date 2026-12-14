package p532r4;

import android.os.Bundle;
import com.facebook.C5106z;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p545s4.AbstractC8962e;
import p545s4.C8961d;
import p545s4.C8963f;
import p545s4.C8964g;
import p545s4.C8966i;
import p545s4.C8968k;
import p545s4.C8969l;
import p545s4.C8971n;

/* JADX INFO: renamed from: r4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8867f {

    /* JADX INFO: renamed from: a */
    public static final C8867f f33198a = new C8867f();

    private C8867f() {
    }

    /* JADX INFO: renamed from: a */
    public static final Bundle m37893a(UUID callId, AbstractC8962e shareContent, boolean z10) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        if (shareContent instanceof C8964g) {
            return f33198a.m37895c((C8964g) shareContent, z10);
        }
        if (shareContent instanceof C8968k) {
            C8968k c8968k = (C8968k) shareContent;
            List listM37958i = C8874m.m37958i(c8968k, callId);
            if (listM37958i == null) {
                listM37958i = CollectionsKt.m34527m();
            }
            return f33198a.m37897e(c8968k, listM37958i, z10);
        }
        if (shareContent instanceof C8971n) {
            C8971n c8971n = (C8971n) shareContent;
            return f33198a.m37899g(c8971n, C8874m.m37964o(c8971n, callId), z10);
        }
        if (shareContent instanceof C8966i) {
            C8966i c8966i = (C8966i) shareContent;
            List listM37956g = C8874m.m37956g(c8966i, callId);
            if (listM37956g == null) {
                listM37956g = CollectionsKt.m34527m();
            }
            return f33198a.m37896d(c8966i, listM37956g, z10);
        }
        if (shareContent instanceof C8961d) {
            C8961d c8961d = (C8961d) shareContent;
            return f33198a.m37894b(c8961d, C8874m.m37962m(c8961d, callId), z10);
        }
        if (!(shareContent instanceof C8969l)) {
            return null;
        }
        C8969l c8969l = (C8969l) shareContent;
        return f33198a.m37898f(c8969l, C8874m.m37955f(c8969l, callId), C8874m.m37961l(c8969l, callId), z10);
    }

    /* JADX INFO: renamed from: b */
    private final Bundle m37894b(C8961d c8961d, Bundle bundle, boolean z10) {
        Bundle bundleM37900h = m37900h(c8961d, z10);
        C6124U.m26121t0(bundleM37900h, "effect_id", c8961d.m38350i());
        if (bundle != null) {
            bundleM37900h.putBundle("effect_textures", bundle);
        }
        try {
            JSONObject jSONObjectM37886a = C8863b.m37886a(c8961d.m38349h());
            if (jSONObjectM37886a != null) {
                C6124U.m26121t0(bundleM37900h, "effect_arguments", jSONObjectM37886a.toString());
            }
            return bundleM37900h;
        } catch (JSONException e10) {
            throw new C5106z("Unable to create a JSON Object from the provided CameraEffectArguments: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    private final Bundle m37895c(C8964g c8964g, boolean z10) {
        Bundle bundleM37900h = m37900h(c8964g, z10);
        C6124U.m26121t0(bundleM37900h, "QUOTE", c8964g.m38382h());
        C6124U.m26123u0(bundleM37900h, "MESSENGER_LINK", c8964g.m38355a());
        C6124U.m26123u0(bundleM37900h, "TARGET_DISPLAY", c8964g.m38355a());
        return bundleM37900h;
    }

    /* JADX INFO: renamed from: d */
    private final Bundle m37896d(C8966i c8966i, List list, boolean z10) {
        Bundle bundleM37900h = m37900h(c8966i, z10);
        bundleM37900h.putParcelableArrayList("MEDIA", new ArrayList<>(list));
        return bundleM37900h;
    }

    /* JADX INFO: renamed from: e */
    private final Bundle m37897e(C8968k c8968k, List list, boolean z10) {
        Bundle bundleM37900h = m37900h(c8968k, z10);
        bundleM37900h.putStringArrayList("PHOTOS", new ArrayList<>(list));
        return bundleM37900h;
    }

    /* JADX INFO: renamed from: f */
    private final Bundle m37898f(C8969l c8969l, Bundle bundle, Bundle bundle2, boolean z10) {
        Bundle bundleM37900h = m37900h(c8969l, z10);
        if (bundle != null) {
            bundleM37900h.putParcelable("bg_asset", bundle);
        }
        if (bundle2 != null) {
            bundleM37900h.putParcelable("interactive_asset_uri", bundle2);
        }
        List listM38429j = c8969l.m38429j();
        if (listM38429j != null && !listM38429j.isEmpty()) {
            bundleM37900h.putStringArrayList("top_background_color_list", new ArrayList<>(listM38429j));
        }
        C6124U.m26121t0(bundleM37900h, "content_url", c8969l.m38427h());
        return bundleM37900h;
    }

    /* JADX INFO: renamed from: g */
    private final Bundle m37899g(C8971n c8971n, String str, boolean z10) {
        Bundle bundleM37900h = m37900h(c8971n, z10);
        C6124U.m26121t0(bundleM37900h, "TITLE", c8971n.m38442i());
        C6124U.m26121t0(bundleM37900h, "DESCRIPTION", c8971n.m38441h());
        C6124U.m26121t0(bundleM37900h, "VIDEO", str);
        return bundleM37900h;
    }

    /* JADX INFO: renamed from: h */
    private final Bundle m37900h(AbstractC8962e abstractC8962e, boolean z10) {
        Bundle bundle = new Bundle();
        C6124U.m26123u0(bundle, "LINK", abstractC8962e.m38355a());
        C6124U.m26121t0(bundle, "PLACE", abstractC8962e.m38358d());
        C6124U.m26121t0(bundle, "PAGE", abstractC8962e.m38356b());
        C6124U.m26121t0(bundle, "REF", abstractC8962e.m38359e());
        C6124U.m26121t0(bundle, "REF", abstractC8962e.m38359e());
        bundle.putBoolean("DATA_FAILURES_FATAL", z10);
        List listM38357c = abstractC8962e.m38357c();
        if (listM38357c != null && !listM38357c.isEmpty()) {
            bundle.putStringArrayList("FRIENDS", new ArrayList<>(listM38357c));
        }
        C8963f c8963fM38360f = abstractC8962e.m38360f();
        C6124U.m26121t0(bundle, "HASHTAG", c8963fM38360f != null ? c8963fM38360f.m38374a() : null);
        return bundle;
    }
}
