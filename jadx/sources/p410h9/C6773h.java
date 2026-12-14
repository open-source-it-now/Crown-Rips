package p410h9;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6523r;
import p386f9.C6526u;

/* JADX INFO: renamed from: h9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6773h {

    /* JADX INFO: renamed from: a */
    private final List f26851a;

    public C6773h(C6526u typeTable) {
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List listM28668B = typeTable.m28668B();
        if (typeTable.m28669C()) {
            int iM28672y = typeTable.m28672y();
            List listM28668B2 = typeTable.m28668B();
            Intrinsics.checkNotNullExpressionValue(listM28668B2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM28668B2, 10));
            int i10 = 0;
            for (Object obj : listM28668B2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                C6523r c6523rM28542r = (C6523r) obj;
                if (i10 >= iM28672y) {
                    c6523rM28542r = c6523rM28542r.mo27668e().m28537H(true).build();
                }
                arrayList.add(c6523rM28542r);
                i10 = i11;
            }
            listM28668B = arrayList;
        }
        Intrinsics.checkNotNullExpressionValue(listM28668B, "run(...)");
        this.f26851a = listM28668B;
    }

    /* JADX INFO: renamed from: a */
    public final C6523r m29668a(int i10) {
        return (C6523r) this.f26851a.get(i10);
    }
}
