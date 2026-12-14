package p473m8;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8282e extends AbstractC8278a {

    /* JADX INFO: renamed from: a */
    private final C8281d f31356a;

    public C8282e(C8281d backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.f31356a = backing;
    }

    @Override // kotlin.collections.AbstractC7964g
    /* JADX INFO: renamed from: a */
    public int mo5891a() {
        return this.f31356a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f31356a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f31356a.m35475r(elements);
    }

    @Override // p473m8.AbstractC8278a
    /* JADX INFO: renamed from: e */
    public boolean mo35387e(Map.Entry element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f31356a.m35476s(element);
    }

    @Override // p473m8.AbstractC8278a
    /* JADX INFO: renamed from: f */
    public boolean mo35388f(Map.Entry element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f31356a.m35468N(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry element) {
        Intrinsics.checkNotNullParameter(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f31356a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f31356a.m35477w();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f31356a.m35474n();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f31356a.m35474n();
        return super.retainAll(elements);
    }
}
