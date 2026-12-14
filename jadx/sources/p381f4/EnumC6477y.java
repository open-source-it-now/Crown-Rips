package p381f4;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: f4.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC6477y {
    START("topTouchStart"),
    END("topTouchEnd"),
    MOVE("topTouchMove"),
    CANCEL("topTouchCancel");


    /* JADX INFO: renamed from: a */
    private final String f24998a;

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumEntries f24997n = AbstractC8800a.m37687a(m27568a());

    /* JADX INFO: renamed from: b */
    public static final a f24991b = new a(null);

    /* JADX INFO: renamed from: f4.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m27570a(EnumC6477y type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return type.m27569b();
        }

        private a() {
        }
    }

    EnumC6477y(String str) {
        this.f24998a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m27569b() {
        return this.f24998a;
    }
}
