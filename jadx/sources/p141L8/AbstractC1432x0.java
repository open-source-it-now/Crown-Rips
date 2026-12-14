package p141L8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L8.x0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1432x0 {

    /* JADX INFO: renamed from: a */
    private final String f4650a;

    /* JADX INFO: renamed from: b */
    private final boolean f4651b;

    protected AbstractC1432x0(String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f4650a = name;
        this.f4651b = z10;
    }

    /* JADX INFO: renamed from: a */
    public Integer mo5286a(AbstractC1432x0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return C1430w0.f4637a.m5283a(this, visibility);
    }

    /* JADX INFO: renamed from: b */
    public String mo5285b() {
        return this.f4650a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5287c() {
        return this.f4651b;
    }

    public final String toString() {
        return mo5285b();
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1432x0 mo5288d() {
        return this;
    }
}
