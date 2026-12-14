package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3637v extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a */
    private InterfaceC3588J f14378a;

    /* JADX INFO: renamed from: b */
    private boolean f14379b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends C3637v {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String str) {
            super(str);
        }
    }

    public C3637v(String str) {
        super(str);
        this.f14378a = null;
    }

    /* JADX INFO: renamed from: b */
    static C3637v m15588b() {
        return new C3637v("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    static C3637v m15589c() {
        return new C3637v("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    static C3637v m15590d() {
        return new C3637v("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    static a m15591e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    static C3637v m15592f() {
        return new C3637v("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    static C3637v m15593g() {
        return new C3637v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    static C3637v m15594h() {
        return new C3637v("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    static C3637v m15595i() {
        return new C3637v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* JADX INFO: renamed from: l */
    static C3637v m15596l() {
        return new C3637v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    static C3637v m15597m() {
        return new C3637v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    boolean m15598a() {
        return this.f14379b;
    }

    /* JADX INFO: renamed from: j */
    void m15599j() {
        this.f14379b = true;
    }

    /* JADX INFO: renamed from: k */
    public C3637v m15600k(InterfaceC3588J interfaceC3588J) {
        this.f14378a = interfaceC3588J;
        return this;
    }

    public C3637v(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f14378a = null;
    }
}
