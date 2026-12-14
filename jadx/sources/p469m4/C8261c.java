package p469m4;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: m4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8261c extends AbstractC6457e {

    /* JADX INFO: renamed from: j */
    public static final a f31276j = new a(null);

    /* JADX INFO: renamed from: i */
    private final float f31277i;

    /* JADX INFO: renamed from: m4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8261c(int i10, int i11, float f10) {
        super(i10, i11);
        this.f31277i = f10;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("offset", m35364v());
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topDrawerSlide";
    }

    /* JADX INFO: renamed from: v */
    public final float m35364v() {
        return this.f31277i;
    }
}
