package p366e3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: e3.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceConnectionC6118N implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f23158a;

    /* JADX INFO: renamed from: b */
    private final Handler f23159b;

    /* JADX INFO: renamed from: c */
    private b f23160c;

    /* JADX INFO: renamed from: d */
    private boolean f23161d;

    /* JADX INFO: renamed from: e */
    private Messenger f23162e;

    /* JADX INFO: renamed from: f */
    private final int f23163f;

    /* JADX INFO: renamed from: g */
    private final int f23164g;

    /* JADX INFO: renamed from: h */
    private final String f23165h;

    /* JADX INFO: renamed from: i */
    private final String f23166i;

    /* JADX INFO: renamed from: j */
    private final int f23167j;

    /* JADX INFO: renamed from: k */
    private final String f23168k;

    /* JADX INFO: renamed from: e3.N$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(message, "message");
                    AbstractServiceConnectionC6118N.this.m26024c(message);
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }
    }

    /* JADX INFO: renamed from: e3.N$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo26028a(Bundle bundle);
    }

    public AbstractServiceConnectionC6118N(Context context, int i10, int i11, int i12, String applicationId, String redirectURI, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(redirectURI, "redirectURI");
        Context applicationContext = context.getApplicationContext();
        this.f23158a = applicationContext != null ? applicationContext : context;
        this.f23163f = i10;
        this.f23164g = i11;
        this.f23165h = applicationId;
        this.f23166i = redirectURI;
        this.f23167j = i12;
        this.f23168k = str;
        this.f23159b = new a();
    }

    /* JADX INFO: renamed from: a */
    private final void m26021a(Bundle bundle) {
        if (this.f23161d) {
            this.f23161d = false;
            b bVar = this.f23160c;
            if (bVar != null) {
                bVar.mo26028a(bundle);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m26022e() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f23165h);
        String str = this.f23168k;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        String str2 = this.f23166i;
        if (str2 != null) {
            bundle.putString("com.facebook.platform.extra.REDIRECT_URI", str2);
        }
        mo26025d(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f23163f);
        messageObtain.arg1 = this.f23167j;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f23159b);
        try {
            Messenger messenger = this.f23162e;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (RemoteException unused) {
            m26021a(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26023b() {
        this.f23161d = false;
    }

    /* JADX INFO: renamed from: c */
    protected final void m26024c(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.what == this.f23164g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                m26021a(null);
            } else {
                m26021a(data);
            }
            try {
                this.f23158a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected abstract void mo26025d(Bundle bundle);

    /* JADX INFO: renamed from: f */
    public final void m26026f(b bVar) {
        this.f23160c = bVar;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26027g() {
        synchronized (this) {
            boolean z10 = false;
            if (this.f23161d) {
                return false;
            }
            if (C6117M.m26004y(this.f23167j) == -1) {
                return false;
            }
            Intent intentM25994o = C6117M.m25994o(this.f23158a);
            if (intentM25994o != null) {
                z10 = true;
                this.f23161d = true;
                this.f23158a.bindService(intentM25994o, this, 1);
            }
            return z10;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        this.f23162e = new Messenger(service);
        m26022e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f23162e = null;
        try {
            this.f23158a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        m26021a(null);
    }
}
