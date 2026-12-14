package com.optimove.android.optimobile;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "k_in_app.db";
    private static final int DB_VERSION = 4;
    private static final String SQL_CREATE_IN_APP_MESSAGES = "CREATE TABLE in_app_messages(inAppId INTEGER PRIMARY KEY, contentJson TEXT NOT NULL,presentedWhen TEXT NOT NULL,dataJson TEXT,badgeConfigJson TEXT,inboxConfigJson TEXT,inboxFrom DATETIME,inboxTo DATETIME,dismissedAt DATETIME,updatedAt DATETIME NOT NULL,expiresAt DATETIME,readAt DATETIME,sentAt DATETIME)";

    InAppDbHelper(Context context) {
        super(context, DB_NAME, (SQLiteDatabase.CursorFactory) null, 4);
    }

    private void upgradeToVersion2(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE in_app_messages ADD COLUMN expiresAt DATETIME;");
    }

    private void upgradeToVersion3(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE in_app_messages ADD COLUMN readAt DATETIME;");
        sQLiteDatabase.execSQL("ALTER TABLE in_app_messages ADD COLUMN sentAt DATETIME;");
    }

    private void upgradeToVersion4(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("UPDATE in_app_messages SET sentAt = updatedAt WHERE sentAt IS NULL ");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(SQL_CREATE_IN_APP_MESSAGES);
        } catch (SQLException e10) {
            Optimobile.log("Failed to create in app table");
            e10.printStackTrace();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        while (true) {
            i10++;
            if (i10 > i11) {
                return;
            }
            if (i10 == 2) {
                upgradeToVersion2(sQLiteDatabase);
            } else if (i10 == 3) {
                upgradeToVersion3(sQLiteDatabase);
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("onUpgrade() with unknown newVersion " + i11);
                }
                upgradeToVersion4(sQLiteDatabase);
            }
        }
    }
}
