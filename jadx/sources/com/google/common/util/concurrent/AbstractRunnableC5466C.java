package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.google.common.util.concurrent.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractRunnableC5466C extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a */
    private static final Runnable f21712a;

    /* JADX INFO: renamed from: b */
    private static final Runnable f21713b;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.C$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a */
        private final AbstractRunnableC5466C f21714a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m24062b(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }

        public String toString() {
            return this.f21714a.toString();
        }

        private b(AbstractRunnableC5466C abstractRunnableC5466C) {
            this.f21714a = abstractRunnableC5466C;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static {
        f21712a = new c();
        f21713b = new c();
    }

    AbstractRunnableC5466C() {
    }

    /* JADX INFO: renamed from: g */
    private void m24054g(Thread thread) {
        Runnable runnable = (Runnable) get();
        b bVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof b;
            if (!z11 && runnable != f21713b) {
                break;
            }
            if (z11) {
                bVar = (b) runnable;
            }
            i10++;
            if (i10 > 1000) {
                Runnable runnable2 = f21713b;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z10 = Thread.interrupted() || z10;
                    LockSupport.park(bVar);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo24055a(Throwable th);

    /* JADX INFO: renamed from: b */
    abstract void mo24056b(Object obj);

    /* JADX INFO: renamed from: c */
    final void m24057c() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            b bVar = new b();
            bVar.m24062b(Thread.currentThread());
            if (compareAndSet(runnable, bVar)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(f21712a)) == f21713b) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    abstract boolean mo24058d();

    /* JADX INFO: renamed from: e */
    abstract Object mo24059e();

    /* JADX INFO: renamed from: f */
    abstract String mo24060f();

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo24059e = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo24058d = mo24058d();
            if (!zMo24058d) {
                try {
                    objMo24059e = mo24059e();
                } catch (Throwable th) {
                    if (!compareAndSet(threadCurrentThread, f21712a)) {
                        m24054g(threadCurrentThread);
                    }
                    if (zMo24058d) {
                        return;
                    }
                    mo24055a(th);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, f21712a)) {
                m24054g(threadCurrentThread);
            }
            if (zMo24058d) {
                return;
            }
            mo24056b(AbstractC5471H.m24070a(objMo24059e));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == f21712a) {
            string = "running=[DONE]";
        } else if (runnable instanceof b) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 21);
            sb2.append("running=[RUNNING ON ");
            sb2.append(name);
            sb2.append("]");
            string = sb2.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strMo24060f = mo24060f();
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 2 + String.valueOf(strMo24060f).length());
        sb3.append(string);
        sb3.append(", ");
        sb3.append(strMo24060f);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.C$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }
}
