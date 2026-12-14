package p148M3;

import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1517a {

    /* JADX INFO: renamed from: a */
    private final String f5050a;

    /* JADX INFO: renamed from: b */
    private final WritableMap f5051b;

    /* JADX INFO: renamed from: c */
    private final long f5052c;

    /* JADX INFO: renamed from: d */
    private final boolean f5053d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1523g f5054e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1517a(String taskKey, WritableMap data, long j10, boolean z10) {
        this(taskKey, data, j10, z10, null, 16, null);
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX INFO: renamed from: a */
    public final WritableMap m5756a() {
        return this.f5051b;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1523g m5757b() {
        return this.f5054e;
    }

    /* JADX INFO: renamed from: c */
    public final String m5758c() {
        return this.f5050a;
    }

    /* JADX INFO: renamed from: d */
    public final long m5759d() {
        return this.f5052c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5760e() {
        return this.f5053d;
    }

    public C1517a(String taskKey, WritableMap data, long j10, boolean z10, InterfaceC1523g interfaceC1523g) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f5050a = taskKey;
        this.f5051b = data;
        this.f5052c = j10;
        this.f5053d = z10;
        this.f5054e = interfaceC1523g;
    }

    public /* synthetic */ C1517a(String str, WritableMap writableMap, long j10, boolean z10, InterfaceC1523g interfaceC1523g, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, writableMap, (i10 & 4) != 0 ? 0L : j10, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? C1524h.f5071b : interfaceC1523g);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1517a(C1517a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String str = source.f5050a;
        WritableMap writableMapCopy = source.f5051b.copy();
        long j10 = source.f5052c;
        boolean z10 = source.f5053d;
        InterfaceC1523g interfaceC1523g = source.f5054e;
        this(str, writableMapCopy, j10, z10, interfaceC1523g != null ? interfaceC1523g.copy() : null);
    }
}
