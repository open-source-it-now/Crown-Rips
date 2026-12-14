package p492o3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8407H {
    FACEBOOK("facebook"),
    INSTAGRAM("instagram");


    /* JADX INFO: renamed from: b */
    public static final a f31859b = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f31863a;

    /* JADX INFO: renamed from: o3.H$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC8407H m36367a(String str) {
            for (EnumC8407H enumC8407H : EnumC8407H.values()) {
                if (Intrinsics.m34617b(enumC8407H.toString(), str)) {
                    return enumC8407H;
                }
            }
            return EnumC8407H.FACEBOOK;
        }

        private a() {
        }
    }

    EnumC8407H(String str) {
        this.f31863a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f31863a;
    }
}
