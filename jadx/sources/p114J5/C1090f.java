package p114J5;

import java.util.Iterator;
import java.util.LinkedList;
import p126K5.C1223a;

/* JADX INFO: renamed from: J5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1090f {

    /* JADX INFO: renamed from: e */
    static final C1090f f3500e = new C1090f(AbstractC1091g.f3505b, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    private final int f3501a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1091g f3502b;

    /* JADX INFO: renamed from: c */
    private final int f3503c;

    /* JADX INFO: renamed from: d */
    private final int f3504d;

    private C1090f(AbstractC1091g abstractC1091g, int i10, int i11, int i12) {
        this.f3502b = abstractC1091g;
        this.f3501a = i10;
        this.f3503c = i11;
        this.f3504d = i12;
    }

    /* JADX INFO: renamed from: a */
    C1090f m4143a(int i10) {
        int i11;
        AbstractC1091g abstractC1091gM4152a = this.f3502b;
        int i12 = this.f3501a;
        int i13 = this.f3504d;
        if (i12 == 4 || i12 == 2) {
            int i14 = C1088d.f3493c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            abstractC1091gM4152a = abstractC1091gM4152a.m4152a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f3503c;
        if (i17 == 0 || i17 == 31) {
            i11 = 18;
        } else {
            i11 = i17 == 62 ? 9 : 8;
        }
        C1090f c1090f = new C1090f(abstractC1091gM4152a, i12, i17 + 1, i13 + i11);
        return c1090f.f3503c == 2078 ? c1090f.m4144b(i10 + 1) : c1090f;
    }

    /* JADX INFO: renamed from: b */
    C1090f m4144b(int i10) {
        int i11 = this.f3503c;
        return i11 == 0 ? this : new C1090f(this.f3502b.m4153b(i10 - i11, i11), this.f3501a, 0, this.f3504d);
    }

    /* JADX INFO: renamed from: c */
    int m4145c() {
        return this.f3503c;
    }

    /* JADX INFO: renamed from: d */
    int m4146d() {
        return this.f3504d;
    }

    /* JADX INFO: renamed from: e */
    int m4147e() {
        return this.f3501a;
    }

    /* JADX INFO: renamed from: f */
    boolean m4148f(C1090f c1090f) {
        int i10;
        int i11 = this.f3504d + (C1088d.f3493c[this.f3501a][c1090f.f3501a] >> 16);
        int i12 = c1090f.f3503c;
        if (i12 > 0 && ((i10 = this.f3503c) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= c1090f.f3504d;
    }

    /* JADX INFO: renamed from: g */
    C1090f m4149g(int i10, int i11) {
        int i12 = this.f3504d;
        AbstractC1091g abstractC1091gM4152a = this.f3502b;
        int i13 = this.f3501a;
        if (i10 != i13) {
            int i14 = C1088d.f3493c[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            abstractC1091gM4152a = abstractC1091gM4152a.m4152a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new C1090f(abstractC1091gM4152a.m4152a(i11, i17), i10, 0, i12 + i17);
    }

    /* JADX INFO: renamed from: h */
    C1090f m4150h(int i10, int i11) {
        AbstractC1091g abstractC1091g = this.f3502b;
        int i12 = this.f3501a;
        int i13 = i12 == 2 ? 4 : 5;
        return new C1090f(abstractC1091g.m4152a(C1088d.f3495e[i12][i10], i13).m4152a(i11, 5), this.f3501a, 0, this.f3504d + i13 + 5);
    }

    /* JADX INFO: renamed from: i */
    C1223a m4151i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (AbstractC1091g abstractC1091gM4154d = m4144b(bArr.length).f3502b; abstractC1091gM4154d != null; abstractC1091gM4154d = abstractC1091gM4154d.m4154d()) {
            linkedList.addFirst(abstractC1091gM4154d);
        }
        C1223a c1223a = new C1223a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((AbstractC1091g) it.next()).mo4126c(c1223a, bArr);
        }
        return c1223a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", C1088d.f3492b[this.f3501a], Integer.valueOf(this.f3504d), Integer.valueOf(this.f3503c));
    }
}
