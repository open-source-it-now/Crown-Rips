package p405h4;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4874v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: h4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6715f {

    /* JADX INFO: renamed from: c */
    public static final a f26565c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C4874v f26566a;

    /* JADX INFO: renamed from: b */
    private final C4874v f26567b;

    /* JADX INFO: renamed from: h4.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: h4.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9606a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f26568a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f26568a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002b  */
        /* JADX INFO: renamed from: a */
        public final C6715f m29482a(ReadableMap readableMap) {
            C4874v c4874vM21246b;
            C4874v c4874vM21246b2 = null;
            if (readableMap == null) {
                return null;
            }
            if (!readableMap.hasKey("x") || readableMap.getType("x") == ReadableType.Null) {
                c4874vM21246b = null;
            } else {
                int i10 = C9606a.f26568a[readableMap.getType("x").ordinal()];
                if (i10 == 1) {
                    c4874vM21246b = C4874v.a.m21246b(C4874v.f19368c, readableMap.getDynamic("x"), false, 2, null);
                } else if (i10 != 2) {
                    c4874vM21246b = null;
                } else {
                    String string = readableMap.getString("x");
                    if (Intrinsics.m34617b(string, "auto") || string == null || !StringsKt.m35021v(string, "%", false, 2, null)) {
                        c4874vM21246b = null;
                    } else {
                        c4874vM21246b = C4874v.a.m21246b(C4874v.f19368c, readableMap.getDynamic("x"), false, 2, null);
                    }
                }
            }
            if (readableMap.hasKey("y") && readableMap.getType("y") != ReadableType.Null) {
                int i11 = C9606a.f26568a[readableMap.getType("y").ordinal()];
                if (i11 == 1) {
                    c4874vM21246b2 = C4874v.a.m21246b(C4874v.f19368c, readableMap.getDynamic("y"), false, 2, null);
                } else if (i11 == 2) {
                    String string2 = readableMap.getString("y");
                    if (!Intrinsics.m34617b(string2, "auto") && string2 != null && StringsKt.m35021v(string2, "%", false, 2, null)) {
                        c4874vM21246b2 = C4874v.a.m21246b(C4874v.f19368c, readableMap.getDynamic("y"), false, 2, null);
                    }
                }
            }
            return new C6715f(c4874vM21246b, c4874vM21246b2);
        }

        private a() {
        }
    }

    public C6715f(C4874v c4874v, C4874v c4874v2) {
        this.f26566a = c4874v;
        this.f26567b = c4874v2;
    }

    /* JADX INFO: renamed from: a */
    public final C4874v m29480a() {
        return this.f26566a;
    }

    /* JADX INFO: renamed from: b */
    public final C4874v m29481b() {
        return this.f26567b;
    }
}
