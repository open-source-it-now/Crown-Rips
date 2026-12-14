package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3727I {

    /* JADX INFO: renamed from: a */
    private final Map f14876a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m16200a() {
        Iterator it = this.f14876a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3724F) it.next()).m16186a();
        }
        this.f14876a.clear();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC3724F m16201b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (AbstractC3724F) this.f14876a.get(key);
    }

    /* JADX INFO: renamed from: c */
    public final Set m16202c() {
        return new HashSet(this.f14876a.keySet());
    }

    /* JADX INFO: renamed from: d */
    public final void m16203d(String key, AbstractC3724F viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        AbstractC3724F abstractC3724F = (AbstractC3724F) this.f14876a.put(key, viewModel);
        if (abstractC3724F != null) {
            abstractC3724F.mo16154d();
        }
    }
}
