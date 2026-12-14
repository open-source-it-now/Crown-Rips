package p303Z2;

import com.facebook.imagepipeline.nativecode.C4377c;
import kotlin.jvm.internal.Intrinsics;
import p039D2.C0434c;
import p147M2.AbstractC1516z;

/* JADX INFO: renamed from: Z2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3123f implements InterfaceC3121d {

    /* JADX INFO: renamed from: a */
    private final int f11149a;

    /* JADX INFO: renamed from: b */
    private final boolean f11150b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3121d f11151c;

    /* JADX INFO: renamed from: d */
    private final Integer f11152d;

    /* JADX INFO: renamed from: e */
    private final boolean f11153e;

    public C3123f(int i10, boolean z10, InterfaceC3121d interfaceC3121d, Integer num, boolean z11) {
        this.f11149a = i10;
        this.f11150b = z10;
        this.f11151c = interfaceC3121d;
        this.f11152d = num;
        this.f11153e = z11;
    }

    /* JADX INFO: renamed from: a */
    private final InterfaceC3120c m12177a(C0434c c0434c, boolean z10) {
        InterfaceC3121d interfaceC3121d = this.f11151c;
        if (interfaceC3121d != null) {
            return interfaceC3121d.createImageTranscoder(c0434c, z10);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final InterfaceC3120c m12178b(C0434c c0434c, boolean z10) {
        Integer num = this.f11152d;
        if (num == null) {
            return null;
        }
        if (num != null && num.intValue() == 0) {
            return m12179c(c0434c, z10);
        }
        if (num == null || num.intValue() != 1) {
            throw new IllegalArgumentException("Invalid ImageTranscoderType");
        }
        return m12180d(c0434c, z10);
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC3120c m12179c(C0434c c0434c, boolean z10) {
        return C4377c.m19459a(this.f11149a, this.f11150b, this.f11153e).createImageTranscoder(c0434c, z10);
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC3120c m12180d(C0434c c0434c, boolean z10) {
        InterfaceC3120c interfaceC3120cCreateImageTranscoder = new C3125h(this.f11149a).createImageTranscoder(c0434c, z10);
        Intrinsics.checkNotNullExpressionValue(interfaceC3120cCreateImageTranscoder, "createImageTranscoder(...)");
        return interfaceC3120cCreateImageTranscoder;
    }

    @Override // p303Z2.InterfaceC3121d
    public InterfaceC3120c createImageTranscoder(C0434c imageFormat, boolean z10) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        InterfaceC3120c interfaceC3120cM12177a = m12177a(imageFormat, z10);
        if (interfaceC3120cM12177a == null) {
            interfaceC3120cM12177a = m12178b(imageFormat, z10);
        }
        if (interfaceC3120cM12177a == null && AbstractC1516z.m5754a()) {
            interfaceC3120cM12177a = m12179c(imageFormat, z10);
        }
        return interfaceC3120cM12177a == null ? m12180d(imageFormat, z10) : interfaceC3120cM12177a;
    }
}
