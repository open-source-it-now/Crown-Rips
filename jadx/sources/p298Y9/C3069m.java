package p298Y9;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import p250U9.AbstractC2568B;

/* JADX INFO: renamed from: Y9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C3069m extends AbstractC2568B {

    /* JADX INFO: renamed from: e */
    private final /* synthetic */ AtomicReferenceArray f10964e;

    public C3069m(long j10, C3069m c3069m, int i10) {
        super(j10, c3069m, i10);
        this.f10964e = new AtomicReferenceArray(AbstractC3068l.f10963f);
    }

    @Override // p250U9.AbstractC2568B
    /* JADX INFO: renamed from: r */
    public int mo8522r() {
        return AbstractC3068l.f10963f;
    }

    @Override // p250U9.AbstractC2568B
    /* JADX INFO: renamed from: s */
    public void mo8523s(int i10, Throwable th, CoroutineContext coroutineContext) {
        m11888v().set(i10, AbstractC3068l.f10962e);
        m9996t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f9142c + ", hashCode=" + hashCode() + ']';
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ AtomicReferenceArray m11888v() {
        return this.f10964e;
    }
}
