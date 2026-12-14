package io.sentry.android.replay;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: io.sentry.android.replay.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7337v {

    /* JADX INFO: renamed from: a */
    public static final C7337v f28857a = new C7337v();

    /* JADX INFO: renamed from: b */
    private static final Lazy f28858b;

    /* JADX INFO: renamed from: c */
    private static final Lazy f28859c;

    /* JADX INFO: renamed from: d */
    private static final Lazy f28860d;

    /* JADX INFO: renamed from: e */
    public static final int f28861e;

    /* JADX INFO: renamed from: io.sentry.android.replay.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f28862a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() throws NoSuchFieldException {
            Class clsM31816c = C7337v.f28857a.m31816c();
            if (clsM31816c == null) {
                return null;
            }
            Field declaredField = clsM31816c.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            return declaredField;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f28863a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke() {
            try {
                return Class.forName("android.view.WindowManagerGlobal");
            } catch (Throwable th) {
                Log.w("WindowManagerSpy", th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.v$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f28864a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Method method;
            Class clsM31816c = C7337v.f28857a.m31816c();
            if (clsM31816c == null || (method = clsM31816c.getMethod("getInstance", null)) == null) {
                return null;
            }
            return method.invoke(null, null);
        }
    }

    static {
        EnumC8205j enumC8205j = EnumC8205j.NONE;
        f28858b = AbstractC8202g.m35229b(enumC8205j, b.f28863a);
        f28859c = AbstractC8202g.m35229b(enumC8205j, c.f28864a);
        f28860d = AbstractC8202g.m35229b(enumC8205j, a.f28862a);
        f28861e = 8;
    }

    private C7337v() {
    }

    /* JADX INFO: renamed from: b */
    private final Field m31815b() {
        return (Field) f28860d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final Class m31816c() {
        return (Class) f28858b.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final Object m31817d() {
        return f28859c.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m31818e(Function1 swap) {
        Field fieldM31815b;
        Intrinsics.checkNotNullParameter(swap, "swap");
        try {
            Object objM31817d = m31817d();
            if (objM31817d == null || (fieldM31815b = f28857a.m31815b()) == null) {
                return;
            }
            Object obj = fieldM31815b.get(objM31817d);
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }");
            fieldM31815b.set(objM31817d, swap.invoke((ArrayList) obj));
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
        }
    }
}
