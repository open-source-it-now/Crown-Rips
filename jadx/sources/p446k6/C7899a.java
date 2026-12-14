package p446k6;

import android.util.Log;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.optimove.android.optimobile.DeferredDeepLinkHelper;
import p433j6.AbstractC7760a;

/* JADX INFO: renamed from: k6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7899a implements InterfaceC7905g {

    /* JADX INFO: renamed from: d */
    private static final String f30457d = "k6.a";

    /* JADX INFO: renamed from: a */
    private final DeferredDeepLinkHelper.DeepLinkResolution f30458a;

    /* JADX INFO: renamed from: b */
    private final String f30459b;

    /* JADX INFO: renamed from: c */
    private final DeferredDeepLinkHelper.DeepLink f30460c;

    /* JADX INFO: renamed from: k6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f30461a;

        static {
            int[] iArr = new int[DeferredDeepLinkHelper.DeepLinkResolution.values().length];
            f30461a = iArr;
            try {
                iArr[DeferredDeepLinkHelper.DeepLinkResolution.LINK_MATCHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30461a[DeferredDeepLinkHelper.DeepLinkResolution.LINK_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30461a[DeferredDeepLinkHelper.DeepLinkResolution.LINK_EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30461a[DeferredDeepLinkHelper.DeepLinkResolution.LINK_LIMIT_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30461a[DeferredDeepLinkHelper.DeepLinkResolution.LOOKUP_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C7899a(DeferredDeepLinkHelper.DeepLinkResolution deepLinkResolution, String str, DeferredDeepLinkHelper.DeepLink deepLink) {
        this.f30458a = deepLinkResolution;
        this.f30459b = str;
        this.f30460c = deepLink;
    }

    @Override // p446k6.InterfaceC7905g
    /* JADX INFO: renamed from: a */
    public boolean mo34103a() {
        return true;
    }

    @Override // p446k6.InterfaceC7905g
    public WritableMap getData() {
        String str;
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString(ImagesContract.URL, this.f30459b);
        int i10 = a.f30461a[this.f30458a.ordinal()];
        if (i10 == 1) {
            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
            writableNativeMap2.putString("title", this.f30460c.content.title);
            writableNativeMap2.putString("description", this.f30460c.content.description);
            writableNativeMap.putMap(FirebaseAnalytics.Param.CONTENT, writableNativeMap2);
            try {
                writableNativeMap.putMap("linkData", AbstractC7760a.m33794b(this.f30460c.data));
            } catch (Throwable th) {
                Log.e(f30457d, String.format("Couldn't parse the DDL data due to: %s", th.getMessage()));
                writableNativeMap.putMap("linkData", new WritableNativeMap());
            }
            str = "LINK_MATCHED";
        } else if (i10 == 2) {
            str = "LINK_NOT_FOUND";
        } else if (i10 != 3) {
            str = i10 != 4 ? "LOOKUP_FAILED" : "LINK_LIMIT_EXCEEDED";
        } else {
            str = "LINK_EXPIRED";
        }
        writableNativeMap.putString("resolution", str);
        return writableNativeMap;
    }

    @Override // p446k6.InterfaceC7905g
    public String getEventType() {
        return "deep-linking.linkResolved";
    }
}
