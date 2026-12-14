package p546s5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: s5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC8973b implements Iterator {

    /* JADX INFO: renamed from: a */
    private b f33703a = b.NOT_READY;

    /* JADX INFO: renamed from: b */
    private Object f33704b;

    /* JADX INFO: renamed from: s5.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33705a;

        static {
            int[] iArr = new int[b.values().length];
            f33705a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33705a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: s5.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC8973b() {
    }

    /* JADX INFO: renamed from: d */
    private boolean m38461d() {
        this.f33703a = b.FAILED;
        this.f33704b = mo38462b();
        if (this.f33703a == b.DONE) {
            return false;
        }
        this.f33703a = b.READY;
        return true;
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo38462b();

    /* JADX INFO: renamed from: c */
    protected final Object m38463c() {
        this.f33703a = b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC8985n.m38510p(this.f33703a != b.FAILED);
        int i10 = a.f33705a[this.f33703a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return m38461d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f33703a = b.NOT_READY;
        Object objM38484a = AbstractC8980i.m38484a(this.f33704b);
        this.f33704b = null;
        return objM38484a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
