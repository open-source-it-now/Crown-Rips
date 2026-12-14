.class public final Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;
.super Lq0/t$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/updates/db/UpdatesDatabase_Impl;->h(Lq0/f;)Lu0/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;


# direct methods
.method constructor <init>(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;->b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;

    .line 2
    .line 3
    const/16 p1, 0xd

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lq0/t$b;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lu0/g;)V
    .locals 0

    .line 1
    const-string p0, "db"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `updates` (`id` BLOB NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `scope_key` TEXT NOT NULL, `manifest` TEXT NOT NULL, `url` TEXT, `headers` TEXT, `launch_asset_id` INTEGER, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)"

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)"

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE TABLE IF NOT EXISTS `updates_assets` (`update_id` BLOB NOT NULL, `asset_id` INTEGER NOT NULL, PRIMARY KEY(`update_id`, `asset_id`), FOREIGN KEY(`update_id`) REFERENCES `updates`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )"

    .line 22
    .line 23
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_updates_assets_asset_id` ON `updates_assets` (`asset_id`)"

    .line 27
    .line 28
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "CREATE TABLE IF NOT EXISTS `assets` (`key` TEXT, `type` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `headers` TEXT, `extra_request_headers` TEXT, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `expected_hash` TEXT, `marked_for_deletion` INTEGER NOT NULL)"

    .line 32
    .line 33
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_assets_key` ON `assets` (`key`)"

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "CREATE TABLE IF NOT EXISTS `json_data` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, `last_updated` INTEGER NOT NULL, `scope_key` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)"

    .line 42
    .line 43
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_json_data_scope_key` ON `json_data` (`scope_key`)"

    .line 47
    .line 48
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 52
    .line 53
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'f2331836f27deacc936e75b3f1a360bd\')"

    .line 57
    .line 58
    invoke-interface {p1, p0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public b(Lu0/g;)V
    .locals 1

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "DROP TABLE IF EXISTS `updates`"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "DROP TABLE IF EXISTS `updates_assets`"

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "DROP TABLE IF EXISTS `assets`"

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "DROP TABLE IF EXISTS `json_data`"

    .line 22
    .line 23
    invoke-interface {p1, v0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;->b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;

    .line 27
    .line 28
    invoke-static {p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->X(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lq0/q$b;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lq0/q$b;->b(Lu0/g;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    return-void
.end method

.method public c(Lu0/g;)V
    .locals 1

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;->b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;

    .line 7
    .line 8
    invoke-static {p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->X(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lq0/q$b;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lq0/q$b;->a(Lu0/g;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public d(Lu0/g;)V
    .locals 1

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;->b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->Z(Lexpo/modules/updates/db/UpdatesDatabase_Impl;Lu0/g;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "PRAGMA foreign_keys = ON"

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lu0/g;->L(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;->b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;

    .line 17
    .line 18
    invoke-static {v0, p1}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->Y(Lexpo/modules/updates/db/UpdatesDatabase_Impl;Lu0/g;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;->b:Lexpo/modules/updates/db/UpdatesDatabase_Impl;

    .line 22
    .line 23
    invoke-static {p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->X(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lq0/q$b;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Lq0/q$b;->c(Lu0/g;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-void
.end method

.method public e(Lu0/g;)V
    .locals 0

    .line 1
    const-string p0, "db"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lu0/g;)V
    .locals 0

    .line 1
    const-string p0, "db"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ls0/b;->a(Lu0/g;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public g(Lu0/g;)Lq0/t$c;
    .locals 24

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "db"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/HashMap;

    .line 9
    .line 10
    const/16 v2, 0xd

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v3, Ls0/e$a;

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v9, 0x1

    .line 19
    const-string v4, "id"

    .line 20
    .line 21
    const-string v5, "BLOB"

    .line 22
    .line 23
    const/4 v6, 0x1

    .line 24
    const/4 v7, 0x1

    .line 25
    invoke-direct/range {v3 .. v9}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    const-string v4, "id"

    .line 29
    .line 30
    invoke-virtual {v1, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    new-instance v5, Ls0/e$a;

    .line 34
    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v11, 0x1

    .line 37
    const-string v6, "commit_time"

    .line 38
    .line 39
    const-string v7, "INTEGER"

    .line 40
    .line 41
    const/4 v8, 0x1

    .line 42
    const/4 v9, 0x0

    .line 43
    invoke-direct/range {v5 .. v11}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    const-string v3, "commit_time"

    .line 47
    .line 48
    invoke-virtual {v1, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    new-instance v6, Ls0/e$a;

    .line 52
    .line 53
    const/4 v11, 0x0

    .line 54
    const/4 v12, 0x1

    .line 55
    const-string v7, "runtime_version"

    .line 56
    .line 57
    const-string v8, "TEXT"

    .line 58
    .line 59
    const/4 v9, 0x1

    .line 60
    const/4 v10, 0x0

    .line 61
    invoke-direct/range {v6 .. v12}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    const-string v5, "runtime_version"

    .line 65
    .line 66
    invoke-virtual {v1, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    new-instance v7, Ls0/e$a;

    .line 70
    .line 71
    const/4 v12, 0x0

    .line 72
    const/4 v13, 0x1

    .line 73
    const-string v8, "scope_key"

    .line 74
    .line 75
    const-string v9, "TEXT"

    .line 76
    .line 77
    const/4 v10, 0x1

    .line 78
    const/4 v11, 0x0

    .line 79
    invoke-direct/range {v7 .. v13}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 80
    .line 81
    .line 82
    const-string v5, "scope_key"

    .line 83
    .line 84
    invoke-virtual {v1, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    new-instance v8, Ls0/e$a;

    .line 88
    .line 89
    const/4 v13, 0x0

    .line 90
    const/4 v14, 0x1

    .line 91
    const-string v9, "manifest"

    .line 92
    .line 93
    const-string v10, "TEXT"

    .line 94
    .line 95
    const/4 v11, 0x1

    .line 96
    const/4 v12, 0x0

    .line 97
    invoke-direct/range {v8 .. v14}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 98
    .line 99
    .line 100
    const-string v6, "manifest"

    .line 101
    .line 102
    invoke-virtual {v1, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    new-instance v9, Ls0/e$a;

    .line 106
    .line 107
    const/4 v14, 0x0

    .line 108
    const/4 v15, 0x1

    .line 109
    const-string v10, "url"

    .line 110
    .line 111
    const-string v11, "TEXT"

    .line 112
    .line 113
    const/4 v13, 0x0

    .line 114
    invoke-direct/range {v9 .. v15}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    const-string v6, "url"

    .line 118
    .line 119
    invoke-virtual {v1, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    new-instance v10, Ls0/e$a;

    .line 123
    .line 124
    const/4 v15, 0x0

    .line 125
    const/16 v16, 0x1

    .line 126
    .line 127
    const-string v11, "headers"

    .line 128
    .line 129
    const-string v12, "TEXT"

    .line 130
    .line 131
    const/4 v14, 0x0

    .line 132
    invoke-direct/range {v10 .. v16}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    const-string v7, "headers"

    .line 136
    .line 137
    invoke-virtual {v1, v7, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    new-instance v11, Ls0/e$a;

    .line 141
    .line 142
    const/16 v16, 0x0

    .line 143
    .line 144
    const/16 v17, 0x1

    .line 145
    .line 146
    const-string v12, "launch_asset_id"

    .line 147
    .line 148
    const-string v13, "INTEGER"

    .line 149
    .line 150
    const/4 v15, 0x0

    .line 151
    invoke-direct/range {v11 .. v17}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 152
    .line 153
    .line 154
    const-string v8, "launch_asset_id"

    .line 155
    .line 156
    invoke-virtual {v1, v8, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    new-instance v12, Ls0/e$a;

    .line 160
    .line 161
    const/16 v17, 0x0

    .line 162
    .line 163
    const/16 v18, 0x1

    .line 164
    .line 165
    const-string v13, "status"

    .line 166
    .line 167
    const-string v14, "INTEGER"

    .line 168
    .line 169
    const/4 v15, 0x1

    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    invoke-direct/range {v12 .. v18}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    const-string v9, "status"

    .line 176
    .line 177
    invoke-virtual {v1, v9, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    new-instance v13, Ls0/e$a;

    .line 181
    .line 182
    const/16 v18, 0x0

    .line 183
    .line 184
    const/16 v19, 0x1

    .line 185
    .line 186
    const-string v14, "keep"

    .line 187
    .line 188
    const-string v15, "INTEGER"

    .line 189
    .line 190
    const/16 v16, 0x1

    .line 191
    .line 192
    const/16 v17, 0x0

    .line 193
    .line 194
    invoke-direct/range {v13 .. v19}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    const-string v9, "keep"

    .line 198
    .line 199
    invoke-virtual {v1, v9, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    new-instance v14, Ls0/e$a;

    .line 203
    .line 204
    const/16 v19, 0x0

    .line 205
    .line 206
    const/16 v20, 0x1

    .line 207
    .line 208
    const-string v15, "last_accessed"

    .line 209
    .line 210
    const-string v16, "INTEGER"

    .line 211
    .line 212
    const/16 v17, 0x1

    .line 213
    .line 214
    const/16 v18, 0x0

    .line 215
    .line 216
    invoke-direct/range {v14 .. v20}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 217
    .line 218
    .line 219
    const-string v9, "last_accessed"

    .line 220
    .line 221
    invoke-virtual {v1, v9, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    new-instance v15, Ls0/e$a;

    .line 225
    .line 226
    const-string v20, "0"

    .line 227
    .line 228
    const/16 v21, 0x1

    .line 229
    .line 230
    const-string v16, "successful_launch_count"

    .line 231
    .line 232
    const-string v17, "INTEGER"

    .line 233
    .line 234
    const/16 v18, 0x1

    .line 235
    .line 236
    const/16 v19, 0x0

    .line 237
    .line 238
    invoke-direct/range {v15 .. v21}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    const-string v9, "successful_launch_count"

    .line 242
    .line 243
    invoke-virtual {v1, v9, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    new-instance v16, Ls0/e$a;

    .line 247
    .line 248
    const-string v21, "0"

    .line 249
    .line 250
    const/16 v22, 0x1

    .line 251
    .line 252
    const-string v17, "failed_launch_count"

    .line 253
    .line 254
    const-string v18, "INTEGER"

    .line 255
    .line 256
    const/16 v19, 0x1

    .line 257
    .line 258
    const/16 v20, 0x0

    .line 259
    .line 260
    invoke-direct/range {v16 .. v22}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 261
    .line 262
    .line 263
    move-object/from16 v9, v16

    .line 264
    .line 265
    const-string v10, "failed_launch_count"

    .line 266
    .line 267
    invoke-virtual {v1, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    new-instance v9, Ljava/util/HashSet;

    .line 271
    .line 272
    const/4 v10, 0x1

    .line 273
    invoke-direct {v9, v10}, Ljava/util/HashSet;-><init>(I)V

    .line 274
    .line 275
    .line 276
    new-instance v11, Ls0/e$c;

    .line 277
    .line 278
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 279
    .line 280
    .line 281
    move-result-object v15

    .line 282
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v16

    .line 286
    const-string v12, "assets"

    .line 287
    .line 288
    const-string v13, "CASCADE"

    .line 289
    .line 290
    const-string v14, "NO ACTION"

    .line 291
    .line 292
    invoke-direct/range {v11 .. v16}, Ls0/e$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v9, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    new-instance v11, Ljava/util/HashSet;

    .line 299
    .line 300
    const/4 v12, 0x2

    .line 301
    invoke-direct {v11, v12}, Ljava/util/HashSet;-><init>(I)V

    .line 302
    .line 303
    .line 304
    new-instance v13, Ls0/e$e;

    .line 305
    .line 306
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 307
    .line 308
    .line 309
    move-result-object v8

    .line 310
    const-string v14, "ASC"

    .line 311
    .line 312
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 313
    .line 314
    .line 315
    move-result-object v15

    .line 316
    const-string v2, "index_updates_launch_asset_id"

    .line 317
    .line 318
    const/4 v12, 0x0

    .line 319
    invoke-direct {v13, v2, v12, v8, v15}, Ls0/e$e;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v11, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    new-instance v2, Ls0/e$e;

    .line 326
    .line 327
    filled-new-array {v5, v3}, [Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    filled-new-array {v14, v14}, [Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v8

    .line 339
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    const-string v13, "index_updates_scope_key_commit_time"

    .line 344
    .line 345
    invoke-direct {v2, v13, v10, v3, v8}, Ls0/e$e;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v11, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    new-instance v2, Ls0/e;

    .line 352
    .line 353
    const-string v3, "updates"

    .line 354
    .line 355
    invoke-direct {v2, v3, v1, v9, v11}, Ls0/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 356
    .line 357
    .line 358
    sget-object v1, Ls0/e;->e:Ls0/e$b;

    .line 359
    .line 360
    invoke-virtual {v1, v0, v3}, Ls0/e$b;->a(Lu0/g;Ljava/lang/String;)Ls0/e;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-virtual {v2, v3}, Ls0/e;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v8

    .line 368
    const-string v9, "\n Found:\n"

    .line 369
    .line 370
    if-nez v8, :cond_0

    .line 371
    .line 372
    new-instance v0, Lq0/t$c;

    .line 373
    .line 374
    new-instance v1, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v4, "updates(expo.modules.updates.db.entity.UpdateEntity).\n Expected:\n"

    .line 380
    .line 381
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    invoke-direct {v0, v12, v1}, Lq0/t$c;-><init>(ZLjava/lang/String;)V

    .line 398
    .line 399
    .line 400
    return-object v0

    .line 401
    :cond_0
    new-instance v2, Ljava/util/HashMap;

    .line 402
    .line 403
    const/4 v3, 0x2

    .line 404
    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 405
    .line 406
    .line 407
    new-instance v17, Ls0/e$a;

    .line 408
    .line 409
    const/16 v22, 0x0

    .line 410
    .line 411
    const/16 v23, 0x1

    .line 412
    .line 413
    const-string v18, "update_id"

    .line 414
    .line 415
    const-string v19, "BLOB"

    .line 416
    .line 417
    const/16 v20, 0x1

    .line 418
    .line 419
    const/16 v21, 0x1

    .line 420
    .line 421
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 422
    .line 423
    .line 424
    move-object/from16 v3, v17

    .line 425
    .line 426
    const-string v8, "update_id"

    .line 427
    .line 428
    invoke-virtual {v2, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    new-instance v17, Ls0/e$a;

    .line 432
    .line 433
    const-string v18, "asset_id"

    .line 434
    .line 435
    const-string v19, "INTEGER"

    .line 436
    .line 437
    const/16 v21, 0x2

    .line 438
    .line 439
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 440
    .line 441
    .line 442
    move-object/from16 v3, v17

    .line 443
    .line 444
    const-string v11, "asset_id"

    .line 445
    .line 446
    invoke-virtual {v2, v11, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    new-instance v3, Ljava/util/HashSet;

    .line 450
    .line 451
    const/4 v13, 0x2

    .line 452
    invoke-direct {v3, v13}, Ljava/util/HashSet;-><init>(I)V

    .line 453
    .line 454
    .line 455
    new-instance v15, Ls0/e$c;

    .line 456
    .line 457
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 458
    .line 459
    .line 460
    move-result-object v19

    .line 461
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 462
    .line 463
    .line 464
    move-result-object v20

    .line 465
    const-string v16, "updates"

    .line 466
    .line 467
    const-string v17, "CASCADE"

    .line 468
    .line 469
    const-string v18, "NO ACTION"

    .line 470
    .line 471
    invoke-direct/range {v15 .. v20}, Ls0/e$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v3, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    new-instance v16, Ls0/e$c;

    .line 478
    .line 479
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 480
    .line 481
    .line 482
    move-result-object v20

    .line 483
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 484
    .line 485
    .line 486
    move-result-object v21

    .line 487
    const-string v17, "assets"

    .line 488
    .line 489
    const-string v18, "CASCADE"

    .line 490
    .line 491
    const-string v19, "NO ACTION"

    .line 492
    .line 493
    invoke-direct/range {v16 .. v21}, Ls0/e$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 494
    .line 495
    .line 496
    move-object/from16 v8, v16

    .line 497
    .line 498
    invoke-virtual {v3, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    new-instance v8, Ljava/util/HashSet;

    .line 502
    .line 503
    invoke-direct {v8, v10}, Ljava/util/HashSet;-><init>(I)V

    .line 504
    .line 505
    .line 506
    new-instance v13, Ls0/e$e;

    .line 507
    .line 508
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 509
    .line 510
    .line 511
    move-result-object v11

    .line 512
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 513
    .line 514
    .line 515
    move-result-object v15

    .line 516
    const-string v10, "index_updates_assets_asset_id"

    .line 517
    .line 518
    invoke-direct {v13, v10, v12, v11, v15}, Ls0/e$e;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v8, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    new-instance v10, Ls0/e;

    .line 525
    .line 526
    const-string v11, "updates_assets"

    .line 527
    .line 528
    invoke-direct {v10, v11, v2, v3, v8}, Ls0/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v1, v0, v11}, Ls0/e$b;->a(Lu0/g;Ljava/lang/String;)Ls0/e;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    invoke-virtual {v10, v2}, Ls0/e;->equals(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    move-result v3

    .line 539
    if-nez v3, :cond_1

    .line 540
    .line 541
    new-instance v0, Lq0/t$c;

    .line 542
    .line 543
    new-instance v1, Ljava/lang/StringBuilder;

    .line 544
    .line 545
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 546
    .line 547
    .line 548
    const-string v3, "updates_assets(expo.modules.updates.db.entity.UpdateAssetEntity).\n Expected:\n"

    .line 549
    .line 550
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v1

    .line 566
    invoke-direct {v0, v12, v1}, Lq0/t$c;-><init>(ZLjava/lang/String;)V

    .line 567
    .line 568
    .line 569
    return-object v0

    .line 570
    :cond_1
    new-instance v2, Ljava/util/HashMap;

    .line 571
    .line 572
    const/16 v3, 0xd

    .line 573
    .line 574
    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 575
    .line 576
    .line 577
    new-instance v17, Ls0/e$a;

    .line 578
    .line 579
    const/16 v22, 0x0

    .line 580
    .line 581
    const/16 v23, 0x1

    .line 582
    .line 583
    const/16 v20, 0x0

    .line 584
    .line 585
    const/16 v21, 0x0

    .line 586
    .line 587
    const-string v18, "key"

    .line 588
    .line 589
    const-string v19, "TEXT"

    .line 590
    .line 591
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 592
    .line 593
    .line 594
    move-object/from16 v3, v17

    .line 595
    .line 596
    const-string v8, "key"

    .line 597
    .line 598
    invoke-virtual {v2, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    new-instance v17, Ls0/e$a;

    .line 602
    .line 603
    const-string v18, "type"

    .line 604
    .line 605
    const-string v19, "TEXT"

    .line 606
    .line 607
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 608
    .line 609
    .line 610
    move-object/from16 v3, v17

    .line 611
    .line 612
    const-string v10, "type"

    .line 613
    .line 614
    invoke-virtual {v2, v10, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    new-instance v17, Ls0/e$a;

    .line 618
    .line 619
    const/16 v20, 0x1

    .line 620
    .line 621
    const/16 v21, 0x1

    .line 622
    .line 623
    const-string v18, "id"

    .line 624
    .line 625
    const-string v19, "INTEGER"

    .line 626
    .line 627
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 628
    .line 629
    .line 630
    move-object/from16 v3, v17

    .line 631
    .line 632
    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    new-instance v17, Ls0/e$a;

    .line 636
    .line 637
    const/16 v20, 0x0

    .line 638
    .line 639
    const/16 v21, 0x0

    .line 640
    .line 641
    const-string v18, "url"

    .line 642
    .line 643
    const-string v19, "TEXT"

    .line 644
    .line 645
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 646
    .line 647
    .line 648
    move-object/from16 v3, v17

    .line 649
    .line 650
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    new-instance v17, Ls0/e$a;

    .line 654
    .line 655
    const-string v18, "headers"

    .line 656
    .line 657
    const-string v19, "TEXT"

    .line 658
    .line 659
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 660
    .line 661
    .line 662
    move-object/from16 v3, v17

    .line 663
    .line 664
    invoke-virtual {v2, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    new-instance v17, Ls0/e$a;

    .line 668
    .line 669
    const-string v18, "extra_request_headers"

    .line 670
    .line 671
    const-string v19, "TEXT"

    .line 672
    .line 673
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 674
    .line 675
    .line 676
    move-object/from16 v3, v17

    .line 677
    .line 678
    const-string v6, "extra_request_headers"

    .line 679
    .line 680
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    new-instance v17, Ls0/e$a;

    .line 684
    .line 685
    const-string v18, "metadata"

    .line 686
    .line 687
    const-string v19, "TEXT"

    .line 688
    .line 689
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 690
    .line 691
    .line 692
    move-object/from16 v3, v17

    .line 693
    .line 694
    const-string v6, "metadata"

    .line 695
    .line 696
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    new-instance v17, Ls0/e$a;

    .line 700
    .line 701
    const-string v18, "download_time"

    .line 702
    .line 703
    const-string v19, "INTEGER"

    .line 704
    .line 705
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 706
    .line 707
    .line 708
    move-object/from16 v3, v17

    .line 709
    .line 710
    const-string v6, "download_time"

    .line 711
    .line 712
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 713
    .line 714
    .line 715
    new-instance v17, Ls0/e$a;

    .line 716
    .line 717
    const-string v18, "relative_path"

    .line 718
    .line 719
    const-string v19, "TEXT"

    .line 720
    .line 721
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 722
    .line 723
    .line 724
    move-object/from16 v3, v17

    .line 725
    .line 726
    const-string v6, "relative_path"

    .line 727
    .line 728
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    new-instance v17, Ls0/e$a;

    .line 732
    .line 733
    const-string v18, "hash"

    .line 734
    .line 735
    const-string v19, "BLOB"

    .line 736
    .line 737
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 738
    .line 739
    .line 740
    move-object/from16 v3, v17

    .line 741
    .line 742
    const-string v6, "hash"

    .line 743
    .line 744
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    new-instance v17, Ls0/e$a;

    .line 748
    .line 749
    const/16 v20, 0x1

    .line 750
    .line 751
    const-string v18, "hash_type"

    .line 752
    .line 753
    const-string v19, "INTEGER"

    .line 754
    .line 755
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 756
    .line 757
    .line 758
    move-object/from16 v3, v17

    .line 759
    .line 760
    const-string v6, "hash_type"

    .line 761
    .line 762
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    new-instance v17, Ls0/e$a;

    .line 766
    .line 767
    const/16 v20, 0x0

    .line 768
    .line 769
    const-string v18, "expected_hash"

    .line 770
    .line 771
    const-string v19, "TEXT"

    .line 772
    .line 773
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 774
    .line 775
    .line 776
    move-object/from16 v3, v17

    .line 777
    .line 778
    const-string v6, "expected_hash"

    .line 779
    .line 780
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    new-instance v17, Ls0/e$a;

    .line 784
    .line 785
    const/16 v20, 0x1

    .line 786
    .line 787
    const-string v18, "marked_for_deletion"

    .line 788
    .line 789
    const-string v19, "INTEGER"

    .line 790
    .line 791
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 792
    .line 793
    .line 794
    move-object/from16 v3, v17

    .line 795
    .line 796
    const-string v6, "marked_for_deletion"

    .line 797
    .line 798
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    new-instance v3, Ljava/util/HashSet;

    .line 802
    .line 803
    invoke-direct {v3, v12}, Ljava/util/HashSet;-><init>(I)V

    .line 804
    .line 805
    .line 806
    new-instance v6, Ljava/util/HashSet;

    .line 807
    .line 808
    const/4 v7, 0x1

    .line 809
    invoke-direct {v6, v7}, Ljava/util/HashSet;-><init>(I)V

    .line 810
    .line 811
    .line 812
    new-instance v10, Ls0/e$e;

    .line 813
    .line 814
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 815
    .line 816
    .line 817
    move-result-object v11

    .line 818
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 819
    .line 820
    .line 821
    move-result-object v13

    .line 822
    const-string v15, "index_assets_key"

    .line 823
    .line 824
    invoke-direct {v10, v15, v7, v11, v13}, Ls0/e$e;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 825
    .line 826
    .line 827
    invoke-virtual {v6, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 828
    .line 829
    .line 830
    new-instance v7, Ls0/e;

    .line 831
    .line 832
    const-string v10, "assets"

    .line 833
    .line 834
    invoke-direct {v7, v10, v2, v3, v6}, Ls0/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 835
    .line 836
    .line 837
    invoke-virtual {v1, v0, v10}, Ls0/e$b;->a(Lu0/g;Ljava/lang/String;)Ls0/e;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    invoke-virtual {v7, v2}, Ls0/e;->equals(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v3

    .line 845
    if-nez v3, :cond_2

    .line 846
    .line 847
    new-instance v0, Lq0/t$c;

    .line 848
    .line 849
    new-instance v1, Ljava/lang/StringBuilder;

    .line 850
    .line 851
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 852
    .line 853
    .line 854
    const-string v3, "assets(expo.modules.updates.db.entity.AssetEntity).\n Expected:\n"

    .line 855
    .line 856
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 857
    .line 858
    .line 859
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 860
    .line 861
    .line 862
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 863
    .line 864
    .line 865
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 866
    .line 867
    .line 868
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v1

    .line 872
    invoke-direct {v0, v12, v1}, Lq0/t$c;-><init>(ZLjava/lang/String;)V

    .line 873
    .line 874
    .line 875
    return-object v0

    .line 876
    :cond_2
    new-instance v2, Ljava/util/HashMap;

    .line 877
    .line 878
    const/4 v3, 0x5

    .line 879
    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 880
    .line 881
    .line 882
    new-instance v17, Ls0/e$a;

    .line 883
    .line 884
    const/16 v22, 0x0

    .line 885
    .line 886
    const/16 v23, 0x1

    .line 887
    .line 888
    const-string v18, "key"

    .line 889
    .line 890
    const-string v19, "TEXT"

    .line 891
    .line 892
    const/16 v20, 0x1

    .line 893
    .line 894
    const/16 v21, 0x0

    .line 895
    .line 896
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 897
    .line 898
    .line 899
    move-object/from16 v3, v17

    .line 900
    .line 901
    invoke-virtual {v2, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    new-instance v17, Ls0/e$a;

    .line 905
    .line 906
    const-string v18, "value"

    .line 907
    .line 908
    const-string v19, "TEXT"

    .line 909
    .line 910
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 911
    .line 912
    .line 913
    move-object/from16 v3, v17

    .line 914
    .line 915
    const-string v6, "value"

    .line 916
    .line 917
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 918
    .line 919
    .line 920
    new-instance v17, Ls0/e$a;

    .line 921
    .line 922
    const-string v18, "last_updated"

    .line 923
    .line 924
    const-string v19, "INTEGER"

    .line 925
    .line 926
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 927
    .line 928
    .line 929
    move-object/from16 v3, v17

    .line 930
    .line 931
    const-string v6, "last_updated"

    .line 932
    .line 933
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 934
    .line 935
    .line 936
    new-instance v17, Ls0/e$a;

    .line 937
    .line 938
    const-string v18, "scope_key"

    .line 939
    .line 940
    const-string v19, "TEXT"

    .line 941
    .line 942
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 943
    .line 944
    .line 945
    move-object/from16 v3, v17

    .line 946
    .line 947
    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 948
    .line 949
    .line 950
    new-instance v17, Ls0/e$a;

    .line 951
    .line 952
    const-string v18, "id"

    .line 953
    .line 954
    const-string v19, "INTEGER"

    .line 955
    .line 956
    const/16 v21, 0x1

    .line 957
    .line 958
    invoke-direct/range {v17 .. v23}, Ls0/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 959
    .line 960
    .line 961
    move-object/from16 v3, v17

    .line 962
    .line 963
    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    new-instance v3, Ljava/util/HashSet;

    .line 967
    .line 968
    invoke-direct {v3, v12}, Ljava/util/HashSet;-><init>(I)V

    .line 969
    .line 970
    .line 971
    new-instance v4, Ljava/util/HashSet;

    .line 972
    .line 973
    const/4 v7, 0x1

    .line 974
    invoke-direct {v4, v7}, Ljava/util/HashSet;-><init>(I)V

    .line 975
    .line 976
    .line 977
    new-instance v6, Ls0/e$e;

    .line 978
    .line 979
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 980
    .line 981
    .line 982
    move-result-object v5

    .line 983
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 984
    .line 985
    .line 986
    move-result-object v7

    .line 987
    const-string v8, "index_json_data_scope_key"

    .line 988
    .line 989
    invoke-direct {v6, v8, v12, v5, v7}, Ls0/e$e;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 990
    .line 991
    .line 992
    invoke-virtual {v4, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 993
    .line 994
    .line 995
    new-instance v5, Ls0/e;

    .line 996
    .line 997
    const-string v6, "json_data"

    .line 998
    .line 999
    invoke-direct {v5, v6, v2, v3, v4}, Ls0/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 1000
    .line 1001
    .line 1002
    invoke-virtual {v1, v0, v6}, Ls0/e$b;->a(Lu0/g;Ljava/lang/String;)Ls0/e;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v0

    .line 1006
    invoke-virtual {v5, v0}, Ls0/e;->equals(Ljava/lang/Object;)Z

    .line 1007
    .line 1008
    .line 1009
    move-result v1

    .line 1010
    if-nez v1, :cond_3

    .line 1011
    .line 1012
    new-instance v1, Lq0/t$c;

    .line 1013
    .line 1014
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1015
    .line 1016
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1017
    .line 1018
    .line 1019
    const-string v3, "json_data(expo.modules.updates.db.entity.JSONDataEntity).\n Expected:\n"

    .line 1020
    .line 1021
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1022
    .line 1023
    .line 1024
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1028
    .line 1029
    .line 1030
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1031
    .line 1032
    .line 1033
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v0

    .line 1037
    invoke-direct {v1, v12, v0}, Lq0/t$c;-><init>(ZLjava/lang/String;)V

    .line 1038
    .line 1039
    .line 1040
    return-object v1

    .line 1041
    :cond_3
    new-instance v0, Lq0/t$c;

    .line 1042
    .line 1043
    const/4 v1, 0x0

    .line 1044
    const/4 v7, 0x1

    .line 1045
    invoke-direct {v0, v7, v1}, Lq0/t$c;-><init>(ZLjava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    return-object v0
.end method
