package com.google.common.util.concurrent;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ExecutorC5474K implements Executor {

    /* JADX INFO: renamed from: f */
    private static final Logger f21721f = Logger.getLogger(ExecutorC5474K.class.getName());

    /* JADX INFO: renamed from: a */
    private final Executor f21722a;

    /* JADX INFO: renamed from: b */
    private final Deque f21723b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private c f21724c = c.IDLE;

    /* JADX INFO: renamed from: d */
    private long f21725d = 0;

    /* JADX INFO: renamed from: e */
    private final b f21726e = new b(this, null);

    /* JADX INFO: renamed from: com.google.common.util.concurrent.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f21727a;

        a(ExecutorC5474K executorC5474K, Runnable runnable) {
            this.f21727a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21727a.run();
        }

        public String toString() {
            return this.f21727a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.K$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        Runnable f21728a;

        private b() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r9.f21728a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            r4 = com.google.common.util.concurrent.ExecutorC5474K.f21721f;
            r5 = java.util.logging.Level.SEVERE;
            r6 = java.lang.String.valueOf(r9.f21728a);
            r8 = new java.lang.StringBuilder(r6.length() + 35);
            r8.append("Exception while executing runnable ");
            r8.append(r6);
            r4.log(r5, r8.toString(), (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
        
            r9.f21728a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m24079a() {
            Runnable runnable;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (ExecutorC5474K.this.f21723b) {
                        if (z10) {
                            runnable = (Runnable) ExecutorC5474K.this.f21723b.poll();
                            this.f21728a = runnable;
                            if (runnable == null) {
                                ExecutorC5474K.this.f21724c = c.IDLE;
                            }
                        } else {
                            c cVar = ExecutorC5474K.this.f21724c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                ExecutorC5474K.m24077e(ExecutorC5474K.this);
                                ExecutorC5474K.this.f21724c = cVar2;
                                z10 = true;
                                runnable = (Runnable) ExecutorC5474K.this.f21723b.poll();
                                this.f21728a = runnable;
                                if (runnable == null) {
                                    ExecutorC5474K.this.f21724c = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                    this.f21728a = null;
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            Thread.currentThread().interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m24079a();
            } catch (Error e10) {
                synchronized (ExecutorC5474K.this.f21723b) {
                    ExecutorC5474K.this.f21724c = c.IDLE;
                    throw e10;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f21728a;
            if (runnable != null) {
                String strValueOf = String.valueOf(runnable);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 34);
                sb2.append("SequentialExecutorWorker{running=");
                sb2.append(strValueOf);
                sb2.append("}");
                return sb2.toString();
            }
            String strValueOf2 = String.valueOf(ExecutorC5474K.this.f21724c);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 32);
            sb3.append("SequentialExecutorWorker{state=");
            sb3.append(strValueOf2);
            sb3.append("}");
            return sb3.toString();
        }

        /* synthetic */ b(ExecutorC5474K executorC5474K, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.K$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    ExecutorC5474K(Executor executor) {
        this.f21722a = (Executor) AbstractC8985n.m38504j(executor);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ long m24077e(ExecutorC5474K executorC5474K) {
        long j10 = executorC5474K.f21725d;
        executorC5474K.f21725d = 1 + j10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        AbstractC8985n.m38504j(runnable);
        synchronized (this.f21723b) {
            c cVar2 = this.f21724c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f21725d;
                a aVar = new a(this, runnable);
                this.f21723b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f21724c = cVar3;
                try {
                    this.f21722a.execute(this.f21726e);
                    if (this.f21724c != cVar3) {
                        return;
                    }
                    synchronized (this.f21723b) {
                        try {
                            if (this.f21725d == j10 && this.f21724c == cVar3) {
                                this.f21724c = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f21723b) {
                        try {
                            c cVar4 = this.f21724c;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f21723b.removeLastOccurrence(aVar)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            this.f21723b.add(runnable);
        }
    }

    public String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String strValueOf = String.valueOf(this.f21722a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 32);
        sb2.append("SequentialExecutor@");
        sb2.append(iIdentityHashCode);
        sb2.append("{");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
