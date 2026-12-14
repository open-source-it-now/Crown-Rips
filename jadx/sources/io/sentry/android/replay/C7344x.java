package io.sentry.android.replay;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: io.sentry.android.replay.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7344x {

    /* JADX INFO: renamed from: a */
    public static final C7344x f28934a = new C7344x();

    /* JADX INFO: renamed from: b */
    private static final Lazy f28935b;

    /* JADX INFO: renamed from: c */
    private static final Lazy f28936c;

    /* JADX INFO: renamed from: d */
    public static final int f28937d;

    /* JADX INFO: renamed from: io.sentry.android.replay.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f28938a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke() {
            try {
                return Class.forName("com.android.internal.policy.DecorView");
            } catch (Throwable th) {
                Log.d("WindowSpy", "Unexpected exception loading DecorView on API " + Build.VERSION.SDK_INT, th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.x$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f28939a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() {
            Class clsM31880b = C7344x.f28934a.m31880b();
            if (clsM31880b == null) {
                return null;
            }
            try {
                Field declaredField = clsM31880b.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e10) {
                Log.d("WindowSpy", "Unexpected exception retrieving " + clsM31880b + "#mWindow on API " + Build.VERSION.SDK_INT, e10);
                return null;
            }
        }
    }

    static {
        EnumC8205j enumC8205j = EnumC8205j.NONE;
        f28935b = AbstractC8202g.m35229b(enumC8205j, a.f28938a);
        f28936c = AbstractC8202g.m35229b(enumC8205j, b.f28939a);
        f28937d = 8;
    }

    private C7344x() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final Class m31880b() {
        return (Class) f28935b.getValue();
    }

    /* JADX INFO: renamed from: c */
    private final Field m31881c() {
        return (Field) f28936c.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Window m31882d(View maybeDecorView) throws IllegalAccessException {
        Field fieldM31881c;
        Intrinsics.checkNotNullParameter(maybeDecorView, "maybeDecorView");
        Class clsM31880b = m31880b();
        if (clsM31880b == null || !clsM31880b.isInstance(maybeDecorView) || (fieldM31881c = f28934a.m31881c()) == null) {
            return null;
        }
        Object obj = fieldM31881c.get(maybeDecorView);
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj;
    }
}
