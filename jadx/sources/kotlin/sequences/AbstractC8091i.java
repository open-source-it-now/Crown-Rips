package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: kotlin.sequences.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8091i {
    /* JADX INFO: renamed from: g */
    public abstract Object mo34764g(Object obj, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: h */
    public abstract Object mo34765h(Iterator it, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: j */
    public final Object m34767j(Sequence sequence, InterfaceC8486c interfaceC8486c) {
        Object objMo34765h = mo34765h(sequence.iterator(), interfaceC8486c);
        return objMo34765h == AbstractC8638b.m37196e() ? objMo34765h : Unit.f30640a;
    }
}
