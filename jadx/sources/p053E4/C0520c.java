package p053E4;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: renamed from: E4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0520c {

    /* JADX INFO: renamed from: c */
    private static final C0520c f1701c = new a().m2093a();

    /* JADX INFO: renamed from: a */
    private final long f1702a;

    /* JADX INFO: renamed from: b */
    private final b f1703b;

    /* JADX INFO: renamed from: E4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f1704a = 0;

        /* JADX INFO: renamed from: b */
        private b f1705b = b.REASON_UNKNOWN;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C0520c m2093a() {
            return new C0520c(this.f1704a, this.f1705b);
        }

        /* JADX INFO: renamed from: b */
        public a m2094b(long j10) {
            this.f1704a = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m2095c(b bVar) {
            this.f1705b = bVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: E4.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: a */
        private final int f1714a;

        b(int i10) {
            this.f1714a = i10;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f1714a;
        }
    }

    C0520c(long j10, b bVar) {
        this.f1702a = j10;
        this.f1703b = bVar;
    }

    /* JADX INFO: renamed from: c */
    public static a m2090c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public long m2091a() {
        return this.f1702a;
    }

    /* JADX INFO: renamed from: b */
    public b m2092b() {
        return this.f1703b;
    }
}
