package p473m8;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC7962e;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9410b;

/* JADX INFO: renamed from: m8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8284g extends AbstractC7962e implements Collection, InterfaceC9410b {

    /* JADX INFO: renamed from: a */
    private final C8281d f31358a;

    public C8284g(C8281d backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.f31358a = backing;
    }

    @Override // kotlin.collections.AbstractC7962e
    /* JADX INFO: renamed from: a */
    public int mo34391a() {
        return this.f31358a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f31358a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f31358a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f31358a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f31358a.m35471T();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f31358a.m35470R(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f31358a.m35474n();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f31358a.m35474n();
        return super.retainAll(elements);
    }
}
