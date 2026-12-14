package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p440k0.AbstractC7814a;
import p440k0.C7817d;

/* JADX INFO: renamed from: androidx.lifecycle.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3725G {

    /* JADX INFO: renamed from: a */
    private final C3727I f14862a;

    /* JADX INFO: renamed from: b */
    private final b f14863b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7814a f14864c;

    /* JADX INFO: renamed from: androidx.lifecycle.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final a f14870a = a.f14871a;

        /* JADX INFO: renamed from: androidx.lifecycle.G$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ a f14871a = new a();

            private a() {
            }
        }

        /* JADX INFO: renamed from: a */
        default AbstractC3724F mo16166a(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }

        /* JADX INFO: renamed from: b */
        default AbstractC3724F mo16172b(Class modelClass, AbstractC7814a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return mo16166a(modelClass);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.G$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c implements b {

        /* JADX INFO: renamed from: c */
        private static c f14873c;

        /* JADX INFO: renamed from: b */
        public static final a f14872b = new a(null);

        /* JADX INFO: renamed from: d */
        public static final AbstractC7814a.b f14874d = a.C9557a.f14875a;

        /* JADX INFO: renamed from: androidx.lifecycle.G$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {

            /* JADX INFO: renamed from: androidx.lifecycle.G$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            private static final class C9557a implements AbstractC7814a.b {

                /* JADX INFO: renamed from: a */
                public static final C9557a f14875a = new C9557a();

                private C9557a() {
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final c m16198a() {
                if (c.f14873c == null) {
                    c.f14873c = new c();
                }
                c cVar = c.f14873c;
                Intrinsics.m34619d(cVar);
                return cVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.C3725G.b
        /* JADX INFO: renamed from: a */
        public AbstractC3724F mo16166a(Class modelClass) throws InvocationTargetException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            try {
                Object objNewInstance = modelClass.getDeclaredConstructor(null).newInstance(null);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n                modelC…wInstance()\n            }");
                return (AbstractC3724F) objNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.G$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d {
        /* JADX INFO: renamed from: c */
        public abstract void mo16173c(AbstractC3724F abstractC3724F);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3725G(C3727I store, b factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3724F m16189a(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return m16190b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC3724F m16190b(String key, Class modelClass) {
        AbstractC3724F abstractC3724FMo16166a;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC3724F abstractC3724FM16201b = this.f14862a.m16201b(key);
        if (!modelClass.isInstance(abstractC3724FM16201b)) {
            C7817d c7817d = new C7817d(this.f14864c);
            c7817d.m33957c(c.f14874d, key);
            try {
                abstractC3724FMo16166a = this.f14863b.mo16172b(modelClass, c7817d);
            } catch (AbstractMethodError unused) {
                abstractC3724FMo16166a = this.f14863b.mo16166a(modelClass);
            }
            this.f14862a.m16203d(key, abstractC3724FMo16166a);
            return abstractC3724FMo16166a;
        }
        Object obj = this.f14863b;
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            Intrinsics.m34619d(abstractC3724FM16201b);
            dVar.mo16173c(abstractC3724FM16201b);
        }
        Intrinsics.m34620e(abstractC3724FM16201b, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return abstractC3724FM16201b;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends c {

        /* JADX INFO: renamed from: g */
        private static a f14866g;

        /* JADX INFO: renamed from: e */
        private final Application f14868e;

        /* JADX INFO: renamed from: f */
        public static final C9555a f14865f = new C9555a(null);

        /* JADX INFO: renamed from: h */
        public static final AbstractC7814a.b f14867h = C9555a.C9556a.f14869a;

        /* JADX INFO: renamed from: androidx.lifecycle.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9555a {

            /* JADX INFO: renamed from: androidx.lifecycle.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            private static final class C9556a implements AbstractC7814a.b {

                /* JADX INFO: renamed from: a */
                public static final C9556a f14869a = new C9556a();

                private C9556a() {
                }
            }

            public /* synthetic */ C9555a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final b m16194a(InterfaceC3728J owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                return owner instanceof InterfaceC3744e ? ((InterfaceC3744e) owner).getDefaultViewModelProviderFactory() : c.f14872b.m16198a();
            }

            /* JADX INFO: renamed from: b */
            public final a m16195b(Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (a.f14866g == null) {
                    a.f14866g = new a(application);
                }
                a aVar = a.f14866g;
                Intrinsics.m34619d(aVar);
                return aVar;
            }

            private C9555a() {
            }
        }

        private a(Application application, int i10) {
            this.f14868e = application;
        }

        /* JADX INFO: renamed from: g */
        private final AbstractC3724F m16193g(Class cls, Application application) {
            if (!AbstractC3740a.class.isAssignableFrom(cls)) {
                return super.mo16166a(cls);
            }
            try {
                AbstractC3724F abstractC3724F = (AbstractC3724F) cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.checkNotNullExpressionValue(abstractC3724F, "{\n                try {\n…          }\n            }");
                return abstractC3724F;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.C3725G.c, androidx.lifecycle.C3725G.b
        /* JADX INFO: renamed from: a */
        public AbstractC3724F mo16166a(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.f14868e;
            if (application != null) {
                return m16193g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.C3725G.b
        /* JADX INFO: renamed from: b */
        public AbstractC3724F mo16172b(Class modelClass, AbstractC7814a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.f14868e != null) {
                return mo16166a(modelClass);
            }
            Application application = (Application) extras.mo33953a(f14867h);
            if (application != null) {
                return m16193g(modelClass, application);
            }
            if (AbstractC3740a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.mo16166a(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }
    }

    public C3725G(C3727I store, b factory, AbstractC7814a defaultCreationExtras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
        this.f14862a = store;
        this.f14863b = factory;
        this.f14864c = defaultCreationExtras;
    }

    public /* synthetic */ C3725G(C3727I c3727i, b bVar, AbstractC7814a abstractC7814a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3727i, bVar, (i10 & 4) != 0 ? AbstractC7814a.a.f30212b : abstractC7814a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3725G(InterfaceC3728J owner) {
        this(owner.getViewModelStore(), a.f14865f.m16194a(owner), AbstractC3726H.m16199a(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3725G(InterfaceC3728J owner, b factory) {
        this(owner.getViewModelStore(), factory, AbstractC3726H.m16199a(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
