package kotlin.ranges;

import kotlin.collections.AbstractC7941I;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p033C8.C0333b;
import p536r8.AbstractC8891c;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.ranges.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8053c implements Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: d */
    public static final a f30768d = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f30769a;

    /* JADX INFO: renamed from: b */
    private final int f30770b;

    /* JADX INFO: renamed from: c */
    private final int f30771c;

    /* JADX INFO: renamed from: kotlin.ranges.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8053c m34698a(int i10, int i11, int i12) {
            return new C8053c(i10, i11, i12);
        }

        private a() {
        }
    }

    public C8053c(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f30769a = i10;
        this.f30770b = AbstractC8891c.m38021c(i10, i11, i12);
        this.f30771c = i12;
    }

    /* JADX INFO: renamed from: a */
    public final int m34694a() {
        return this.f30769a;
    }

    /* JADX INFO: renamed from: d */
    public final int m34695d() {
        return this.f30770b;
    }

    /* JADX INFO: renamed from: e */
    public final int m34696e() {
        return this.f30771c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8053c)) {
            return false;
        }
        if (isEmpty() && ((C8053c) obj).isEmpty()) {
            return true;
        }
        C8053c c8053c = (C8053c) obj;
        return this.f30769a == c8053c.f30769a && this.f30770b == c8053c.f30770b && this.f30771c == c8053c.f30771c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC7941I iterator() {
        return new C0333b(this.f30769a, this.f30770b, this.f30771c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f30769a * 31) + this.f30770b) * 31) + this.f30771c;
    }

    public boolean isEmpty() {
        if (this.f30771c > 0) {
            return this.f30769a > this.f30770b;
        }
        return this.f30769a < this.f30770b;
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f30771c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f30769a);
            sb2.append("..");
            sb2.append(this.f30770b);
            sb2.append(" step ");
            i10 = this.f30771c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f30769a);
            sb2.append(" downTo ");
            sb2.append(this.f30770b);
            sb2.append(" step ");
            i10 = -this.f30771c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
