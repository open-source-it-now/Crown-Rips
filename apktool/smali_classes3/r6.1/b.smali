.class public final Lr6/b;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ/\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\u00082\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Lr6/b;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lk5/a;",
        "updateInfo",
        "Landroid/app/Activity;",
        "activity",
        "",
        "v",
        "(Lk5/a;Landroid/app/Activity;)Ljava/lang/String;",
        "status",
        "",
        "availableVersionCode",
        "",
        "",
        "t",
        "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;",
        "Landroid/content/Context;",
        "context",
        "u",
        "(Landroid/content/Context;)Ljava/lang/String;",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Lk5/b;",
        "d",
        "Lkotlin/Lazy;",
        "s",
        "()Lk5/b;",
        "appUpdateManager",
        "store-update_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final d:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr6/a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lr6/a;-><init>(Lr6/b;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lr6/b;->d:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic m(Lr6/b;)Lk5/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lr6/b;->r(Lr6/b;)Lk5/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Lr6/b;)Lk5/b;
    .locals 0

    .line 1
    invoke-direct {p0}, Lr6/b;->s()Lk5/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Lr6/b;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lr6/b;->t(Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Lr6/b;Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lr6/b;->u(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(Lr6/b;Lk5/a;Landroid/app/Activity;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lr6/b;->v(Lk5/a;Landroid/app/Activity;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final r(Lr6/b;)Lk5/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LV6/d;->z()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lk5/c;->a(Landroid/content/Context;)Lk5/b;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "create(...)"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "React context lost"

    .line 24
    .line 25
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0
.end method

.method private final s()Lk5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lr6/b;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lk5/b;

    .line 8
    .line 9
    return-object p0
.end method

.method private final t(Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;
    .locals 0

    .line 1
    const-string p0, "status"

    .line 2
    .line 3
    invoke-static {p0, p1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string p1, "availableVersionCode"

    .line 8
    .line 9
    invoke-static {p1, p2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    filled-new-array {p0, p1}, [Lkotlin/Pair;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private final u(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v0, 0x1e

    .line 4
    .line 5
    if-lt p0, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, Lcom/appsflyer/internal/x;->a(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/InstallSourceInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lcom/appsflyer/internal/z;->a(Landroid/content/pm/InstallSourceInfo;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Landroid/content/pm/PackageManager;->getInstallerPackageName(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return-object p0

    .line 37
    :catch_0
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method

.method private final v(Lk5/a;Landroid/app/Activity;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lk5/a;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-virtual {p1, v2}, Lk5/a;->b(I)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    const-string v1, "unavailable"

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_2
    :try_start_0
    invoke-direct {p0}, Lr6/b;->s()Lk5/b;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {v2}, Lk5/d;->c(I)Lk5/d;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/16 v2, 0x5707

    .line 34
    .line 35
    invoke-interface {p0, p1, p2, v0, v2}, Lk5/b;->b(Lk5/a;Landroid/app/Activity;Lk5/d;I)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_3

    .line 40
    .line 41
    const-string p0, "started"
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    return-object p0

    .line 44
    :catch_0
    :cond_3
    return-object v1
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 13

    .line 1
    const-class v0, LV6/s;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ".ModuleDefinition"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "["

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, "ExpoModulesCore"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, "] "

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lz0/a;->b(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    new-instance v1, Lh7/d;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "StoreUpdate"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Lh7/a;->r(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "onImmediateResult"

    .line 65
    .line 66
    filled-new-array {v2}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2}, Li7/f;->d([Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v2, "getUpdateInfo"

    .line 74
    .line 75
    invoke-static {v0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 79
    sget-object v4, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    const-string v6, "io.github.lukmccall.pika.typeDescriptorOf"

    .line 83
    .line 84
    const-string v7, "P0"

    .line 85
    .line 86
    const/4 v8, 0x6

    .line 87
    if-eqz v3, :cond_0

    .line 88
    .line 89
    :try_start_1
    new-instance v0, Le7/f;

    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    new-array v3, v3, [Lq7/b;

    .line 93
    .line 94
    new-instance v9, Lr6/b$e;

    .line 95
    .line 96
    invoke-direct {v9, p0}, Lr6/b$e;-><init>(Lr6/b;)V

    .line 97
    .line 98
    .line 99
    invoke-direct {v0, v2, v3, v9}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_4

    .line 103
    .line 104
    :cond_0
    invoke-virtual {v1}, Li7/f;->m()Lq7/W;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    sget-object v9, Lq7/c;->a:Lq7/c;

    .line 109
    .line 110
    new-instance v10, Lkotlin/Pair;

    .line 111
    .line 112
    invoke-static {v0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9}, Lq7/c;->a()Ljava/util/Map;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-interface {v9, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    check-cast v9, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 130
    .line 131
    if-eqz v9, :cond_1

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_1
    :try_start_2
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    .line 135
    .line 136
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->j(ILjava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-static {}, Lh8/w;->a()Lh8/p;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    invoke-static {v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v9}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    sget-object v10, Lr6/b$f;->a:Lr6/b$f;

    .line 151
    .line 152
    new-instance v11, Lr7/d;

    .line 153
    .line 154
    invoke-direct {v11, v9, v10}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v11}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 161
    goto :goto_0

    .line 162
    :catchall_0
    move-exception v9

    .line 163
    :try_start_3
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    .line 164
    .line 165
    invoke-static {v9}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    :goto_0
    invoke-static {v9}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    if-eqz v10, :cond_2

    .line 178
    .line 179
    move-object v9, v5

    .line 180
    :cond_2
    check-cast v9, Lr7/d;

    .line 181
    .line 182
    if-eqz v9, :cond_3

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    :goto_1
    new-instance v0, Lq7/b;

    .line 194
    .line 195
    invoke-direct {v0, v9, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 196
    .line 197
    .line 198
    move-object v9, v0

    .line 199
    :goto_2
    filled-new-array {v9}, [Lq7/b;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    new-instance v3, Lr6/b$g;

    .line 204
    .line 205
    invoke-direct {v3, p0}, Lr6/b$g;-><init>(Lr6/b;)V

    .line 206
    .line 207
    .line 208
    const-class v9, Lkotlin/Unit;

    .line 209
    .line 210
    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 211
    .line 212
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    if-eqz v10, :cond_4

    .line 217
    .line 218
    new-instance v9, Le7/l;

    .line 219
    .line 220
    invoke-direct {v9, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 221
    .line 222
    .line 223
    :goto_3
    move-object v0, v9

    .line 224
    goto :goto_4

    .line 225
    :cond_4
    sget-object v10, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 226
    .line 227
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v10

    .line 231
    if-eqz v10, :cond_5

    .line 232
    .line 233
    new-instance v9, Le7/h;

    .line 234
    .line 235
    invoke-direct {v9, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 236
    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_5
    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v10

    .line 243
    if-eqz v10, :cond_6

    .line 244
    .line 245
    new-instance v9, Le7/i;

    .line 246
    .line 247
    invoke-direct {v9, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_6
    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 252
    .line 253
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v10

    .line 257
    if-eqz v10, :cond_7

    .line 258
    .line 259
    new-instance v9, Le7/j;

    .line 260
    .line 261
    invoke-direct {v9, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 262
    .line 263
    .line 264
    goto :goto_3

    .line 265
    :cond_7
    const-class v10, Ljava/lang/String;

    .line 266
    .line 267
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v9

    .line 271
    if-eqz v9, :cond_8

    .line 272
    .line 273
    new-instance v9, Le7/n;

    .line 274
    .line 275
    invoke-direct {v9, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 276
    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_8
    new-instance v9, Le7/s;

    .line 280
    .line 281
    invoke-direct {v9, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 282
    .line 283
    .line 284
    goto :goto_3

    .line 285
    :goto_4
    invoke-virtual {v1}, Li7/f;->k()Ljava/util/Map;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    invoke-interface {v3, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    const-string v0, "startImmediateUpdate"

    .line 293
    .line 294
    invoke-virtual {v1}, Li7/f;->m()Lq7/W;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    sget-object v3, Lq7/c;->a:Lq7/c;

    .line 299
    .line 300
    new-instance v9, Lkotlin/Pair;

    .line 301
    .line 302
    const-class v10, Ljava/lang/Double;

    .line 303
    .line 304
    invoke-static {v10}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 305
    .line 306
    .line 307
    move-result-object v10

    .line 308
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 309
    .line 310
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v3}, Lq7/c;->a()Ljava/util/Map;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    check-cast v3, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 322
    .line 323
    if-eqz v3, :cond_9

    .line 324
    .line 325
    goto :goto_8

    .line 326
    :cond_9
    :try_start_4
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    .line 327
    .line 328
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->j(ILjava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-static {}, Lh8/w;->a()Lh8/p;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-static {v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    invoke-static {v3}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    sget-object v6, Lr6/b$h;->a:Lr6/b$h;

    .line 343
    .line 344
    new-instance v7, Lr7/d;

    .line 345
    .line 346
    invoke-direct {v7, v3, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 347
    .line 348
    .line 349
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 353
    goto :goto_5

    .line 354
    :catchall_1
    move-exception v3

    .line 355
    :try_start_5
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 356
    .line 357
    invoke-static {v3}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-static {v3}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    :goto_5
    invoke-static {v3}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    if-eqz v6, :cond_a

    .line 370
    .line 371
    goto :goto_6

    .line 372
    :cond_a
    move-object v5, v3

    .line 373
    :goto_6
    check-cast v5, Lr7/d;

    .line 374
    .line 375
    if-eqz v5, :cond_b

    .line 376
    .line 377
    goto :goto_7

    .line 378
    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    invoke-static {v3}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 383
    .line 384
    .line 385
    move-result-object v5

    .line 386
    :goto_7
    new-instance v3, Lq7/b;

    .line 387
    .line 388
    invoke-direct {v3, v5, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 389
    .line 390
    .line 391
    :goto_8
    filled-new-array {v3}, [Lq7/b;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    new-instance v3, Lr6/b$i;

    .line 396
    .line 397
    invoke-direct {v3, p0}, Lr6/b$i;-><init>(Lr6/b;)V

    .line 398
    .line 399
    .line 400
    new-instance v4, Le7/f;

    .line 401
    .line 402
    invoke-direct {v4, v0, v2, v3}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v1}, Li7/f;->k()Ljava/util/Map;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    invoke-virtual {v1}, Lh7/a;->v()Ljava/util/Map;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    sget-object v2, Lc7/e;->i:Lc7/e;

    .line 417
    .line 418
    new-instance v3, Lc7/d;

    .line 419
    .line 420
    new-instance v4, Lr6/b$j;

    .line 421
    .line 422
    invoke-direct {v4, p0}, Lr6/b$j;-><init>(Lr6/b;)V

    .line 423
    .line 424
    .line 425
    invoke-direct {v3, v2, v4}, Lc7/d;-><init>(Lc7/e;Lkotlin/jvm/functions/Function2;)V

    .line 426
    .line 427
    .line 428
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    invoke-virtual {v1}, Lh7/a;->t()Lh7/e;

    .line 432
    .line 433
    .line 434
    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 435
    invoke-static {}, Lz0/a;->d()V

    .line 436
    .line 437
    .line 438
    return-object p0

    .line 439
    :catchall_2
    move-exception p0

    .line 440
    invoke-static {}, Lz0/a;->d()V

    .line 441
    .line 442
    .line 443
    throw p0
.end method
