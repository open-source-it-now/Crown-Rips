package p189P8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1432x0;
import p141L8.C1430w0;

/* JADX INFO: renamed from: P8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1926b extends AbstractC1432x0 {

    /* JADX INFO: renamed from: c */
    public static final C1926b f6881c = new C1926b();

    private C1926b() {
        super("protected_and_package", true);
    }

    @Override // p141L8.AbstractC1432x0
    /* JADX INFO: renamed from: a */
    public Integer mo5286a(AbstractC1432x0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        if (Intrinsics.m34617b(this, visibility)) {
            return 0;
        }
        if (visibility == C1430w0.b.f4641c) {
            return null;
        }
        return C1430w0.f4637a.m5284b(visibility) ? 1 : -1;
    }

    @Override // p141L8.AbstractC1432x0
    /* JADX INFO: renamed from: b */
    public String mo5285b() {
        return "protected/*protected and package*/";
    }

    @Override // p141L8.AbstractC1432x0
    /* JADX INFO: renamed from: d */
    public AbstractC1432x0 mo5288d() {
        return C1430w0.g.f4646c;
    }
}
