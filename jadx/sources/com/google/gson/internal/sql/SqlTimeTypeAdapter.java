package com.google.gson.internal.sql;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5737n;
import com.google.gson.InterfaceC5742s;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class SqlTimeTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: b */
    static final InterfaceC5742s f22178b = new InterfaceC5742s() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            Class clsM2536c = c0617a.m2536c();
            if (clsM2536c == Time.class) {
                return new SqlTimeTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final DateFormat f22179a;

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Time mo24341b(C0799a c0799a) {
        if (c0799a.m3174x0() == EnumC0800b.NULL) {
            c0799a.m3162B();
            return null;
        }
        try {
            return new Time(this.f22179a.parse(c0799a.m3163I()).getTime());
        } catch (ParseException e10) {
            throw new C5737n(e10);
        }
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void mo24342d(C0801c c0801c, Time time) {
        c0801c.mo3193K1(time == null ? null : this.f22179a.format((Date) time));
    }

    private SqlTimeTypeAdapter() {
        this.f22179a = new SimpleDateFormat("hh:mm:ss a");
    }
}
