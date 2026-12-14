package p462l8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8200e implements Comparable {

    /* JADX INFO: renamed from: e */
    public static final a f31123e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final C8200e f31124f = C8201f.m35227a();

    /* JADX INFO: renamed from: a */
    private final int f31125a;

    /* JADX INFO: renamed from: b */
    private final int f31126b;

    /* JADX INFO: renamed from: c */
    private final int f31127c;

    /* JADX INFO: renamed from: d */
    private final int f31128d;

    /* JADX INFO: renamed from: l8.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8200e(int i10, int i11, int i12) {
        this.f31125a = i10;
        this.f31126b = i11;
        this.f31127c = i12;
        this.f31128d = m35225b(i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    private final int m35225b(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8200e other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f31128d - other.f31128d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C8200e c8200e = obj instanceof C8200e ? (C8200e) obj : null;
        return c8200e != null && this.f31128d == c8200e.f31128d;
    }

    public int hashCode() {
        return this.f31128d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f31125a);
        sb2.append('.');
        sb2.append(this.f31126b);
        sb2.append('.');
        sb2.append(this.f31127c);
        return sb2.toString();
    }

    public C8200e(int i10, int i11) {
        this(i10, i11, 0);
    }
}
