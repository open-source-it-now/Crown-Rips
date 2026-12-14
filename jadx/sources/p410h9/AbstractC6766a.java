package p410h9;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6766a {

    /* JADX INFO: renamed from: f */
    public static final a f26792f = new a(null);

    /* JADX INFO: renamed from: a */
    private final int[] f26793a;

    /* JADX INFO: renamed from: b */
    private final int f26794b;

    /* JADX INFO: renamed from: c */
    private final int f26795c;

    /* JADX INFO: renamed from: d */
    private final int f26796d;

    /* JADX INFO: renamed from: e */
    private final List f26797e;

    /* JADX INFO: renamed from: h9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC6766a(int... numbers) {
        List listM;
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.f26793a = numbers;
        Integer numN = AbstractC7967j.m34458N(numbers, 0);
        this.f26794b = numN != null ? numN.intValue() : -1;
        Integer numN2 = AbstractC7967j.m34458N(numbers, 1);
        this.f26795c = numN2 != null ? numN2.intValue() : -1;
        Integer numN3 = AbstractC7967j.m34458N(numbers, 2);
        this.f26796d = numN3 != null ? numN3.intValue() : -1;
        if (numbers.length <= 3) {
            listM = CollectionsKt.m34527m();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listM = CollectionsKt.m34262T0(AbstractC7967j.m34407c(numbers).subList(3, numbers.length));
        }
        this.f26797e = listM;
    }

    /* JADX INFO: renamed from: a */
    public final int m29617a() {
        return this.f26794b;
    }

    /* JADX INFO: renamed from: b */
    public final int m29618b() {
        return this.f26795c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m29619c(int i10, int i11, int i12) {
        int i13 = this.f26794b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f26795c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f26796d >= i12;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m29620d(AbstractC6766a version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return m29619c(version.f26794b, version.f26795c, version.f26796d);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m29621e(int i10, int i11, int i12) {
        int i13 = this.f26794b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f26795c;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.f26796d <= i12;
    }

    public boolean equals(Object obj) {
        if (obj == null || !Intrinsics.m34617b(getClass(), obj.getClass())) {
            return false;
        }
        AbstractC6766a abstractC6766a = (AbstractC6766a) obj;
        return this.f26794b == abstractC6766a.f26794b && this.f26795c == abstractC6766a.f26795c && this.f26796d == abstractC6766a.f26796d && Intrinsics.m34617b(this.f26797e, abstractC6766a.f26797e);
    }

    /* JADX INFO: renamed from: f */
    protected final boolean m29622f(AbstractC6766a ourVersion) {
        Intrinsics.checkNotNullParameter(ourVersion, "ourVersion");
        int i10 = this.f26794b;
        if (i10 == 0) {
            return ourVersion.f26794b == 0 && this.f26795c == ourVersion.f26795c;
        }
        return i10 == ourVersion.f26794b && this.f26795c <= ourVersion.f26795c;
    }

    /* JADX INFO: renamed from: g */
    public final int[] m29623g() {
        return this.f26793a;
    }

    public int hashCode() {
        int i10 = this.f26794b;
        int i11 = i10 + (i10 * 31) + this.f26795c;
        int i12 = i11 + (i11 * 31) + this.f26796d;
        return i12 + (i12 * 31) + this.f26797e.hashCode();
    }

    public String toString() {
        int[] iArrM29623g = m29623g();
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArrM29623g) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : CollectionsKt.m34297s0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
