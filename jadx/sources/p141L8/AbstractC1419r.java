package p141L8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L8.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1419r extends AbstractC1425u {

    /* JADX INFO: renamed from: a */
    private final AbstractC1432x0 f4618a;

    public AbstractC1419r(AbstractC1432x0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f4618a = delegate;
    }

    @Override // p141L8.AbstractC1425u
    /* JADX INFO: renamed from: b */
    public AbstractC1432x0 mo5246b() {
        return this.f4618a;
    }

    @Override // p141L8.AbstractC1425u
    /* JADX INFO: renamed from: c */
    public String mo5247c() {
        return mo5246b().mo5285b();
    }

    @Override // p141L8.AbstractC1425u
    /* JADX INFO: renamed from: f */
    public AbstractC1425u mo5248f() {
        AbstractC1425u abstractC1425uM5263j = AbstractC1423t.m5263j(mo5246b().mo5288d());
        Intrinsics.checkNotNullExpressionValue(abstractC1425uM5263j, "toDescriptorVisibility(...)");
        return abstractC1425uM5263j;
    }
}
