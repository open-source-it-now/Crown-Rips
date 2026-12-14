package p516q0;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import p541s0.AbstractC8902b;
import p541s0.AbstractC8903c;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;
import p589w0.C9285a;

/* JADX INFO: renamed from: q0.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8680v implements InterfaceC9094h, InterfaceC8665g {

    /* JADX INFO: renamed from: a */
    private final Context f32660a;

    /* JADX INFO: renamed from: b */
    private final String f32661b;

    /* JADX INFO: renamed from: c */
    private final File f32662c;

    /* JADX INFO: renamed from: d */
    private final Callable f32663d;

    /* JADX INFO: renamed from: e */
    private final int f32664e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC9094h f32665f;

    /* JADX INFO: renamed from: i */
    private C8664f f32666i;

    /* JADX INFO: renamed from: n */
    private boolean f32667n;

    public C8680v(Context context, String str, File file, Callable callable, int i10, InterfaceC9094h delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f32660a = context;
        this.f32661b = str;
        this.f32662c = file;
        this.f32663d = callable;
        this.f32664e = i10;
        this.f32665f = delegate;
    }

    /* JADX INFO: renamed from: g */
    private final void m37360g(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f32661b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f32660a.getAssets().open(this.f32661b));
            Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.f32662c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f32662c).getChannel();
            Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable callable = this.f32663d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
                Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(inputStream)");
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File intermediateFile = File.createTempFile("room-copy-helper", ".tmp", this.f32660a.getCacheDir());
        intermediateFile.deleteOnExit();
        FileChannel output = new FileOutputStream(intermediateFile).getChannel();
        Intrinsics.checkNotNullExpressionValue(output, "output");
        AbstractC8903c.m38043a(readableByteChannelNewChannel, output);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        Intrinsics.checkNotNullExpressionValue(intermediateFile, "intermediateFile");
        m37361h(intermediateFile, z10);
        if (intermediateFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    /* JADX INFO: renamed from: h */
    private final void m37361h(File file, boolean z10) {
        C8664f c8664f = this.f32666i;
        if (c8664f == null) {
            Intrinsics.m34635t("databaseConfiguration");
            c8664f = null;
        }
        c8664f.getClass();
    }

    /* JADX INFO: renamed from: j */
    private final void m37362j(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databaseFile = this.f32660a.getDatabasePath(databaseName);
        C8664f c8664f = this.f32666i;
        C8664f c8664f2 = null;
        if (c8664f == null) {
            Intrinsics.m34635t("databaseConfiguration");
            c8664f = null;
        }
        C9285a c9285a = new C9285a(databaseName, this.f32660a.getFilesDir(), c8664f.f32572s);
        try {
            C9285a.m39777c(c9285a, false, 1, null);
            if (!databaseFile.exists()) {
                try {
                    Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                    m37360g(databaseFile, z10);
                    c9285a.m39779d();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                int iM38042c = AbstractC8902b.m38042c(databaseFile);
                if (iM38042c == this.f32664e) {
                    c9285a.m39779d();
                    return;
                }
                C8664f c8664f3 = this.f32666i;
                if (c8664f3 == null) {
                    Intrinsics.m34635t("databaseConfiguration");
                } else {
                    c8664f2 = c8664f3;
                }
                if (c8664f2.m37285a(iM38042c, this.f32664e)) {
                    c9285a.m39779d();
                    return;
                }
                if (this.f32660a.deleteDatabase(databaseName)) {
                    try {
                        m37360g(databaseFile, z10);
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                c9285a.m39779d();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
                c9285a.m39779d();
                return;
            }
        } catch (Throwable th) {
            c9285a.m39779d();
            throw th;
        }
        c9285a.m39779d();
        throw th;
    }

    @Override // p565u0.InterfaceC9094h
    /* JADX INFO: renamed from: D0 */
    public InterfaceC9093g mo37245D0() {
        if (!this.f32667n) {
            m37362j(true);
            this.f32667n = true;
        }
        return mo37246c().mo37245D0();
    }

    @Override // p516q0.InterfaceC8665g
    /* JADX INFO: renamed from: c */
    public InterfaceC9094h mo37246c() {
        return this.f32665f;
    }

    @Override // p565u0.InterfaceC9094h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        mo37246c().close();
        this.f32667n = false;
    }

    @Override // p565u0.InterfaceC9094h
    public String getDatabaseName() {
        return mo37246c().getDatabaseName();
    }

    /* JADX INFO: renamed from: i */
    public final void m37363i(C8664f databaseConfiguration) {
        Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
        this.f32666i = databaseConfiguration;
    }

    @Override // p565u0.InterfaceC9094h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        mo37246c().setWriteAheadLoggingEnabled(z10);
    }
}
