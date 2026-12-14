package p364e1;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.C8549h;
import okio.C8552k;
import okio.C8563v;
import okio.InterfaceC8550i;
import okio.InterfaceC8551j;

/* JADX INFO: renamed from: e1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6100c implements Closeable {

    /* JADX INFO: renamed from: i */
    private static final String[] f23066i = new String[128];

    /* JADX INFO: renamed from: a */
    int f23067a;

    /* JADX INFO: renamed from: b */
    int[] f23068b = new int[32];

    /* JADX INFO: renamed from: c */
    String[] f23069c = new String[32];

    /* JADX INFO: renamed from: d */
    int[] f23070d = new int[32];

    /* JADX INFO: renamed from: e */
    boolean f23071e;

    /* JADX INFO: renamed from: f */
    boolean f23072f;

    /* JADX INFO: renamed from: e1.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final String[] f23073a;

        /* JADX INFO: renamed from: b */
        final C8563v f23074b;

        private a(String[] strArr, C8563v c8563v) {
            this.f23073a = strArr;
            this.f23074b = c8563v;
        }

        /* JADX INFO: renamed from: a */
        public static a m25877a(String... strArr) {
            try {
                C8552k[] c8552kArr = new C8552k[strArr.length];
                C8549h c8549h = new C8549h();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    AbstractC6100c.m25862v(c8549h, strArr[i10]);
                    c8549h.readByte();
                    c8552kArr[i10] = c8549h.mo36860R0();
                }
                return new a((String[]) strArr.clone(), C8563v.m37059n(c8552kArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: renamed from: e1.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f23066i[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f23066i;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    AbstractC6100c() {
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC6100c m25861h(InterfaceC8551j interfaceC8551j) {
        return new C6102e(interfaceC8551j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: v */
    public static void m25862v(InterfaceC8550i interfaceC8550i, String str) {
        String str2;
        String[] strArr = f23066i;
        interfaceC8550i.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        interfaceC8550i.mo36958N0(str, i10, i11);
                    }
                    interfaceC8550i.mo36947B0(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    interfaceC8550i.mo36958N0(str, i10, i11);
                }
                interfaceC8550i.mo36947B0(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            interfaceC8550i.mo36958N0(str, i10, length);
        }
        interfaceC8550i.writeByte(34);
    }

    /* JADX INFO: renamed from: A */
    final C6099b m25863A(String str) throws C6099b {
        throw new C6099b(str + " at path " + m25872t());
    }

    /* JADX INFO: renamed from: I */
    public abstract String mo25864I();

    /* JADX INFO: renamed from: O */
    public abstract void mo25865O();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo25866g();

    public abstract boolean hasNext();

    /* JADX INFO: renamed from: i */
    public abstract b mo25867i();

    /* JADX INFO: renamed from: j */
    final void m25868j(int i10) {
        int i11 = this.f23067a;
        int[] iArr = this.f23068b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new C6098a("Nesting too deep at " + m25872t());
            }
            this.f23068b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f23069c;
            this.f23069c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f23070d;
            this.f23070d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f23068b;
        int i12 = this.f23067a;
        this.f23067a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract double nextDouble();

    public abstract int nextInt();

    /* JADX INFO: renamed from: o */
    public abstract int mo25869o(a aVar);

    /* JADX INFO: renamed from: p */
    public abstract void mo25870p();

    /* JADX INFO: renamed from: q */
    public abstract void mo25871q();

    /* JADX INFO: renamed from: t */
    public final String m25872t() {
        return AbstractC6101d.m25879a(this.f23067a, this.f23068b, this.f23069c, this.f23070d);
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo25873u();

    /* JADX INFO: renamed from: w */
    public abstract void mo25874w();

    /* JADX INFO: renamed from: z */
    public abstract void mo25875z();

    /* JADX INFO: renamed from: z0 */
    public abstract String mo25876z0();
}
