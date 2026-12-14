package androidx.collection;

import java.util.Arrays;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p515q.AbstractC8655a;

/* JADX INFO: renamed from: androidx.collection.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3504r implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f13041a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ int[] f13042b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f13043c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f13044d;

    public C3504r() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void m14201a(int i10, Object obj) {
        int i11 = this.f13044d;
        if (i11 != 0 && i10 <= this.f13042b[i11 - 1]) {
            m14209k(i10, obj);
            return;
        }
        if (this.f13041a && i11 >= this.f13042b.length) {
            AbstractC3505s.m14217e(this);
        }
        int i12 = this.f13044d;
        if (i12 >= this.f13042b.length) {
            int iM37222e = AbstractC8655a.m37222e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f13042b, iM37222e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f13042b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f13043c, iM37222e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f13043c = objArrCopyOf;
        }
        this.f13042b[i12] = i10;
        this.f13043c[i12] = obj;
        this.f13044d = i12 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m14202b() {
        int i10 = this.f13044d;
        Object[] objArr = this.f13043c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f13044d = 0;
        this.f13041a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C3504r clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m34620e(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C3504r c3504r = (C3504r) objClone;
        c3504r.f13042b = (int[]) this.f13042b.clone();
        c3504r.f13043c = (Object[]) this.f13043c.clone();
        return c3504r;
    }

    /* JADX INFO: renamed from: d */
    public boolean m14204d(int i10) {
        return m14206f(i10) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public Object m14205e(int i10) {
        return AbstractC3505s.m14215c(this, i10);
    }

    /* JADX INFO: renamed from: f */
    public int m14206f(int i10) {
        if (this.f13041a) {
            AbstractC3505s.m14217e(this);
        }
        return AbstractC8655a.m37218a(this.f13042b, this.f13044d, i10);
    }

    /* JADX INFO: renamed from: h */
    public int m14207h(Object obj) {
        if (this.f13041a) {
            AbstractC3505s.m14217e(this);
        }
        int i10 = this.f13044d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f13043c[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public int m14208j(int i10) {
        if (this.f13041a) {
            AbstractC3505s.m14217e(this);
        }
        return this.f13042b[i10];
    }

    /* JADX INFO: renamed from: k */
    public void m14209k(int i10, Object obj) {
        int iM37218a = AbstractC8655a.m37218a(this.f13042b, this.f13044d, i10);
        if (iM37218a >= 0) {
            this.f13043c[iM37218a] = obj;
            return;
        }
        int i11 = ~iM37218a;
        if (i11 < this.f13044d && this.f13043c[i11] == AbstractC3505s.f13045a) {
            this.f13042b[i11] = i10;
            this.f13043c[i11] = obj;
            return;
        }
        if (this.f13041a && this.f13044d >= this.f13042b.length) {
            AbstractC3505s.m14217e(this);
            i11 = ~AbstractC8655a.m37218a(this.f13042b, this.f13044d, i10);
        }
        int i12 = this.f13044d;
        if (i12 >= this.f13042b.length) {
            int iM37222e = AbstractC8655a.m37222e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f13042b, iM37222e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f13042b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f13043c, iM37222e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f13043c = objArrCopyOf;
        }
        int i13 = this.f13044d;
        if (i13 - i11 != 0) {
            int[] iArr = this.f13042b;
            int i14 = i11 + 1;
            AbstractC7967j.m34410f(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f13043c;
            AbstractC7967j.m34412h(objArr, objArr, i14, i11, this.f13044d);
        }
        this.f13042b[i11] = i10;
        this.f13043c[i11] = obj;
        this.f13044d++;
    }

    /* JADX INFO: renamed from: l */
    public void m14210l(int i10) {
        AbstractC3505s.m14216d(this, i10);
    }

    /* JADX INFO: renamed from: m */
    public int m14211m() {
        if (this.f13041a) {
            AbstractC3505s.m14217e(this);
        }
        return this.f13044d;
    }

    /* JADX INFO: renamed from: n */
    public Object m14212n(int i10) {
        if (this.f13041a) {
            AbstractC3505s.m14217e(this);
        }
        return this.f13043c[i10];
    }

    public String toString() {
        if (m14211m() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f13044d * 28);
        sb2.append('{');
        int i10 = this.f13044d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m14208j(i11));
            sb2.append('=');
            Object objM14212n = m14212n(i11);
            if (objM14212n != this) {
                sb2.append(objM14212n);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public C3504r(int i10) {
        if (i10 == 0) {
            this.f13042b = AbstractC8655a.f32508a;
            this.f13043c = AbstractC8655a.f32510c;
        } else {
            int iM37222e = AbstractC8655a.m37222e(i10);
            this.f13042b = new int[iM37222e];
            this.f13043c = new Object[iM37222e];
        }
    }

    public /* synthetic */ C3504r(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
