package p261V8;

import java.util.Collection;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p034C9.AbstractC0382d0;
import p141L8.InterfaceC1400h0;
import p273W8.InterfaceC2773g;
import p285X8.C2873k;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4014b;
import p449k9.C7919c;

/* JADX INFO: renamed from: V8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2725c implements InterfaceC2773g {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC8071k[] f9733f = {C8010F.m34605h(new C8042x(C2725c.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a */
    private final C7919c f9734a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1400h0 f9735b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0200i f9736c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4014b f9737d;

    /* JADX INFO: renamed from: e */
    private final boolean f9738e;

    public C2725c(C2873k c10, InterfaceC4013a interfaceC4013a, C7919c fqName) {
        InterfaceC1400h0 NO_SOURCE;
        Collection collectionMo8287e;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f9734a = fqName;
        if (interfaceC4013a == null || (NO_SOURCE = c10.m11226a().m11210t().mo8099a(interfaceC4013a)) == null) {
            NO_SOURCE = InterfaceC1400h0.f4611a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        }
        this.f9735b = NO_SOURCE;
        this.f9736c = c10.m11230e().mo767d(new C2724b(c10, this));
        this.f9737d = (interfaceC4013a == null || (collectionMo8287e = interfaceC4013a.mo8287e()) == null) ? null : (InterfaceC4014b) CollectionsKt.m34289k0(collectionMo8287e);
        boolean z10 = false;
        if (interfaceC4013a != null && interfaceC4013a.mo8289i()) {
            z10 = true;
        }
        this.f9738e = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final AbstractC0382d0 m10613f(C2873k c2873k, C2725c c2725c) {
        AbstractC0382d0 abstractC0382d0Mo180s = c2873k.m11229d().mo2265o().m3788p(c2725c.mo5825d()).mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        return abstractC0382d0Mo180s;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        return AbstractC7944L.m34333i();
    }

    /* JADX INFO: renamed from: c */
    protected final InterfaceC4014b m10614c() {
        return this.f9737d;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: d */
    public C7919c mo5825d() {
        return this.f9734a;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 getType() {
        return (AbstractC0382d0) AbstractC0204m.m808a(this.f9736c, this, f9733f[0]);
    }

    @Override // p273W8.InterfaceC2773g
    /* JADX INFO: renamed from: i */
    public boolean mo10616i() {
        return this.f9738e;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo5826j() {
        return this.f9735b;
    }
}
