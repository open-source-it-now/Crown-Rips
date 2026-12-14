package p276X;

import android.content.Context;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p009A8.InterfaceC0041c;
import p190P9.InterfaceC1956O;
import p240U.InterfaceC2428i;
import p252V.C2616b;
import p288Y.C2894e;

/* JADX INFO: renamed from: X.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2796c implements InterfaceC0041c {

    /* JADX INFO: renamed from: a */
    private final String f9977a;

    /* JADX INFO: renamed from: b */
    private final C2616b f9978b;

    /* JADX INFO: renamed from: c */
    private final Function1 f9979c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1956O f9980d;

    /* JADX INFO: renamed from: e */
    private final Object f9981e;

    /* JADX INFO: renamed from: f */
    private volatile InterfaceC2428i f9982f;

    /* JADX INFO: renamed from: X.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f9983a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2796c f9984b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, C2796c c2796c) {
            super(0);
            this.f9983a = context;
            this.f9984b = c2796c;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context applicationContext = this.f9983a;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return AbstractC2795b.m10833a(applicationContext, this.f9984b.f9977a);
        }
    }

    public C2796c(String name, C2616b c2616b, Function1 produceMigrations, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f9977a = name;
        this.f9978b = c2616b;
        this.f9979c = produceMigrations;
        this.f9980d = scope;
        this.f9981e = new Object();
    }

    @Override // p009A8.InterfaceC0041c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2428i mo147a(Context thisRef, InterfaceC8071k property) {
        InterfaceC2428i interfaceC2428i;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC2428i interfaceC2428i2 = this.f9982f;
        if (interfaceC2428i2 != null) {
            return interfaceC2428i2;
        }
        synchronized (this.f9981e) {
            try {
                if (this.f9982f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    C2894e c2894e = C2894e.f10379a;
                    C2616b c2616b = this.f9978b;
                    Function1 function1 = this.f9979c;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.f9982f = c2894e.m11324b(c2616b, (List) function1.invoke(applicationContext), this.f9980d, new a(applicationContext, this));
                }
                interfaceC2428i = this.f9982f;
                Intrinsics.m34619d(interfaceC2428i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC2428i;
    }
}
