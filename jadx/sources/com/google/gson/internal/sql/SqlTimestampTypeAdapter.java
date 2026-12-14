package com.google.gson.internal.sql;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.InterfaceC5742s;
import java.sql.Timestamp;
import java.util.Date;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class SqlTimestampTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: b */
    static final InterfaceC5742s f22180b = new InterfaceC5742s() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            if (c0617a.m2536c() == Timestamp.class) {
                return new SqlTimestampTypeAdapter(c5671d.m24330l(Date.class));
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final AbstractC5741r f22181a;

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp mo24341b(C0799a c0799a) {
        Date date = (Date) this.f22181a.mo24341b(c0799a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo24342d(C0801c c0801c, Timestamp timestamp) {
        this.f22181a.mo24342d(c0801c, timestamp);
    }

    private SqlTimestampTypeAdapter(AbstractC5741r abstractC5741r) {
        this.f22181a = abstractC5741r;
    }
}
