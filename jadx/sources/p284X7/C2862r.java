package p284X7;

import expo.modules.updates.C6360d;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p635z7.C9499a;
import p635z7.C9500b;

/* JADX INFO: renamed from: X7.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2862r {

    /* JADX INFO: renamed from: a */
    public static final C2862r f10257a = new C2862r();

    private C2862r() {
    }

    /* JADX INFO: renamed from: a */
    public final C2848d m11176a(JSONObject manifestJson, C6360d configuration) {
        Intrinsics.checkNotNullParameter(manifestJson, "manifestJson");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return C2848d.f10206l.m11140a(new C9499a(manifestJson), configuration);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2861q m11177b(JSONObject manifestJson, C2858n responseHeaderData, JSONObject jSONObject, C6360d configuration) throws Exception {
        Intrinsics.checkNotNullParameter(manifestJson, "manifestJson");
        Intrinsics.checkNotNullParameter(responseHeaderData, "responseHeaderData");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Integer numM11169e = responseHeaderData.m11169e();
        if (numM11169e == null) {
            throw new Exception("Legacy manifests are no longer supported");
        }
        if (numM11169e.intValue() == 0 || numM11169e.intValue() == 1) {
            return C2853i.f10223o.m11152a(new C9500b(manifestJson), jSONObject, configuration);
        }
        throw new Exception("Unsupported expo-protocol-version: " + numM11169e);
    }
}
