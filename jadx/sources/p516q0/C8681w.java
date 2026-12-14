package p516q0;

import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9094h;

/* JADX INFO: renamed from: q0.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8681w implements InterfaceC9094h.c {

    /* JADX INFO: renamed from: a */
    private final String f32668a;

    /* JADX INFO: renamed from: b */
    private final File f32669b;

    /* JADX INFO: renamed from: c */
    private final Callable f32670c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC9094h.c f32671d;

    public C8681w(String str, File file, Callable callable, InterfaceC9094h.c mDelegate) {
        Intrinsics.checkNotNullParameter(mDelegate, "mDelegate");
        this.f32668a = str;
        this.f32669b = file;
        this.f32670c = callable;
        this.f32671d = mDelegate;
    }

    @Override // p565u0.InterfaceC9094h.c
    /* JADX INFO: renamed from: a */
    public InterfaceC9094h mo17863a(InterfaceC9094h.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C8680v(configuration.f34205a, this.f32668a, this.f32669b, this.f32670c, configuration.f34207c.f34203a, this.f32671d.mo17863a(configuration));
    }
}
