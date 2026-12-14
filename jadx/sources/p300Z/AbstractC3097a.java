package p300Z;

import android.content.Context;
import android.net.Uri;
import p108J.AbstractC1013c;

/* JADX INFO: renamed from: Z.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3097a {

    /* JADX INFO: renamed from: a */
    private final AbstractC3097a f11104a;

    AbstractC3097a(AbstractC3097a abstractC3097a) {
        this.f11104a = abstractC3097a;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC3097a m12088h(Context context, Uri uri) {
        return new C3099c(null, context, uri);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC3097a m12089i(Context context, Uri uri) {
        String strM3873c = AbstractC1013c.m3873c(uri);
        if (AbstractC1013c.m3874d(context, uri)) {
            strM3873c = AbstractC1013c.m3872b(uri);
        }
        if (strM3873c == null) {
            throw new IllegalArgumentException("Could not get document ID from Uri: " + uri);
        }
        Uri uriM3871a = AbstractC1013c.m3871a(uri, strM3873c);
        if (uriM3871a != null) {
            return new C3100d(null, context, uriM3871a);
        }
        throw new NullPointerException("Failed to build documentUri from a tree: " + uri);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo12090a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo12091b();

    /* JADX INFO: renamed from: c */
    public abstract AbstractC3097a mo12092c(String str);

    /* JADX INFO: renamed from: d */
    public abstract AbstractC3097a mo12093d(String str, String str2);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo12094e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo12095f();

    /* JADX INFO: renamed from: g */
    public AbstractC3097a m12096g(String str) {
        for (AbstractC3097a abstractC3097a : mo12105r()) {
            if (str.equals(abstractC3097a.mo12097j())) {
                return abstractC3097a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo12097j();

    /* JADX INFO: renamed from: k */
    public AbstractC3097a m12098k() {
        return this.f11104a;
    }

    /* JADX INFO: renamed from: l */
    public abstract String mo12099l();

    /* JADX INFO: renamed from: m */
    public abstract Uri mo12100m();

    /* JADX INFO: renamed from: n */
    public abstract boolean mo12101n();

    /* JADX INFO: renamed from: o */
    public abstract boolean mo12102o();

    /* JADX INFO: renamed from: p */
    public abstract long mo12103p();

    /* JADX INFO: renamed from: q */
    public abstract long mo12104q();

    /* JADX INFO: renamed from: r */
    public abstract AbstractC3097a[] mo12105r();
}
