package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.collection.C3488b;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.emoji2.text.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3650e {

    /* JADX INFO: renamed from: o */
    private static final Object f14405o = new Object();

    /* JADX INFO: renamed from: p */
    private static final Object f14406p = new Object();

    /* JADX INFO: renamed from: q */
    private static volatile C3650e f14407q;

    /* JADX INFO: renamed from: b */
    private final Set f14409b;

    /* JADX INFO: renamed from: e */
    private final b f14412e;

    /* JADX INFO: renamed from: f */
    final h f14413f;

    /* JADX INFO: renamed from: g */
    private final j f14414g;

    /* JADX INFO: renamed from: h */
    final boolean f14415h;

    /* JADX INFO: renamed from: i */
    final boolean f14416i;

    /* JADX INFO: renamed from: j */
    final int[] f14417j;

    /* JADX INFO: renamed from: k */
    private final boolean f14418k;

    /* JADX INFO: renamed from: l */
    private final int f14419l;

    /* JADX INFO: renamed from: m */
    private final int f14420m;

    /* JADX INFO: renamed from: n */
    private final e f14421n;

    /* JADX INFO: renamed from: a */
    private final ReadWriteLock f14408a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    private volatile int f14410c = 3;

    /* JADX INFO: renamed from: d */
    private final Handler f14411d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: androidx.emoji2.text.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends b {

        /* JADX INFO: renamed from: b */
        private volatile C3653h f14422b;

        /* JADX INFO: renamed from: c */
        private volatile C3658m f14423c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9554a extends i {
            C9554a() {
            }

            @Override // androidx.emoji2.text.C3650e.i
            /* JADX INFO: renamed from: a */
            public void mo15615a(Throwable th) {
                a.this.f14425a.m15648n(th);
            }

            @Override // androidx.emoji2.text.C3650e.i
            /* JADX INFO: renamed from: b */
            public void mo15616b(C3658m c3658m) {
                a.this.m15660d(c3658m);
            }
        }

        a(C3650e c3650e) {
            super(c3650e);
        }

        @Override // androidx.emoji2.text.C3650e.b
        /* JADX INFO: renamed from: a */
        void mo15657a() {
            try {
                this.f14425a.f14413f.mo15613a(new C9554a());
            } catch (Throwable th) {
                this.f14425a.m15648n(th);
            }
        }

        @Override // androidx.emoji2.text.C3650e.b
        /* JADX INFO: renamed from: b */
        CharSequence mo15658b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f14422b.m15675h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.C3650e.b
        /* JADX INFO: renamed from: c */
        void mo15659c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f14423c.m15712e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f14425a.f14415h);
        }

        /* JADX INFO: renamed from: d */
        void m15660d(C3658m c3658m) {
            if (c3658m == null) {
                this.f14425a.m15648n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f14423c = c3658m;
            C3658m c3658m2 = this.f14423c;
            j jVar = this.f14425a.f14414g;
            e eVar = this.f14425a.f14421n;
            C3650e c3650e = this.f14425a;
            this.f14422b = new C3653h(c3658m2, jVar, eVar, c3650e.f14416i, c3650e.f14417j, AbstractC3652g.m15664a());
            this.f14425a.m15649o();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: a */
        final C3650e f14425a;

        b(C3650e c3650e) {
            this.f14425a = c3650e;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo15657a();

        /* JADX INFO: renamed from: b */
        abstract CharSequence mo15658b(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        /* JADX INFO: renamed from: c */
        abstract void mo15659c(EditorInfo editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        final h f14426a;

        /* JADX INFO: renamed from: b */
        j f14427b;

        /* JADX INFO: renamed from: c */
        boolean f14428c;

        /* JADX INFO: renamed from: d */
        boolean f14429d;

        /* JADX INFO: renamed from: e */
        int[] f14430e;

        /* JADX INFO: renamed from: f */
        Set f14431f;

        /* JADX INFO: renamed from: g */
        boolean f14432g;

        /* JADX INFO: renamed from: h */
        int f14433h = -16711936;

        /* JADX INFO: renamed from: i */
        int f14434i = 0;

        /* JADX INFO: renamed from: j */
        e f14435j = new C3649d();

        protected c(h hVar) {
            AbstractC1455f.m5378h(hVar, "metadataLoader cannot be null.");
            this.f14426a = hVar;
        }

        /* JADX INFO: renamed from: a */
        protected final h m15661a() {
            return this.f14426a;
        }

        /* JADX INFO: renamed from: b */
        public c m15662b(int i10) {
            this.f14434i = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d implements j {
        @Override // androidx.emoji2.text.C3650e.j
        /* JADX INFO: renamed from: a */
        public AbstractC3654i mo15663a(C3660o c3660o) {
            return new C3661p(c3660o);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo15634a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g implements Runnable {

        /* JADX INFO: renamed from: a */
        private final List f14436a;

        /* JADX INFO: renamed from: b */
        private final Throwable f14437b;

        /* JADX INFO: renamed from: c */
        private final int f14438c;

        g(f fVar, int i10) {
            this(Arrays.asList((f) AbstractC1455f.m5378h(fVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f14436a.size();
            int i10 = 0;
            if (this.f14438c != 1) {
                while (i10 < size) {
                    ((f) this.f14436a.get(i10)).mo13647a(this.f14437b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((f) this.f14436a.get(i10)).mo13648b();
                    i10++;
                }
            }
        }

        g(Collection collection, int i10) {
            this(collection, i10, null);
        }

        g(Collection collection, int i10, Throwable th) {
            AbstractC1455f.m5378h(collection, "initCallbacks cannot be null");
            this.f14436a = new ArrayList(collection);
            this.f14438c = i10;
            this.f14437b = th;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo15613a(i iVar);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class i {
        /* JADX INFO: renamed from: a */
        public abstract void mo15615a(Throwable th);

        /* JADX INFO: renamed from: b */
        public abstract void mo15616b(C3658m c3658m);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface j {
        /* JADX INFO: renamed from: a */
        AbstractC3654i mo15663a(C3660o c3660o);
    }

    private C3650e(c cVar) {
        this.f14415h = cVar.f14428c;
        this.f14416i = cVar.f14429d;
        this.f14417j = cVar.f14430e;
        this.f14418k = cVar.f14432g;
        this.f14419l = cVar.f14433h;
        this.f14413f = cVar.f14426a;
        this.f14420m = cVar.f14434i;
        this.f14421n = cVar.f14435j;
        C3488b c3488b = new C3488b();
        this.f14409b = c3488b;
        j jVar = cVar.f14427b;
        this.f14414g = jVar == null ? new d() : jVar;
        Set set = cVar.f14431f;
        if (set != null && !set.isEmpty()) {
            c3488b.addAll(cVar.f14431f);
        }
        this.f14412e = new a(this);
        m15643m();
    }

    /* JADX INFO: renamed from: c */
    public static C3650e m15637c() {
        C3650e c3650e;
        synchronized (f14405o) {
            c3650e = f14407q;
            AbstractC1455f.m5379i(c3650e != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c3650e;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m15638f(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return C3653h.m15668b(inputConnection, editable, i10, i11, z10);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m15639g(Editable editable, int i10, KeyEvent keyEvent) {
        return C3653h.m15669c(editable, i10, keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public static C3650e m15640h(c cVar) {
        C3650e c3650e;
        C3650e c3650e2 = f14407q;
        if (c3650e2 != null) {
            return c3650e2;
        }
        synchronized (f14405o) {
            try {
                c3650e = f14407q;
                if (c3650e == null) {
                    c3650e = new C3650e(cVar);
                    f14407q = c3650e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3650e;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m15641i() {
        return f14407q != null;
    }

    /* JADX INFO: renamed from: k */
    private boolean m15642k() {
        return m15645e() == 1;
    }

    /* JADX INFO: renamed from: m */
    private void m15643m() {
        this.f14408a.writeLock().lock();
        try {
            if (this.f14420m == 0) {
                this.f14410c = 0;
            }
            this.f14408a.writeLock().unlock();
            if (m15645e() == 0) {
                this.f14412e.mo15657a();
            }
        } catch (Throwable th) {
            this.f14408a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public int m15644d() {
        return this.f14419l;
    }

    /* JADX INFO: renamed from: e */
    public int m15645e() {
        this.f14408a.readLock().lock();
        try {
            return this.f14410c;
        } finally {
            this.f14408a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m15646j() {
        return this.f14418k;
    }

    /* JADX INFO: renamed from: l */
    public void m15647l() {
        AbstractC1455f.m5379i(this.f14420m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m15642k()) {
            return;
        }
        this.f14408a.writeLock().lock();
        try {
            if (this.f14410c == 0) {
                this.f14408a.writeLock().unlock();
                return;
            }
            this.f14410c = 0;
            this.f14408a.writeLock().unlock();
            this.f14412e.mo15657a();
        } catch (Throwable th) {
            this.f14408a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    void m15648n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f14408a.writeLock().lock();
        try {
            this.f14410c = 2;
            arrayList.addAll(this.f14409b);
            this.f14409b.clear();
            this.f14408a.writeLock().unlock();
            this.f14411d.post(new g(arrayList, this.f14410c, th));
        } catch (Throwable th2) {
            this.f14408a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    void m15649o() {
        ArrayList arrayList = new ArrayList();
        this.f14408a.writeLock().lock();
        try {
            this.f14410c = 1;
            arrayList.addAll(this.f14409b);
            this.f14409b.clear();
            this.f14408a.writeLock().unlock();
            this.f14411d.post(new g(arrayList, this.f14410c));
        } catch (Throwable th) {
            this.f14408a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m15650p(CharSequence charSequence) {
        return m15651q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m15651q(CharSequence charSequence, int i10, int i11) {
        return m15652r(charSequence, i10, i11, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m15652r(CharSequence charSequence, int i10, int i11, int i12) {
        return m15653s(charSequence, i10, i11, i12, 0);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m15653s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        AbstractC1455f.m5379i(m15642k(), "Not initialized yet");
        AbstractC1455f.m5375e(i10, "start cannot be negative");
        AbstractC1455f.m5375e(i11, "end cannot be negative");
        AbstractC1455f.m5375e(i12, "maxEmojiCount cannot be negative");
        AbstractC1455f.m5372b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        AbstractC1455f.m5372b(i10 <= charSequence.length(), "start should be < than charSequence length");
        AbstractC1455f.m5372b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f14415h : false;
        } else {
            z10 = true;
        }
        return this.f14412e.mo15658b(charSequence, i10, i11, i12, z10);
    }

    /* JADX INFO: renamed from: t */
    public void m15654t(f fVar) {
        AbstractC1455f.m5378h(fVar, "initCallback cannot be null");
        this.f14408a.writeLock().lock();
        try {
            if (this.f14410c == 1 || this.f14410c == 2) {
                this.f14411d.post(new g(fVar, this.f14410c));
            } else {
                this.f14409b.add(fVar);
            }
        } finally {
            this.f14408a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m15655u(f fVar) {
        AbstractC1455f.m5378h(fVar, "initCallback cannot be null");
        this.f14408a.writeLock().lock();
        try {
            this.f14409b.remove(fVar);
        } finally {
            this.f14408a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m15656v(EditorInfo editorInfo) {
        if (!m15642k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f14412e.mo15659c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class f {
        /* JADX INFO: renamed from: a */
        public void mo13647a(Throwable th) {
        }

        /* JADX INFO: renamed from: b */
        public void mo13648b() {
        }
    }
}
