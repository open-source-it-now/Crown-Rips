package p471m6;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: m6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8264a extends AbstractC6457e {

    /* JADX INFO: renamed from: j */
    public static final a f31280j = new a(null);

    /* JADX INFO: renamed from: i */
    private final WritableMap f31281i;

    /* JADX INFO: renamed from: m6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8264a(int i10, WritableMap mEventData) {
        super(i10);
        Intrinsics.checkNotNullParameter(mEventData, "mEventData");
        this.f31281i = mEventData;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: a */
    public boolean mo18476a() {
        return false;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: b */
    public void mo27464b(RCTEventEmitter rctEventEmitter) {
        Intrinsics.checkNotNullParameter(rctEventEmitter, "rctEventEmitter");
        rctEventEmitter.receiveEvent(m27472m(), m27479t(), this.f31281i);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: f */
    public short mo18477f() {
        return (short) 0;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topLoadingSubResourceError";
    }
}
