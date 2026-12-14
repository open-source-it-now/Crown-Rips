package com.facebook.imagepipeline.nativecode;

import p039D2.C0433b;
import p039D2.C0434c;
import p303Z2.InterfaceC3120c;
import p303Z2.InterfaceC3121d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NativeJpegTranscoderFactory implements InterfaceC3121d {

    /* JADX INFO: renamed from: a */
    private final int f17684a;

    /* JADX INFO: renamed from: b */
    private final boolean f17685b;

    /* JADX INFO: renamed from: c */
    private final boolean f17686c;

    public NativeJpegTranscoderFactory(int i10, boolean z10, boolean z11) {
        this.f17684a = i10;
        this.f17685b = z10;
        this.f17686c = z11;
    }

    @Override // p303Z2.InterfaceC3121d
    public InterfaceC3120c createImageTranscoder(C0434c c0434c, boolean z10) {
        if (c0434c != C0433b.f1495b) {
            return null;
        }
        return new NativeJpegTranscoder(z10, this.f17684a, this.f17685b, this.f17686c);
    }
}
