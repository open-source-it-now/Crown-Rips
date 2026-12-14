package com.optimove.android.optistream;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import p383f6.AbstractC6483d;

/* JADX INFO: renamed from: com.optimove.android.optistream.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5885a extends SQLiteOpenHelper implements InterfaceC5887c {

    /* JADX INFO: renamed from: a */
    private File f22541a;

    public C5885a(Context context) {
        super(context, "Optistream.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f22541a = context.getDatabasePath("Optistream.db");
    }

    @Override // com.optimove.android.optistream.InterfaceC5887c
    /* JADX INFO: renamed from: c */
    public void mo25149c(String str) {
        try {
            getWritableDatabase().delete("optistream_events", "_id <= " + str, null);
        } catch (SQLiteException e10) {
            AbstractC6483d.m27584c("An SQL error occurred while removing events - %s, deleting the whole DB", e10.getMessage());
            close();
            this.f22541a.delete();
        } catch (Throwable th) {
            AbstractC6483d.m27584c("An error occurred while removing events - %s, deleting the whole DB", th.getMessage());
            close();
            this.f22541a.delete();
        }
    }

    @Override // com.optimove.android.optistream.InterfaceC5887c
    /* JADX INFO: renamed from: g */
    public InterfaceC5887c.a mo25150g(int i10) {
        try {
            ArrayList arrayList = new ArrayList();
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM optistream_events ORDER BY created_at ASC LIMIT " + i10, null);
            String string = null;
            for (boolean zMoveToFirst = cursorRawQuery.moveToFirst(); zMoveToFirst; zMoveToFirst = cursorRawQuery.moveToNext()) {
                arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)));
                if (cursorRawQuery.isLast()) {
                    string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id"));
                }
            }
            cursorRawQuery.close();
            return new InterfaceC5887c.a(string, arrayList);
        } catch (Exception e10) {
            AbstractC6483d.m27584c("An error occurred while querying events - %s", e10.getMessage());
            return null;
        }
    }

    @Override // com.optimove.android.optistream.InterfaceC5887c
    /* JADX INFO: renamed from: h */
    public boolean mo25151h(String str) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, str);
            contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
            writableDatabase.insert("optistream_events", null, contentValues);
            return true;
        } catch (Throwable th) {
            AbstractC6483d.m27584c("An error occurred while inserting events - %s", th.getMessage());
            return false;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE optistream_events (_id INTEGER PRIMARY KEY AUTOINCREMENT,data TEXT,created_at INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        onUpgrade(sQLiteDatabase, i10, i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS optistream_events");
        onCreate(sQLiteDatabase);
    }
}
