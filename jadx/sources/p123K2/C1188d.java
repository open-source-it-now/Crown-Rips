package p123K2;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: K2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1188d {

    /* JADX INFO: renamed from: a */
    private final int f3833a;

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f3834b;

    public C1188d(int i10) {
        this.f3833a = i10;
        this.f3834b = new LinkedHashSet(i10);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m4437a(Object obj) {
        try {
            if (this.f3834b.size() == this.f3833a) {
                LinkedHashSet linkedHashSet = this.f3834b;
                linkedHashSet.remove(linkedHashSet.iterator().next());
            }
            this.f3834b.remove(obj);
        } catch (Throwable th) {
            throw th;
        }
        return this.f3834b.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m4438b(Object obj) {
        return this.f3834b.contains(obj);
    }
}
