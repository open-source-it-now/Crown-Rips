package p365e2;

import android.graphics.drawable.Animatable;
import kotlin.jvm.internal.Intrinsics;
import p340c2.C4067c;

/* JADX INFO: renamed from: e2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6103a extends C4067c {

    /* JADX INFO: renamed from: b */
    private final InterfaceC6104b f23097b;

    /* JADX INFO: renamed from: c */
    private long f23098c = -1;

    /* JADX INFO: renamed from: d */
    private long f23099d = -1;

    public C6103a(InterfaceC6104b interfaceC6104b) {
        this.f23097b = interfaceC6104b;
    }

    @Override // p340c2.C4067c, p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: f */
    public void mo18453f(String id, Object obj, Animatable animatable) {
        Intrinsics.checkNotNullParameter(id, "id");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f23099d = jCurrentTimeMillis;
        InterfaceC6104b interfaceC6104b = this.f23097b;
        if (interfaceC6104b != null) {
            interfaceC6104b.mo25527a(jCurrentTimeMillis - this.f23098c);
        }
    }

    @Override // p340c2.C4067c, p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: p */
    public void mo18459p(String id, Object obj) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.f23098c = System.currentTimeMillis();
    }
}
