package p571u6;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.C3487a;
import androidx.lifecycle.AbstractC3753n;
import com.facebook.react.AbstractActivityC4776p;
import com.facebook.react.C4480G;
import com.facebook.react.C4490Q;
import com.facebook.react.C4797s;
import com.facebook.react.C5015w;
import com.facebook.react.InterfaceC5016x;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p043D6.InterfaceC0450g;
import p043D6.InterfaceC0451h;
import p043D6.InterfaceC0452i;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p190P9.C1995f0;
import p190P9.EnumC1960Q;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2033x;
import p208R3.InterfaceC2153g;
import p259V6.C2696x;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p357d7.C6027h;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.C8489f;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: u6.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9142o extends C4797s {

    /* JADX INFO: renamed from: q */
    public static final a f34312q = new a(null);

    /* JADX INFO: renamed from: r */
    private static final String f34313r = C8010F.m34599b(C4797s.class).mo2722l();

    /* JADX INFO: renamed from: f */
    private final AbstractActivityC4776p f34314f;

    /* JADX INFO: renamed from: g */
    private final boolean f34315g;

    /* JADX INFO: renamed from: h */
    private C4797s f34316h;

    /* JADX INFO: renamed from: i */
    private final List f34317i;

    /* JADX INFO: renamed from: j */
    private final List f34318j;

    /* JADX INFO: renamed from: k */
    private final C3487a f34319k;

    /* JADX INFO: renamed from: l */
    private final Lazy f34320l;

    /* JADX INFO: renamed from: m */
    private final Lazy f34321m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC2033x f34322n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC3057a f34323o;

    /* JADX INFO: renamed from: p */
    private final Lazy f34324p;

    /* JADX INFO: renamed from: u6.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: u6.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC8486c f34325a;

        b(InterfaceC8486c interfaceC8486c) {
            this.f34325a = interfaceC8486c;
        }

        @Override // java.lang.Runnable
        public final void run() throws C6027h {
            C2696x c2696x = C2696x.f9511a;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                InterfaceC8486c interfaceC8486c = this.f34325a;
                C8208m.a aVar = C8208m.f31136b;
                interfaceC8486c.resumeWith(C8208m.m35233b(Unit.f30640a));
            } else {
                String name = Thread.currentThread().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String name2 = Looper.getMainLooper().getThread().getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                throw new C6027h(name, name2);
            }
        }
    }

    /* JADX INFO: renamed from: u6.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f34326a;

        /* JADX INFO: renamed from: b */
        Object f34327b;

        /* JADX INFO: renamed from: c */
        int f34328c;

        /* JADX INFO: renamed from: d */
        private /* synthetic */ Object f34329d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Function2 f34331f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function2 function2, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34331f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            c cVar = C9142o.this.new c(this.f34331f, interfaceC8486c);
            cVar.f34329d = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1956O interfaceC1956O;
            InterfaceC3057a interfaceC3057a;
            Function2 function2;
            Throwable th;
            InterfaceC3057a interfaceC3057a2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34328c;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    interfaceC1956O = (InterfaceC1956O) this.f34329d;
                    interfaceC3057a = C9142o.this.f34323o;
                    function2 = this.f34331f;
                    this.f34329d = interfaceC1956O;
                    this.f34326a = interfaceC3057a;
                    this.f34327b = function2;
                    this.f34328c = 1;
                    if (interfaceC3057a.mo11831a(null, this) != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC3057a2 = (InterfaceC3057a) this.f34329d;
                    try {
                        AbstractC8209n.m35242b(obj);
                        Unit unit = Unit.f30640a;
                        interfaceC3057a2.mo11833c(null);
                        return Unit.f30640a;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC3057a2.mo11833c(null);
                        throw th;
                    }
                }
                function2 = (Function2) this.f34327b;
                InterfaceC3057a interfaceC3057a3 = (InterfaceC3057a) this.f34326a;
                interfaceC1956O = (InterfaceC1956O) this.f34329d;
                AbstractC8209n.m35242b(obj);
                interfaceC3057a = interfaceC3057a3;
                this.f34329d = interfaceC3057a;
                this.f34326a = null;
                this.f34327b = null;
                this.f34328c = 2;
                if (function2.invoke(interfaceC1956O, this) != objE) {
                    interfaceC3057a2 = interfaceC3057a;
                    Unit unit2 = Unit.f30640a;
                    interfaceC3057a2.mo11833c(null);
                    return Unit.f30640a;
                }
                return objE;
            } catch (Throwable th3) {
                InterfaceC3057a interfaceC3057a4 = interfaceC3057a;
                th = th3;
                interfaceC3057a2 = interfaceC3057a4;
                interfaceC3057a2.mo11833c(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: u6.o$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34332a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f34334c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34334c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new d(this.f34334c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34332a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C9142o c9142o = C9142o.this;
                String str = this.f34334c;
                this.f34332a = 1;
                if (c9142o.m39278F(str, true, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f34335a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f34336b;

        /* JADX INFO: renamed from: d */
        int f34338d;

        e(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f34336b = obj;
            this.f34338d |= Integer.MIN_VALUE;
            return C9142o.this.m39278F(null, false, this);
        }
    }

    /* JADX INFO: renamed from: u6.o$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34339a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f34341c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f34342d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Intent f34343e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i10, int i11, Intent intent, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34341c = i10;
            this.f34342d = i11;
            this.f34343e = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new f(this.f34341c, this.f34342d, this.f34343e, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((f) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34339a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34339a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            C9142o.this.m39303z().onActivityResult(this.f34341c, this.f34342d, this.f34343e);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34344a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Configuration f34346c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Configuration configuration, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34346c = configuration;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new g(this.f34346c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((g) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34344a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34344a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            C9142o.this.m39303z().onConfigurationChanged(this.f34346c);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34347a;

        h(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new h(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((h) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0097, code lost:
        
            if (r8.m39278F(r1, false, r7) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchFieldException {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34347a;
            if (i10 != 0) {
                if (i10 == 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            C9142o c9142o = C9142o.this;
            InterfaceC0451h.a aVarM39301y = c9142o.m39301y();
            this.f34347a = 1;
            if (c9142o.m39297u(aVarM39301y, this) != objE) {
            }
            return objE;
            C9142o.this.f34322n.mo7848A(Unit.f30640a);
            if (C9142o.this.isWideColorGamutEnabled()) {
                C9142o.this.f34314f.getWindow().setColorMode(1);
            }
            C5015w c5015w = new C5015w(C9142o.this.getPlainActivity(), C9142o.this.getReactHost(), C9142o.this.getMainComponentName(), C9142o.this.composeLaunchOptions());
            Field declaredField = C4797s.class.getDeclaredField("e");
            declaredField.setAccessible(true);
            declaredField.set(C9142o.this.m39303z(), c5015w);
            if (C9142o.this.getMainComponentName() != null) {
                C9142o c9142o2 = C9142o.this;
                String mainComponentName = c9142o2.getMainComponentName();
                this.f34347a = 2;
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f34349a;

        /* JADX INFO: renamed from: b */
        Object f34350b;

        /* JADX INFO: renamed from: c */
        int f34351c;

        i(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new i(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((i) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006c A[Catch: all -> 0x001b, LOOP:0: B:22:0x0066->B:24:0x006c, LOOP_END, TryCatch #2 {all -> 0x001b, blocks: (B:7:0x0017, B:21:0x005e, B:22:0x0066, B:24:0x006c, B:25:0x007a, B:27:0x0080, B:32:0x00a0, B:31:0x0099, B:30:0x008b), top: B:43:0x0017, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x001b, TryCatch #2 {all -> 0x001b, blocks: (B:7:0x0017, B:21:0x005e, B:22:0x0066, B:24:0x006c, B:25:0x007a, B:27:0x0080, B:32:0x00a0, B:31:0x0099, B:30:0x008b), top: B:43:0x0017, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC3057a interfaceC3057a;
            C9142o c9142o;
            Throwable th;
            InterfaceC3057a interfaceC3057a2;
            C9142o c9142o2;
            Iterator it;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34351c;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    interfaceC3057a = C9142o.this.f34323o;
                    c9142o = C9142o.this;
                    this.f34349a = interfaceC3057a;
                    this.f34350b = c9142o;
                    this.f34351c = 1;
                    if (interfaceC3057a.mo11831a(null, this) != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9142o2 = (C9142o) this.f34350b;
                    interfaceC3057a2 = (InterfaceC3057a) this.f34349a;
                    try {
                        AbstractC8209n.m35242b(obj);
                        it = c9142o2.f34317i.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0452i) it.next()).m1726c(c9142o2.f34314f);
                        }
                        if (c9142o2.m39301y() != null) {
                            try {
                                c9142o2.m39303z().onDestroy();
                                Unit unit = Unit.f30640a;
                            } catch (Exception e10) {
                                AbstractC7993b.m34581c(Log.e(C9142o.f34313r, "Exception occurred during onDestroy with delayed app loading", e10));
                            }
                        } else {
                            c9142o2.m39303z().onDestroy();
                        }
                        Unit unit2 = Unit.f30640a;
                        interfaceC3057a2.mo11833c(null);
                        return Unit.f30640a;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC3057a2.mo11833c(null);
                        throw th;
                    }
                }
                c9142o = (C9142o) this.f34350b;
                InterfaceC3057a interfaceC3057a3 = (InterfaceC3057a) this.f34349a;
                AbstractC8209n.m35242b(obj);
                interfaceC3057a = interfaceC3057a3;
                InterfaceC2033x interfaceC2033x = c9142o.f34322n;
                this.f34349a = interfaceC3057a;
                this.f34350b = c9142o;
                this.f34351c = 2;
                if (interfaceC2033x.await(this) != objE) {
                    interfaceC3057a2 = interfaceC3057a;
                    c9142o2 = c9142o;
                    it = c9142o2.f34317i.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC0452i) it.next()).m1726c(c9142o2.f34314f);
                    }
                    if (c9142o2.m39301y() != null) {
                        c9142o2.m39303z().onDestroy();
                        Unit unit3 = Unit.f30640a;
                    } else {
                        c9142o2.m39303z().onDestroy();
                    }
                    Unit unit4 = Unit.f30640a;
                    interfaceC3057a2.mo11833c(null);
                    return Unit.f30640a;
                }
                return objE;
            } catch (Throwable th3) {
                InterfaceC3057a interfaceC3057a4 = interfaceC3057a;
                th = th3;
                interfaceC3057a2 = interfaceC3057a4;
                interfaceC3057a2.mo11833c(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: u6.o$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class j extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34353a;

        j(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new j(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((j) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34353a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34353a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            List list = C9142o.this.f34317i;
            C9142o c9142o = C9142o.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0452i) it.next()).m1728e(c9142o.f34314f);
            }
            if (C9142o.this.m39301y() != null) {
                try {
                    C9142o.this.m39303z().onPause();
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    AbstractC7993b.m34581c(Log.e(C9142o.f34313r, "Exception occurred during onPause with delayed app loading", e10));
                }
            } else {
                C9142o.this.m39303z().onPause();
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class k extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34355a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f34357c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String[] f34358d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int[] f34359e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i10, String[] strArr, int[] iArr, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34357c = i10;
            this.f34358d = strArr;
            this.f34359e = iArr;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new k(this.f34357c, this.f34358d, this.f34359e, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((k) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34355a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34355a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            C9142o.this.m39303z().onRequestPermissionsResult(this.f34357c, this.f34358d, this.f34359e);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class l extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34360a;

        l(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new l(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((l) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34360a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34360a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            C9142o.this.m39303z().onResume();
            List list = C9142o.this.f34317i;
            C9142o c9142o = C9142o.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0452i) it.next()).m1727d(c9142o.f34314f);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class m extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34362a;

        m(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new m(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((m) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34362a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34362a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            List list = C9142o.this.f34317i;
            C9142o c9142o = C9142o.this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0452i) it.next()).onUserLeaveHint(c9142o.f34314f);
            }
            C9142o.this.m39303z().onUserLeaveHint();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class n extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34364a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f34366c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(boolean z10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34366c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new n(this.f34366c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((n) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34364a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34364a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            C9142o.this.m39303z().onWindowFocusChanged(this.f34366c);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u6.o$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class o extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f34367a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String[] f34369c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f34370d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC2153g f34371e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String[] strArr, int i10, InterfaceC2153g interfaceC2153g, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f34369c = strArr;
            this.f34370d = i10;
            this.f34371e = interfaceC2153g;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9142o.this.new o(this.f34369c, this.f34370d, this.f34371e, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((o) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f34367a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2033x interfaceC2033x = C9142o.this.f34322n;
                this.f34367a = 1;
                if (interfaceC2033x.await(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            C9142o.this.m39303z().requestPermissions(this.f34369c, this.f34370d, this.f34371e);
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9142o(AbstractActivityC4776p activity, boolean z10, C4797s delegate) {
        super(activity, (String) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f34314f = activity;
        this.f34315g = z10;
        this.f34316h = delegate;
        List listM39260a = C9130c.f34286b.m39260a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM39260a.iterator();
        while (it.hasNext()) {
            List listMo1715b = ((InterfaceC0450g) it.next()).mo1715b(this.f34314f);
            Intrinsics.checkNotNullExpressionValue(listMo1715b, "createReactActivityLifecycleListeners(...)");
            CollectionsKt.m34543C(arrayList, listMo1715b);
        }
        this.f34317i = arrayList;
        List listM39260a2 = C9130c.f34286b.m39260a();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listM39260a2.iterator();
        while (it2.hasNext()) {
            List listMo1718e = ((InterfaceC0450g) it2.next()).mo1718e(this.f34314f);
            Intrinsics.checkNotNullExpressionValue(listMo1718e, "createReactActivityHandlers(...)");
            CollectionsKt.m34543C(arrayList2, listMo1718e);
        }
        this.f34318j = arrayList2;
        this.f34319k = new C3487a();
        this.f34320l = AbstractC8202g.m35228a(new Function0() { // from class: u6.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9142o.m39287k(this.f34309a);
            }
        });
        this.f34321m = AbstractC8202g.m35228a(new Function0() { // from class: u6.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9142o.m39298v(this.f34310a);
            }
        });
        this.f34322n = AbstractC2037z.m7851b(null, 1, null);
        this.f34323o = AbstractC3063g.m11855b(false, 1, null);
        this.f34324p = AbstractC8202g.m35228a(new Function0() { // from class: u6.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9142o.m39296t();
            }
        });
    }

    /* JADX INFO: renamed from: A */
    private final InterfaceC5016x m39274A() {
        return (InterfaceC5016x) this.f34320l.getValue();
    }

    /* JADX INFO: renamed from: B */
    private final Object m39275B(String str) throws NoSuchMethodException {
        Method declaredMethod = (Method) this.f34319k.get(str);
        if (declaredMethod == null) {
            declaredMethod = C4797s.class.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            this.f34319k.put(str, declaredMethod);
        }
        Intrinsics.m34619d(declaredMethod);
        return declaredMethod.invoke(this.f34316h, null);
    }

    /* JADX INFO: renamed from: D */
    private final void m39276D(EnumC1960Q enumC1960Q, Function2 function2) {
        AbstractC2007k.m7755d(AbstractC3753n.m16274a(this.f34314f), null, enumC1960Q, new c(function2, null), 1, null);
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ void m39277E(C9142o c9142o, EnumC1960Q enumC1960Q, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC1960Q = EnumC1960Q.DEFAULT;
        }
        c9142o.m39276D(enumC1960Q, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m39278F(String str, boolean z10, InterfaceC8486c interfaceC8486c) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException {
        e eVar;
        if (interfaceC8486c instanceof e) {
            eVar = (e) interfaceC8486c;
            int i10 = eVar.f34338d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f34338d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC8486c);
            }
        } else {
            eVar = new e(interfaceC8486c);
        }
        Object obj = eVar.f34336b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = eVar.f34338d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            ViewGroup viewGroup = (ViewGroup) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(this.f34318j), new Function1() { // from class: u6.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C9142o.m39279G(this.f34308a, (InterfaceC0451h) obj2);
                }
            }));
            if (viewGroup != null) {
                Field declaredField = C4797s.class.getDeclaredField("e");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this.f34316h);
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type com.facebook.react.ReactDelegate");
                C5015w c5015w = (C5015w) obj2;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                c5015w.m21979g(str);
                C4490Q c4490qM21978f = c5015w.m21978f();
                ViewParent parent = c4490qM21978f != null ? c4490qM21978f.getParent() : null;
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(c4490qM21978f);
                }
                viewGroup.addView(c4490qM21978f, -1);
                this.f34314f.setContentView(viewGroup);
                Iterator it = this.f34317i.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0452i) it.next()).m1729f(this.f34314f);
                }
                return Unit.f30640a;
            }
            if (!z10) {
                m39302C("loadApp", new Class[]{String.class}, new String[]{str});
                Iterator it2 = this.f34317i.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC0452i) it2.next()).m1729f(this.f34314f);
                }
                return Unit.f30640a;
            }
            InterfaceC0451h.a aVarM39301y = m39301y();
            eVar.f34335a = str;
            eVar.f34338d = 1;
            if (m39297u(aVarM39301y, eVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) eVar.f34335a;
            AbstractC8209n.m35242b(obj);
        }
        m39302C("loadApp", new Class[]{String.class}, new String[]{str});
        Iterator it3 = this.f34317i.iterator();
        while (it3.hasNext()) {
            ((InterfaceC0452i) it3.next()).m1729f(this.f34314f);
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final ViewGroup m39279G(C9142o c9142o, InterfaceC0451h interfaceC0451h) {
        return interfaceC0451h.m1723d(c9142o.f34314f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final C4797s m39280H(C9142o c9142o, InterfaceC0451h interfaceC0451h) {
        return interfaceC0451h.m1721b(c9142o.f34314f, c9142o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final InterfaceC5016x m39287k(C9142o c9142o) {
        return c9142o.f34316h.getReactHost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final InterfaceC1956O m39296t() {
        return AbstractC1958P.m7654a(C1995f0.m7740c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final Object m39297u(InterfaceC0451h.a aVar, InterfaceC8486c interfaceC8486c) throws Throwable {
        if (aVar == null) {
            return Unit.f30640a;
        }
        C8489f c8489f = new C8489f(AbstractC8638b.m37194c(interfaceC8486c));
        aVar.mo1724a(new b(c8489f));
        Object objM36674a = c8489f.m36674a();
        if (objM36674a == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM36674a == AbstractC8638b.m37196e() ? objM36674a : Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final InterfaceC0451h.a m39298v(final C9142o c9142o) {
        return (InterfaceC0451h.a) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(c9142o.f34318j), new Function1() { // from class: u6.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9142o.m39299w(this.f34311a, (InterfaceC0451h) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final InterfaceC0451h.a m39299w(C9142o c9142o, InterfaceC0451h interfaceC0451h) {
        return interfaceC0451h.mo1720a(c9142o.f34314f, c9142o.getReactHost());
    }

    /* JADX INFO: renamed from: x */
    private final InterfaceC1956O m39300x() {
        return (InterfaceC1956O) this.f34324p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final InterfaceC0451h.a m39301y() {
        return (InterfaceC0451h.a) this.f34321m.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final Object m39302C(String name, Class[] argTypes, Object[] args) throws NoSuchMethodException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(argTypes, "argTypes");
        Intrinsics.checkNotNullParameter(args, "args");
        Method declaredMethod = (Method) this.f34319k.get(name);
        if (declaredMethod == null) {
            declaredMethod = C4797s.class.getDeclaredMethod(name, (Class[]) Arrays.copyOf(argTypes, argTypes.length));
            declaredMethod.setAccessible(true);
            this.f34319k.put(name, declaredMethod);
        }
        Intrinsics.m34619d(declaredMethod);
        return declaredMethod.invoke(this.f34316h, Arrays.copyOf(args, args.length));
    }

    @Override // com.facebook.react.C4797s
    protected Bundle composeLaunchOptions() {
        return (Bundle) m39275B("composeLaunchOptions");
    }

    @Override // com.facebook.react.C4797s
    protected C4490Q createRootView() {
        return (C4490Q) m39275B("createRootView");
    }

    @Override // com.facebook.react.C4797s
    protected Context getContext() {
        return (Context) m39275B("getContext");
    }

    @Override // com.facebook.react.C4797s
    protected Bundle getLaunchOptions() {
        return (Bundle) m39275B("getLaunchOptions");
    }

    @Override // com.facebook.react.C4797s
    public String getMainComponentName() {
        return this.f34316h.getMainComponentName();
    }

    @Override // com.facebook.react.C4797s
    protected Activity getPlainActivity() {
        return (Activity) m39275B("getPlainActivity");
    }

    @Override // com.facebook.react.C4797s
    protected C5015w getReactDelegate() {
        return (C5015w) m39275B("getReactDelegate");
    }

    @Override // com.facebook.react.C4797s
    public InterfaceC5016x getReactHost() {
        return m39274A();
    }

    @Override // com.facebook.react.C4797s
    public C4480G getReactInstanceManager() {
        C4480G reactInstanceManager = this.f34316h.getReactInstanceManager();
        Intrinsics.checkNotNullExpressionValue(reactInstanceManager, "getReactInstanceManager(...)");
        return reactInstanceManager;
    }

    @Override // com.facebook.react.C4797s
    protected boolean isFabricEnabled() {
        return ((Boolean) m39275B("isFabricEnabled")).booleanValue();
    }

    @Override // com.facebook.react.C4797s
    protected boolean isWideColorGamutEnabled() {
        return ((Boolean) m39275B("isWideColorGamutEnabled")).booleanValue();
    }

    @Override // com.facebook.react.C4797s
    protected void loadApp(String str) {
        m39276D(EnumC1960Q.UNDISPATCHED, new d(str, null));
    }

    @Override // com.facebook.react.C4797s
    public void onActivityResult(int i10, int i11, Intent intent) {
        m39277E(this, null, new f(i10, i11, intent, null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public boolean onBackPressed() {
        boolean z10;
        if (!this.f34322n.isCompleted()) {
            return false;
        }
        List list = this.f34317i;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((InterfaceC0452i) it.next()).m1725a()));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f34316h.onBackPressed();
    }

    @Override // com.facebook.react.C4797s
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        m39277E(this, null, new g(newConfig, null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException {
        C4797s c4797s = (C4797s) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(this.f34318j), new Function1() { // from class: u6.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9142o.m39280H(this.f34307a, (InterfaceC0451h) obj);
            }
        }));
        Iterator it = this.f34318j.iterator();
        while (it.hasNext()) {
            ((InterfaceC0451h) it.next()).m1722c(this.f34314f, c4797s);
        }
        if (c4797s == null || Intrinsics.m34617b(c4797s, this)) {
            m39276D(EnumC1960Q.UNDISPATCHED, new h(null));
        } else {
            Field declaredField = AbstractActivityC4776p.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            declaredField.set(this.f34314f, c4797s);
            this.f34316h = c4797s;
            c4797s.onCreate(bundle);
        }
        Iterator it2 = this.f34317i.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0452i) it2.next()).mo144b(this.f34314f, bundle);
        }
    }

    @Override // com.facebook.react.C4797s
    public void onDestroy() {
        AbstractC2007k.m7755d(m39300x(), null, null, new i(null), 3, null);
    }

    @Override // com.facebook.react.C4797s
    public boolean onKeyDown(int i10, KeyEvent event) {
        boolean z10;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f34322n.isCompleted()) {
            return false;
        }
        List list = this.f34318j;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((InterfaceC0451h) it.next()).onKeyDown(i10, event)));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f34316h.onKeyDown(i10, event);
    }

    @Override // com.facebook.react.C4797s
    public boolean onKeyLongPress(int i10, KeyEvent event) {
        boolean z10;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f34322n.isCompleted()) {
            return false;
        }
        List list = this.f34318j;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((InterfaceC0451h) it.next()).onKeyLongPress(i10, event)));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f34316h.onKeyLongPress(i10, event);
    }

    @Override // com.facebook.react.C4797s
    public boolean onKeyUp(int i10, KeyEvent event) {
        boolean z10;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f34322n.isCompleted()) {
            return false;
        }
        List list = this.f34318j;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((InterfaceC0451h) it.next()).onKeyUp(i10, event)));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f34316h.onKeyUp(i10, event);
    }

    @Override // com.facebook.react.C4797s
    public boolean onNewIntent(Intent intent) {
        boolean z10;
        if (!this.f34322n.isCompleted()) {
            return false;
        }
        List list = this.f34317i;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((InterfaceC0452i) it.next()).onNewIntent(intent)));
        }
        Iterator it2 = arrayList.iterator();
        loop1: while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop1;
                }
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                if (z10 || zBooleanValue) {
                    z10 = true;
                }
            }
        }
        return z10 || this.f34316h.onNewIntent(intent);
    }

    @Override // com.facebook.react.C4797s
    public void onPause() {
        m39277E(this, null, new j(null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        m39277E(this, null, new k(i10, permissions, grantResults, null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public void onResume() {
        m39277E(this, null, new l(null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public void onUserLeaveHint() {
        m39277E(this, null, new m(null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public void onWindowFocusChanged(boolean z10) {
        m39277E(this, null, new n(z10, null), 1, null);
    }

    @Override // com.facebook.react.C4797s
    public void requestPermissions(String[] permissions, int i10, InterfaceC2153g interfaceC2153g) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        m39277E(this, null, new o(permissions, i10, interfaceC2153g, null), 1, null);
    }

    /* JADX INFO: renamed from: z */
    public final C4797s m39303z() {
        return this.f34316h;
    }
}
