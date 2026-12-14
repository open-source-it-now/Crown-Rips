package p405h4;

import android.content.Context;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6710a {

    /* JADX INFO: renamed from: b */
    public static final a f26546b = new a(null);

    /* JADX INFO: renamed from: a */
    private InterfaceC6727r f26547a;

    /* JADX INFO: renamed from: h4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final InterfaceC6727r m29466b(ReadableMap readableMap, Context context) {
            if (readableMap.hasKey("type") && readableMap.getType("type") == ReadableType.String) {
                String string = readableMap.getString("type");
                if (Intrinsics.m34617b(string, "linear-gradient")) {
                    return C6728s.f26627c.m29525a(readableMap, context);
                }
                if (Intrinsics.m34617b(string, "radial-gradient")) {
                    return C6733x.f26670e.m29548a(readableMap, context);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final C6710a m29467a(ReadableMap readableMap, Context context) {
            InterfaceC6727r interfaceC6727rM29466b;
            Intrinsics.checkNotNullParameter(context, "context");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (readableMap == null || (interfaceC6727rM29466b = m29466b(readableMap, context)) == null) {
                return null;
            }
            return new C6710a(interfaceC6727rM29466b, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ C6710a(InterfaceC6727r interfaceC6727r, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6727r);
    }

    /* JADX INFO: renamed from: a */
    public final Shader m29465a(float f10, float f11) {
        InterfaceC6727r interfaceC6727r = this.f26547a;
        if (interfaceC6727r == null) {
            Intrinsics.m34635t("gradient");
            interfaceC6727r = null;
        }
        return interfaceC6727r.mo29522a(f10, f11);
    }

    public C6710a() {
    }

    private C6710a(InterfaceC6727r interfaceC6727r) {
        this();
        this.f26547a = interfaceC6727r;
    }
}
