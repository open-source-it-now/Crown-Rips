package p156N;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.sequences.Sequence;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: N.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1627c0 {

    /* JADX INFO: renamed from: N.c0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Sequence {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f5382a;

        a(ViewGroup viewGroup) {
            this.f5382a = viewGroup;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return AbstractC1627c0.m6244b(this.f5382a);
        }
    }

    /* JADX INFO: renamed from: N.c0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private int f5383a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f5384b;

        b(ViewGroup viewGroup) {
            this.f5384b = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f5384b;
            int i10 = this.f5383a;
            this.f5383a = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5383a < this.f5384b.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f5384b;
            int i10 = this.f5383a - 1;
            this.f5383a = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Sequence m6243a(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    /* JADX INFO: renamed from: b */
    public static final Iterator m6244b(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
