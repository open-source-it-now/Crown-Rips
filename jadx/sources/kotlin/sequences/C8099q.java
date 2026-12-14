package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.sequences.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8099q extends C8094l {

    /* JADX INFO: renamed from: kotlin.sequences.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Sequence {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Iterator f30844a;

        public a(Iterator it) {
            this.f30844a = it;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return this.f30844a;
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Sequence {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f30845a;

        public b(Object obj) {
            this.f30845a = obj;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return new c(this.f30845a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.q$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private boolean f30846a = true;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f30847b;

        c(Object obj) {
            this.f30847b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f30846a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f30846a) {
                throw new NoSuchElementException();
            }
            this.f30846a = false;
            return this.f30847b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: g */
    public static Sequence m34774g(Iterator it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        return m34775h(new a(it));
    }

    /* JADX INFO: renamed from: h */
    public static Sequence m34775h(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        return sequence instanceof C8083a ? sequence : new C8083a(sequence);
    }

    /* JADX INFO: renamed from: i */
    public static Sequence m34776i() {
        return C8086d.f30817a;
    }

    /* JADX INFO: renamed from: j */
    public static final Sequence m34777j(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        return m34778k(sequence, new Function1() { // from class: kotlin.sequences.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8099q.m34779l((Sequence) obj);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private static final Sequence m34778k(Sequence sequence, Function1 function1) {
        return sequence instanceof C8104v ? ((C8104v) sequence).m34819d(function1) : new C8088f(sequence, new Function1() { // from class: kotlin.sequences.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8099q.m34780m(obj);
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Iterator m34779l(Sequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.iterator();
    }

    /* JADX INFO: renamed from: n */
    public static Sequence m34781n(final Object obj, Function1 nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return obj == null ? C8086d.f30817a : new C8089g(new Function0() { // from class: kotlin.sequences.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8099q.m34784q(obj);
            }
        }, nextFunction);
    }

    /* JADX INFO: renamed from: o */
    public static Sequence m34782o(final Function0 nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return m34775h(new C8089g(nextFunction, new Function1() { // from class: kotlin.sequences.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8099q.m34783p(nextFunction, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Object m34783p(Function0 function0, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return function0.invoke();
    }

    /* JADX INFO: renamed from: r */
    public static final Sequence m34785r(Object obj) {
        return new b(obj);
    }

    /* JADX INFO: renamed from: s */
    public static Sequence m34786s(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return AbstractC7967j.m34512z(elements);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Object m34780m(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Object m34784q(Object obj) {
        return obj;
    }
}
