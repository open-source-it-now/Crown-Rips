package p506p2;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C8589m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8586j f32419a;

    /* JADX INFO: renamed from: b */
    private final Date f32420b;

    public C8589m(InterfaceC8586j frameLoader, Date insertedTime) {
        Intrinsics.checkNotNullParameter(frameLoader, "frameLoader");
        Intrinsics.checkNotNullParameter(insertedTime, "insertedTime");
        this.f32419a = frameLoader;
        this.f32420b = insertedTime;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8586j m37131a() {
        return this.f32419a;
    }

    /* JADX INFO: renamed from: b */
    public final Date m37132b() {
        return this.f32420b;
    }
}
