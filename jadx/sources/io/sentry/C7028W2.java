package io.sentry;

import io.sentry.exception.C7416a;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7559l;
import io.sentry.protocol.C7569s;
import io.sentry.util.AbstractC7706w;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.sentry.W2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7028W2 {

    /* JADX INFO: renamed from: a */
    private final C6919A3 f27792a;

    public C7028W2(C6919A3 c6919a3) {
        this.f27792a = (C6919A3) AbstractC7706w.m33458c(c6919a3, "The SentryStackTraceFactory is required.");
    }

    /* JADX INFO: renamed from: c */
    private C7569s m30790c(Throwable th, C7559l c7559l, Long l10, List list, boolean z10) {
        Package r10 = th.getClass().getPackage();
        String name = th.getClass().getName();
        C7569s c7569s = new C7569s();
        String message = th.getMessage();
        if (r10 != null) {
            name = name.replace(r10.getName() + ".", "");
        }
        String name2 = r10 != null ? r10.getName() : null;
        if (list != null && !list.isEmpty()) {
            C7538C c7538c = new C7538C(list);
            if (z10) {
                c7538c.m32587i(Boolean.TRUE);
            }
            c7569s.m32942n(c7538c);
        }
        c7569s.m32943o(l10);
        c7569s.m32944p(name);
        c7569s.m32940l(c7559l);
        c7569s.m32941m(name2);
        c7569s.m32946r(message);
        return c7569s;
    }

    /* JADX INFO: renamed from: e */
    private List m30791e(Deque deque) {
        return new ArrayList(deque);
    }

    /* JADX INFO: renamed from: a */
    Deque m30792a(Throwable th) {
        return m30793b(th, new AtomicInteger(-1), new HashSet(), new ArrayDeque(), null);
    }

    /* JADX INFO: renamed from: b */
    Deque m30793b(Throwable th, AtomicInteger atomicInteger, HashSet hashSet, Deque deque, String str) {
        C7559l c7559l;
        Thread threadCurrentThread;
        Throwable th2;
        boolean zM32131d;
        String str2 = str;
        int i10 = atomicInteger.get();
        Throwable cause = th;
        while (cause != null) {
            HashSet hashSet2 = hashSet;
            if (!hashSet2.add(cause)) {
                break;
            }
            if (str2 == null) {
                str2 = "chained";
            }
            int i11 = 0;
            if (cause instanceof C7416a) {
                C7416a c7416a = (C7416a) cause;
                c7559l = c7416a.m32128a();
                Throwable thM32130c = c7416a.m32130c();
                threadCurrentThread = c7416a.m32129b();
                zM32131d = c7416a.m32131d();
                th2 = thM32130c;
            } else {
                c7559l = new C7559l();
                threadCurrentThread = Thread.currentThread();
                th2 = cause;
                zM32131d = false;
            }
            C7559l c7559l2 = c7559l;
            deque.addFirst(m30790c(th2, c7559l2, Long.valueOf(threadCurrentThread.getId()), this.f27792a.m30242a(th2.getStackTrace(), Boolean.FALSE.equals(c7559l2.m32841l())), zM32131d));
            if (c7559l2.m32840k() == null) {
                c7559l2.m32847r(str2);
            }
            if (atomicInteger.get() >= 0) {
                c7559l2.m32845p(Integer.valueOf(i10));
            }
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            c7559l2.m32842m(Integer.valueOf(iIncrementAndGet));
            Throwable[] suppressed = th2.getSuppressed();
            if (suppressed != null && suppressed.length > 0) {
                int length = suppressed.length;
                while (i11 < length) {
                    m30793b(suppressed[i11], atomicInteger, hashSet2, deque, "suppressed");
                    i11++;
                    hashSet2 = hashSet;
                    deque = deque;
                }
            }
            cause = th2.getCause();
            str2 = null;
            i10 = iIncrementAndGet;
        }
        return deque;
    }

    /* JADX INFO: renamed from: d */
    public List m30794d(Throwable th) {
        return m30791e(m30792a(th));
    }

    /* JADX INFO: renamed from: f */
    public List m30795f(C7539D c7539d, C7559l c7559l, Throwable th) {
        C7538C c7538cM32605n = c7539d.m32605n();
        if (c7538cM32605n == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(m30790c(th, c7559l, c7539d.m32603l(), c7538cM32605n.m32583e(), true));
        return arrayList;
    }
}
