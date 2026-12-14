package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.C3363g;
import androidx.appcompat.widget.AbstractC3391H;
import androidx.appcompat.widget.C3419Z;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p060F.InterfaceMenuC0578a;
import p156N.AbstractC1624b;
import p156N.AbstractC1670y;
import p376f.AbstractC6399j;
import p439k.MenuItemC7811c;

/* JADX INFO: renamed from: androidx.appcompat.view.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3352g extends MenuInflater {

    /* JADX INFO: renamed from: e */
    static final Class[] f11997e;

    /* JADX INFO: renamed from: f */
    static final Class[] f11998f;

    /* JADX INFO: renamed from: a */
    final Object[] f11999a;

    /* JADX INFO: renamed from: b */
    final Object[] f12000b;

    /* JADX INFO: renamed from: c */
    Context f12001c;

    /* JADX INFO: renamed from: d */
    private Object f12002d;

    /* JADX INFO: renamed from: androidx.appcompat.view.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c */
        private static final Class[] f12003c = {MenuItem.class};

        /* JADX INFO: renamed from: a */
        private Object f12004a;

        /* JADX INFO: renamed from: b */
        private Method f12005b;

        public a(Object obj, String str) {
            this.f12004a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f12005b = cls.getMethod(str, f12003c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f12005b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f12005b.invoke(this.f12004a, menuItem)).booleanValue();
                }
                this.f12005b.invoke(this.f12004a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b {

        /* JADX INFO: renamed from: A */
        AbstractC1624b f12006A;

        /* JADX INFO: renamed from: B */
        private CharSequence f12007B;

        /* JADX INFO: renamed from: C */
        private CharSequence f12008C;

        /* JADX INFO: renamed from: D */
        private ColorStateList f12009D = null;

        /* JADX INFO: renamed from: E */
        private PorterDuff.Mode f12010E = null;

        /* JADX INFO: renamed from: a */
        private Menu f12012a;

        /* JADX INFO: renamed from: b */
        private int f12013b;

        /* JADX INFO: renamed from: c */
        private int f12014c;

        /* JADX INFO: renamed from: d */
        private int f12015d;

        /* JADX INFO: renamed from: e */
        private int f12016e;

        /* JADX INFO: renamed from: f */
        private boolean f12017f;

        /* JADX INFO: renamed from: g */
        private boolean f12018g;

        /* JADX INFO: renamed from: h */
        private boolean f12019h;

        /* JADX INFO: renamed from: i */
        private int f12020i;

        /* JADX INFO: renamed from: j */
        private int f12021j;

        /* JADX INFO: renamed from: k */
        private CharSequence f12022k;

        /* JADX INFO: renamed from: l */
        private CharSequence f12023l;

        /* JADX INFO: renamed from: m */
        private int f12024m;

        /* JADX INFO: renamed from: n */
        private char f12025n;

        /* JADX INFO: renamed from: o */
        private int f12026o;

        /* JADX INFO: renamed from: p */
        private char f12027p;

        /* JADX INFO: renamed from: q */
        private int f12028q;

        /* JADX INFO: renamed from: r */
        private int f12029r;

        /* JADX INFO: renamed from: s */
        private boolean f12030s;

        /* JADX INFO: renamed from: t */
        private boolean f12031t;

        /* JADX INFO: renamed from: u */
        private boolean f12032u;

        /* JADX INFO: renamed from: v */
        private int f12033v;

        /* JADX INFO: renamed from: w */
        private int f12034w;

        /* JADX INFO: renamed from: x */
        private String f12035x;

        /* JADX INFO: renamed from: y */
        private String f12036y;

        /* JADX INFO: renamed from: z */
        private String f12037z;

        public b(Menu menu) {
            this.f12012a = menu;
            m13079h();
        }

        /* JADX INFO: renamed from: c */
        private char m13071c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: e */
        private Object m13072e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C3352g.this.f12001c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: i */
        private void m13073i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f12030s).setVisible(this.f12031t).setEnabled(this.f12032u).setCheckable(this.f12029r >= 1).setTitleCondensed(this.f12023l).setIcon(this.f12024m);
            int i10 = this.f12033v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f12037z != null) {
                if (C3352g.this.f12001c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(C3352g.this.m13070b(), this.f12037z));
            }
            if (this.f12029r >= 2) {
                if (menuItem instanceof C3363g) {
                    ((C3363g) menuItem).m13236t(true);
                } else if (menuItem instanceof MenuItemC7811c) {
                    ((MenuItemC7811c) menuItem).m33950h(true);
                }
            }
            String str = this.f12035x;
            if (str != null) {
                menuItem.setActionView((View) m13072e(str, C3352g.f11997e, C3352g.this.f11999a));
                z10 = true;
            }
            int i11 = this.f12034w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC1624b abstractC1624b = this.f12006A;
            if (abstractC1624b != null) {
                AbstractC1670y.m6467a(menuItem, abstractC1624b);
            }
            AbstractC1670y.m6469c(menuItem, this.f12007B);
            AbstractC1670y.m6473g(menuItem, this.f12008C);
            AbstractC1670y.m6468b(menuItem, this.f12025n, this.f12026o);
            AbstractC1670y.m6472f(menuItem, this.f12027p, this.f12028q);
            PorterDuff.Mode mode = this.f12010E;
            if (mode != null) {
                AbstractC1670y.m6471e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f12009D;
            if (colorStateList != null) {
                AbstractC1670y.m6470d(menuItem, colorStateList);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m13074a() {
            this.f12019h = true;
            m13073i(this.f12012a.add(this.f12013b, this.f12020i, this.f12021j, this.f12022k));
        }

        /* JADX INFO: renamed from: b */
        public SubMenu m13075b() {
            this.f12019h = true;
            SubMenu subMenuAddSubMenu = this.f12012a.addSubMenu(this.f12013b, this.f12020i, this.f12021j, this.f12022k);
            m13073i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: d */
        public boolean m13076d() {
            return this.f12019h;
        }

        /* JADX INFO: renamed from: f */
        public void m13077f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C3352g.this.f12001c.obtainStyledAttributes(attributeSet, AbstractC6399j.f24602o1);
            this.f12013b = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24612q1, 0);
            this.f12014c = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24622s1, 0);
            this.f12015d = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24627t1, 0);
            this.f12016e = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24632u1, 0);
            this.f12017f = typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24617r1, true);
            this.f12018g = typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24607p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: g */
        public void m13078g(AttributeSet attributeSet) {
            C3419Z c3419zM13660u = C3419Z.m13660u(C3352g.this.f12001c, attributeSet, AbstractC6399j.f24637v1);
            this.f12020i = c3419zM13660u.m13675n(AbstractC6399j.f24652y1, 0);
            this.f12021j = (c3419zM13660u.m13672k(AbstractC6399j.f24426B1, this.f12014c) & (-65536)) | (c3419zM13660u.m13672k(AbstractC6399j.f24431C1, this.f12015d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.f12022k = c3419zM13660u.m13677p(AbstractC6399j.f24436D1);
            this.f12023l = c3419zM13660u.m13677p(AbstractC6399j.f24441E1);
            this.f12024m = c3419zM13660u.m13675n(AbstractC6399j.f24642w1, 0);
            this.f12025n = m13071c(c3419zM13660u.m13676o(AbstractC6399j.f24446F1));
            this.f12026o = c3419zM13660u.m13672k(AbstractC6399j.f24476M1, 4096);
            this.f12027p = m13071c(c3419zM13660u.m13676o(AbstractC6399j.f24451G1));
            this.f12028q = c3419zM13660u.m13672k(AbstractC6399j.f24492Q1, 4096);
            if (c3419zM13660u.m13680s(AbstractC6399j.f24456H1)) {
                this.f12029r = c3419zM13660u.m13662a(AbstractC6399j.f24456H1, false) ? 1 : 0;
            } else {
                this.f12029r = this.f12016e;
            }
            this.f12030s = c3419zM13660u.m13662a(AbstractC6399j.f24657z1, false);
            this.f12031t = c3419zM13660u.m13662a(AbstractC6399j.f24421A1, this.f12017f);
            this.f12032u = c3419zM13660u.m13662a(AbstractC6399j.f24647x1, this.f12018g);
            this.f12033v = c3419zM13660u.m13672k(AbstractC6399j.f24496R1, -1);
            this.f12037z = c3419zM13660u.m13676o(AbstractC6399j.f24460I1);
            this.f12034w = c3419zM13660u.m13675n(AbstractC6399j.f24464J1, 0);
            this.f12035x = c3419zM13660u.m13676o(AbstractC6399j.f24472L1);
            String strM13676o = c3419zM13660u.m13676o(AbstractC6399j.f24468K1);
            this.f12036y = strM13676o;
            boolean z10 = strM13676o != null;
            if (z10 && this.f12034w == 0 && this.f12035x == null) {
                this.f12006A = (AbstractC1624b) m13072e(strM13676o, C3352g.f11998f, C3352g.this.f12000b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f12006A = null;
            }
            this.f12007B = c3419zM13660u.m13677p(AbstractC6399j.f24480N1);
            this.f12008C = c3419zM13660u.m13677p(AbstractC6399j.f24500S1);
            if (c3419zM13660u.m13680s(AbstractC6399j.f24488P1)) {
                this.f12010E = AbstractC3391H.m13438e(c3419zM13660u.m13672k(AbstractC6399j.f24488P1, -1), this.f12010E);
            } else {
                this.f12010E = null;
            }
            if (c3419zM13660u.m13680s(AbstractC6399j.f24484O1)) {
                this.f12009D = c3419zM13660u.m13664c(AbstractC6399j.f24484O1);
            } else {
                this.f12009D = null;
            }
            c3419zM13660u.m13682x();
            this.f12019h = false;
        }

        /* JADX INFO: renamed from: h */
        public void m13079h() {
            this.f12013b = 0;
            this.f12014c = 0;
            this.f12015d = 0;
            this.f12016e = 0;
            this.f12017f = true;
            this.f12018g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f11997e = clsArr;
        f11998f = clsArr;
    }

    public C3352g(Context context) {
        super(context);
        this.f12001c = context;
        Object[] objArr = {context};
        this.f11999a = objArr;
        this.f12000b = objArr;
    }

    /* JADX INFO: renamed from: a */
    private Object m13068a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m13068a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: c */
    private void m13069c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.m13079h();
                    } else if (name2.equals("item")) {
                        if (!bVar.m13076d()) {
                            AbstractC1624b abstractC1624b = bVar.f12006A;
                            if (abstractC1624b == null || !abstractC1624b.mo6229a()) {
                                bVar.m13074a();
                            } else {
                                bVar.m13075b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.m13077f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.m13078g(attributeSet);
                } else if (name3.equals("menu")) {
                    m13069c(xmlPullParser, attributeSet, bVar.m13075b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: b */
    Object m13070b() {
        if (this.f12002d == null) {
            this.f12002d = m13068a(this.f12001c);
        }
        return this.f12002d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof InterfaceMenuC0578a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f12001c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C3361e) {
                    C3361e c3361e = (C3361e) menu;
                    if (c3361e.m13170F()) {
                        c3361e.m13197e0();
                        z10 = true;
                    }
                }
                m13069c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((C3361e) menu).m13195d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((C3361e) menu).m13195d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
