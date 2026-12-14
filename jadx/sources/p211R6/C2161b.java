package p211R6;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: R6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2161b {

    /* JADX INFO: renamed from: a */
    public static final C2161b f7321a = new C2161b();

    /* JADX INFO: renamed from: b */
    private static final Map f7322b = AbstractC7944L.m34336l(AbstractC8213r.m35247a("light", new C2166g(new long[]{0, 50}, new int[]{0, 30}, new long[]{0, 20})), AbstractC8213r.m35247a("soft", new C2166g(new long[]{0, 50}, new int[]{0, 30}, new long[]{0, 20})), AbstractC8213r.m35247a("medium", new C2166g(new long[]{0, 43}, new int[]{0, 50}, new long[]{0, 43})), AbstractC8213r.m35247a("rigid", new C2166g(new long[]{0, 43}, new int[]{0, 50}, new long[]{0, 43})), AbstractC8213r.m35247a("heavy", new C2166g(new long[]{0, 60}, new int[]{0, 70}, new long[]{0, 61})));

    private C2161b() {
    }

    /* JADX INFO: renamed from: a */
    public final C2166g m8227a(String style) throws C2162c {
        Intrinsics.checkNotNullParameter(style, "style");
        Object obj = f7322b.get(style);
        if (obj != null) {
            return (C2166g) obj;
        }
        throw new C2162c("'style' must be one of ['light', 'medium', 'heavy', 'rigid', 'soft']. Obtained " + style + "'.");
    }
}
