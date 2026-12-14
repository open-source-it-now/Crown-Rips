package p141L8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: L8.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1364E {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumEntries f4564i = AbstractC8800a.m37687a(m5164a());

    /* JADX INFO: renamed from: a */
    public static final a f4558a = new a(null);

    /* JADX INFO: renamed from: L8.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC1364E m5165a(boolean z10, boolean z11, boolean z12) {
            if (z10) {
                return EnumC1364E.SEALED;
            }
            if (z11) {
                return EnumC1364E.ABSTRACT;
            }
            return z12 ? EnumC1364E.OPEN : EnumC1364E.FINAL;
        }

        private a() {
        }
    }
}
