package p524q8;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.collections.AbstractC7961d;
import kotlin.collections.AbstractC7967j;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8801b extends AbstractC7961d implements EnumEntries, Serializable {

    /* JADX INFO: renamed from: b */
    private final Enum[] f32979b;

    public C8801b(Enum[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f32979b = entries;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new C8802c(this.f32979b);
    }

    @Override // kotlin.collections.AbstractC7959b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m37688f((Enum) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC7959b
    /* JADX INFO: renamed from: d */
    public int mo34352d() {
        return this.f32979b.length;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37688f(Enum element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return ((Enum) AbstractC7967j.m34460O(this.f32979b, element.ordinal())) == element;
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Enum get(int i10) {
        AbstractC7961d.f30682a.m34383b(i10, this.f32979b.length);
        return this.f32979b[i10];
    }

    /* JADX INFO: renamed from: i */
    public int m37690i(Enum element) {
        Intrinsics.checkNotNullParameter(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) AbstractC7967j.m34460O(this.f32979b, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m37690i((Enum) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public int m37691k(Enum element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return m37690i(element);
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m37691k((Enum) obj);
        }
        return -1;
    }
}
