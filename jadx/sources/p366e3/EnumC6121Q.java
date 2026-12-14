package p366e3;

import java.util.EnumSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC6121Q {
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* JADX INFO: renamed from: b */
    public static final a f23174b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final EnumSet f23175c;

    /* JADX INFO: renamed from: a */
    private final long f23180a;

    /* JADX INFO: renamed from: e3.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumSet m26045a(long j10) {
            EnumSet result = EnumSet.noneOf(EnumC6121Q.class);
            for (EnumC6121Q enumC6121Q : EnumC6121Q.f23175c) {
                if ((enumC6121Q.m26044c() & j10) != 0) {
                    result.add(enumC6121Q);
                }
            }
            Intrinsics.checkNotNullExpressionValue(result, "result");
            return result;
        }

        private a() {
        }
    }

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(EnumC6121Q.class);
        Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        f23175c = enumSetAllOf;
    }

    EnumC6121Q(long j10) {
        this.f23180a = j10;
    }

    /* JADX INFO: renamed from: c */
    public final long m26044c() {
        return this.f23180a;
    }
}
