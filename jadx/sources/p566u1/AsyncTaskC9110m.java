package p566u1;

import android.os.AsyncTask;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: u1.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncTaskC9110m extends AsyncTask {

    /* JADX INFO: renamed from: a */
    private final String f34254a;

    /* JADX INFO: renamed from: b */
    private final File f34255b;

    /* JADX INFO: renamed from: c */
    private final a f34256c;

    /* JADX INFO: renamed from: u1.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo39194a(File file);
    }

    public AsyncTaskC9110m(String uriStr, File destFile, a onSuccess) {
        Intrinsics.checkNotNullParameter(uriStr, "uriStr");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.f34254a = uriStr;
        this.f34255b = destFile;
        this.f34256c = onSuccess;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Boolean] */
    /* JADX INFO: renamed from: a */
    public Boolean m39192a(String... args) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(args, "args");
                try {
                    URL url = new URL(this.f34254a);
                    int contentLength = url.openConnection().getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(url.openStream());
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f34255b));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    this = Boolean.TRUE;
                    return this;
                } catch (Exception unused) {
                    this = Boolean.FALSE;
                    return this;
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m39193b(boolean z10) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (!C7754a.m33777c(this) && z10) {
                try {
                    this.f34256c.mo39194a(this.f34255b);
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                }
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Boolean, java.lang.Object] */
    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                this = m39192a((String[]) objArr);
                return this;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                m39193b(((Boolean) obj).booleanValue());
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }
}
