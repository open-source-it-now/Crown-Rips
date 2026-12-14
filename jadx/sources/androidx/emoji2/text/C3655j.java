package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p024C.AbstractC0238q;
import p096I.AbstractC0909n;
import p108J.AbstractC1020j;
import p108J.C1016f;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.emoji2.text.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3655j extends C3650e.c {

    /* JADX INFO: renamed from: k */
    private static final a f14463k = new a();

    /* JADX INFO: renamed from: androidx.emoji2.text.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public Typeface m15692a(Context context, AbstractC1020j.b bVar) {
            return AbstractC1020j.m3907a(context, null, new AbstractC1020j.b[]{bVar});
        }

        /* JADX INFO: renamed from: b */
        public AbstractC1020j.a m15693b(Context context, C1016f c1016f) {
            return AbstractC1020j.m3908b(context, null, c1016f);
        }

        /* JADX INFO: renamed from: c */
        public void m15694c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.emoji2.text.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements C3650e.h {

        /* JADX INFO: renamed from: a */
        private final Context f14464a;

        /* JADX INFO: renamed from: b */
        private final C1016f f14465b;

        /* JADX INFO: renamed from: c */
        private final a f14466c;

        /* JADX INFO: renamed from: d */
        private final Object f14467d = new Object();

        /* JADX INFO: renamed from: e */
        private Handler f14468e;

        /* JADX INFO: renamed from: f */
        private Executor f14469f;

        /* JADX INFO: renamed from: g */
        private ThreadPoolExecutor f14470g;

        /* JADX INFO: renamed from: h */
        C3650e.i f14471h;

        /* JADX INFO: renamed from: i */
        private ContentObserver f14472i;

        /* JADX INFO: renamed from: j */
        private Runnable f14473j;

        b(Context context, C1016f c1016f, a aVar) {
            AbstractC1455f.m5378h(context, "Context cannot be null");
            AbstractC1455f.m5378h(c1016f, "FontRequest cannot be null");
            this.f14464a = context.getApplicationContext();
            this.f14465b = c1016f;
            this.f14466c = aVar;
        }

        /* JADX INFO: renamed from: b */
        private void m15695b() {
            synchronized (this.f14467d) {
                try {
                    this.f14471h = null;
                    ContentObserver contentObserver = this.f14472i;
                    if (contentObserver != null) {
                        this.f14466c.m15694c(this.f14464a, contentObserver);
                        this.f14472i = null;
                    }
                    Handler handler = this.f14468e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f14473j);
                    }
                    this.f14468e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f14470g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f14469f = null;
                    this.f14470g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private AbstractC1020j.b m15696e() {
            try {
                AbstractC1020j.a aVarM15693b = this.f14466c.m15693b(this.f14464a, this.f14465b);
                if (aVarM15693b.m3914e() == 0) {
                    AbstractC1020j.b[] bVarArrM3912c = aVarM15693b.m3912c();
                    if (bVarArrM3912c == null || bVarArrM3912c.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrM3912c[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarM15693b.m3914e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.C3650e.h
        /* JADX INFO: renamed from: a */
        public void mo15613a(C3650e.i iVar) {
            AbstractC1455f.m5378h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f14467d) {
                this.f14471h = iVar;
            }
            m15698d();
        }

        /* JADX INFO: renamed from: c */
        void m15697c() {
            synchronized (this.f14467d) {
                try {
                    if (this.f14471h == null) {
                        return;
                    }
                    try {
                        AbstractC1020j.b bVarM15696e = m15696e();
                        int iM3917b = bVarM15696e.m3917b();
                        if (iM3917b == 2) {
                            synchronized (this.f14467d) {
                            }
                        }
                        if (iM3917b != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM3917b + ")");
                        }
                        try {
                            AbstractC0909n.m3462a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM15692a = this.f14466c.m15692a(this.f14464a, bVarM15696e);
                            ByteBuffer byteBufferM945a = AbstractC0238q.m945a(this.f14464a, null, bVarM15696e.m3920e());
                            if (byteBufferM945a == null || typefaceM15692a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            C3658m c3658mM15709b = C3658m.m15709b(typefaceM15692a, byteBufferM945a);
                            AbstractC0909n.m3463b();
                            synchronized (this.f14467d) {
                                try {
                                    C3650e.i iVar = this.f14471h;
                                    if (iVar != null) {
                                        iVar.mo15616b(c3658mM15709b);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            m15695b();
                        } catch (Throwable th2) {
                            AbstractC0909n.m3463b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f14467d) {
                            try {
                                C3650e.i iVar2 = this.f14471h;
                                if (iVar2 != null) {
                                    iVar2.mo15615a(th3);
                                }
                                m15695b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m15698d() {
            synchronized (this.f14467d) {
                try {
                    if (this.f14471h == null) {
                        return;
                    }
                    if (this.f14469f == null) {
                        ThreadPoolExecutor threadPoolExecutorM15618b = AbstractC3647b.m15618b("emojiCompat");
                        this.f14470g = threadPoolExecutorM15618b;
                        this.f14469f = threadPoolExecutorM15618b;
                    }
                    this.f14469f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f14474a.m15697c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m15699f(Executor executor) {
            synchronized (this.f14467d) {
                this.f14469f = executor;
            }
        }
    }

    public C3655j(Context context, C1016f c1016f) {
        super(new b(context, c1016f, f14463k));
    }

    /* JADX INFO: renamed from: c */
    public C3655j m15691c(Executor executor) {
        ((b) m15661a()).m15699f(executor);
        return this;
    }
}
