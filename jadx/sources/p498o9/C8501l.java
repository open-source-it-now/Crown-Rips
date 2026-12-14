package p498o9;

import java.util.Comparator;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;

/* JADX INFO: renamed from: o9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8501l implements Comparator {

    /* JADX INFO: renamed from: a */
    public static final C8501l f32202a = new C8501l();

    private C8501l() {
    }

    /* JADX INFO: renamed from: b */
    private static Integer m36764b(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        int iM36765c = m36765c(interfaceC1409m2) - m36765c(interfaceC1409m);
        if (iM36765c != 0) {
            return Integer.valueOf(iM36765c);
        }
        if (AbstractC8498i.m36715B(interfaceC1409m) && AbstractC8498i.m36715B(interfaceC1409m2)) {
            return 0;
        }
        int iCompareTo = interfaceC1409m.getName().compareTo(interfaceC1409m2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static int m36765c(InterfaceC1409m interfaceC1409m) {
        if (AbstractC8498i.m36715B(interfaceC1409m)) {
            return 8;
        }
        if (interfaceC1409m instanceof InterfaceC1407l) {
            return 7;
        }
        if (interfaceC1409m instanceof InterfaceC1384Z) {
            return ((InterfaceC1384Z) interfaceC1409m).mo2279h0() == null ? 6 : 5;
        }
        if (interfaceC1409m instanceof InterfaceC1434z) {
            return ((InterfaceC1434z) interfaceC1409m).mo2279h0() == null ? 4 : 3;
        }
        if (interfaceC1409m instanceof InterfaceC1393e) {
            return 2;
        }
        return interfaceC1409m instanceof InterfaceC1408l0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        Integer numM36764b = m36764b(interfaceC1409m, interfaceC1409m2);
        if (numM36764b != null) {
            return numM36764b.intValue();
        }
        return 0;
    }
}
