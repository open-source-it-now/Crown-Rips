package p564u;

import java.util.ArrayList;
import java.util.Arrays;
import p576v.AbstractC9187i;
import p576v.C9193o;

/* JADX INFO: renamed from: u.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9083j extends C9078e implements InterfaceC9082i {

    /* JADX INFO: renamed from: J0 */
    public C9078e[] f34177J0 = new C9078e[4];

    /* JADX INFO: renamed from: K0 */
    public int f34178K0 = 0;

    @Override // p564u.InterfaceC9082i
    /* JADX INFO: renamed from: a */
    public void mo39077a(C9078e c9078e) {
        if (c9078e == this || c9078e == null) {
            return;
        }
        int i10 = this.f34178K0 + 1;
        C9078e[] c9078eArr = this.f34177J0;
        if (i10 > c9078eArr.length) {
            this.f34177J0 = (C9078e[]) Arrays.copyOf(c9078eArr, c9078eArr.length * 2);
        }
        C9078e[] c9078eArr2 = this.f34177J0;
        int i11 = this.f34178K0;
        c9078eArr2[i11] = c9078e;
        this.f34178K0 = i11 + 1;
    }

    @Override // p564u.InterfaceC9082i
    /* JADX INFO: renamed from: b */
    public void mo39078b() {
        this.f34178K0 = 0;
        Arrays.fill(this.f34177J0, (Object) null);
    }

    /* JADX INFO: renamed from: l1 */
    public void m39080l1(ArrayList arrayList, int i10, C9193o c9193o) {
        for (int i11 = 0; i11 < this.f34178K0; i11++) {
            c9193o.m39472a(this.f34177J0[i11]);
        }
        for (int i12 = 0; i12 < this.f34178K0; i12++) {
            AbstractC9187i.m39457a(this.f34177J0[i12], i10, arrayList, c9193o);
        }
    }

    /* JADX INFO: renamed from: m1 */
    public int m39081m1(int i10) {
        int i11;
        int i12;
        for (int i13 = 0; i13 < this.f34178K0; i13++) {
            C9078e c9078e = this.f34177J0[i13];
            if (i10 == 0 && (i12 = c9078e.f34016G0) != -1) {
                return i12;
            }
            if (i10 == 1 && (i11 = c9078e.f34018H0) != -1) {
                return i11;
            }
        }
        return -1;
    }

    @Override // p564u.InterfaceC9082i
    /* JADX INFO: renamed from: c */
    public void mo39079c(C9079f c9079f) {
    }
}
