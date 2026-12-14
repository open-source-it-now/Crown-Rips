package p535r7;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: renamed from: r7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8883c implements Function0 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C8884d f33260a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f33261b;

    public C8883c(C8884d c8884d, int i10) {
        this.f33260a = c8884d;
        this.f33261b = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final InterfaceC8075o invoke() {
        InterfaceC8075o interfaceC8075oM34725c = ((KTypeProjection) this.f33260a.m38009b().mo2693e().get(this.f33261b)).m34725c();
        if (interfaceC8075oM34725c != null) {
            return interfaceC8075oM34725c;
        }
        throw new IllegalStateException("Type argument is missing");
    }
}
