package p117J8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: J8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1100c {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;


    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumEntries f3540n = AbstractC8800a.m37687a(m4193a());

    /* JADX INFO: renamed from: a */
    public static final a f3533a = new a(null);

    /* JADX INFO: renamed from: J8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC1100c m4194a(AbstractC1103f functionTypeKind) {
            Intrinsics.checkNotNullParameter(functionTypeKind, "functionTypeKind");
            if (Intrinsics.m34617b(functionTypeKind, AbstractC1103f.a.f3547f)) {
                return EnumC1100c.Function;
            }
            if (Intrinsics.m34617b(functionTypeKind, AbstractC1103f.d.f3550f)) {
                return EnumC1100c.SuspendFunction;
            }
            if (Intrinsics.m34617b(functionTypeKind, AbstractC1103f.b.f3548f)) {
                return EnumC1100c.KFunction;
            }
            return Intrinsics.m34617b(functionTypeKind, AbstractC1103f.c.f3549f) ? EnumC1100c.KSuspendFunction : EnumC1100c.UNKNOWN;
        }

        private a() {
        }
    }
}
