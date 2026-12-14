package p250U9;

import java.util.Collection;
import java.util.ServiceLoader;
import kotlin.sequences.AbstractC8092j;
import p190P9.InterfaceC1950L;

/* JADX INFO: renamed from: U9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2591f {

    /* JADX INFO: renamed from: a */
    private static final Collection f9167a = AbstractC8092j.m34803Q(AbstractC8092j.m34774g(ServiceLoader.load(InterfaceC1950L.class, InterfaceC1950L.class.getClassLoader()).iterator()));

    /* JADX INFO: renamed from: a */
    public static final Collection m10063a() {
        return f9167a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m10064b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
