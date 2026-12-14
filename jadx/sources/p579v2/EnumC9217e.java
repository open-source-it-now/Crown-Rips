package p579v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: v2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC9217e {
    UNKNOWN(-1),
    REQUESTED(0),
    INTERMEDIATE_AVAILABLE(2),
    SUCCESS(3),
    ERROR(5),
    EMPTY_EVENT(7),
    RELEASED(8);


    /* JADX INFO: renamed from: a */
    private final int f34630a;

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ EnumEntries f34629r = AbstractC8800a.m37687a(m39585a());

    /* JADX INFO: renamed from: b */
    public static final a f34619b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final EnumC9217e[] f34620c = values();

    /* JADX INFO: renamed from: v2.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: v2.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34631a;

        static {
            int[] iArr = new int[EnumC9217e.values().length];
            try {
                iArr[EnumC9217e.REQUESTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9217e.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9217e.INTERMEDIATE_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC9217e.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC9217e.RELEASED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f34631a = iArr;
        }
    }

    EnumC9217e(int i10) {
        this.f34630a = i10;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = b.f34631a[ordinal()];
        if (i10 == 1) {
            return "requested";
        }
        if (i10 == 2) {
            return FirebaseAnalytics.Param.SUCCESS;
        }
        if (i10 == 3) {
            return "intermediate_available";
        }
        if (i10 != 4) {
            return i10 != 5 ? "unknown" : "released";
        }
        return Constants.IPC_BUNDLE_KEY_SEND_ERROR;
    }
}
