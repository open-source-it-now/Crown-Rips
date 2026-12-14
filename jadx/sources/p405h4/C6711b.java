package p405h4;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4874v;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: h4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6711b {

    /* JADX INFO: renamed from: e */
    public static final a f26548e = new a(null);

    /* JADX INFO: renamed from: a */
    private final C4874v f26549a;

    /* JADX INFO: renamed from: b */
    private final C4874v f26550b;

    /* JADX INFO: renamed from: c */
    private final C4874v f26551c;

    /* JADX INFO: renamed from: d */
    private final C4874v f26552d;

    /* JADX INFO: renamed from: h4.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6711b m29472a(ReadableMap readableMap) {
            C4874v c4874vM21247a = null;
            if (readableMap == null) {
                return null;
            }
            C4874v c4874vM21247a2 = (!readableMap.hasKey("top") || readableMap.getType("top") == ReadableType.Null) ? null : C4874v.f19368c.m21247a(readableMap.getDynamic("top"), true);
            C4874v c4874vM21247a3 = (!readableMap.hasKey("left") || readableMap.getType("left") == ReadableType.Null) ? null : C4874v.f19368c.m21247a(readableMap.getDynamic("left"), true);
            C4874v c4874vM21247a4 = (!readableMap.hasKey("right") || readableMap.getType("right") == ReadableType.Null) ? null : C4874v.f19368c.m21247a(readableMap.getDynamic("right"), true);
            if (readableMap.hasKey("bottom") && readableMap.getType("bottom") != ReadableType.Null) {
                c4874vM21247a = C4874v.f19368c.m21247a(readableMap.getDynamic("bottom"), true);
            }
            return new C6711b(c4874vM21247a2, c4874vM21247a3, c4874vM21247a4, c4874vM21247a);
        }

        private a() {
        }
    }

    public C6711b(C4874v c4874v, C4874v c4874v2, C4874v c4874v3, C4874v c4874v4) {
        this.f26549a = c4874v;
        this.f26550b = c4874v2;
        this.f26551c = c4874v3;
        this.f26552d = c4874v4;
    }

    /* JADX INFO: renamed from: a */
    public final C4874v m29468a() {
        return this.f26552d;
    }

    /* JADX INFO: renamed from: b */
    public final C4874v m29469b() {
        return this.f26550b;
    }

    /* JADX INFO: renamed from: c */
    public final C4874v m29470c() {
        return this.f26551c;
    }

    /* JADX INFO: renamed from: d */
    public final C4874v m29471d() {
        return this.f26549a;
    }
}
