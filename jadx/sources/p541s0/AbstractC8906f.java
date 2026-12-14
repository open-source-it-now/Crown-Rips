package p541s0;

import android.database.Cursor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9093g;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: s0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8906f {
    /* JADX INFO: renamed from: a */
    private static final Map m38055a(InterfaceC9093g interfaceC9093g, String str) throws IOException {
        Cursor cursorMo37248F0 = interfaceC9093g.mo37248F0("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorMo37248F0.getColumnCount() <= 0) {
                Map mapI = AbstractC7944L.m34333i();
                AbstractC9148c.m39313a(cursorMo37248F0, null);
                return mapI;
            }
            int columnIndex = cursorMo37248F0.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
            int columnIndex2 = cursorMo37248F0.getColumnIndex("type");
            int columnIndex3 = cursorMo37248F0.getColumnIndex("notnull");
            int columnIndex4 = cursorMo37248F0.getColumnIndex("pk");
            int columnIndex5 = cursorMo37248F0.getColumnIndex("dflt_value");
            Map mapC = AbstractC7944L.m34327c();
            while (cursorMo37248F0.moveToNext()) {
                String name = cursorMo37248F0.getString(columnIndex);
                String type = cursorMo37248F0.getString(columnIndex2);
                boolean z10 = cursorMo37248F0.getInt(columnIndex3) != 0;
                int i10 = cursorMo37248F0.getInt(columnIndex4);
                String string = cursorMo37248F0.getString(columnIndex5);
                Intrinsics.checkNotNullExpressionValue(name, "name");
                Intrinsics.checkNotNullExpressionValue(type, "type");
                mapC.put(name, new C8905e.a(name, type, z10, i10, string, 2));
            }
            Map mapB = AbstractC7944L.m34326b(mapC);
            AbstractC9148c.m39313a(cursorMo37248F0, null);
            return mapB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(cursorMo37248F0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static final List m38056b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(Constants.MessagePayloadKeys.FROM);
        int columnIndex4 = cursor.getColumnIndex("to");
        List listC = CollectionsKt.m34517c();
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(columnIndex);
            int i11 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(toColumnIndex)");
            listC.add(new C8905e.d(i10, i11, string, string2));
        }
        return CollectionsKt.m34252J0(CollectionsKt.m34515a(listC));
    }

    /* JADX INFO: renamed from: c */
    private static final Set m38057c(InterfaceC9093g interfaceC9093g, String str) throws IOException {
        Cursor cursorMo37248F0 = interfaceC9093g.mo37248F0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo37248F0.getColumnIndex("id");
            int columnIndex2 = cursorMo37248F0.getColumnIndex("seq");
            int columnIndex3 = cursorMo37248F0.getColumnIndex("table");
            int columnIndex4 = cursorMo37248F0.getColumnIndex("on_delete");
            int columnIndex5 = cursorMo37248F0.getColumnIndex("on_update");
            List listM38056b = m38056b(cursorMo37248F0);
            cursorMo37248F0.moveToPosition(-1);
            Set setB = AbstractC7953V.m34361b();
            while (cursorMo37248F0.moveToNext()) {
                if (cursorMo37248F0.getInt(columnIndex2) == 0) {
                    int i10 = cursorMo37248F0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<C8905e.d> arrayList3 = new ArrayList();
                    for (Object obj : listM38056b) {
                        if (((C8905e.d) obj).m38053c() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    for (C8905e.d dVar : arrayList3) {
                        arrayList.add(dVar.m38052b());
                        arrayList2.add(dVar.m38054d());
                    }
                    String string = cursorMo37248F0.getString(columnIndex3);
                    Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursorMo37248F0.getString(columnIndex4);
                    Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursorMo37248F0.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(onUpdateColumnIndex)");
                    setB.add(new C8905e.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set setA = AbstractC7953V.m34360a(setB);
            AbstractC9148c.m39313a(cursorMo37248F0, null);
            return setA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(cursorMo37248F0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static final C8905e.e m38058d(InterfaceC9093g interfaceC9093g, String str, boolean z10) throws IOException {
        Cursor cursorMo37248F0 = interfaceC9093g.mo37248F0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorMo37248F0.getColumnIndex("seqno");
            int columnIndex2 = cursorMo37248F0.getColumnIndex("cid");
            int columnIndex3 = cursorMo37248F0.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
            int columnIndex4 = cursorMo37248F0.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorMo37248F0.moveToNext()) {
                    if (cursorMo37248F0.getInt(columnIndex2) >= 0) {
                        int i10 = cursorMo37248F0.getInt(columnIndex);
                        String columnName = cursorMo37248F0.getString(columnIndex3);
                        String str2 = cursorMo37248F0.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i10);
                        Intrinsics.checkNotNullExpressionValue(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "columnsMap.values");
                List listT0 = CollectionsKt.m34262T0(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "ordersMap.values");
                C8905e.e eVar = new C8905e.e(str, z10, listT0, CollectionsKt.m34262T0(collectionValues2));
                AbstractC9148c.m39313a(cursorMo37248F0, null);
                return eVar;
            }
            AbstractC9148c.m39313a(cursorMo37248F0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(cursorMo37248F0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static final Set m38059e(InterfaceC9093g interfaceC9093g, String str) throws IOException {
        Cursor cursorMo37248F0 = interfaceC9093g.mo37248F0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo37248F0.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
            int columnIndex2 = cursorMo37248F0.getColumnIndex("origin");
            int columnIndex3 = cursorMo37248F0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set setB = AbstractC7953V.m34361b();
                while (cursorMo37248F0.moveToNext()) {
                    if (Intrinsics.m34617b("c", cursorMo37248F0.getString(columnIndex2))) {
                        String name = cursorMo37248F0.getString(columnIndex);
                        boolean z10 = true;
                        if (cursorMo37248F0.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        C8905e.e eVarM38058d = m38058d(interfaceC9093g, name, z10);
                        if (eVarM38058d == null) {
                            AbstractC9148c.m39313a(cursorMo37248F0, null);
                            return null;
                        }
                        setB.add(eVarM38058d);
                    }
                }
                Set setA = AbstractC7953V.m34360a(setB);
                AbstractC9148c.m39313a(cursorMo37248F0, null);
                return setA;
            }
            AbstractC9148c.m39313a(cursorMo37248F0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(cursorMo37248F0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final C8905e m38060f(InterfaceC9093g database, String tableName) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new C8905e(tableName, m38055a(database, tableName), m38057c(database, tableName), m38059e(database, tableName));
    }
}
