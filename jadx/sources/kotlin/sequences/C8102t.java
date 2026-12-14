package kotlin.sequences;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p623y8.InterfaceC9409a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.sequences.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8102t extends C8100r {

    /* JADX INFO: renamed from: kotlin.sequences.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterable, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Sequence f30848a;

        public a(Sequence sequence) {
            this.f30848a = sequence;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f30848a.iterator();
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final /* synthetic */ class b extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final b f30849a = new b();

        b() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke(Iterable p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return p10.iterator();
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final /* synthetic */ class c extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final c f30850a = new c();

        c() {
            super(1, Sequence.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke(Sequence p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return p10.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final boolean m34787A(Object obj) {
        return obj == null;
    }

    /* JADX INFO: renamed from: B */
    public static Object m34788B(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static Sequence m34789C(Sequence sequence, Function1 transform) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new C8088f(sequence, transform, c.f30850a);
    }

    /* JADX INFO: renamed from: D */
    public static Sequence m34790D(Sequence sequence, Function1 transform) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new C8088f(sequence, transform, b.f30849a);
    }

    /* JADX INFO: renamed from: E */
    public static final Appendable m34791E(Sequence sequence, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : sequence) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            StringsKt.m34992a(buffer, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: F */
    public static final String m34792F(Sequence sequence, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        return ((StringBuilder) m34791E(sequence, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ String m34793G(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return m34792F(sequence, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    /* JADX INFO: renamed from: H */
    public static Object m34794H(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: I */
    public static Sequence m34795I(Sequence sequence, Function1 transform) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new C8104v(sequence, transform);
    }

    /* JADX INFO: renamed from: J */
    public static Sequence m34796J(Sequence sequence, Function1 transform) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return m34811z(new C8104v(sequence, transform));
    }

    /* JADX INFO: renamed from: K */
    public static Sequence m34797K(Sequence sequence, Iterable elements) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return C8099q.m34777j(C8099q.m34786s(sequence, CollectionsKt.m34269X(elements)));
    }

    /* JADX INFO: renamed from: L */
    public static Sequence m34798L(Sequence sequence, Object obj) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        return C8099q.m34777j(C8099q.m34786s(sequence, C8099q.m34785r(obj)));
    }

    /* JADX INFO: renamed from: M */
    public static Sequence m34799M(Sequence sequence, Sequence elements) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return C8099q.m34777j(C8099q.m34786s(sequence, elements));
    }

    /* JADX INFO: renamed from: N */
    public static long m34800N(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: O */
    public static Sequence m34801O(Sequence sequence, Function1 predicate) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new C8103u(sequence, predicate);
    }

    /* JADX INFO: renamed from: P */
    public static final Collection m34802P(Sequence sequence, Collection destination) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Iterator it = sequence.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: Q */
    public static List m34803Q(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return CollectionsKt.m34527m();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return CollectionsKt.m34519e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: R */
    public static List m34804R(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        return (List) m34802P(sequence, new ArrayList());
    }

    /* JADX INFO: renamed from: u */
    public static Iterable m34806u(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        return new a(sequence);
    }

    /* JADX INFO: renamed from: v */
    public static int m34807v(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                CollectionsKt.m34536v();
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: w */
    public static Sequence m34808w(Sequence sequence, int i10) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return sequence;
            }
            return sequence instanceof InterfaceC8085c ? ((InterfaceC8085c) sequence).mo34748a(i10) : new C8084b(sequence, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: x */
    public static Sequence m34809x(Sequence sequence, Function1 predicate) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new C8087e(sequence, true, predicate);
    }

    /* JADX INFO: renamed from: y */
    public static Sequence m34810y(Sequence sequence, Function1 predicate) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new C8087e(sequence, false, predicate);
    }

    /* JADX INFO: renamed from: z */
    public static Sequence m34811z(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Sequence sequenceM34810y = m34810y(sequence, new Function1() { // from class: kotlin.sequences.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C8102t.m34787A(obj));
            }
        });
        Intrinsics.m34620e(sequenceM34810y, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return sequenceM34810y;
    }
}
