package com.google.gson.internal;

import android.support.v4.media.session.AbstractC3267b;
import com.google.gson.AbstractC5741r;
import com.google.gson.C5668a;
import com.google.gson.C5671d;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p018B5.InterfaceC0173a;
import p018B5.InterfaceC0176d;
import p018B5.InterfaceC0177e;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class Excluder implements InterfaceC5742s, Cloneable {

    /* JADX INFO: renamed from: i */
    public static final Excluder f22035i = new Excluder();

    /* JADX INFO: renamed from: a */
    private double f22036a = -1.0d;

    /* JADX INFO: renamed from: b */
    private int f22037b = 136;

    /* JADX INFO: renamed from: c */
    private boolean f22038c = true;

    /* JADX INFO: renamed from: d */
    private boolean f22039d;

    /* JADX INFO: renamed from: e */
    private List f22040e;

    /* JADX INFO: renamed from: f */
    private List f22041f;

    /* JADX INFO: renamed from: com.google.gson.internal.Excluder$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5677a extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        private AbstractC5741r f22042a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f22043b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f22044c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C5671d f22045d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C0617a f22046e;

        C5677a(boolean z10, boolean z11, C5671d c5671d, C0617a c0617a) {
            this.f22043b = z10;
            this.f22044c = z11;
            this.f22045d = c5671d;
            this.f22046e = c0617a;
        }

        /* JADX INFO: renamed from: e */
        private AbstractC5741r m24374e() {
            AbstractC5741r abstractC5741r = this.f22042a;
            if (abstractC5741r != null) {
                return abstractC5741r;
            }
            AbstractC5741r abstractC5741rM24331m = this.f22045d.m24331m(Excluder.this, this.f22046e);
            this.f22042a = abstractC5741rM24331m;
            return abstractC5741rM24331m;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: b */
        public Object mo24341b(C0799a c0799a) throws IOException {
            if (!this.f22043b) {
                return m24374e().mo24341b(c0799a);
            }
            c0799a.m3164O();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: d */
        public void mo24342d(C0801c c0801c, Object obj) throws IOException {
            if (this.f22044c) {
                c0801c.mo3204x0();
            } else {
                m24374e().mo24342d(c0801c, obj);
            }
        }
    }

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.f22040e = list;
        this.f22041f = list;
    }

    /* JADX INFO: renamed from: d */
    private boolean m24362d(Class cls) {
        if (this.f22036a == -1.0d || m24369n((InterfaceC0176d) cls.getAnnotation(InterfaceC0176d.class), (InterfaceC0177e) cls.getAnnotation(InterfaceC0177e.class))) {
            return (!this.f22038c && m24365j(cls)) || m24364h(cls);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m24363e(Class cls, boolean z10) {
        Iterator it = (z10 ? this.f22040e : this.f22041f).iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC3267b.m12643a(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: h */
    private boolean m24364h(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || m24366k(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* JADX INFO: renamed from: j */
    private boolean m24365j(Class cls) {
        return cls.isMemberClass() && !m24366k(cls);
    }

    /* JADX INFO: renamed from: k */
    private boolean m24366k(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* JADX INFO: renamed from: l */
    private boolean m24367l(InterfaceC0176d interfaceC0176d) {
        return interfaceC0176d == null || interfaceC0176d.value() <= this.f22036a;
    }

    /* JADX INFO: renamed from: m */
    private boolean m24368m(InterfaceC0177e interfaceC0177e) {
        return interfaceC0177e == null || interfaceC0177e.value() > this.f22036a;
    }

    /* JADX INFO: renamed from: n */
    private boolean m24369n(InterfaceC0176d interfaceC0176d, InterfaceC0177e interfaceC0177e) {
        return m24367l(interfaceC0176d) && m24368m(interfaceC0177e);
    }

    @Override // com.google.gson.InterfaceC5742s
    /* JADX INFO: renamed from: a */
    public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
        Class clsM2536c = c0617a.m2536c();
        boolean zM24362d = m24362d(clsM2536c);
        boolean z10 = zM24362d || m24363e(clsM2536c, true);
        boolean z11 = zM24362d || m24363e(clsM2536c, false);
        if (z10 || z11) {
            return new C5677a(z11, z10, c5671d, c0617a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m24372c(Class cls, boolean z10) {
        return m24362d(cls) || m24363e(cls, z10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m24373f(Field field, boolean z10) {
        InterfaceC0173a interfaceC0173a;
        if ((this.f22037b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f22036a != -1.0d && !m24369n((InterfaceC0176d) field.getAnnotation(InterfaceC0176d.class), (InterfaceC0177e) field.getAnnotation(InterfaceC0177e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f22039d && ((interfaceC0173a = (InterfaceC0173a) field.getAnnotation(InterfaceC0173a.class)) == null || (!z10 ? interfaceC0173a.deserialize() : interfaceC0173a.serialize()))) {
            return true;
        }
        if ((!this.f22038c && m24365j(field.getType())) || m24364h(field.getType())) {
            return true;
        }
        List list = z10 ? this.f22040e : this.f22041f;
        if (list.isEmpty()) {
            return false;
        }
        new C5668a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC3267b.m12643a(it.next());
        throw null;
    }
}
