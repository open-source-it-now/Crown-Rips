package kotlin.coroutines;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.C7989c;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8007C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7989c implements CoroutineContext, Serializable {

    /* JADX INFO: renamed from: a */
    private final CoroutineContext f30703a;

    /* JADX INFO: renamed from: b */
    private final CoroutineContext.Element f30704b;

    /* JADX INFO: renamed from: kotlin.coroutines.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements Serializable {

        /* JADX INFO: renamed from: b */
        public static final C9621a f30705b = new C9621a(null);
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        private final CoroutineContext[] f30706a;

        /* JADX INFO: renamed from: kotlin.coroutines.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9621a {
            public /* synthetic */ C9621a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C9621a() {
            }
        }

        public a(CoroutineContext[] elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.f30706a = elements;
        }

        private final Object readResolve() {
            CoroutineContext[] coroutineContextArr = this.f30706a;
            CoroutineContext coroutineContextPlus = C7991e.f30709a;
            for (CoroutineContext coroutineContext : coroutineContextArr) {
                coroutineContextPlus = coroutineContextPlus.plus(coroutineContext);
            }
            return coroutineContextPlus;
        }
    }

    public C7989c(CoroutineContext left, CoroutineContext.Element element) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(element, "element");
        this.f30703a = left;
        this.f30704b = element;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m34572c(CoroutineContext.Element element) {
        return Intrinsics.m34617b(get(element.getKey()), element);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m34573d(C7989c c7989c) {
        while (m34572c(c7989c.f30704b)) {
            CoroutineContext coroutineContext = c7989c.f30703a;
            if (!(coroutineContext instanceof C7989c)) {
                Intrinsics.m34620e(coroutineContext, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return m34572c((CoroutineContext.Element) coroutineContext);
            }
            c7989c = (C7989c) coroutineContext;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private final int m34574e() {
        int i10 = 2;
        while (true) {
            CoroutineContext coroutineContext = this.f30703a;
            this = coroutineContext instanceof C7989c ? (C7989c) coroutineContext : null;
            if (this == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final String m34575f(String acc, CoroutineContext.Element element) {
        Intrinsics.checkNotNullParameter(acc, "acc");
        Intrinsics.checkNotNullParameter(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m34576i(CoroutineContext[] coroutineContextArr, C8007C c8007c, Unit unit, CoroutineContext.Element element) {
        Intrinsics.checkNotNullParameter(unit, "<unused var>");
        Intrinsics.checkNotNullParameter(element, "element");
        int i10 = c8007c.f30723a;
        c8007c.f30723a = i10 + 1;
        coroutineContextArr[i10] = element;
        return Unit.f30640a;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int iM34574e = m34574e();
        final CoroutineContext[] coroutineContextArr = new CoroutineContext[iM34574e];
        final C8007C c8007c = new C8007C();
        fold(Unit.f30640a, new Function2() { // from class: o8.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C7989c.m34576i(coroutineContextArr, c8007c, (Unit) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (c8007c.f30723a == iM34574e) {
            return new a(coroutineContextArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7989c)) {
            return false;
        }
        C7989c c7989c = (C7989c) obj;
        return c7989c.m34574e() == m34574e() && c7989c.m34573d(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(this.f30703a.fold(obj, operation), this.f30704b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        while (true) {
            CoroutineContext.Element element = this.f30704b.get(key);
            if (element != null) {
                return element;
            }
            CoroutineContext coroutineContext = this.f30703a;
            if (!(coroutineContext instanceof C7989c)) {
                return coroutineContext.get(key);
            }
            this = (C7989c) coroutineContext;
        }
    }

    public int hashCode() {
        return this.f30703a.hashCode() + this.f30704b.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f30704b.get(key) != null) {
            return this.f30703a;
        }
        CoroutineContext coroutineContextMinusKey = this.f30703a.minusKey(key);
        if (coroutineContextMinusKey == this.f30703a) {
            return this;
        }
        return coroutineContextMinusKey == C7991e.f30709a ? this.f30704b : new C7989c(coroutineContextMinusKey, this.f30704b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.C7985a.m34566b(this, coroutineContext);
    }

    public String toString() {
        return '[' + ((String) fold("", new Function2() { // from class: o8.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C7989c.m34575f((String) obj, (CoroutineContext.Element) obj2);
            }
        })) + ']';
    }
}
