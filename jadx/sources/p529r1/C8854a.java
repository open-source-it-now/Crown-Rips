package p529r1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: r1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8854a {

    /* JADX INFO: renamed from: a */
    public static final C8854a f33139a = new C8854a();

    /* JADX INFO: renamed from: b */
    private static final String f33140b;

    /* JADX INFO: renamed from: c */
    private static final Lazy f33141c;

    /* JADX INFO: renamed from: d */
    private static final AtomicBoolean f33142d;

    /* JADX INFO: renamed from: r1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f33143a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return Executors.newCachedThreadPool();
        }
    }

    static {
        String string = C8854a.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "GpsTopicsManager::class.java.toString()");
        f33140b = string;
        f33141c = AbstractC8202g.m35228a(a.f33143a);
        f33142d = new AtomicBoolean(false);
    }

    private C8854a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m37864a() {
        if (C7754a.m33777c(C8854a.class)) {
            return;
        }
        try {
            f33142d.set(true);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8854a.class);
        }
    }
}
