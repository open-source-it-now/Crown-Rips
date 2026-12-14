package p118J9;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractC7960c;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1109d extends AbstractC1108c {

    /* JADX INFO: renamed from: c */
    public static final a f3563c = new a(null);

    /* JADX INFO: renamed from: a */
    private Object[] f3564a;

    /* JADX INFO: renamed from: b */
    private int f3565b;

    /* JADX INFO: renamed from: J9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: J9.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC7960c {

        /* JADX INFO: renamed from: c */
        private int f3566c = -1;

        b() {
        }

        @Override // kotlin.collections.AbstractC7960c
        /* JADX INFO: renamed from: d */
        protected void mo4222d() {
            do {
                int i10 = this.f3566c + 1;
                this.f3566c = i10;
                if (i10 >= C1109d.this.f3564a.length) {
                    break;
                }
            } while (C1109d.this.f3564a[this.f3566c] == null);
            if (this.f3566c >= C1109d.this.f3564a.length) {
                m34380e();
                return;
            }
            Object obj = C1109d.this.f3564a[this.f3566c];
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            m34381f(obj);
        }
    }

    private C1109d(Object[] objArr, int i10) {
        super(null);
        this.f3564a = objArr;
        this.f3565b = i10;
    }

    /* JADX INFO: renamed from: f */
    private final void m4221f(int i10) {
        Object[] objArr = this.f3564a;
        if (objArr.length > i10) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i10);
        Object[] objArrCopyOf = Arrays.copyOf(this.f3564a, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.f3564a = objArrCopyOf;
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: a */
    public int mo4218a() {
        return this.f3565b;
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: d */
    public void mo4219d(int i10, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        m4221f(i10);
        if (this.f3564a[i10] == null) {
            this.f3565b = mo4218a() + 1;
        }
        this.f3564a[i10] = value;
    }

    @Override // p118J9.AbstractC1108c
    public Object get(int i10) {
        return AbstractC7967j.m34460O(this.f3564a, i10);
    }

    @Override // p118J9.AbstractC1108c, java.lang.Iterable
    public Iterator iterator() {
        return new b();
    }

    public C1109d() {
        this(new Object[20], 0);
    }
}
