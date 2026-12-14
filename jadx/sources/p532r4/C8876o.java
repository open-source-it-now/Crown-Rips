package p532r4;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p545s4.AbstractC8962e;
import p545s4.C8960c;
import p545s4.C8963f;
import p545s4.C8964g;
import p545s4.C8967j;
import p545s4.C8968k;

/* JADX INFO: renamed from: r4.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8876o {

    /* JADX INFO: renamed from: a */
    public static final C8876o f33229a = new C8876o();

    private C8876o() {
    }

    /* JADX INFO: renamed from: a */
    public static final Bundle m37977a(C8960c gameRequestContent) {
        String lowerCase;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(gameRequestContent, "gameRequestContent");
        Bundle bundle = new Bundle();
        C6124U.m26121t0(bundle, "message", gameRequestContent.m38322e());
        C6124U.m26117r0(bundle, "to", gameRequestContent.m38324g());
        C6124U.m26121t0(bundle, "title", gameRequestContent.m38326i());
        C6124U.m26121t0(bundle, Constants.ScionAnalytics.MessageType.DATA_MESSAGE, gameRequestContent.m38320c());
        C8960c.a aVarM38318a = gameRequestContent.m38318a();
        String lowerCase2 = null;
        if (aVarM38318a == null || (string2 = aVarM38318a.toString()) == null) {
            lowerCase = null;
        } else {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            lowerCase = string2.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        }
        C6124U.m26121t0(bundle, "action_type", lowerCase);
        C6124U.m26121t0(bundle, "object_id", gameRequestContent.m38323f());
        C8960c.e eVarM38321d = gameRequestContent.m38321d();
        if (eVarM38321d != null && (string = eVarM38321d.toString()) != null) {
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            lowerCase2 = string.toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        }
        C6124U.m26121t0(bundle, "filters", lowerCase2);
        C6124U.m26117r0(bundle, "suggestions", gameRequestContent.m38325h());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static final Bundle m37978b(C8964g shareLinkContent) {
        Intrinsics.checkNotNullParameter(shareLinkContent, "shareLinkContent");
        Bundle bundleM37980d = m37980d(shareLinkContent);
        C6124U.m26123u0(bundleM37980d, "href", shareLinkContent.m38355a());
        C6124U.m26121t0(bundleM37980d, "quote", shareLinkContent.m38382h());
        return bundleM37980d;
    }

    /* JADX INFO: renamed from: c */
    public static final Bundle m37979c(C8968k sharePhotoContent) {
        Intrinsics.checkNotNullParameter(sharePhotoContent, "sharePhotoContent");
        Bundle bundleM37980d = m37980d(sharePhotoContent);
        List listM38417h = sharePhotoContent.m38417h();
        if (listM38417h == null) {
            listM38417h = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38417h, 10));
        Iterator it = listM38417h.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((C8967j) it.next()).m38400e()));
        }
        bundleM37980d.putStringArray("media", (String[]) arrayList.toArray(new String[0]));
        return bundleM37980d;
    }

    /* JADX INFO: renamed from: d */
    public static final Bundle m37980d(AbstractC8962e shareContent) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Bundle bundle = new Bundle();
        C8963f c8963fM38360f = shareContent.m38360f();
        C6124U.m26121t0(bundle, "hashtag", c8963fM38360f != null ? c8963fM38360f.m38374a() : null);
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    public static final Bundle m37981e(C8871j shareFeedContent) {
        Intrinsics.checkNotNullParameter(shareFeedContent, "shareFeedContent");
        Bundle bundle = new Bundle();
        C6124U.m26121t0(bundle, "to", shareFeedContent.m37947n());
        C6124U.m26121t0(bundle, "link", shareFeedContent.m37941h());
        C6124U.m26121t0(bundle, "picture", shareFeedContent.m37946m());
        C6124U.m26121t0(bundle, "source", shareFeedContent.m37945l());
        C6124U.m26121t0(bundle, AppMeasurementSdk.ConditionalUserProperty.NAME, shareFeedContent.m37944k());
        C6124U.m26121t0(bundle, "caption", shareFeedContent.m37942i());
        C6124U.m26121t0(bundle, "description", shareFeedContent.m37943j());
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public static final Bundle m37982f(C8964g shareLinkContent) {
        Intrinsics.checkNotNullParameter(shareLinkContent, "shareLinkContent");
        Bundle bundle = new Bundle();
        C6124U.m26121t0(bundle, "link", C6124U.m26073Q(shareLinkContent.m38355a()));
        C6124U.m26121t0(bundle, "quote", shareLinkContent.m38382h());
        C8963f c8963fM38360f = shareLinkContent.m38360f();
        C6124U.m26121t0(bundle, "hashtag", c8963fM38360f != null ? c8963fM38360f.m38374a() : null);
        return bundle;
    }
}
