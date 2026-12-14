package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC3752m;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.C3875a;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p096I.AbstractC0909n;
import p602x0.InterfaceC9319a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC9319a {

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3643a extends C3650e.c {
        protected C3643a(Context context) {
            super(new C3644b(context));
            m15662b(1);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3644b implements C3650e.h {

        /* JADX INFO: renamed from: a */
        private final Context f14397a;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends C3650e.i {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C3650e.i f14398a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ThreadPoolExecutor f14399b;

            a(C3650e.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f14398a = iVar;
                this.f14399b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.C3650e.i
            /* JADX INFO: renamed from: a */
            public void mo15615a(Throwable th) {
                try {
                    this.f14398a.mo15615a(th);
                } finally {
                    this.f14399b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.C3650e.i
            /* JADX INFO: renamed from: b */
            public void mo15616b(C3658m c3658m) {
                try {
                    this.f14398a.mo15616b(c3658m);
                } finally {
                    this.f14399b.shutdown();
                }
            }
        }

        C3644b(Context context) {
            this.f14397a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C3650e.h
        /* JADX INFO: renamed from: a */
        public void mo15613a(final C3650e.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorM15618b = AbstractC3647b.m15618b("EmojiCompatInitializer");
            threadPoolExecutorM15618b.execute(new Runnable() { // from class: androidx.emoji2.text.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14439a.m15614c(iVar, threadPoolExecutorM15618b);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: c */
        public void m15614c(C3650e.i iVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C3655j c3655jM15621a = AbstractC3648c.m15621a(this.f14397a);
                if (c3655jM15621a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c3655jM15621a.m15691c(threadPoolExecutor);
                c3655jM15621a.m15661a().mo15613a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th) {
                iVar.mo15615a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class RunnableC3645c implements Runnable {
        RunnableC3645c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC0909n.m3462a("EmojiCompat.EmojiCompatInitializer.run");
                if (C3650e.m15641i()) {
                    C3650e.m15637c().m15647l();
                }
            } finally {
                AbstractC0909n.m3463b();
            }
        }
    }

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: a */
    public List mo15607a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean mo15608b(Context context) {
        C3650e.m15640h(new C3643a(context));
        m15610d(context);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: d */
    void m15610d(Context context) {
        final AbstractC3745f lifecycle = ((InterfaceC3752m) C3875a.m17457e(context).m17461f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.mo16258a(new DefaultLifecycleObserver() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(InterfaceC3752m interfaceC3752m) {
                EmojiCompatInitializer.this.m15611e();
                lifecycle.mo16261d(this);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    void m15611e() {
        AbstractC3647b.m15619c().postDelayed(new RunnableC3645c(), 500L);
    }
}
