package p213R8;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4017e;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2188l extends AbstractC2184h implements InterfaceC4017e {

    /* JADX INFO: renamed from: c */
    private final Object[] f7376c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2188l(C7922f c7922f, Object[] values) {
        super(c7922f, null);
        Intrinsics.checkNotNullParameter(values, "values");
        this.f7376c = values;
    }

    @Override // p336b9.InterfaceC4017e
    /* JADX INFO: renamed from: e */
    public List mo8295e() {
        Object[] objArr = this.f7376c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            AbstractC2184h.a aVar = AbstractC2184h.f7373b;
            Intrinsics.m34619d(obj);
            arrayList.add(aVar.m8291a(obj, null));
        }
        return arrayList;
    }
}
