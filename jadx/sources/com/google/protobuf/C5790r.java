package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5790r extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a */
    private InterfaceC5746D f22394a;

    /* JADX INFO: renamed from: b */
    private boolean f22395b;

    /* JADX INFO: renamed from: com.google.protobuf.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends C5790r {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String str) {
            super(str);
        }
    }

    public C5790r(String str) {
        super(str);
        this.f22394a = null;
    }

    /* JADX INFO: renamed from: b */
    static C5790r m24964b() {
        return new C5790r("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    static C5790r m24965c() {
        return new C5790r("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    static C5790r m24966d() {
        return new C5790r("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    static a m24967e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    static C5790r m24968f() {
        return new C5790r("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    static C5790r m24969g() {
        return new C5790r("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    static C5790r m24970h() {
        return new C5790r("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    static C5790r m24971i() {
        return new C5790r("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* JADX INFO: renamed from: l */
    static C5790r m24972l() {
        return new C5790r("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    static C5790r m24973m() {
        return new C5790r("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    boolean m24974a() {
        return this.f22395b;
    }

    /* JADX INFO: renamed from: j */
    void m24975j() {
        this.f22395b = true;
    }

    /* JADX INFO: renamed from: k */
    public C5790r m24976k(InterfaceC5746D interfaceC5746D) {
        this.f22394a = interfaceC5746D;
        return this;
    }

    public C5790r(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f22394a = null;
    }
}
