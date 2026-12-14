package com.google.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5765X extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* JADX INFO: renamed from: a */
    private final List f22245a;

    public C5765X(InterfaceC5746D interfaceC5746D) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f22245a = null;
    }

    /* JADX INFO: renamed from: a */
    public C5790r m24633a() {
        return new C5790r(getMessage());
    }
}
