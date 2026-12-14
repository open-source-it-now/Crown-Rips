package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0370V;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p309Z8.C3169k;
import p386f9.C6523r;
import p423i9.AbstractC6878a;
import p624y9.InterfaceC9463x;

/* JADX INFO: renamed from: d9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6072p implements InterfaceC9463x {

    /* JADX INFO: renamed from: a */
    public static final C6072p f22997a = new C6072p();

    private C6072p() {
    }

    @Override // p624y9.InterfaceC9463x
    /* JADX INFO: renamed from: a */
    public AbstractC0367S mo25764a(C6523r proto, String flexibleId, AbstractC0382d0 lowerBound, AbstractC0382d0 upperBound) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        if (Intrinsics.m34617b(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.m35714y(AbstractC6878a.f27196g) ? new C3169k(lowerBound, upperBound) : C0370V.m1406e(lowerBound, upperBound);
        }
        return C0564l.m2302d(EnumC0563k.f1893O, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
