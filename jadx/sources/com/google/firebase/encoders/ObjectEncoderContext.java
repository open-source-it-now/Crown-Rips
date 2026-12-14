package com.google.firebase.encoders;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface ObjectEncoderContext {
    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d10);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, float f10);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, int i10);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, long j10);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, boolean z10);

    @Deprecated
    ObjectEncoderContext add(String str, double d10);

    @Deprecated
    ObjectEncoderContext add(String str, int i10);

    @Deprecated
    ObjectEncoderContext add(String str, long j10);

    @Deprecated
    ObjectEncoderContext add(String str, Object obj);

    @Deprecated
    ObjectEncoderContext add(String str, boolean z10);

    ObjectEncoderContext inline(Object obj);

    ObjectEncoderContext nested(FieldDescriptor fieldDescriptor);

    ObjectEncoderContext nested(String str);
}
