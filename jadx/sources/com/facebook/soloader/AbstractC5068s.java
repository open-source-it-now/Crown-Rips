package com.facebook.soloader;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import okhttp3.internal.p502ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.soloader.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5068s {

    /* JADX INFO: renamed from: com.facebook.soloader.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class a extends UnsatisfiedLinkError {
        a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m22195a(InterfaceC5057h interfaceC5057h) {
        return interfaceC5057h instanceof C5058i ? m22197c((C5058i) interfaceC5057h) : m22196b(interfaceC5057h);
    }

    /* JADX INFO: renamed from: b */
    private static String[] m22196b(InterfaceC5057h interfaceC5057h) {
        long jM22198d;
        long jM22201g;
        long jM22201g2;
        long j10;
        long jM22201g3;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jM22201g4 = m22201g(interfaceC5057h, byteBufferAllocate, 0L);
        if (jM22201g4 != 1179403647) {
            throw new a("file is not ELF: magic is 0x" + Long.toHexString(jM22201g4) + ", it should be " + Long.toHexString(1179403647L));
        }
        boolean z10 = m22202h(interfaceC5057h, byteBufferAllocate, 4L) == 1;
        long j11 = 5;
        if (m22202h(interfaceC5057h, byteBufferAllocate, 5L) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        long jM22201g5 = z10 ? m22201g(interfaceC5057h, byteBufferAllocate, 28L) : m22198d(interfaceC5057h, byteBufferAllocate, 32L);
        long jM22200f = z10 ? m22200f(interfaceC5057h, byteBufferAllocate, 44L) : m22200f(interfaceC5057h, byteBufferAllocate, 56L);
        int iM22200f = m22200f(interfaceC5057h, byteBufferAllocate, z10 ? 42L : 54L);
        boolean z11 = z10;
        long j12 = 40;
        if (jM22200f == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            long jM22201g6 = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, 32L) : m22198d(interfaceC5057h, byteBufferAllocate, 40L);
            jM22200f = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, jM22201g6 + 28) : m22201g(interfaceC5057h, byteBufferAllocate, jM22201g6 + 44);
        }
        long j13 = jM22201g5;
        long j14 = 0;
        while (true) {
            if (j14 >= jM22200f) {
                jM22198d = 0;
                break;
            }
            if ((z11 ? m22201g(interfaceC5057h, byteBufferAllocate, j13) : m22201g(interfaceC5057h, byteBufferAllocate, j13)) == 2) {
                if (!z11) {
                    jM22198d = m22198d(interfaceC5057h, byteBufferAllocate, j13 + 8);
                    break;
                }
                jM22198d = m22201g(interfaceC5057h, byteBufferAllocate, j13 + 4);
                break;
            }
            j13 += (long) iM22200f;
            j14++;
            j12 = j12;
        }
        long j15 = j12;
        if (jM22198d == 0) {
            throw new a("ELF file does not contain dynamic linking information");
        }
        long j16 = jM22198d;
        long jM22201g7 = 0;
        int i10 = 0;
        while (true) {
            long jM22201g8 = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, j16) : m22198d(interfaceC5057h, byteBufferAllocate, j16);
            long j17 = j11;
            if (jM22201g8 == 1) {
                if (i10 == Integer.MAX_VALUE) {
                    throw new a("malformed DT_NEEDED section");
                }
                i10++;
            } else if (jM22201g8 == j17) {
                jM22201g7 = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, j16 + 4) : m22198d(interfaceC5057h, byteBufferAllocate, j16 + 8);
            }
            j16 += z11 ? 8L : 16L;
            if (jM22201g8 == 0) {
                if (jM22201g7 == 0) {
                    throw new a("Dynamic section string-table not found");
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= jM22200f) {
                        jM22201g = 0;
                        break;
                    }
                    if (z11) {
                        j10 = jM22201g5;
                        jM22201g3 = m22201g(interfaceC5057h, byteBufferAllocate, j10);
                    } else {
                        j10 = jM22201g5;
                        jM22201g3 = m22201g(interfaceC5057h, byteBufferAllocate, j10);
                    }
                    if (jM22201g3 == 1) {
                        long jM22201g9 = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, j10 + 8) : m22198d(interfaceC5057h, byteBufferAllocate, j10 + 16);
                        long jM22201g10 = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, j10 + 20) : m22198d(interfaceC5057h, byteBufferAllocate, j10 + j15);
                        if (jM22201g9 <= jM22201g7 && jM22201g7 < jM22201g9 + jM22201g10) {
                            jM22201g = (z11 ? m22201g(interfaceC5057h, byteBufferAllocate, j10 + 4) : m22198d(interfaceC5057h, byteBufferAllocate, j10 + 8)) + (jM22201g7 - jM22201g9);
                            break;
                        }
                    } else {
                        jM22200f = jM22200f;
                    }
                    jM22201g5 = j10 + ((long) iM22200f);
                    i11++;
                    jM22200f = jM22200f;
                }
                if (jM22201g == 0) {
                    throw new a("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i10];
                int i12 = 0;
                do {
                    jM22201g2 = z11 ? m22201g(interfaceC5057h, byteBufferAllocate, jM22198d) : m22198d(interfaceC5057h, byteBufferAllocate, jM22198d);
                    if (jM22201g2 == 1) {
                        strArr[i12] = m22199e(interfaceC5057h, byteBufferAllocate, (z11 ? m22201g(interfaceC5057h, byteBufferAllocate, jM22198d + 4) : m22198d(interfaceC5057h, byteBufferAllocate, jM22198d + 8)) + jM22201g);
                        if (i12 == Integer.MAX_VALUE) {
                            throw new a("malformed DT_NEEDED section");
                        }
                        i12++;
                    }
                    jM22198d += z11 ? 8L : 16L;
                } while (jM22201g2 != 0);
                if (i12 == i10) {
                    return strArr;
                }
                throw new a("malformed DT_NEEDED section");
            }
            j11 = j17;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String[] m22197c(C5058i c5058i) throws ClosedByInterruptException {
        int i10 = 0;
        while (true) {
            try {
                return m22196b(c5058i);
            } catch (ClosedByInterruptException e10) {
                i10++;
                if (i10 > 4) {
                    throw e10;
                }
                Thread.interrupted();
                AbstractC5065p.m22183c("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e10);
                c5058i.m22173c();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static long m22198d(InterfaceC5057h interfaceC5057h, ByteBuffer byteBuffer, long j10) {
        m22203i(interfaceC5057h, byteBuffer, 8, j10);
        return byteBuffer.getLong();
    }

    /* JADX INFO: renamed from: e */
    private static String m22199e(InterfaceC5057h interfaceC5057h, ByteBuffer byteBuffer, long j10) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short sM22202h = m22202h(interfaceC5057h, byteBuffer, j10);
            if (sM22202h == 0) {
                return sb2.toString();
            }
            sb2.append((char) sM22202h);
            j10 = j11;
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m22200f(InterfaceC5057h interfaceC5057h, ByteBuffer byteBuffer, long j10) {
        m22203i(interfaceC5057h, byteBuffer, 2, j10);
        return byteBuffer.getShort() & 65535;
    }

    /* JADX INFO: renamed from: g */
    private static long m22201g(InterfaceC5057h interfaceC5057h, ByteBuffer byteBuffer, long j10) {
        m22203i(interfaceC5057h, byteBuffer, 4, j10);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    /* JADX INFO: renamed from: h */
    private static short m22202h(InterfaceC5057h interfaceC5057h, ByteBuffer byteBuffer, long j10) {
        m22203i(interfaceC5057h, byteBuffer, 1, j10);
        return (short) (byteBuffer.get() & 255);
    }

    /* JADX INFO: renamed from: i */
    private static void m22203i(InterfaceC5057h interfaceC5057h, ByteBuffer byteBuffer, int i10, long j10) {
        int iMo22172r0;
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        while (byteBuffer.remaining() > 0 && (iMo22172r0 = interfaceC5057h.mo22172r0(byteBuffer, j10)) != -1) {
            j10 += (long) iMo22172r0;
        }
        if (byteBuffer.remaining() > 0) {
            throw new a("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
