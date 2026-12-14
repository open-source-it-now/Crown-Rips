package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.C3487a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p001A0.InterfaceC0001a;

/* JADX INFO: renamed from: androidx.versionedparcelable.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3917a {

    /* JADX INFO: renamed from: a */
    protected final C3487a f15998a;

    /* JADX INFO: renamed from: b */
    protected final C3487a f15999b;

    /* JADX INFO: renamed from: c */
    protected final C3487a f16000c;

    public AbstractC3917a(C3487a c3487a, C3487a c3487a2, C3487a c3487a3) {
        this.f15998a = c3487a;
        this.f15999b = c3487a2;
        this.f16000c = c3487a3;
    }

    /* JADX INFO: renamed from: N */
    private void m17731N(InterfaceC0001a interfaceC0001a) {
        try {
            mo17743I(m17732c(interfaceC0001a.getClass()).getName());
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(interfaceC0001a.getClass().getSimpleName() + " does not have a Parcelizer", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    private Class m17732c(Class cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.f16000c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f16000c.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: d */
    private Method m17733d(String str) throws NoSuchMethodException {
        Method method = (Method) this.f15998a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC3917a.class.getClassLoader()).getDeclaredMethod("read", AbstractC3917a.class);
        this.f15998a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    private Method m17734e(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method method = (Method) this.f15999b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM17732c = m17732c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM17732c.getDeclaredMethod("write", cls, AbstractC3917a.class);
        this.f15999b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: A */
    protected abstract void mo17735A(byte[] bArr);

    /* JADX INFO: renamed from: B */
    public void m17736B(byte[] bArr, int i10) {
        mo17767w(i10);
        mo17735A(bArr);
    }

    /* JADX INFO: renamed from: C */
    protected abstract void mo17737C(CharSequence charSequence);

    /* JADX INFO: renamed from: D */
    public void m17738D(CharSequence charSequence, int i10) {
        mo17767w(i10);
        mo17737C(charSequence);
    }

    /* JADX INFO: renamed from: E */
    protected abstract void mo17739E(int i10);

    /* JADX INFO: renamed from: F */
    public void m17740F(int i10, int i11) {
        mo17767w(i11);
        mo17739E(i10);
    }

    /* JADX INFO: renamed from: G */
    protected abstract void mo17741G(Parcelable parcelable);

    /* JADX INFO: renamed from: H */
    public void m17742H(Parcelable parcelable, int i10) {
        mo17767w(i10);
        mo17741G(parcelable);
    }

    /* JADX INFO: renamed from: I */
    protected abstract void mo17743I(String str);

    /* JADX INFO: renamed from: J */
    public void m17744J(String str, int i10) {
        mo17767w(i10);
        mo17743I(str);
    }

    /* JADX INFO: renamed from: K */
    protected void m17745K(InterfaceC0001a interfaceC0001a, AbstractC3917a abstractC3917a) {
        try {
            m17734e(interfaceC0001a.getClass()).invoke(null, interfaceC0001a, abstractC3917a);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (!(e13.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
            }
            throw ((RuntimeException) e13.getCause());
        }
    }

    /* JADX INFO: renamed from: L */
    protected void m17746L(InterfaceC0001a interfaceC0001a) {
        if (interfaceC0001a == null) {
            mo17743I(null);
            return;
        }
        m17731N(interfaceC0001a);
        AbstractC3917a abstractC3917aMo17749b = mo17749b();
        m17745K(interfaceC0001a, abstractC3917aMo17749b);
        abstractC3917aMo17749b.mo17748a();
    }

    /* JADX INFO: renamed from: M */
    public void m17747M(InterfaceC0001a interfaceC0001a, int i10) {
        mo17767w(i10);
        m17746L(interfaceC0001a);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo17748a();

    /* JADX INFO: renamed from: b */
    protected abstract AbstractC3917a mo17749b();

    /* JADX INFO: renamed from: f */
    public boolean m17750f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    protected abstract boolean mo17751g();

    /* JADX INFO: renamed from: h */
    public boolean m17752h(boolean z10, int i10) {
        return !mo17757m(i10) ? z10 : mo17751g();
    }

    /* JADX INFO: renamed from: i */
    protected abstract byte[] mo17753i();

    /* JADX INFO: renamed from: j */
    public byte[] m17754j(byte[] bArr, int i10) {
        return !mo17757m(i10) ? bArr : mo17753i();
    }

    /* JADX INFO: renamed from: k */
    protected abstract CharSequence mo17755k();

    /* JADX INFO: renamed from: l */
    public CharSequence m17756l(CharSequence charSequence, int i10) {
        return !mo17757m(i10) ? charSequence : mo17755k();
    }

    /* JADX INFO: renamed from: m */
    protected abstract boolean mo17757m(int i10);

    /* JADX INFO: renamed from: n */
    protected InterfaceC0001a m17758n(String str, AbstractC3917a abstractC3917a) {
        try {
            return (InterfaceC0001a) m17733d(str).invoke(null, abstractC3917a);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    /* JADX INFO: renamed from: o */
    protected abstract int mo17759o();

    /* JADX INFO: renamed from: p */
    public int m17760p(int i10, int i11) {
        return !mo17757m(i11) ? i10 : mo17759o();
    }

    /* JADX INFO: renamed from: q */
    protected abstract Parcelable mo17761q();

    /* JADX INFO: renamed from: r */
    public Parcelable m17762r(Parcelable parcelable, int i10) {
        return !mo17757m(i10) ? parcelable : mo17761q();
    }

    /* JADX INFO: renamed from: s */
    protected abstract String mo17763s();

    /* JADX INFO: renamed from: t */
    public String m17764t(String str, int i10) {
        return !mo17757m(i10) ? str : mo17763s();
    }

    /* JADX INFO: renamed from: u */
    protected InterfaceC0001a m17765u() {
        String strMo17763s = mo17763s();
        if (strMo17763s == null) {
            return null;
        }
        return m17758n(strMo17763s, mo17749b());
    }

    /* JADX INFO: renamed from: v */
    public InterfaceC0001a m17766v(InterfaceC0001a interfaceC0001a, int i10) {
        return !mo17757m(i10) ? interfaceC0001a : m17765u();
    }

    /* JADX INFO: renamed from: w */
    protected abstract void mo17767w(int i10);

    /* JADX INFO: renamed from: y */
    protected abstract void mo17769y(boolean z10);

    /* JADX INFO: renamed from: z */
    public void m17770z(boolean z10, int i10) {
        mo17767w(i10);
        mo17769y(z10);
    }

    /* JADX INFO: renamed from: x */
    public void m17768x(boolean z10, boolean z11) {
    }
}
