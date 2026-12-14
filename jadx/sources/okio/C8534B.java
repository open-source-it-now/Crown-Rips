package okio;

import java.util.Arrays;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8534B {

    /* JADX INFO: renamed from: h */
    public static final a f32250h = new a(null);

    /* JADX INFO: renamed from: a */
    public final byte[] f32251a;

    /* JADX INFO: renamed from: b */
    public int f32252b;

    /* JADX INFO: renamed from: c */
    public int f32253c;

    /* JADX INFO: renamed from: d */
    public boolean f32254d;

    /* JADX INFO: renamed from: e */
    public boolean f32255e;

    /* JADX INFO: renamed from: f */
    public C8534B f32256f;

    /* JADX INFO: renamed from: g */
    public C8534B f32257g;

    /* JADX INFO: renamed from: okio.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8534B() {
        this.f32251a = new byte[8192];
        this.f32255e = true;
        this.f32254d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m36883a() {
        int i10;
        C8534B c8534b = this.f32257g;
        if (c8534b == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.m34619d(c8534b);
        if (c8534b.f32255e) {
            int i11 = this.f32253c - this.f32252b;
            C8534B c8534b2 = this.f32257g;
            Intrinsics.m34619d(c8534b2);
            int i12 = 8192 - c8534b2.f32253c;
            C8534B c8534b3 = this.f32257g;
            Intrinsics.m34619d(c8534b3);
            if (c8534b3.f32254d) {
                i10 = 0;
            } else {
                C8534B c8534b4 = this.f32257g;
                Intrinsics.m34619d(c8534b4);
                i10 = c8534b4.f32252b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            C8534B c8534b5 = this.f32257g;
            Intrinsics.m34619d(c8534b5);
            m36889g(c8534b5, i11);
            m36884b();
            C8535C.m36891b(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C8534B m36884b() {
        C8534B c8534b = this.f32256f;
        if (c8534b == this) {
            c8534b = null;
        }
        C8534B c8534b2 = this.f32257g;
        Intrinsics.m34619d(c8534b2);
        c8534b2.f32256f = this.f32256f;
        C8534B c8534b3 = this.f32256f;
        Intrinsics.m34619d(c8534b3);
        c8534b3.f32257g = this.f32257g;
        this.f32256f = null;
        this.f32257g = null;
        return c8534b;
    }

    /* JADX INFO: renamed from: c */
    public final C8534B m36885c(C8534B segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f32257g = this;
        segment.f32256f = this.f32256f;
        C8534B c8534b = this.f32256f;
        Intrinsics.m34619d(c8534b);
        c8534b.f32257g = segment;
        this.f32256f = segment;
        return segment;
    }

    /* JADX INFO: renamed from: d */
    public final C8534B m36886d() {
        this.f32254d = true;
        return new C8534B(this.f32251a, this.f32252b, this.f32253c, true, false);
    }

    /* JADX INFO: renamed from: e */
    public final C8534B m36887e(int i10) {
        C8534B c8534bM36892c;
        if (i10 <= 0 || i10 > this.f32253c - this.f32252b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            c8534bM36892c = m36886d();
        } else {
            c8534bM36892c = C8535C.m36892c();
            byte[] bArr = this.f32251a;
            byte[] bArr2 = c8534bM36892c.f32251a;
            int i11 = this.f32252b;
            AbstractC7967j.m34413i(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        c8534bM36892c.f32253c = c8534bM36892c.f32252b + i10;
        this.f32252b += i10;
        C8534B c8534b = this.f32257g;
        Intrinsics.m34619d(c8534b);
        c8534b.m36885c(c8534bM36892c);
        return c8534bM36892c;
    }

    /* JADX INFO: renamed from: f */
    public final C8534B m36888f() {
        byte[] bArr = this.f32251a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new C8534B(bArrCopyOf, this.f32252b, this.f32253c, false, true);
    }

    /* JADX INFO: renamed from: g */
    public final void m36889g(C8534B sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.f32255e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f32253c;
        if (i11 + i10 > 8192) {
            if (sink.f32254d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f32252b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f32251a;
            AbstractC7967j.m34413i(bArr, bArr, 0, i12, i11, 2, null);
            sink.f32253c -= sink.f32252b;
            sink.f32252b = 0;
        }
        byte[] bArr2 = this.f32251a;
        byte[] bArr3 = sink.f32251a;
        int i13 = sink.f32253c;
        int i14 = this.f32252b;
        AbstractC7967j.m34409e(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f32253c += i10;
        this.f32252b += i10;
    }

    public C8534B(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f32251a = data;
        this.f32252b = i10;
        this.f32253c = i11;
        this.f32254d = z10;
        this.f32255e = z11;
    }
}
