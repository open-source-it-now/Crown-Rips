package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.C3874a;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import p440k0.AbstractC7814a;
import p552t0.InterfaceC9022d;

/* JADX INFO: renamed from: androidx.lifecycle.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3720C extends C3725G.d implements C3725G.b {

    /* JADX INFO: renamed from: b */
    private Application f14842b;

    /* JADX INFO: renamed from: c */
    private final C3725G.b f14843c;

    /* JADX INFO: renamed from: d */
    private Bundle f14844d;

    /* JADX INFO: renamed from: e */
    private AbstractC3745f f14845e;

    /* JADX INFO: renamed from: f */
    private C3874a f14846f;

    public C3720C(Application application, InterfaceC9022d owner, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f14846f = owner.getSavedStateRegistry();
        this.f14845e = owner.getLifecycle();
        this.f14844d = bundle;
        this.f14842b = application;
        this.f14843c = application != null ? C3725G.a.f14865f.m16195b(application) : new C3725G.a();
    }

    @Override // androidx.lifecycle.C3725G.b
    /* JADX INFO: renamed from: a */
    public AbstractC3724F mo16166a(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return m16174d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C3725G.b
    /* JADX INFO: renamed from: b */
    public AbstractC3724F mo16172b(Class modelClass, AbstractC7814a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo33953a(C3725G.c.f14874d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.mo33953a(AbstractC3765z.f14967a) == null || extras.mo33953a(AbstractC3765z.f14968b) == null) {
            if (this.f14845e != null) {
                return m16174d(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.mo33953a(C3725G.a.f14867h);
        boolean zIsAssignableFrom = AbstractC3740a.class.isAssignableFrom(modelClass);
        Constructor constructorM16177c = (!zIsAssignableFrom || application == null) ? AbstractC3721D.m16177c(modelClass, AbstractC3721D.f14849b) : AbstractC3721D.m16177c(modelClass, AbstractC3721D.f14848a);
        if (constructorM16177c == null) {
            return this.f14843c.mo16172b(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? AbstractC3721D.m16178d(modelClass, constructorM16177c, AbstractC3765z.m16311a(extras)) : AbstractC3721D.m16178d(modelClass, constructorM16177c, application, AbstractC3765z.m16311a(extras));
    }

    @Override // androidx.lifecycle.C3725G.d
    /* JADX INFO: renamed from: c */
    public void mo16173c(AbstractC3724F viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.f14845e != null) {
            C3874a c3874a = this.f14846f;
            Intrinsics.m34619d(c3874a);
            AbstractC3745f abstractC3745f = this.f14845e;
            Intrinsics.m34619d(abstractC3745f);
            LegacySavedStateHandleController.m16206a(viewModel, c3874a, abstractC3745f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC3724F m16174d(String key, Class modelClass) {
        AbstractC3724F abstractC3724FM16178d;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC3745f abstractC3745f = this.f14845e;
        if (abstractC3745f == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC3740a.class.isAssignableFrom(modelClass);
        Constructor constructorM16177c = (!zIsAssignableFrom || this.f14842b == null) ? AbstractC3721D.m16177c(modelClass, AbstractC3721D.f14849b) : AbstractC3721D.m16177c(modelClass, AbstractC3721D.f14848a);
        if (constructorM16177c == null) {
            return this.f14842b != null ? this.f14843c.mo16166a(modelClass) : C3725G.c.f14872b.m16198a().mo16166a(modelClass);
        }
        C3874a c3874a = this.f14846f;
        Intrinsics.m34619d(c3874a);
        SavedStateHandleController savedStateHandleControllerM16207b = LegacySavedStateHandleController.m16207b(c3874a, abstractC3745f, key, this.f14844d);
        if (!zIsAssignableFrom || (application = this.f14842b) == null) {
            abstractC3724FM16178d = AbstractC3721D.m16178d(modelClass, constructorM16177c, savedStateHandleControllerM16207b.getHandle());
        } else {
            Intrinsics.m34619d(application);
            abstractC3724FM16178d = AbstractC3721D.m16178d(modelClass, constructorM16177c, application, savedStateHandleControllerM16207b.getHandle());
        }
        abstractC3724FM16178d.m16188e("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerM16207b);
        return abstractC3724FM16178d;
    }
}
