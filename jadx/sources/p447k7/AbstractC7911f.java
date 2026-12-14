package p447k7;

import com.facebook.react.bridge.ReadableMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p259V6.C2676d;
import p295Y6.C2987e;
import p295Y6.InterfaceC2983a;
import p523q7.InterfaceC8764W;
import p535r7.C8884d;

/* JADX INFO: renamed from: k7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7911f {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8764W f30476a;

    /* JADX INFO: renamed from: b */
    private final C8884d f30477b;

    /* JADX INFO: renamed from: c */
    private final C2987e f30478c;

    public AbstractC7911f(InterfaceC8764W converterProvider, C8884d typeDescriptor) {
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f30476a = converterProvider;
        this.f30477b = typeDescriptor;
        this.f30478c = new C2987e();
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC7910e mo34110a(Map map, C2676d c2676d, boolean z10);

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC7910e mo34111b(ReadableMap readableMap, C2676d c2676d, boolean z10);

    /* JADX INFO: renamed from: c */
    protected final InterfaceC2983a m34119c(InterfaceC8064d clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.f30478c.m11533d(clazz);
    }

    /* JADX INFO: renamed from: d */
    protected final C8884d m34120d() {
        return this.f30477b;
    }
}
