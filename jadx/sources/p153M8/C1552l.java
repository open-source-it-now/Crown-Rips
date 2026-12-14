package p153M8;

import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1400h0;
import p449k9.C7919c;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: M8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1552l implements InterfaceC1543c {

    /* JADX INFO: renamed from: a */
    private final AbstractC0989i f5155a;

    /* JADX INFO: renamed from: b */
    private final C7919c f5156b;

    /* JADX INFO: renamed from: c */
    private final Map f5157c;

    /* JADX INFO: renamed from: d */
    private final boolean f5158d;

    /* JADX INFO: renamed from: e */
    private final Lazy f5159e;

    public C1552l(AbstractC0989i builtIns, C7919c fqName, Map allValueArguments, boolean z10) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(allValueArguments, "allValueArguments");
        this.f5155a = builtIns;
        this.f5156b = fqName;
        this.f5157c = allValueArguments;
        this.f5158d = z10;
        this.f5159e = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C1551k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final AbstractC0382d0 m5842c(C1552l c1552l) {
        return c1552l.f5155a.m3788p(c1552l.mo5825d()).mo180s();
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        return this.f5157c;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: d */
    public C7919c mo5825d() {
        return this.f5156b;
    }

    @Override // p153M8.InterfaceC1543c
    public AbstractC0367S getType() {
        Object value = this.f5159e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AbstractC0367S) value;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo5826j() {
        InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    public /* synthetic */ C1552l(AbstractC0989i abstractC0989i, C7919c c7919c, Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0989i, c7919c, map, (i10 & 8) != 0 ? false : z10);
    }
}
