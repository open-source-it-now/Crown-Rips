package p141L8;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0831j;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p462l8.C8206k;

/* JADX INFO: renamed from: L8.r0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1420r0 {
    public /* synthetic */ AbstractC1420r0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo5160a(C7922f c7922f);

    /* JADX INFO: renamed from: b */
    public final AbstractC1420r0 m5249b(Function1 transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (this instanceof C1360A) {
            C1360A c1360a = (C1360A) this;
            return new C1360A(c1360a.m5161c(), (InterfaceC0831j) transform.invoke(c1360a.m5162d()));
        }
        if (!(this instanceof C1368I)) {
            throw new C8206k();
        }
        List<Pair> listM5169c = ((C1368I) this).m5169c();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM5169c, 10));
        for (Pair pair : listM5169c) {
            arrayList.add(AbstractC8213r.m35247a((C7922f) pair.getFirst(), transform.invoke((InterfaceC0831j) pair.getSecond())));
        }
        return new C1368I(arrayList);
    }

    private AbstractC1420r0() {
    }
}
