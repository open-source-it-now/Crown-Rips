package p546s5;

/* JADX INFO: renamed from: s5.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8993v {
    private static final AbstractC8993v SYSTEM_TICKER = new a();

    /* JADX INFO: renamed from: s5.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8993v {
        a() {
        }

        @Override // p546s5.AbstractC8993v
        public long read() {
            return AbstractC8984m.m38494f();
        }
    }

    protected AbstractC8993v() {
    }

    public static AbstractC8993v systemTicker() {
        return SYSTEM_TICKER;
    }

    public abstract long read();
}
