package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.text.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8115f implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: f */
    private static final a f30918f = new a(null);

    /* JADX INFO: renamed from: a */
    private final CharSequence f30919a;

    /* JADX INFO: renamed from: b */
    private int f30920b;

    /* JADX INFO: renamed from: c */
    private int f30921c;

    /* JADX INFO: renamed from: d */
    private int f30922d;

    /* JADX INFO: renamed from: e */
    private int f30923e;

    /* JADX INFO: renamed from: kotlin.text.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8115f(CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f30919a = string;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f30920b = 0;
        int i10 = this.f30922d;
        int i11 = this.f30921c;
        this.f30921c = this.f30923e + i10;
        return this.f30919a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f30920b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f30923e < 0) {
            this.f30920b = 2;
            return false;
        }
        int length = this.f30919a.length();
        int length2 = this.f30919a.length();
        for (int i13 = this.f30921c; i13 < length2; i13++) {
            char cCharAt = this.f30919a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f30919a.length() && this.f30919a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f30920b = 1;
                this.f30923e = i10;
                this.f30922d = length;
                return true;
            }
        }
        i10 = -1;
        this.f30920b = 1;
        this.f30923e = i10;
        this.f30922d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
