package p017B4;

import android.util.Base64;
import p632z4.EnumC9488e;

/* JADX INFO: renamed from: B4.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0165o {

    /* JADX INFO: renamed from: B4.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC0165o mo653a();

        /* JADX INFO: renamed from: b */
        public abstract a mo654b(String str);

        /* JADX INFO: renamed from: c */
        public abstract a mo655c(byte[] bArr);

        /* JADX INFO: renamed from: d */
        public abstract a mo656d(EnumC9488e enumC9488e);
    }

    /* JADX INFO: renamed from: a */
    public static a m683a() {
        return new C0154d.b().mo656d(EnumC9488e.DEFAULT);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo650b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo651c();

    /* JADX INFO: renamed from: d */
    public abstract EnumC9488e mo652d();

    /* JADX INFO: renamed from: e */
    public boolean m684e() {
        return mo651c() != null;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC0165o m685f(EnumC9488e enumC9488e) {
        return m683a().mo654b(mo650b()).mo656d(enumC9488e).mo655c(mo651c()).mo653a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo650b(), mo652d(), mo651c() == null ? "" : Base64.encodeToString(mo651c(), 2));
    }
}
