package p034C9;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: C9.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0347G {

    /* JADX INFO: renamed from: a */
    private final EnumC0352I0 f1307a;

    /* JADX INFO: renamed from: b */
    private final Set f1308b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0382d0 f1309c;

    public AbstractC0347G(EnumC0352I0 howThisTypeIsUsed, Set set, AbstractC0382d0 abstractC0382d0) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f1307a = howThisTypeIsUsed;
        this.f1308b = set;
        this.f1309c = abstractC0382d0;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC0382d0 mo1293a();

    /* JADX INFO: renamed from: b */
    public abstract EnumC0352I0 mo1294b();

    /* JADX INFO: renamed from: c */
    public abstract Set mo1295c();

    /* JADX INFO: renamed from: d */
    public abstract AbstractC0347G mo1296d(InterfaceC1410m0 interfaceC1410m0);

    public abstract int hashCode();
}
