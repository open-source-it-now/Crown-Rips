package p104I7;

import java.nio.CharBuffer;

/* JADX INFO: renamed from: I7.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0975m extends IllegalArgumentException {
    private static final long serialVersionUID = -5222947525946866985L;

    /* JADX INFO: renamed from: a */
    private final int f3037a;

    /* JADX INFO: renamed from: b */
    private final String f3038b;

    public C0975m(String str, String str2, int i10, Throwable th) {
        super(str, th);
        this.f3037a = i10;
        this.f3038b = str2;
    }

    /* JADX INFO: renamed from: a */
    private static String m3635a(CharBuffer charBuffer) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < charBuffer.position() + charBuffer.remaining(); i10++) {
            sb2.append(charBuffer.get(i10));
        }
        return sb2.toString();
    }

    public C0975m(String str, String str2, int i10) {
        this(str, str2, i10, null);
    }

    public C0975m(String str, CharBuffer charBuffer, Throwable th) {
        this(str, m3635a(charBuffer), charBuffer.position(), th);
    }

    public C0975m(String str, CharBuffer charBuffer) {
        this(str, m3635a(charBuffer), charBuffer.position(), null);
    }
}
