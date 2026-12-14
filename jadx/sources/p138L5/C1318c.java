package p138L5;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: L5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1318c {

    /* JADX INFO: renamed from: a */
    private final C1316a f4358a;

    /* JADX INFO: renamed from: b */
    private final List f4359b;

    public C1318c(C1316a c1316a) {
        this.f4358a = c1316a;
        ArrayList arrayList = new ArrayList();
        this.f4359b = arrayList;
        arrayList.add(new C1317b(c1316a, new int[]{1}));
    }

    /* JADX INFO: renamed from: a */
    private C1317b m4938a(int i10) {
        if (i10 >= this.f4359b.size()) {
            List list = this.f4359b;
            C1317b c1317bM4936g = (C1317b) list.get(list.size() - 1);
            for (int size = this.f4359b.size(); size <= i10; size++) {
                C1316a c1316a = this.f4358a;
                c1317bM4936g = c1317bM4936g.m4936g(new C1317b(c1316a, new int[]{1, c1316a.m4924c((size - 1) + c1316a.m4925d())}));
                this.f4359b.add(c1317bM4936g);
            }
        }
        return (C1317b) this.f4359b.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m4939b(int[] iArr, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i10;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        C1317b c1317bM4938a = m4938a(i10);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM4933d = new C1317b(this.f4358a, iArr2).m4937h(i10, 1).m4931b(c1317bM4938a)[1].m4933d();
        int length2 = i10 - iArrM4933d.length;
        for (int i11 = 0; i11 < length2; i11++) {
            iArr[length + i11] = 0;
        }
        System.arraycopy(iArrM4933d, 0, iArr, length + length2, iArrM4933d.length);
    }
}
