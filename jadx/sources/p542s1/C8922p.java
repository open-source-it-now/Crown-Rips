package p542s1;

import android.os.Bundle;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6105A;
import p366e3.C6153w;
import p415i1.C6798Q;
import p415i1.EnumC6799S;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: s1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8922p {

    /* JADX INFO: renamed from: a */
    public static final C8922p f33426a = new C8922p();

    /* JADX INFO: renamed from: b */
    private static final List f33427b = CollectionsKt.m34519e("fb_currency");

    /* JADX INFO: renamed from: c */
    private static final List f33428c = CollectionsKt.m34519e("_valueToSum");

    /* JADX INFO: renamed from: d */
    private static final long f33429d = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: e */
    private static final List f33430e = CollectionsKt.m34530p(AbstractC8213r.m35247a("fb_iap_product_id", CollectionsKt.m34519e("fb_iap_product_id")), AbstractC8213r.m35247a("fb_iap_product_description", CollectionsKt.m34519e("fb_iap_product_description")), AbstractC8213r.m35247a("fb_iap_product_title", CollectionsKt.m34519e("fb_iap_product_title")), AbstractC8213r.m35247a("fb_iap_purchase_token", CollectionsKt.m34519e("fb_iap_purchase_token")));

    private C8922p() {
    }

    /* JADX INFO: renamed from: a */
    public final Pair m38147a(Bundle bundle, Bundle bundle2, C6798Q c6798q) {
        Bundle bundle3;
        C6798Q c6798q2;
        if (bundle == null) {
            return new Pair(bundle2, c6798q);
        }
        try {
            bundle3 = bundle2;
            c6798q2 = c6798q;
            for (String key : bundle.keySet()) {
                try {
                    String string = bundle.getString(key);
                    if (string != null) {
                        C6798Q.a aVar = C6798Q.f26981b;
                        EnumC6799S enumC6799S = EnumC6799S.IAPParameters;
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        Pair pairM29739b = aVar.m29739b(enumC6799S, key, string, bundle3, c6798q2);
                        Bundle bundle4 = (Bundle) pairM29739b.getFirst();
                        c6798q2 = (C6798Q) pairM29739b.getSecond();
                        bundle3 = bundle4;
                    }
                } catch (Exception unused) {
                    bundle2 = bundle3;
                    c6798q = c6798q2;
                    bundle3 = bundle2;
                    c6798q2 = c6798q;
                }
            }
        } catch (Exception unused2) {
        }
        return new Pair(bundle3, c6798q2);
    }

    /* JADX INFO: renamed from: b */
    public final Currency m38148b(Bundle bundle) {
        Iterator it = m38149c().iterator();
        while (true) {
            String string = null;
            if (!it.hasNext()) {
                return null;
            }
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    string = bundle.getString(str);
                    if (string != null && string.length() != 0) {
                        return Currency.getInstance(string);
                    }
                } catch (Exception unused) {
                    continue;
                }
            } else {
                if (string != null) {
                    return Currency.getInstance(string);
                }
                continue;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final List m38149c() {
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        return ((c6153wM25899f != null ? c6153wM25899f.m26341e() : null) == null || c6153wM25899f.m26341e().isEmpty()) ? f33427b : c6153wM25899f.m26341e();
    }

    /* JADX INFO: renamed from: d */
    public final List m38150d(boolean z10) {
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        if ((c6153wM25899f != null ? c6153wM25899f.m26350n() : null) == null || c6153wM25899f.m26350n().isEmpty()) {
            return f33430e;
        }
        if (!z10) {
            return c6153wM25899f.m26350n();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : c6153wM25899f.m26350n()) {
            Iterator it = ((List) pair.m34240d()).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((String) it.next(), CollectionsKt.m34519e(pair.m34239c())));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final long m38151e() {
        Long lM26342f;
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        return ((c6153wM25899f != null ? c6153wM25899f.m26342f() : null) == null || ((lM26342f = c6153wM25899f.m26342f()) != null && lM26342f.longValue() == 0)) ? f33429d : c6153wM25899f.m26342f().longValue();
    }

    /* JADX INFO: renamed from: f */
    public final List m38152f(boolean z10) {
        List listM26362z;
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        if (c6153wM25899f == null || (listM26362z = c6153wM25899f.m26362z()) == null || listM26362z.isEmpty()) {
            return null;
        }
        if (!z10) {
            return c6153wM25899f.m26362z();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : c6153wM25899f.m26362z()) {
            Iterator it = ((List) pair.m34240d()).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((String) it.next(), CollectionsKt.m34519e(pair.m34239c())));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final Double m38153g(Double d10, Bundle bundle) {
        if (d10 != null) {
            return d10;
        }
        Iterator it = m38154h().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(str));
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final List m38154h() {
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        return ((c6153wM25899f != null ? c6153wM25899f.m26352p() : null) == null || c6153wM25899f.m26352p().isEmpty()) ? f33428c : c6153wM25899f.m26352p();
    }
}
