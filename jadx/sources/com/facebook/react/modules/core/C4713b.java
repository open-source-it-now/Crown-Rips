package com.facebook.react.modules.core;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.C4713b;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p112J3.InterfaceC1036b;
import p353d3.AbstractC6007a;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.modules.core.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4713b {

    /* JADX INFO: renamed from: f */
    public static final b f18865f = new b(null);

    /* JADX INFO: renamed from: g */
    private static C4713b f18866g;

    /* JADX INFO: renamed from: a */
    private InterfaceC1036b.a f18867a;

    /* JADX INFO: renamed from: b */
    private final ArrayDeque[] f18868b;

    /* JADX INFO: renamed from: c */
    private int f18869c;

    /* JADX INFO: renamed from: d */
    private boolean f18870d;

    /* JADX INFO: renamed from: e */
    private final Choreographer.FrameCallback f18871e;

    /* JADX INFO: renamed from: com.facebook.react.modules.core.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        PERF_MARKERS(0),
        DISPATCH_UI(1),
        NATIVE_ANIMATED_MODULE(2),
        TIMERS_EVENTS(3),
        IDLE_EVENT(4);


        /* JADX INFO: renamed from: n */
        private static final /* synthetic */ EnumEntries f18878n = AbstractC8800a.m37687a(m20636a());

        /* JADX INFO: renamed from: a */
        private final int f18879a;

        a(int i10) {
            this.f18879a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static EnumEntries m20637b() {
            return f18878n;
        }

        /* JADX INFO: renamed from: c */
        public final int m20638c() {
            return this.f18879a;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4713b m20639a() {
            C4713b c4713b = C4713b.f18866g;
            if (c4713b != null) {
                return c4713b;
            }
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }

        /* JADX INFO: renamed from: b */
        public final void m20640b(InterfaceC1036b choreographerProvider) {
            Intrinsics.checkNotNullParameter(choreographerProvider, "choreographerProvider");
            if (C4713b.f18866g == null) {
                C4713b.f18866g = new C4713b(choreographerProvider, null);
            }
        }

        private b() {
        }
    }

    public /* synthetic */ C4713b(InterfaceC1036b interfaceC1036b, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1036b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m20625d(C4713b c4713b, InterfaceC1036b interfaceC1036b) {
        c4713b.f18867a = interfaceC1036b.mo4006a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m20628g(C4713b c4713b, long j10) {
        synchronized (c4713b.f18868b) {
            try {
                c4713b.f18870d = false;
                int length = c4713b.f18868b.length;
                for (int i10 = 0; i10 < length; i10++) {
                    ArrayDeque arrayDeque = c4713b.f18868b[i10];
                    int size = arrayDeque.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) arrayDeque.pollFirst();
                        if (frameCallback != null) {
                            frameCallback.doFrame(j10);
                            c4713b.f18869c--;
                        } else {
                            AbstractC1026a.m3959j("ReactNative", "Tried to execute non-existent frame callback");
                        }
                    }
                }
                c4713b.m20631j();
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final C4713b m20629h() {
        return f18865f.m20639a();
    }

    /* JADX INFO: renamed from: i */
    public static final void m20630i(InterfaceC1036b interfaceC1036b) {
        f18865f.m20640b(interfaceC1036b);
    }

    /* JADX INFO: renamed from: j */
    private final void m20631j() {
        AbstractC6007a.m25535a(this.f18869c >= 0);
        if (this.f18869c == 0 && this.f18870d) {
            InterfaceC1036b.a aVar = this.f18867a;
            if (aVar != null) {
                aVar.mo4008b(this.f18871e);
            }
            this.f18870d = false;
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m20632l() {
        if (this.f18870d) {
            return;
        }
        InterfaceC1036b.a aVar = this.f18867a;
        if (aVar == null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: R3.j
                @Override // java.lang.Runnable
                public final void run() {
                    C4713b.m20633m(this.f7320a);
                }
            });
        } else {
            aVar.mo4007a(this.f18871e);
            this.f18870d = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m20633m(C4713b c4713b) {
        synchronized (c4713b.f18868b) {
            c4713b.m20632l();
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m20634k(a type, Choreographer.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.f18868b) {
            this.f18868b[type.m20638c()].addLast(callback);
            boolean z10 = true;
            int i10 = this.f18869c + 1;
            this.f18869c = i10;
            if (i10 <= 0) {
                z10 = false;
            }
            AbstractC6007a.m25535a(z10);
            m20632l();
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m20635n(a type, Choreographer.FrameCallback frameCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        synchronized (this.f18868b) {
            try {
                if (this.f18868b[type.m20638c()].removeFirstOccurrence(frameCallback)) {
                    this.f18869c--;
                    m20631j();
                } else {
                    AbstractC1026a.m3959j("ReactNative", "Tried to remove non-existent frame callback");
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C4713b(final InterfaceC1036b interfaceC1036b) {
        int size = a.m20637b().size();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[size];
        for (int i10 = 0; i10 < size; i10++) {
            arrayDequeArr[i10] = new ArrayDeque();
        }
        this.f18868b = arrayDequeArr;
        this.f18871e = new Choreographer.FrameCallback() { // from class: R3.h
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                C4713b.m20628g(this.f7317a, j10);
            }
        };
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: R3.i
            @Override // java.lang.Runnable
            public final void run() {
                C4713b.m20625d(this.f7318a, interfaceC1036b);
            }
        });
    }
}
