package p347c9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c9.g0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4127g0 {

    /* JADX INFO: renamed from: a */
    private final C4149r0 f16855a;

    /* JADX INFO: renamed from: b */
    private final List f16856b;

    /* JADX INFO: renamed from: c */
    private final String f16857c;

    /* JADX INFO: renamed from: d */
    private final C4127g0 f16858d;

    public C4127g0(C4149r0 c4149r0, List parametersInfo, String str) {
        Intrinsics.checkNotNullParameter(parametersInfo, "parametersInfo");
        this.f16855a = c4149r0;
        this.f16856b = parametersInfo;
        this.f16857c = str;
        C4127g0 c4127g0 = null;
        if (str != null) {
            C4149r0 c4149r0M18692a = c4149r0 != null ? c4149r0.m18692a() : null;
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parametersInfo, 10));
            Iterator it = parametersInfo.iterator();
            while (it.hasNext()) {
                C4149r0 c4149r1 = (C4149r0) it.next();
                arrayList.add(c4149r1 != null ? c4149r1.m18692a() : null);
            }
            c4127g0 = new C4127g0(c4149r0M18692a, arrayList, null);
        }
        this.f16858d = c4127g0;
    }

    /* JADX INFO: renamed from: a */
    public final String m18635a() {
        return this.f16857c;
    }

    /* JADX INFO: renamed from: b */
    public final List m18636b() {
        return this.f16856b;
    }

    /* JADX INFO: renamed from: c */
    public final C4149r0 m18637c() {
        return this.f16855a;
    }

    /* JADX INFO: renamed from: d */
    public final C4127g0 m18638d() {
        return this.f16858d;
    }
}
