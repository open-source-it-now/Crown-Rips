package p532r4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p545s4.AbstractC8962e;
import p545s4.C8964g;
import p545s4.C8968k;

/* JADX INFO: renamed from: r4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8865d {

    /* JADX INFO: renamed from: a */
    public static final C8865d f33189a = new C8865d();

    private C8865d() {
    }

    /* JADX INFO: renamed from: a */
    public static final Bundle m37889a(UUID callId, AbstractC8962e shareContent, boolean z10) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        if (shareContent instanceof C8964g) {
            return f33189a.m37890b((C8964g) shareContent, z10);
        }
        if (!(shareContent instanceof C8968k)) {
            return null;
        }
        C8968k c8968k = (C8968k) shareContent;
        List listM37958i = C8874m.m37958i(c8968k, callId);
        if (listM37958i == null) {
            listM37958i = CollectionsKt.m34527m();
        }
        return f33189a.m37891c(c8968k, listM37958i, z10);
    }

    /* JADX INFO: renamed from: b */
    private final Bundle m37890b(C8964g c8964g, boolean z10) {
        return m37892d(c8964g, z10);
    }

    /* JADX INFO: renamed from: c */
    private final Bundle m37891c(C8968k c8968k, List list, boolean z10) {
        Bundle bundleM37892d = m37892d(c8968k, z10);
        bundleM37892d.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList<>(list));
        return bundleM37892d;
    }

    /* JADX INFO: renamed from: d */
    private final Bundle m37892d(AbstractC8962e abstractC8962e, boolean z10) {
        Bundle bundle = new Bundle();
        C6124U.m26123u0(bundle, "com.facebook.platform.extra.LINK", abstractC8962e.m38355a());
        C6124U.m26121t0(bundle, "com.facebook.platform.extra.PLACE", abstractC8962e.m38358d());
        C6124U.m26121t0(bundle, "com.facebook.platform.extra.REF", abstractC8962e.m38359e());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", z10);
        List listM38357c = abstractC8962e.m38357c();
        if (listM38357c != null && !listM38357c.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(listM38357c));
        }
        return bundle;
    }
}
