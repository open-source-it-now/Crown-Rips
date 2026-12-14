package p364e1;

import com.google.android.gms.common.ConnectionResult;
import java.io.EOFException;
import okio.C8549h;
import okio.C8552k;
import okio.InterfaceC8551j;

/* JADX INFO: renamed from: e1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C6102e extends AbstractC6100c {

    /* JADX INFO: renamed from: t */
    private static final C8552k f23086t = C8552k.m37000e("'\\");

    /* JADX INFO: renamed from: u */
    private static final C8552k f23087u = C8552k.m37000e("\"\\");

    /* JADX INFO: renamed from: v */
    private static final C8552k f23088v = C8552k.m37000e("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: w */
    private static final C8552k f23089w = C8552k.m37000e("\n\r");

    /* JADX INFO: renamed from: x */
    private static final C8552k f23090x = C8552k.m37000e("*/");

    /* JADX INFO: renamed from: n */
    private final InterfaceC8551j f23091n;

    /* JADX INFO: renamed from: o */
    private final C8549h f23092o;

    /* JADX INFO: renamed from: p */
    private int f23093p = 0;

    /* JADX INFO: renamed from: q */
    private long f23094q;

    /* JADX INFO: renamed from: r */
    private int f23095r;

    /* JADX INFO: renamed from: s */
    private String f23096s;

    C6102e(InterfaceC8551j interfaceC8551j) {
        if (interfaceC8551j == null) {
            throw new NullPointerException("source == null");
        }
        this.f23091n = interfaceC8551j;
        this.f23092o = interfaceC8551j.mo36858J();
        m25868j(6);
    }

    /* JADX INFO: renamed from: B */
    private void m25880B() throws C6099b {
        if (!this.f23071e) {
            throw m25863A("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: C0 */
    private int m25881C0(boolean z10) throws EOFException, C6099b {
        byte bM36950F;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f23091n.mo36861X0(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM36950F = this.f23092o.m36950F(i10);
                if (bM36950F == 10 || bM36950F == 32 || bM36950F == 13 || bM36950F == 9) {
                    i10 = i11;
                }
            }
            this.f23092o.skip(i10);
            if (bM36950F == 47) {
                if (this.f23091n.mo36861X0(2L)) {
                    m25880B();
                    byte bM36950F2 = this.f23092o.m36950F(1L);
                    if (bM36950F2 == 42) {
                        this.f23092o.readByte();
                        this.f23092o.readByte();
                        if (!m25892v1()) {
                            throw m25863A("Unterminated comment");
                        }
                    } else if (bM36950F2 == 47) {
                        this.f23092o.readByte();
                        this.f23092o.readByte();
                        m25883H1();
                    }
                }
                return bM36950F;
            }
            if (bM36950F != 35) {
                return bM36950F;
            }
            m25880B();
            m25883H1();
        }
    }

    /* JADX INFO: renamed from: F */
    private int m25882F() throws EOFException, C6099b {
        int[] iArr = this.f23068b;
        int i10 = this.f23067a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM25881C0 = m25881C0(true);
            this.f23092o.readByte();
            if (iM25881C0 != 44) {
                if (iM25881C0 != 59) {
                    if (iM25881C0 != 93) {
                        throw m25863A("Unterminated array");
                    }
                    this.f23093p = 4;
                    return 4;
                }
                m25880B();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iM25881C1 = m25881C0(true);
                    this.f23092o.readByte();
                    if (iM25881C1 != 44) {
                        if (iM25881C1 != 59) {
                            if (iM25881C1 != 125) {
                                throw m25863A("Unterminated object");
                            }
                            this.f23093p = 2;
                            return 2;
                        }
                        m25880B();
                    }
                }
                int iM25881C2 = m25881C0(true);
                if (iM25881C2 == 34) {
                    this.f23092o.readByte();
                    this.f23093p = 13;
                    return 13;
                }
                if (iM25881C2 == 39) {
                    this.f23092o.readByte();
                    m25880B();
                    this.f23093p = 12;
                    return 12;
                }
                if (iM25881C2 != 125) {
                    m25880B();
                    if (!m25893x0((char) iM25881C2)) {
                        throw m25863A("Expected name");
                    }
                    this.f23093p = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw m25863A("Expected name");
                }
                this.f23092o.readByte();
                this.f23093p = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM25881C3 = m25881C0(true);
                this.f23092o.readByte();
                if (iM25881C3 != 58) {
                    if (iM25881C3 != 61) {
                        throw m25863A("Expected ':'");
                    }
                    m25880B();
                    if (this.f23091n.mo36861X0(1L) && this.f23092o.m36950F(0L) == 62) {
                        this.f23092o.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (m25881C0(false) == -1) {
                    this.f23093p = 18;
                    return 18;
                }
                m25880B();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM25881C4 = m25881C0(true);
        if (iM25881C4 == 34) {
            this.f23092o.readByte();
            this.f23093p = 9;
            return 9;
        }
        if (iM25881C4 == 39) {
            m25880B();
            this.f23092o.readByte();
            this.f23093p = 8;
            return 8;
        }
        if (iM25881C4 != 44 && iM25881C4 != 59) {
            if (iM25881C4 == 91) {
                this.f23092o.readByte();
                this.f23093p = 3;
                return 3;
            }
            if (iM25881C4 != 93) {
                if (iM25881C4 == 123) {
                    this.f23092o.readByte();
                    this.f23093p = 1;
                    return 1;
                }
                int iM25888g1 = m25888g1();
                if (iM25888g1 != 0) {
                    return iM25888g1;
                }
                int iM25889k1 = m25889k1();
                if (iM25889k1 != 0) {
                    return iM25889k1;
                }
                if (!m25893x0(this.f23092o.m36950F(0L))) {
                    throw m25863A("Expected value");
                }
                m25880B();
                this.f23093p = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f23092o.readByte();
                this.f23093p = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m25863A("Unexpected value");
        }
        m25880B();
        this.f23093p = 7;
        return 7;
    }

    /* JADX INFO: renamed from: H1 */
    private void m25883H1() throws EOFException {
        long jMo36873k0 = this.f23091n.mo36873k0(f23089w);
        C8549h c8549h = this.f23092o;
        c8549h.skip(jMo36873k0 != -1 ? jMo36873k0 + 1 : c8549h.size());
    }

    /* JADX INFO: renamed from: I1 */
    private void m25884I1() throws EOFException {
        long jMo36873k0 = this.f23091n.mo36873k0(f23088v);
        C8549h c8549h = this.f23092o;
        if (jMo36873k0 == -1) {
            jMo36873k0 = c8549h.size();
        }
        c8549h.skip(jMo36873k0);
    }

    /* JADX INFO: renamed from: U */
    private int m25885U(String str, AbstractC6100c.a aVar) {
        int length = aVar.f23073a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f23073a[i10])) {
                this.f23093p = 0;
                this.f23069c[this.f23067a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Y0 */
    private String m25886Y0(C8552k c8552k) throws EOFException, C6099b {
        StringBuilder sb2 = null;
        while (true) {
            long jMo36873k0 = this.f23091n.mo36873k0(c8552k);
            if (jMo36873k0 == -1) {
                throw m25863A("Unterminated string");
            }
            if (this.f23092o.m36950F(jMo36873k0) != 92) {
                if (sb2 == null) {
                    String strM36952I1 = this.f23092o.m36952I1(jMo36873k0);
                    this.f23092o.readByte();
                    return strM36952I1;
                }
                sb2.append(this.f23092o.m36952I1(jMo36873k0));
                this.f23092o.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f23092o.m36952I1(jMo36873k0));
            this.f23092o.readByte();
            sb2.append(m25890m1());
        }
    }

    /* JADX INFO: renamed from: f1 */
    private String m25887f1() {
        long jMo36873k0 = this.f23091n.mo36873k0(f23088v);
        C8549h c8549h = this.f23092o;
        return jMo36873k0 != -1 ? c8549h.m36952I1(jMo36873k0) : c8549h.mo36875l1();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: g1 */
    private int m25888g1() throws EOFException {
        String str;
        String str2;
        int i10;
        byte bM36950F = this.f23092o.m36950F(0L);
        if (bM36950F == 116 || bM36950F == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bM36950F == 102 || bM36950F == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bM36950F != 110 && bM36950F != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f23091n.mo36861X0(i12)) {
                return 0;
            }
            byte bM36950F2 = this.f23092o.m36950F(i11);
            if (bM36950F2 != str.charAt(i11) && bM36950F2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f23091n.mo36861X0(length + 1) && m25893x0(this.f23092o.m36950F(length))) {
            return 0;
        }
        this.f23092o.skip(length);
        this.f23093p = i10;
        return i10;
    }

    /* JADX INFO: renamed from: k1 */
    private int m25889k1() throws EOFException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f23091n.mo36861X0(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bM36950F = this.f23092o.m36950F(i11);
            i10 = 0;
            if (bM36950F != 43) {
                if (bM36950F == 69 || bM36950F == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bM36950F != 45) {
                    if (bM36950F != 46) {
                        if (bM36950F < 48 || bM36950F > 57) {
                            if (!m25893x0(bM36950F)) {
                                break;
                            }
                            return 0;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j11 = -(bM36950F - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j11 == 0) {
                                return 0;
                            }
                            long j12 = (10 * j11) - ((long) (bM36950F - 48));
                            z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                            j11 = j12;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z11 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i11 = i12;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i11 = i12;
        }
        if (c10 == 2 && z10 && ((j11 != Long.MIN_VALUE || z11) && (j11 != j10 || !z11))) {
            if (!z11) {
                j11 = -j11;
            }
            this.f23094q = j11;
            this.f23092o.skip(i11);
            this.f23093p = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i10;
        }
        this.f23095r = i11;
        this.f23093p = 17;
        return 17;
    }

    /* JADX INFO: renamed from: m1 */
    private char m25890m1() throws EOFException, C6099b {
        int i10;
        if (!this.f23091n.mo36861X0(1L)) {
            throw m25863A("Unterminated escape sequence");
        }
        byte b10 = this.f23092o.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return '\r';
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.f23071e) {
                return (char) b10;
            }
            throw m25863A("Invalid escape sequence: \\" + ((char) b10));
        }
        if (!this.f23091n.mo36861X0(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m25872t());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bM36950F = this.f23092o.m36950F(i11);
            char c11 = (char) (c10 << 4);
            if (bM36950F >= 48 && bM36950F <= 57) {
                i10 = bM36950F - 48;
            } else if (bM36950F >= 97 && bM36950F <= 102) {
                i10 = bM36950F - 87;
            } else {
                if (bM36950F < 65 || bM36950F > 70) {
                    throw m25863A("\\u" + this.f23092o.m36952I1(4L));
                }
                i10 = bM36950F - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f23092o.skip(4L);
        return c10;
    }

    /* JADX INFO: renamed from: q1 */
    private void m25891q1(C8552k c8552k) throws EOFException, C6099b {
        while (true) {
            long jMo36873k0 = this.f23091n.mo36873k0(c8552k);
            if (jMo36873k0 == -1) {
                throw m25863A("Unterminated string");
            }
            if (this.f23092o.m36950F(jMo36873k0) != 92) {
                this.f23092o.skip(jMo36873k0 + 1);
                return;
            } else {
                this.f23092o.skip(jMo36873k0 + 1);
                m25890m1();
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    private boolean m25892v1() throws EOFException {
        InterfaceC8551j interfaceC8551j = this.f23091n;
        C8552k c8552k = f23090x;
        long jMo36863Z = interfaceC8551j.mo36863Z(c8552k);
        boolean z10 = jMo36863Z != -1;
        C8549h c8549h = this.f23092o;
        c8549h.skip(z10 ? jMo36863Z + ((long) c8552k.m37013x()) : c8549h.size());
        return z10;
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m25893x0(int i10) throws C6099b {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m25880B();
        return false;
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: I */
    public String mo25864I() throws EOFException, C6099b {
        String strM36952I1;
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 10) {
            strM36952I1 = m25887f1();
        } else if (iM25882F == 9) {
            strM36952I1 = m25886Y0(f23087u);
        } else if (iM25882F == 8) {
            strM36952I1 = m25886Y0(f23086t);
        } else if (iM25882F == 11) {
            strM36952I1 = this.f23096s;
            this.f23096s = null;
        } else if (iM25882F == 16) {
            strM36952I1 = Long.toString(this.f23094q);
        } else {
            if (iM25882F != 17) {
                throw new C6098a("Expected a string but was " + mo25867i() + " at path " + m25872t());
            }
            strM36952I1 = this.f23092o.m36952I1(this.f23095r);
        }
        this.f23093p = 0;
        int[] iArr = this.f23070d;
        int i10 = this.f23067a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strM36952I1;
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: O */
    public void mo25865O() throws EOFException, C6099b {
        if (this.f23072f) {
            throw new C6098a("Cannot skip unexpected " + mo25867i() + " at " + m25872t());
        }
        int i10 = 0;
        do {
            int iM25882F = this.f23093p;
            if (iM25882F == 0) {
                iM25882F = m25882F();
            }
            if (iM25882F == 3) {
                m25868j(1);
            } else {
                if (iM25882F == 1) {
                    m25868j(3);
                } else if (iM25882F == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new C6098a("Expected a value but was " + mo25867i() + " at path " + m25872t());
                    }
                    this.f23067a--;
                } else if (iM25882F == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new C6098a("Expected a value but was " + mo25867i() + " at path " + m25872t());
                    }
                    this.f23067a--;
                } else if (iM25882F == 14 || iM25882F == 10) {
                    m25884I1();
                } else if (iM25882F == 9 || iM25882F == 13) {
                    m25891q1(f23087u);
                } else if (iM25882F == 8 || iM25882F == 12) {
                    m25891q1(f23086t);
                } else if (iM25882F == 17) {
                    this.f23092o.skip(this.f23095r);
                } else if (iM25882F == 18) {
                    throw new C6098a("Expected a value but was " + mo25867i() + " at path " + m25872t());
                }
                this.f23093p = 0;
            }
            i10++;
            this.f23093p = 0;
        } while (i10 != 0);
        int[] iArr = this.f23070d;
        int i11 = this.f23067a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f23069c[i11 - 1] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.f23093p = 0;
        this.f23068b[0] = 8;
        this.f23067a = 1;
        this.f23092o.m36982h();
        this.f23091n.close();
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: g */
    public boolean mo25866g() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 5) {
            this.f23093p = 0;
            int[] iArr = this.f23070d;
            int i10 = this.f23067a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM25882F == 6) {
            this.f23093p = 0;
            int[] iArr2 = this.f23070d;
            int i11 = this.f23067a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new C6098a("Expected a boolean but was " + mo25867i() + " at path " + m25872t());
    }

    @Override // p364e1.AbstractC6100c
    public boolean hasNext() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        return (iM25882F == 2 || iM25882F == 4 || iM25882F == 18) ? false : true;
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: i */
    public AbstractC6100c.b mo25867i() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        switch (iM25882F) {
            case 1:
                return AbstractC6100c.b.BEGIN_OBJECT;
            case 2:
                return AbstractC6100c.b.END_OBJECT;
            case 3:
                return AbstractC6100c.b.BEGIN_ARRAY;
            case 4:
                return AbstractC6100c.b.END_ARRAY;
            case 5:
            case 6:
                return AbstractC6100c.b.BOOLEAN;
            case 7:
                return AbstractC6100c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC6100c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC6100c.b.NAME;
            case 16:
            case 17:
                return AbstractC6100c.b.NUMBER;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                return AbstractC6100c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // p364e1.AbstractC6100c
    public double nextDouble() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 16) {
            this.f23093p = 0;
            int[] iArr = this.f23070d;
            int i10 = this.f23067a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f23094q;
        }
        if (iM25882F == 17) {
            this.f23096s = this.f23092o.m36952I1(this.f23095r);
        } else if (iM25882F == 9) {
            this.f23096s = m25886Y0(f23087u);
        } else if (iM25882F == 8) {
            this.f23096s = m25886Y0(f23086t);
        } else if (iM25882F == 10) {
            this.f23096s = m25887f1();
        } else if (iM25882F != 11) {
            throw new C6098a("Expected a double but was " + mo25867i() + " at path " + m25872t());
        }
        this.f23093p = 11;
        try {
            double d10 = Double.parseDouble(this.f23096s);
            if (this.f23071e || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f23096s = null;
                this.f23093p = 0;
                int[] iArr2 = this.f23070d;
                int i11 = this.f23067a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new C6099b("JSON forbids NaN and infinities: " + d10 + " at path " + m25872t());
        } catch (NumberFormatException unused) {
            throw new C6098a("Expected a double but was " + this.f23096s + " at path " + m25872t());
        }
    }

    @Override // p364e1.AbstractC6100c
    public int nextInt() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 16) {
            long j10 = this.f23094q;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f23093p = 0;
                int[] iArr = this.f23070d;
                int i11 = this.f23067a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new C6098a("Expected an int but was " + this.f23094q + " at path " + m25872t());
        }
        if (iM25882F == 17) {
            this.f23096s = this.f23092o.m36952I1(this.f23095r);
        } else if (iM25882F == 9 || iM25882F == 8) {
            String strM25886Y0 = iM25882F == 9 ? m25886Y0(f23087u) : m25886Y0(f23086t);
            this.f23096s = strM25886Y0;
            try {
                int i12 = Integer.parseInt(strM25886Y0);
                this.f23093p = 0;
                int[] iArr2 = this.f23070d;
                int i13 = this.f23067a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iM25882F != 11) {
            throw new C6098a("Expected an int but was " + mo25867i() + " at path " + m25872t());
        }
        this.f23093p = 11;
        try {
            double d10 = Double.parseDouble(this.f23096s);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f23096s = null;
                this.f23093p = 0;
                int[] iArr3 = this.f23070d;
                int i15 = this.f23067a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new C6098a("Expected an int but was " + this.f23096s + " at path " + m25872t());
        } catch (NumberFormatException unused2) {
            throw new C6098a("Expected an int but was " + this.f23096s + " at path " + m25872t());
        }
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: o */
    public int mo25869o(AbstractC6100c.a aVar) throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F < 12 || iM25882F > 15) {
            return -1;
        }
        if (iM25882F == 15) {
            return m25885U(this.f23096s, aVar);
        }
        int iMo36856G1 = this.f23091n.mo36856G1(aVar.f23074b);
        if (iMo36856G1 != -1) {
            this.f23093p = 0;
            this.f23069c[this.f23067a - 1] = aVar.f23073a[iMo36856G1];
            return iMo36856G1;
        }
        String str = this.f23069c[this.f23067a - 1];
        String strMo25876z0 = mo25876z0();
        int iM25885U = m25885U(strMo25876z0, aVar);
        if (iM25885U == -1) {
            this.f23093p = 15;
            this.f23096s = strMo25876z0;
            this.f23069c[this.f23067a - 1] = str;
        }
        return iM25885U;
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: p */
    public void mo25870p() throws EOFException, C6099b {
        if (this.f23072f) {
            throw new C6098a("Cannot skip unexpected " + mo25867i() + " at " + m25872t());
        }
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 14) {
            m25884I1();
        } else if (iM25882F == 13) {
            m25891q1(f23087u);
        } else if (iM25882F == 12) {
            m25891q1(f23086t);
        } else if (iM25882F != 15) {
            throw new C6098a("Expected a name but was " + mo25867i() + " at path " + m25872t());
        }
        this.f23093p = 0;
        this.f23069c[this.f23067a - 1] = "null";
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: q */
    public void mo25871q() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F != 2) {
            throw new C6098a("Expected END_OBJECT but was " + mo25867i() + " at path " + m25872t());
        }
        int i10 = this.f23067a;
        int i11 = i10 - 1;
        this.f23067a = i11;
        this.f23069c[i11] = null;
        int[] iArr = this.f23070d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f23093p = 0;
    }

    public String toString() {
        return "JsonReader(" + this.f23091n + ")";
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: u */
    public void mo25873u() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 1) {
            m25868j(3);
            this.f23093p = 0;
            return;
        }
        throw new C6098a("Expected BEGIN_OBJECT but was " + mo25867i() + " at path " + m25872t());
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: w */
    public void mo25874w() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F != 4) {
            throw new C6098a("Expected END_ARRAY but was " + mo25867i() + " at path " + m25872t());
        }
        int i10 = this.f23067a;
        this.f23067a = i10 - 1;
        int[] iArr = this.f23070d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f23093p = 0;
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: z */
    public void mo25875z() throws EOFException, C6099b {
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 3) {
            m25868j(1);
            this.f23070d[this.f23067a - 1] = 0;
            this.f23093p = 0;
        } else {
            throw new C6098a("Expected BEGIN_ARRAY but was " + mo25867i() + " at path " + m25872t());
        }
    }

    @Override // p364e1.AbstractC6100c
    /* JADX INFO: renamed from: z0 */
    public String mo25876z0() throws EOFException, C6099b {
        String strM25886Y0;
        int iM25882F = this.f23093p;
        if (iM25882F == 0) {
            iM25882F = m25882F();
        }
        if (iM25882F == 14) {
            strM25886Y0 = m25887f1();
        } else if (iM25882F == 13) {
            strM25886Y0 = m25886Y0(f23087u);
        } else if (iM25882F == 12) {
            strM25886Y0 = m25886Y0(f23086t);
        } else {
            if (iM25882F != 15) {
                throw new C6098a("Expected a name but was " + mo25867i() + " at path " + m25872t());
            }
            strM25886Y0 = this.f23096s;
        }
        this.f23093p = 0;
        this.f23069c[this.f23067a - 1] = strM25886Y0;
        return strM25886Y0;
    }
}
