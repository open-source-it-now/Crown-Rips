package expo.modules.filesystem;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC8554m;
import okio.C8549h;
import okio.InterfaceC8537E;

/* JADX INFO: renamed from: expo.modules.filesystem.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C6265c extends AbstractC8554m {

    /* JADX INFO: renamed from: a */
    private final long f23853a;

    /* JADX INFO: renamed from: b */
    private final Function2 f23854b;

    /* JADX INFO: renamed from: c */
    private long f23855c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6265c(InterfaceC8537E sink, long j10, Function2 progressListener) {
        super(sink);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f23853a = j10;
        this.f23854b = progressListener;
    }

    @Override // okio.AbstractC8554m, okio.InterfaceC8537E
    public void write(C8549h source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        super.write(source, j10);
        long j11 = this.f23855c + j10;
        this.f23855c = j11;
        this.f23854b.invoke(Long.valueOf(j11), Long.valueOf(this.f23853a));
    }
}
