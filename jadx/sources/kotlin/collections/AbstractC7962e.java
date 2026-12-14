package kotlin.collections;

import java.util.AbstractCollection;
import java.util.Collection;
import p623y8.InterfaceC9410b;

/* JADX INFO: renamed from: kotlin.collections.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7962e extends AbstractCollection implements Collection, InterfaceC9410b {
    protected AbstractC7962e() {
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo34391a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return mo34391a();
    }
}
