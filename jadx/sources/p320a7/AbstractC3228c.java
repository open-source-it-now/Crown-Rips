package p320a7;

import p067F6.EnumC0620c;
import p462l8.C8206k;

/* JADX INFO: renamed from: a7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3228c {

    /* JADX INFO: renamed from: a7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11498a;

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
            f11498a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final String m12545b(EnumC0620c enumC0620c) {
        switch (a.f11498a[enumC0620c.ordinal()]) {
            case 1:
                return "ExpoModulesCoreJSLogger.onNewTrace";
            case 2:
                return "ExpoModulesCoreJSLogger.onNewDebug";
            case 3:
                return "ExpoModulesCoreJSLogger.onNewTrace";
            case 4:
                return "ExpoModulesCoreJSLogger.onNewDebug";
            case 5:
                return "ExpoModulesCoreJSLogger.onNewInfo";
            case 6:
                return "ExpoModulesCoreJSLogger.onNewWarning";
            case 7:
            case 8:
                return "ExpoModulesCoreJSLogger.onNewError";
            default:
                throw new C8206k();
        }
    }
}
