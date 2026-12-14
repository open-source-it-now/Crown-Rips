package p301Z0;

import java.util.Arrays;
import java.util.List;
import p253V0.AbstractC2617a;
import p253V0.C2621e;
import p314a1.C3182d;
import p391g1.C6643a;

/* JADX INFO: renamed from: Z0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3103c extends AbstractC3116p {
    public C3103c(List list) {
        super(m12127b(list));
    }

    /* JADX INFO: renamed from: a */
    private static C6643a m12126a(C6643a c6643a) {
        C3182d c3182d = (C3182d) c6643a.f25906b;
        C3182d c3182d2 = (C3182d) c6643a.f25907c;
        if (c3182d == null || c3182d2 == null || c3182d.m12358e().length == c3182d2.m12358e().length) {
            return c6643a;
        }
        float[] fArrM12128c = m12128c(c3182d.m12358e(), c3182d2.m12358e());
        return c6643a.m29046b(c3182d.m12356b(fArrM12128c), c3182d2.m12356b(fArrM12128c));
    }

    /* JADX INFO: renamed from: b */
    private static List m12127b(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, m12126a((C6643a) list.get(i10)));
        }
        return list;
    }

    /* JADX INFO: renamed from: c */
    static float[] m12128c(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // p301Z0.AbstractC3116p, p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ boolean mo12122k() {
        return super.mo12122k();
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: l */
    public AbstractC2617a mo12123l() {
        return new C2621e(this.f11136a);
    }

    @Override // p301Z0.AbstractC3116p, p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ List mo12124m() {
        return super.mo12124m();
    }

    @Override // p301Z0.AbstractC3116p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
