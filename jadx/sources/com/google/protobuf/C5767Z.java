package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5767Z {

    /* JADX INFO: renamed from: f */
    private static final C5767Z f22247f = new C5767Z(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    private int f22248a;

    /* JADX INFO: renamed from: b */
    private int[] f22249b;

    /* JADX INFO: renamed from: c */
    private Object[] f22250c;

    /* JADX INFO: renamed from: d */
    private int f22251d;

    /* JADX INFO: renamed from: e */
    private boolean f22252e;

    private C5767Z() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: b */
    private void m24650b(int i10) {
        int[] iArr = this.f22249b;
        if (i10 > iArr.length) {
            int i11 = this.f22248a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f22249b = Arrays.copyOf(iArr, i10);
            this.f22250c = Arrays.copyOf(this.f22250c, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C5767Z m24651c() {
        return f22247f;
    }

    /* JADX INFO: renamed from: d */
    private static int m24652d(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    private static int m24653e(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: h */
    static C5767Z m24654h(C5767Z c5767z, C5767Z c5767z2) {
        int i10 = c5767z.f22248a + c5767z2.f22248a;
        int[] iArrCopyOf = Arrays.copyOf(c5767z.f22249b, i10);
        System.arraycopy(c5767z2.f22249b, 0, iArrCopyOf, c5767z.f22248a, c5767z2.f22248a);
        Object[] objArrCopyOf = Arrays.copyOf(c5767z.f22250c, i10);
        System.arraycopy(c5767z2.f22250c, 0, objArrCopyOf, c5767z.f22248a, c5767z2.f22248a);
        return new C5767Z(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: i */
    static C5767Z m24655i() {
        return new C5767Z();
    }

    /* JADX INFO: renamed from: j */
    private static boolean m24656j(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m24657m(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    void m24658a() {
        if (!this.f22252e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C5767Z)) {
            return false;
        }
        C5767Z c5767z = (C5767Z) obj;
        int i10 = this.f22248a;
        return i10 == c5767z.f22248a && m24657m(this.f22249b, c5767z.f22249b, i10) && m24656j(this.f22250c, c5767z.f22250c, this.f22248a);
    }

    /* JADX INFO: renamed from: f */
    public void m24659f() {
        if (this.f22252e) {
            this.f22252e = false;
        }
    }

    /* JADX INFO: renamed from: g */
    C5767Z m24660g(C5767Z c5767z) {
        if (c5767z.equals(m24651c())) {
            return this;
        }
        m24658a();
        int i10 = this.f22248a + c5767z.f22248a;
        m24650b(i10);
        System.arraycopy(c5767z.f22249b, 0, this.f22249b, this.f22248a, c5767z.f22248a);
        System.arraycopy(c5767z.f22250c, 0, this.f22250c, this.f22248a, c5767z.f22248a);
        this.f22248a = i10;
        return this;
    }

    public int hashCode() {
        int i10 = this.f22248a;
        return ((((527 + i10) * 31) + m24652d(this.f22249b, i10)) * 31) + m24653e(this.f22250c, this.f22248a);
    }

    /* JADX INFO: renamed from: k */
    final void m24661k(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f22248a; i11++) {
            AbstractC5748F.m24499d(sb2, i10, String.valueOf(AbstractC5777e0.m24820a(this.f22249b[i11])), this.f22250c[i11]);
        }
    }

    /* JADX INFO: renamed from: l */
    void m24662l(int i10, Object obj) {
        m24658a();
        m24650b(this.f22248a + 1);
        int[] iArr = this.f22249b;
        int i11 = this.f22248a;
        iArr[i11] = i10;
        this.f22250c[i11] = obj;
        this.f22248a = i11 + 1;
    }

    private C5767Z(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f22251d = -1;
        this.f22248a = i10;
        this.f22249b = iArr;
        this.f22250c = objArr;
        this.f22252e = z10;
    }
}
