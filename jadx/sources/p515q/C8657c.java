package p515q;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8657c {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f32511a;

    public C8657c(int i10, float f10) {
        this.f32511a = new LinkedHashMap(i10, f10, true);
    }

    /* JADX INFO: renamed from: a */
    public final Object m37224a(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32511a.get(key);
    }

    /* JADX INFO: renamed from: b */
    public final Set m37225b() {
        Set setEntrySet = this.f32511a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
        return setEntrySet;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m37226c() {
        return this.f32511a.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final Object m37227d(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f32511a.put(key, value);
    }

    /* JADX INFO: renamed from: e */
    public final Object m37228e(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32511a.remove(key);
    }
}
