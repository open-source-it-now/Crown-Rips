.class public abstract Landroidx/profileinstaller/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/profileinstaller/n$c;,
        Landroidx/profileinstaller/n$b;,
        Landroidx/profileinstaller/n$a;
    }
.end annotation


# static fields
.field private static final a:Landroidx/concurrent/futures/e;

.field private static final b:Ljava/lang/Object;

.field private static c:Landroidx/profileinstaller/n$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Landroidx/concurrent/futures/e;->k()Landroidx/concurrent/futures/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Landroidx/profileinstaller/n;->a:Landroidx/concurrent/futures/e;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object v0, Landroidx/profileinstaller/n;->b:Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    sput-object v0, Landroidx/profileinstaller/n;->c:Landroidx/profileinstaller/n$c;

    .line 16
    .line 17
    return-void
.end method

.method private static a(Landroid/content/Context;)J
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v2, 0x21

    .line 12
    .line 13
    if-lt v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {v0, p0}, Landroidx/profileinstaller/n$a;->a(Landroid/content/pm/PackageManager;Landroid/content/Context;)Landroid/content/pm/PackageInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-wide v0, p0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 20
    .line 21
    return-wide v0

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget-wide v0, p0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 32
    .line 33
    return-wide v0
.end method

.method private static b(IZZ)Landroidx/profileinstaller/n$c;
    .locals 1

    .line 1
    new-instance v0, Landroidx/profileinstaller/n$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/profileinstaller/n$c;-><init>(IZZ)V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/profileinstaller/n;->c:Landroidx/profileinstaller/n$c;

    .line 7
    .line 8
    sget-object p0, Landroidx/profileinstaller/n;->a:Landroidx/concurrent/futures/e;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/concurrent/futures/e;->set(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    sget-object p0, Landroidx/profileinstaller/n;->c:Landroidx/profileinstaller/n$c;

    .line 14
    .line 15
    return-object p0
.end method

.method static c(Landroid/content/Context;Z)Landroidx/profileinstaller/n$c;
    .locals 18

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Landroidx/profileinstaller/n;->c:Landroidx/profileinstaller/n$c;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    sget-object v1, Landroidx/profileinstaller/n;->b:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    :try_start_0
    sget-object v0, Landroidx/profileinstaller/n;->c:Landroidx/profileinstaller/n$c;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    monitor-exit v1

    .line 18
    return-object v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto/16 :goto_6

    .line 21
    .line 22
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v2, 0x1e

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    if-ne v0, v2, :cond_2

    .line 28
    .line 29
    const/high16 v0, 0x40000

    .line 30
    .line 31
    invoke-static {v0, v3, v3}, Landroidx/profileinstaller/n;->b(IZZ)Landroidx/profileinstaller/n$c;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    monitor-exit v1

    .line 36
    return-object v0

    .line 37
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 38
    .line 39
    new-instance v2, Ljava/io/File;

    .line 40
    .line 41
    const-string v4, "/data/misc/profiles/ref/"

    .line 42
    .line 43
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-direct {v2, v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v4, "primary.prof"

    .line 51
    .line 52
    invoke-direct {v0, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const-wide/16 v6, 0x0

    .line 64
    .line 65
    const/4 v2, 0x1

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    cmp-long v0, v4, v6

    .line 69
    .line 70
    if-lez v0, :cond_3

    .line 71
    .line 72
    move v0, v2

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    move v0, v3

    .line 75
    :goto_0
    new-instance v8, Ljava/io/File;

    .line 76
    .line 77
    new-instance v9, Ljava/io/File;

    .line 78
    .line 79
    const-string v10, "/data/misc/profiles/cur/0/"

    .line 80
    .line 81
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    invoke-direct {v9, v10, v11}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v10, "primary.prof"

    .line 89
    .line 90
    invoke-direct {v8, v9, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v8}, Ljava/io/File;->length()J

    .line 94
    .line 95
    .line 96
    move-result-wide v16

    .line 97
    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    .line 98
    .line 99
    .line 100
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    if-eqz v8, :cond_4

    .line 102
    .line 103
    cmp-long v6, v16, v6

    .line 104
    .line 105
    if-lez v6, :cond_4

    .line 106
    .line 107
    move v6, v2

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    move v6, v3

    .line 110
    :goto_1
    :try_start_1
    invoke-static/range {p0 .. p0}, Landroidx/profileinstaller/n;->a(Landroid/content/Context;)J

    .line 111
    .line 112
    .line 113
    move-result-wide v14
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    :try_start_2
    new-instance v7, Ljava/io/File;

    .line 115
    .line 116
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    const-string v9, "profileInstalled"

    .line 121
    .line 122
    invoke-direct {v7, v8, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 126
    .line 127
    .line 128
    move-result v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 129
    if-eqz v8, :cond_5

    .line 130
    .line 131
    :try_start_3
    invoke-static {v7}, Landroidx/profileinstaller/n$b;->a(Ljava/io/File;)Landroidx/profileinstaller/n$b;

    .line 132
    .line 133
    .line 134
    move-result-object v8
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 135
    goto :goto_2

    .line 136
    :catch_0
    const/high16 v2, 0x20000

    .line 137
    .line 138
    :try_start_4
    invoke-static {v2, v0, v6}, Landroidx/profileinstaller/n;->b(IZZ)Landroidx/profileinstaller/n$c;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    monitor-exit v1

    .line 143
    return-object v0

    .line 144
    :cond_5
    const/4 v8, 0x0

    .line 145
    :goto_2
    const/4 v9, 0x2

    .line 146
    if-eqz v8, :cond_7

    .line 147
    .line 148
    iget-wide v10, v8, Landroidx/profileinstaller/n$b;->c:J

    .line 149
    .line 150
    cmp-long v10, v10, v14

    .line 151
    .line 152
    if-nez v10, :cond_7

    .line 153
    .line 154
    iget v10, v8, Landroidx/profileinstaller/n$b;->b:I

    .line 155
    .line 156
    if-ne v10, v9, :cond_6

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_6
    move v3, v10

    .line 160
    goto :goto_4

    .line 161
    :cond_7
    :goto_3
    if-eqz v0, :cond_8

    .line 162
    .line 163
    move v3, v2

    .line 164
    goto :goto_4

    .line 165
    :cond_8
    if-eqz v6, :cond_9

    .line 166
    .line 167
    move v3, v9

    .line 168
    :cond_9
    :goto_4
    if-eqz p1, :cond_a

    .line 169
    .line 170
    if-eqz v6, :cond_a

    .line 171
    .line 172
    if-eq v3, v2, :cond_a

    .line 173
    .line 174
    move v3, v9

    .line 175
    :cond_a
    if-eqz v8, :cond_b

    .line 176
    .line 177
    iget v10, v8, Landroidx/profileinstaller/n$b;->b:I

    .line 178
    .line 179
    if-ne v10, v9, :cond_b

    .line 180
    .line 181
    if-ne v3, v2, :cond_b

    .line 182
    .line 183
    iget-wide v9, v8, Landroidx/profileinstaller/n$b;->d:J

    .line 184
    .line 185
    cmp-long v2, v4, v9

    .line 186
    .line 187
    if-gez v2, :cond_b

    .line 188
    .line 189
    const/4 v3, 0x3

    .line 190
    :cond_b
    move v13, v3

    .line 191
    new-instance v11, Landroidx/profileinstaller/n$b;

    .line 192
    .line 193
    const/4 v12, 0x1

    .line 194
    invoke-direct/range {v11 .. v17}, Landroidx/profileinstaller/n$b;-><init>(IIJJ)V

    .line 195
    .line 196
    .line 197
    if-eqz v8, :cond_c

    .line 198
    .line 199
    invoke-virtual {v8, v11}, Landroidx/profileinstaller/n$b;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 203
    if-nez v2, :cond_d

    .line 204
    .line 205
    :cond_c
    :try_start_5
    invoke-virtual {v11, v7}, Landroidx/profileinstaller/n$b;->b(Ljava/io/File;)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 206
    .line 207
    .line 208
    goto :goto_5

    .line 209
    :catch_1
    const/high16 v13, 0x30000

    .line 210
    .line 211
    :cond_d
    :goto_5
    :try_start_6
    invoke-static {v13, v0, v6}, Landroidx/profileinstaller/n;->b(IZZ)Landroidx/profileinstaller/n$c;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    monitor-exit v1

    .line 216
    return-object v0

    .line 217
    :catch_2
    const/high16 v2, 0x10000

    .line 218
    .line 219
    invoke-static {v2, v0, v6}, Landroidx/profileinstaller/n;->b(IZZ)Landroidx/profileinstaller/n$c;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    monitor-exit v1

    .line 224
    return-object v0

    .line 225
    :goto_6
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 226
    throw v0
.end method
