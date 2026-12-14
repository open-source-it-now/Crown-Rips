package p189P8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1432x0;
import p141L8.C1430w0;

/* JADX INFO: renamed from: P8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1925a extends AbstractC1432x0 {

    /* JADX INFO: renamed from: c */
    public static final C1925a f6880c = new C1925a();

    private C1925a() {
        super("package", false);
    }

    @Override // p141L8.AbstractC1432x0
    /* JADX INFO: renamed from: a */
    public Integer mo5286a(AbstractC1432x0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        return C1430w0.f4637a.m5284b(visibility) ? 1 : -1;
    }

    @Override // p141L8.AbstractC1432x0
    /* JADX INFO: renamed from: b */
    public String mo5285b() {
        return "public/*package*/";
    }

    @Override // p141L8.AbstractC1432x0
    /* JADX INFO: renamed from: d */
    public AbstractC1432x0 mo5288d() {
        return C1430w0.g.f4646c;
    }
}
