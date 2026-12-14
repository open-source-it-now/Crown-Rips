package p259V6;

import com.facebook.react.bridge.Promise;
import expo.modules.kotlin.exception.CodedException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p523q7.C8751I;

/* JADX INFO: renamed from: V6.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2685m implements InterfaceC2691s {

    /* JADX INFO: renamed from: a */
    private final Promise f9488a;

    public C2685m(Promise bridgePromise) {
        Intrinsics.checkNotNullParameter(bridgePromise, "bridgePromise");
        this.f9488a = bridgePromise;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: b */
    public void mo10386b() {
        InterfaceC2691s.a.m10441b(this);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: c */
    public void mo10387c(boolean z10) {
        InterfaceC2691s.a.m10447h(this, z10);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: d */
    public void mo10388d(int i10) {
        InterfaceC2691s.a.m10444e(this, i10);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: e */
    public void mo10389e(double d10) {
        InterfaceC2691s.a.m10442c(this, d10);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: f */
    public void mo10390f(float f10) {
        InterfaceC2691s.a.m10443d(this, f10);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: g */
    public void mo10391g(CodedException codedException) {
        InterfaceC2691s.a.m10440a(this, codedException);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: h */
    public void mo10392h(Map map) {
        InterfaceC2691s.a.m10446g(this, map);
    }

    @Override // p259V6.InterfaceC2691s
    public void reject(String str, String str2, Throwable th) {
        this.f9488a.reject(str, str2, th);
    }

    @Override // p259V6.InterfaceC2691s
    public void resolve(String str) {
        InterfaceC2691s.a.m10445f(this, str);
    }

    @Override // p259V6.InterfaceC2691s
    public void resolve(Object obj) {
        this.f9488a.resolve(C8751I.m37501b(C8751I.f32801a, obj, null, false, 6, null));
    }
}
