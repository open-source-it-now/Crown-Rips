package p154M9;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7964g;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: M9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1569k extends AbstractC7964g {

    /* JADX INFO: renamed from: c */
    public static final b f5256c = new b(null);

    /* JADX INFO: renamed from: a */
    private Object f5257a;

    /* JADX INFO: renamed from: b */
    private int f5258b;

    /* JADX INFO: renamed from: M9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Iterator f5259a;

        public a(Object[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.f5259a = AbstractC8021c.m34660a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5259a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f5259a.next();
        }
    }

    /* JADX INFO: renamed from: M9.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1569k m5894a() {
            return new C1569k(null);
        }

        /* JADX INFO: renamed from: b */
        public final C1569k m5895b(Collection set) {
            Intrinsics.checkNotNullParameter(set, "set");
            C1569k c1569k = new C1569k(null);
            c1569k.addAll(set);
            return c1569k;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: M9.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Object f5260a;

        /* JADX INFO: renamed from: b */
        private boolean f5261b = true;

        public c(Object obj) {
            this.f5260a = obj;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5261b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f5261b) {
                throw new NoSuchElementException();
            }
            this.f5261b = false;
            return this.f5260a;
        }
    }

    public /* synthetic */ C1569k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: d */
    public static final C1569k m5890d() {
        return f5256c.m5894a();
    }

    @Override // kotlin.collections.AbstractC7964g
    /* JADX INFO: renamed from: a */
    public int mo5891a() {
        return this.f5258b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Object obj2;
        if (size() == 0) {
            this.f5257a = obj;
        } else if (size() == 1) {
            if (Intrinsics.m34617b(this.f5257a, obj)) {
                return false;
            }
            this.f5257a = new Object[]{this.f5257a, obj};
        } else if (size() < 5) {
            Object obj3 = this.f5257a;
            Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (AbstractC7967j.m34436C(objArr, obj)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetG = AbstractC7953V.m34366g(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetG.add(obj);
                obj2 = linkedHashSetG;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f5257a = obj2;
        } else {
            Object obj4 = this.f5257a;
            Intrinsics.m34620e(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!C8015K.m34640e(obj4).add(obj)) {
                return false;
            }
        }
        m5892e(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f5257a = null;
        m5892e(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics.m34617b(this.f5257a, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f5257a;
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return AbstractC7967j.m34436C((Object[]) obj2, obj);
        }
        Object obj3 = this.f5257a;
        Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    /* JADX INFO: renamed from: e */
    public void m5892e(int i10) {
        this.f5258b = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new c(this.f5257a);
        }
        if (size() < 5) {
            Object obj = this.f5257a;
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f5257a;
        Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return C8015K.m34640e(obj2).iterator();
    }

    private C1569k() {
    }
}
