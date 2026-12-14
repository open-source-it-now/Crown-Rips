package p067F6;

import com.google.firebase.messaging.Constants;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: F6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC0620c {
    Trace("trace"),
    Timer("timer"),
    Stacktrace("stacktrace"),
    Debug("debug"),
    Info("info"),
    Warn("warn"),
    Error(Constants.IPC_BUNDLE_KEY_SEND_ERROR),
    Fatal("fatal");


    /* JADX INFO: renamed from: a */
    private final String f2128a;

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ EnumEntries f2127r = AbstractC8800a.m37687a(m2541a());

    /* JADX INFO: renamed from: b */
    public static final a f2117b = new a(null);

    /* JADX INFO: renamed from: F6.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: F6.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9520a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2129a;

            static {
                int[] iArr = new int[EnumC0620c.values().length];
                try {
                    iArr[EnumC0620c.Trace.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0620c.Timer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC0620c.Stacktrace.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC0620c.Debug.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC0620c.Info.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC0620c.Warn.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC0620c.Error.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EnumC0620c.Fatal.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f2129a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m2543a(EnumC0620c type) {
            Intrinsics.checkNotNullParameter(type, "type");
            switch (C9520a.f2129a[type.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return 3;
                case 5:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 6;
                case 8:
                    return 7;
                default:
                    throw new C8206k();
            }
        }

        private a() {
        }
    }

    EnumC0620c(String str) {
        this.f2128a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m2542b() {
        return this.f2128a;
    }
}
