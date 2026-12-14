package p249U8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;
import p449k9.C7922f;
import p525q9.AbstractC8814g;
import p525q9.C8809b;
import p525q9.C8818k;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: U8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2544d extends AbstractC2542b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2544d(C2523D javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    /* JADX INFO: renamed from: B */
    private final List m9925B(AbstractC8814g abstractC8814g) {
        if (!(abstractC8814g instanceof C8809b)) {
            return abstractC8814g instanceof C8818k ? CollectionsKt.m34519e(((C8818k) abstractC8814g).m37710c().m34185d()) : CollectionsKt.m34527m();
        }
        Iterable iterable = (Iterable) ((C8809b) abstractC8814g).mo37702b();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(arrayList, m9925B((AbstractC8814g) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p249U8.AbstractC2542b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Iterable mo9919m(InterfaceC1543c interfaceC1543c) {
        InterfaceC1548h annotations;
        Intrinsics.checkNotNullParameter(interfaceC1543c, "<this>");
        InterfaceC1393e interfaceC1393eM38594l = AbstractC9005e.m38594l(interfaceC1543c);
        return (interfaceC1393eM38594l == null || (annotations = interfaceC1393eM38594l.getAnnotations()) == null) ? CollectionsKt.m34527m() : annotations;
    }

    @Override // p249U8.AbstractC2542b
    /* JADX INFO: renamed from: o */
    public boolean mo9920o() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p249U8.AbstractC2542b
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable mo9913c(InterfaceC1543c interfaceC1543c, boolean z10) {
        Intrinsics.checkNotNullParameter(interfaceC1543c, "<this>");
        Map mapMo5824a = interfaceC1543c.mo5824a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapMo5824a.entrySet()) {
            CollectionsKt.m34543C(arrayList, (!z10 || Intrinsics.m34617b((C7922f) entry.getKey(), AbstractC2528I.f8994c)) ? m9925B((AbstractC8814g) entry.getValue()) : CollectionsKt.m34527m());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p249U8.AbstractC2542b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public C7919c mo9917k(InterfaceC1543c interfaceC1543c) {
        Intrinsics.checkNotNullParameter(interfaceC1543c, "<this>");
        return interfaceC1543c.mo5825d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p249U8.AbstractC2542b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object mo9918l(InterfaceC1543c interfaceC1543c) {
        Intrinsics.checkNotNullParameter(interfaceC1543c, "<this>");
        InterfaceC1393e interfaceC1393eM38594l = AbstractC9005e.m38594l(interfaceC1543c);
        Intrinsics.m34619d(interfaceC1393eM38594l);
        return interfaceC1393eM38594l;
    }
}
