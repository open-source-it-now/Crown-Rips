package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.text.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8111b implements Sequence {

    /* JADX INFO: renamed from: a */
    private final CharSequence f30878a;

    /* JADX INFO: renamed from: b */
    private final int f30879b;

    /* JADX INFO: renamed from: c */
    private final int f30880c;

    /* JADX INFO: renamed from: d */
    private final Function2 f30881d;

    /* JADX INFO: renamed from: kotlin.text.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private int f30882a = -1;

        /* JADX INFO: renamed from: b */
        private int f30883b;

        /* JADX INFO: renamed from: c */
        private int f30884c;

        /* JADX INFO: renamed from: d */
        private IntRange f30885d;

        /* JADX INFO: renamed from: e */
        private int f30886e;

        a() {
            int iK = AbstractC8056f.m34716k(C8111b.this.f30879b, 0, C8111b.this.f30878a.length());
            this.f30883b = iK;
            this.f30884c = iK;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        /* JADX INFO: renamed from: d */
        private final void m34922d() {
            Pair pair;
            if (this.f30884c < 0) {
                this.f30882a = 0;
                this.f30885d = null;
                return;
            }
            if (C8111b.this.f30880c > 0) {
                int i10 = this.f30886e + 1;
                this.f30886e = i10;
                if (i10 >= C8111b.this.f30880c) {
                    this.f30885d = new IntRange(this.f30883b, StringsKt__StringsKt.m34878X(C8111b.this.f30878a));
                    this.f30884c = -1;
                } else if (this.f30884c > C8111b.this.f30878a.length() && (pair = (Pair) C8111b.this.f30881d.invoke(C8111b.this.f30878a, Integer.valueOf(this.f30884c))) != null) {
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    this.f30885d = AbstractC8056f.m34721p(this.f30883b, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f30883b = i11;
                    this.f30884c = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f30885d = new IntRange(this.f30883b, StringsKt__StringsKt.m34878X(C8111b.this.f30878a));
                    this.f30884c = -1;
                }
            } else if (this.f30884c > C8111b.this.f30878a.length()) {
                this.f30885d = new IntRange(this.f30883b, StringsKt__StringsKt.m34878X(C8111b.this.f30878a));
                this.f30884c = -1;
            } else {
                int iIntValue3 = ((Number) pair.getFirst()).intValue();
                int iIntValue4 = ((Number) pair.getSecond()).intValue();
                this.f30885d = AbstractC8056f.m34721p(this.f30883b, iIntValue3);
                int i12 = iIntValue3 + iIntValue4;
                this.f30883b = i12;
                this.f30884c = i12 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f30882a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public IntRange next() {
            if (this.f30882a == -1) {
                m34922d();
            }
            if (this.f30882a == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.f30885d;
            Intrinsics.m34620e(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f30885d = null;
            this.f30882a = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f30882a == -1) {
                m34922d();
            }
            return this.f30882a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8111b(CharSequence input, int i10, int i11, Function2 getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f30878a = input;
        this.f30879b = i10;
        this.f30880c = i11;
        this.f30881d = getNextMatch;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
