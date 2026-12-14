package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p350d0.C5962b;

/* JADX INFO: renamed from: androidx.emoji2.text.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3657l {

    /* JADX INFO: renamed from: androidx.emoji2.text.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements c {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f14475a;

        a(ByteBuffer byteBuffer) {
            this.f14475a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.AbstractC3657l.c
        /* JADX INFO: renamed from: a */
        public int mo15704a() {
            return this.f14475a.getInt();
        }

        @Override // androidx.emoji2.text.AbstractC3657l.c
        /* JADX INFO: renamed from: b */
        public void mo15705b(int i10) {
            ByteBuffer byteBuffer = this.f14475a;
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // androidx.emoji2.text.AbstractC3657l.c
        /* JADX INFO: renamed from: c */
        public long mo15706c() {
            return AbstractC3657l.m15702c(this.f14475a.getInt());
        }

        @Override // androidx.emoji2.text.AbstractC3657l.c
        public long getPosition() {
            return this.f14475a.position();
        }

        @Override // androidx.emoji2.text.AbstractC3657l.c
        public int readUnsignedShort() {
            return AbstractC3657l.m15703d(this.f14475a.getShort());
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final long f14476a;

        /* JADX INFO: renamed from: b */
        private final long f14477b;

        b(long j10, long j11) {
            this.f14476a = j10;
            this.f14477b = j11;
        }

        /* JADX INFO: renamed from: a */
        long m15707a() {
            return this.f14476a;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface c {
        /* JADX INFO: renamed from: a */
        int mo15704a();

        /* JADX INFO: renamed from: b */
        void mo15705b(int i10);

        /* JADX INFO: renamed from: c */
        long mo15706c();

        long getPosition();

        int readUnsignedShort();
    }

    /* JADX INFO: renamed from: a */
    private static b m15700a(c cVar) throws IOException {
        long jMo15706c;
        cVar.mo15705b(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.mo15705b(6);
        int i10 = 0;
        while (true) {
            if (i10 >= unsignedShort) {
                jMo15706c = -1;
                break;
            }
            int iMo15704a = cVar.mo15704a();
            cVar.mo15705b(4);
            jMo15706c = cVar.mo15706c();
            cVar.mo15705b(4);
            if (1835365473 == iMo15704a) {
                break;
            }
            i10++;
        }
        if (jMo15706c != -1) {
            cVar.mo15705b((int) (jMo15706c - cVar.getPosition()));
            cVar.mo15705b(12);
            long jMo15706c2 = cVar.mo15706c();
            for (int i11 = 0; i11 < jMo15706c2; i11++) {
                int iMo15704a2 = cVar.mo15704a();
                long jMo15706c3 = cVar.mo15706c();
                long jMo15706c4 = cVar.mo15706c();
                if (1164798569 == iMo15704a2 || 1701669481 == iMo15704a2) {
                    return new b(jMo15706c3 + jMo15706c, jMo15706c4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX INFO: renamed from: b */
    static C5962b m15701b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m15700a(new a(byteBufferDuplicate)).m15707a());
        return C5962b.m25419h(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: c */
    static long m15702c(int i10) {
        return ((long) i10) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    static int m15703d(short s10) {
        return s10 & 65535;
    }
}
