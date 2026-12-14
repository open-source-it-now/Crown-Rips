package p565u0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9087a implements InterfaceC9096j {

    /* JADX INFO: renamed from: c */
    public static final a f34194c = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f34195a;

    /* JADX INFO: renamed from: b */
    private final Object[] f34196b;

    /* JADX INFO: renamed from: u0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final void m39109a(InterfaceC9095i interfaceC9095i, int i10, Object obj) {
            if (obj == null) {
                interfaceC9095i.mo37278c1(i10);
                return;
            }
            if (obj instanceof byte[]) {
                interfaceC9095i.mo37280w0(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                interfaceC9095i.mo37277X(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                interfaceC9095i.mo37277X(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                interfaceC9095i.mo37279q0(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                interfaceC9095i.mo37279q0(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                interfaceC9095i.mo37279q0(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                interfaceC9095i.mo37279q0(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                interfaceC9095i.mo37275M(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                interfaceC9095i.mo37279q0(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        /* JADX INFO: renamed from: b */
        public final void m39110b(InterfaceC9095i statement, Object[] objArr) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                m39109a(statement, i10, obj);
            }
        }

        private a() {
        }
    }

    public C9087a(String query, Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f34195a = query;
        this.f34196b = objArr;
    }

    @Override // p565u0.InterfaceC9096j
    /* JADX INFO: renamed from: c */
    public void mo37354c(InterfaceC9095i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        f34194c.m39110b(statement, this.f34196b);
    }

    @Override // p565u0.InterfaceC9096j
    /* JADX INFO: renamed from: g */
    public String mo37355g() {
        return this.f34195a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9087a(String query) {
        this(query, null);
        Intrinsics.checkNotNullParameter(query, "query");
    }
}
