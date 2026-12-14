package p010A9;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;

/* JADX INFO: renamed from: A9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0062a implements InterfaceC1548h {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ InterfaceC8071k[] f300b = {C8010F.m34605h(new C8042x(C0062a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    private final InterfaceC0200i f301a;

    public C0062a(InterfaceC0205n storageManager, Function0 compute) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f301a = storageManager.mo767d(compute);
    }

    /* JADX INFO: renamed from: a */
    private final List m187a() {
        return (List) AbstractC0204m.m808a(this.f301a, this, f300b[0]);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: C0 */
    public boolean mo188C0(C7919c c7919c) {
        return InterfaceC1548h.b.m5839b(this, c7919c);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: c */
    public InterfaceC1543c mo189c(C7919c c7919c) {
        return InterfaceC1548h.b.m5838a(this, c7919c);
    }

    @Override // p153M8.InterfaceC1548h
    public boolean isEmpty() {
        return m187a().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return m187a().iterator();
    }
}
