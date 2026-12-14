package p249U8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: U8.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2534O {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");


    /* JADX INFO: renamed from: a */
    private final String f9053a;

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumEntries f9052i = AbstractC8800a.m37687a(m9851a());

    /* JADX INFO: renamed from: b */
    public static final a f9047b = new a(null);

    /* JADX INFO: renamed from: U8.O$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    EnumC2534O(String str) {
        this.f9053a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m9852b() {
        return this.f9053a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9853c() {
        return this == IGNORE;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9854d() {
        return this == WARN;
    }
}
