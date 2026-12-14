package p351d1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p289Y0.C2900a;
import p314a1.C3193o;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6412j;

/* JADX INFO: renamed from: d1.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5973H implements InterfaceC5979N {

    /* JADX INFO: renamed from: a */
    public static final C5973H f22771a = new C5973H();

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22772b = AbstractC6100c.a.m25877a("c", "v", "i", "o");

    private C5973H() {
    }

    @Override // p351d1.InterfaceC5979N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3193o mo25432a(AbstractC6100c abstractC6100c, float f10) {
        if (abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY) {
            abstractC6100c.mo25875z();
        }
        abstractC6100c.mo25873u();
        List listM25499f = null;
        List listM25499f2 = null;
        List listM25499f3 = null;
        boolean zMo25866g = false;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22772b);
            if (iMo25869o == 0) {
                zMo25866g = abstractC6100c.mo25866g();
            } else if (iMo25869o == 1) {
                listM25499f = AbstractC5998s.m25499f(abstractC6100c, f10);
            } else if (iMo25869o == 2) {
                listM25499f2 = AbstractC5998s.m25499f(abstractC6100c, f10);
            } else if (iMo25869o != 3) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                listM25499f3 = AbstractC5998s.m25499f(abstractC6100c, f10);
            }
        }
        abstractC6100c.mo25871q();
        if (abstractC6100c.mo25867i() == AbstractC6100c.b.END_ARRAY) {
            abstractC6100c.mo25874w();
        }
        if (listM25499f == null || listM25499f2 == null || listM25499f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM25499f.isEmpty()) {
            return new C3193o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM25499f.size();
        PointF pointF = (PointF) listM25499f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) listM25499f.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new C2900a(AbstractC6412j.m27336a((PointF) listM25499f.get(i11), (PointF) listM25499f3.get(i11)), AbstractC6412j.m27336a(pointF2, (PointF) listM25499f2.get(i10)), pointF2));
        }
        if (zMo25866g) {
            PointF pointF3 = (PointF) listM25499f.get(0);
            int i12 = size - 1;
            arrayList.add(new C2900a(AbstractC6412j.m27336a((PointF) listM25499f.get(i12), (PointF) listM25499f3.get(i12)), AbstractC6412j.m27336a(pointF3, (PointF) listM25499f2.get(0)), pointF3));
        }
        return new C3193o(pointF, zMo25866g, arrayList);
    }
}
