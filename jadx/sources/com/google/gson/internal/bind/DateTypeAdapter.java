package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5737n;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p030C5.AbstractC0315d;
import p030C5.AbstractC0320i;
import p042D5.AbstractC0443a;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class DateTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5742s f22054b = new InterfaceC5742s() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            if (c0617a.m2536c() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final List f22055a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f22055a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (AbstractC0315d.m1200e()) {
            arrayList.add(AbstractC0320i.m1220c(2, 2));
        }
    }

    /* JADX INFO: renamed from: e */
    private synchronized Date m24377e(String str) {
        Iterator it = this.f22055a.iterator();
        while (it.hasNext()) {
            try {
                return ((DateFormat) it.next()).parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return AbstractC0443a.m1709c(str, new ParsePosition(0));
        } catch (ParseException e10) {
            throw new C5737n(str, e10);
        }
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date mo24341b(C0799a c0799a) throws IOException {
        if (c0799a.m3174x0() != EnumC0800b.NULL) {
            return m24377e(c0799a.m3163I());
        }
        c0799a.m3162B();
        return null;
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized void mo24342d(C0801c c0801c, Date date) {
        try {
            if (date == null) {
                c0801c.mo3204x0();
            } else {
                c0801c.mo3193K1(((DateFormat) this.f22055a.get(0)).format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
