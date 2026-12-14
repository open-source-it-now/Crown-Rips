package p017B4;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p113J4.InterfaceC1062d;

/* JADX INFO: renamed from: B4.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0171u implements Closeable {

    /* JADX INFO: renamed from: B4.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        a mo661a(Context context);

        AbstractC0171u build();
    }

    AbstractC0171u() {
    }

    /* JADX INFO: renamed from: c */
    abstract InterfaceC1062d mo659c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo659c().close();
    }

    /* JADX INFO: renamed from: g */
    abstract C0170t mo660g();
}
