package p561t9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p177O8.C1847K;
import p285X8.C2873k;
import p449k9.C7922f;

/* JADX INFO: renamed from: t9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9058a implements InterfaceC9063f {

    /* JADX INFO: renamed from: b */
    private final List f33925b;

    public C9058a(List inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.f33925b = inner;
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: a */
    public List mo38798a(InterfaceC1393e thisDescriptor, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        List list = this.f33925b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(arrayList, ((InterfaceC9063f) it.next()).mo38798a(thisDescriptor, c10));
        }
        return arrayList;
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: b */
    public void mo38799b(InterfaceC1393e thisDescriptor, C7922f name, Collection result, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator it = this.f33925b.iterator();
        while (it.hasNext()) {
            ((InterfaceC9063f) it.next()).mo38799b(thisDescriptor, name, result, c10);
        }
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: c */
    public List mo38800c(InterfaceC1393e thisDescriptor, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        List list = this.f33925b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(arrayList, ((InterfaceC9063f) it.next()).mo38800c(thisDescriptor, c10));
        }
        return arrayList;
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: d */
    public void mo38801d(InterfaceC1393e thisDescriptor, List result, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator it = this.f33925b.iterator();
        while (it.hasNext()) {
            ((InterfaceC9063f) it.next()).mo38801d(thisDescriptor, result, c10);
        }
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: e */
    public void mo38802e(InterfaceC1393e thisDescriptor, C7922f name, Collection result, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator it = this.f33925b.iterator();
        while (it.hasNext()) {
            ((InterfaceC9063f) it.next()).mo38802e(thisDescriptor, name, result, c10);
        }
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: f */
    public C1847K mo38803f(InterfaceC1393e thisDescriptor, C1847K propertyDescriptor, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(propertyDescriptor, "propertyDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator it = this.f33925b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((InterfaceC9063f) it.next()).mo38803f(thisDescriptor, propertyDescriptor, c10);
        }
        return propertyDescriptor;
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: g */
    public List mo38804g(InterfaceC1393e thisDescriptor, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        List list = this.f33925b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(arrayList, ((InterfaceC9063f) it.next()).mo38804g(thisDescriptor, c10));
        }
        return arrayList;
    }

    @Override // p561t9.InterfaceC9063f
    /* JADX INFO: renamed from: h */
    public void mo38805h(InterfaceC1393e thisDescriptor, C7922f name, List result, C2873k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator it = this.f33925b.iterator();
        while (it.hasNext()) {
            ((InterfaceC9063f) it.next()).mo38805h(thisDescriptor, name, result, c10);
        }
    }
}
