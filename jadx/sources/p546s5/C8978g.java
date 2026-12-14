package p546s5;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: s5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8978g {

    /* JADX INFO: renamed from: a */
    private final String f33715a;

    private C8978g(String str) {
        this.f33715a = (String) AbstractC8985n.m38504j(str);
    }

    /* JADX INFO: renamed from: f */
    public static C8978g m38472f(String str) {
        return new C8978g(str);
    }

    /* JADX INFO: renamed from: a */
    public Appendable m38473a(Appendable appendable, Iterator it) throws IOException {
        AbstractC8985n.m38504j(appendable);
        if (it.hasNext()) {
            appendable.append(m38478g(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f33715a);
                appendable.append(m38478g(it.next()));
            }
        }
        return appendable;
    }

    /* JADX INFO: renamed from: b */
    public final StringBuilder m38474b(StringBuilder sb2, Iterable iterable) {
        return m38475c(sb2, iterable.iterator());
    }

    /* JADX INFO: renamed from: c */
    public final StringBuilder m38475c(StringBuilder sb2, Iterator it) {
        try {
            m38473a(sb2, it);
            return sb2;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m38476d(Iterable iterable) {
        return m38477e(iterable.iterator());
    }

    /* JADX INFO: renamed from: e */
    public final String m38477e(Iterator it) {
        return m38475c(new StringBuilder(), it).toString();
    }

    /* JADX INFO: renamed from: g */
    CharSequence m38478g(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
