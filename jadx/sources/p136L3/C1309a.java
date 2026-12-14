package p136L3;

import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p381f4.AbstractC6457e;
import p580v3.C9228b;

/* JADX INFO: renamed from: L3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1309a extends AbstractC6457e {

    /* JADX INFO: renamed from: k */
    private static final a f4336k = new a(null);

    /* JADX INFO: renamed from: i */
    private final String f4337i;

    /* JADX INFO: renamed from: j */
    private final WritableMap f4338j;

    /* JADX INFO: renamed from: L3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        C9228b.m39639b("InteropEvent", null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1309a(String interopEventName, WritableMap writableMap, int i10, int i11) {
        super(i10, i11);
        Intrinsics.checkNotNullParameter(interopEventName, "interopEventName");
        this.f4337i = interopEventName;
        this.f4338j = writableMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        return this.f4338j;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return this.f4337i;
    }
}
