package p474m9;

import java.io.IOException;

/* JADX INFO: renamed from: m9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8298k extends IOException {

    /* JADX INFO: renamed from: a */
    private InterfaceC8303p f31432a;

    public C8298k(String str) {
        super(str);
        this.f31432a = null;
    }

    /* JADX INFO: renamed from: b */
    static C8298k m35727b() {
        return new C8298k("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    static C8298k m35728c() {
        return new C8298k("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    static C8298k m35729d() {
        return new C8298k("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    static C8298k m35730e() {
        return new C8298k("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    static C8298k m35731f() {
        return new C8298k("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    static C8298k m35732g() {
        return new C8298k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    static C8298k m35733h() {
        return new C8298k("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: j */
    static C8298k m35734j() {
        return new C8298k("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: k */
    static C8298k m35735k() {
        return new C8298k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC8303p m35736a() {
        return this.f31432a;
    }

    /* JADX INFO: renamed from: i */
    public C8298k m35737i(InterfaceC8303p interfaceC8303p) {
        this.f31432a = interfaceC8303p;
        return this;
    }
}
