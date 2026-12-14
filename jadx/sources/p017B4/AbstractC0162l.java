package p017B4;

import com.google.firebase.encoders.proto.ProtobufEncoder;

/* JADX INFO: renamed from: B4.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0162l {

    /* JADX INFO: renamed from: a */
    private static final ProtobufEncoder f608a = ProtobufEncoder.builder().configureWith(C0151a.f541a).build();

    /* JADX INFO: renamed from: a */
    public static byte[] m680a(Object obj) {
        return f608a.encode(obj);
    }
}
