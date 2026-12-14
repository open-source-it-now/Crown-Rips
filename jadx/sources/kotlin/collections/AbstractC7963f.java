package kotlin.collections;

import java.util.AbstractList;
import java.util.List;
import p623y8.InterfaceC9412d;

/* JADX INFO: renamed from: kotlin.collections.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7963f extends AbstractList implements List, InterfaceC9412d {
    protected AbstractC7963f() {
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo34349a();

    /* JADX INFO: renamed from: d */
    public abstract Object mo34350d(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i10) {
        return mo34350d(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo34349a();
    }
}
