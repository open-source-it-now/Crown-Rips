package kotlin.collections;

import java.util.AbstractSet;
import java.util.Set;
import p623y8.InterfaceC9414f;

/* JADX INFO: renamed from: kotlin.collections.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7964g extends AbstractSet implements Set, InterfaceC9414f {
    protected AbstractC7964g() {
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo5891a();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return mo5891a();
    }
}
