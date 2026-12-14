package kotlin.reflect;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u000bB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, m34231d2 = {"Lkotlin/reflect/KTypeProjection;", "", "Lkotlin/reflect/q;", "variance", "Lkotlin/reflect/o;", "type", "<init>", "(Lkotlin/reflect/q;Lkotlin/reflect/o;)V", "", "toString", "()Ljava/lang/String;", "a", "()Lkotlin/reflect/q;", "b", "()Lkotlin/reflect/o;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/reflect/q;", "d", "Lkotlin/reflect/o;", "c", "kotlin-stdlib"}, m34232k = 1, m34233mv = {2, 2, 0}, m34235xi = 48)
public final /* data */ class KTypeProjection {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final KTypeProjection f30779d = new KTypeProjection(null, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final EnumC8077q variance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC8075o type;

    /* JADX INFO: renamed from: kotlin.reflect.KTypeProjection$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KTypeProjection m34727a(InterfaceC8075o type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new KTypeProjection(EnumC8077q.IN, type);
        }

        /* JADX INFO: renamed from: b */
        public final KTypeProjection m34728b(InterfaceC8075o type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new KTypeProjection(EnumC8077q.OUT, type);
        }

        /* JADX INFO: renamed from: c */
        public final KTypeProjection m34729c() {
            return KTypeProjection.f30779d;
        }

        /* JADX INFO: renamed from: d */
        public final KTypeProjection m34730d(InterfaceC8075o type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new KTypeProjection(EnumC8077q.INVARIANT, type);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.KTypeProjection$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final /* synthetic */ class C8060b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30782a;

        static {
            int[] iArr = new int[EnumC8077q.values().length];
            try {
                iArr[EnumC8077q.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8077q.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8077q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30782a = iArr;
        }
    }

    public KTypeProjection(EnumC8077q enumC8077q, InterfaceC8075o interfaceC8075o) {
        String str;
        this.variance = enumC8077q;
        this.type = interfaceC8075o;
        if ((enumC8077q == null) == (interfaceC8075o == null)) {
            return;
        }
        if (enumC8077q == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC8077q + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC8077q getVariance() {
        return this.variance;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC8075o getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8075o m34725c() {
        return this.type;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC8077q m34726d() {
        return this.variance;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) other;
        return this.variance == kTypeProjection.variance && Intrinsics.m34617b(this.type, kTypeProjection.type);
    }

    public int hashCode() {
        EnumC8077q enumC8077q = this.variance;
        int iHashCode = (enumC8077q == null ? 0 : enumC8077q.hashCode()) * 31;
        InterfaceC8075o interfaceC8075o = this.type;
        return iHashCode + (interfaceC8075o != null ? interfaceC8075o.hashCode() : 0);
    }

    public String toString() {
        EnumC8077q enumC8077q = this.variance;
        int i10 = enumC8077q == null ? -1 : C8060b.f30782a[enumC8077q.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        if (i10 == 1) {
            return String.valueOf(this.type);
        }
        if (i10 == 2) {
            return "in " + this.type;
        }
        if (i10 != 3) {
            throw new C8206k();
        }
        return "out " + this.type;
    }
}
