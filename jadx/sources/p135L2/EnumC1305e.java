package p135L2;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: L2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1305e {
    LOW,
    MEDIUM,
    HIGH;


    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ EnumEntries f4324f = AbstractC8800a.m37687a(m4896a());

    /* JADX INFO: renamed from: a */
    public static final a f4319a = new a(null);

    /* JADX INFO: renamed from: L2.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC1305e m4898a(EnumC1305e priority1, EnumC1305e priority2) {
            Intrinsics.checkNotNullParameter(priority1, "priority1");
            Intrinsics.checkNotNullParameter(priority2, "priority2");
            return priority1.ordinal() > priority2.ordinal() ? priority1 : priority2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC1305e m4897b(EnumC1305e enumC1305e, EnumC1305e enumC1305e2) {
        return f4319a.m4898a(enumC1305e, enumC1305e2);
    }
}
