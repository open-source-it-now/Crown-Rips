package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8089g implements Sequence {

    /* JADX INFO: renamed from: a */
    private final Function0 f30832a;

    /* JADX INFO: renamed from: b */
    private final Function1 f30833b;

    /* JADX INFO: renamed from: kotlin.sequences.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private Object f30834a;

        /* JADX INFO: renamed from: b */
        private int f30835b = -2;

        a() {
        }

        /* JADX INFO: renamed from: d */
        private final void m34761d() {
            Object objInvoke;
            if (this.f30835b == -2) {
                objInvoke = C8089g.this.f30832a.invoke();
            } else {
                Function1 function1 = C8089g.this.f30833b;
                Object obj = this.f30834a;
                Intrinsics.m34619d(obj);
                objInvoke = function1.invoke(obj);
            }
            this.f30834a = objInvoke;
            this.f30835b = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f30835b < 0) {
                m34761d();
            }
            return this.f30835b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f30835b < 0) {
                m34761d();
            }
            if (this.f30835b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f30834a;
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f30835b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8089g(Function0 getInitialValue, Function1 getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.f30832a = getInitialValue;
        this.f30833b = getNextValue;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
