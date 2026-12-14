package kotlin.collections;

import java.util.Iterator;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.collections.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7974q implements Iterator, InterfaceC9409a {
    /* JADX INFO: renamed from: d */
    public abstract char mo1239d();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return Character.valueOf(mo1239d());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
