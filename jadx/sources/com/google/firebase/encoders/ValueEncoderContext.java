package com.google.firebase.encoders;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface ValueEncoderContext {
    ValueEncoderContext add(double d10);

    ValueEncoderContext add(float f10);

    ValueEncoderContext add(int i10);

    ValueEncoderContext add(long j10);

    ValueEncoderContext add(String str);

    ValueEncoderContext add(boolean z10);

    ValueEncoderContext add(byte[] bArr);
}
