package p381f4;

import android.view.View;
import com.facebook.react.AbstractC4683k;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: f4.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6473u {

    /* JADX INFO: renamed from: a */
    public static final C6473u f24959a = new C6473u();

    /* JADX INFO: renamed from: f4.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        CANCEL,
        CANCEL_CAPTURE,
        CLICK,
        CLICK_CAPTURE,
        DOWN,
        DOWN_CAPTURE,
        ENTER,
        ENTER_CAPTURE,
        LEAVE,
        LEAVE_CAPTURE,
        MOVE,
        MOVE_CAPTURE,
        UP,
        UP_CAPTURE,
        OUT,
        OUT_CAPTURE,
        OVER,
        OVER_CAPTURE;


        /* JADX INFO: renamed from: z */
        private static final /* synthetic */ EnumEntries f24979z = AbstractC8800a.m37687a(m27553a());
    }

    /* JADX INFO: renamed from: f4.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24980a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DOWN_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.UP_CAPTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.CANCEL_CAPTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[a.CLICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[a.CLICK_CAPTURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f24980a = iArr;
        }
    }

    private C6473u() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m27545a(String pointerType, int i10, int i11) {
        Intrinsics.checkNotNullParameter(pointerType, "pointerType");
        int i12 = 0;
        if (Intrinsics.m34617b("touch", pointerType)) {
            return 0;
        }
        int i13 = i11 ^ i10;
        if (i13 == 0) {
            return -1;
        }
        if (i13 != 1) {
            i12 = 2;
            if (i13 != 2) {
                if (i13 == 4) {
                    return 1;
                }
                if (i13 != 8) {
                    return i13 != 16 ? -1 : 4;
                }
                return 3;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public static final int m27546b(String str, String pointerType, int i10) {
        Intrinsics.checkNotNullParameter(pointerType, "pointerType");
        if (f24959a.m27552g(str)) {
            return 0;
        }
        if (Intrinsics.m34617b("touch", pointerType)) {
            return 1;
        }
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0055 A[RETURN] */
    /* JADX INFO: renamed from: c */
    public static final int m27547c(String str) {
        if (str == null) {
            return 2;
        }
        switch (str) {
            case "topPointerEnter":
                return 4;
            case "topPointerLeave":
                return 4;
            case "topPointerDown":
                return 3;
            case "topPointerMove":
                return 4;
            case "topPointerOver":
                return 4;
            case "topPointerUp":
                return 3;
            case "topPointerCancel":
                return 3;
            case "topPointerOut":
                return 4;
            default:
                return 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final double m27548d(int i10, String str) {
        return (f24959a.m27552g(str) || i10 == 0) ? 0.0d : 0.5d;
    }

    /* JADX INFO: renamed from: e */
    public static final String m27549e(int i10) {
        if (i10 == 1) {
            return "touch";
        }
        if (i10 != 2) {
            return i10 != 3 ? "" : "mouse";
        }
        return "pen";
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m27550f(String str) {
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -1304584214:
                return str.equals("topPointerDown");
            case -1304316135:
                return str.equals("topPointerMove");
            case -1304250340:
                return str.equals("topPointerOver");
            case -1065042973:
                return str.equals("topPointerUp");
            case 383186882:
                return str.equals("topPointerCancel");
            case 1343400710:
                return str.equals("topPointerOut");
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m27551h(View view, a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (view == null) {
            return true;
        }
        switch (b.f24980a[event.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                Object tag = view.getTag(AbstractC4683k.f18812x);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                return (num == null || (num.intValue() & (1 << event.ordinal())) == 0) ? false : true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m27552g(String str) {
        if (str == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1780335505) {
            return str.equals("topPointerLeave");
        }
        if (iHashCode != -1065042973) {
            return iHashCode == 1343400710 && str.equals("topPointerOut");
        }
        return str.equals("topPointerUp");
    }
}
