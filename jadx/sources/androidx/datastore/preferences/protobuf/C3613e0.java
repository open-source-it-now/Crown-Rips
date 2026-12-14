package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3613e0 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* JADX INFO: renamed from: a */
    private final List f14158a;

    public C3613e0(InterfaceC3588J interfaceC3588J) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f14158a = null;
    }

    /* JADX INFO: renamed from: a */
    public C3637v m15080a() {
        return new C3637v(getMessage());
    }
}
