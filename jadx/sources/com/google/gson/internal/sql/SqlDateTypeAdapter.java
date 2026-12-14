package com.google.gson.internal.sql;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5737n;
import com.google.gson.InterfaceC5742s;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class SqlDateTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: b */
    static final InterfaceC5742s f22176b = new InterfaceC5742s() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            Class clsM2536c = c0617a.m2536c();
            if (clsM2536c == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final DateFormat f22177a;

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Date mo24341b(C0799a c0799a) {
        if (c0799a.m3174x0() == EnumC0800b.NULL) {
            c0799a.m3162B();
            return null;
        }
        try {
            return new Date(this.f22177a.parse(c0799a.m3163I()).getTime());
        } catch (ParseException e10) {
            throw new C5737n(e10);
        }
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void mo24342d(C0801c c0801c, Date date) {
        c0801c.mo3193K1(date == null ? null : this.f22177a.format((java.util.Date) date));
    }

    private SqlDateTypeAdapter() {
        this.f22177a = new SimpleDateFormat("MMM d, yyyy");
    }
}
