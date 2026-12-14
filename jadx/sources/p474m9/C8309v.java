package p474m9;

import java.util.List;

/* JADX INFO: renamed from: m9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8309v extends RuntimeException {

    /* JADX INFO: renamed from: a */
    private final List f31470a;

    public C8309v(InterfaceC8303p interfaceC8303p) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f31470a = null;
    }

    /* JADX INFO: renamed from: a */
    public C8298k m35792a() {
        return new C8298k(getMessage());
    }
}
