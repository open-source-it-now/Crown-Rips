package p473m8;

import java.util.Map;
import kotlin.collections.AbstractC7964g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8278a extends AbstractC7964g {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m35386d((Map.Entry) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m35386d(Map.Entry element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return mo35387e(element);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo35387e(Map.Entry entry);

    /* JADX INFO: renamed from: f */
    public /* bridge */ boolean mo35388f(Map.Entry entry) {
        return super.remove(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return mo35388f((Map.Entry) obj);
        }
        return false;
    }
}
