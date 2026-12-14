.class public final Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v6, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;->a:Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;

    .line 7
    .line 8
    new-instance v10, Lh8/k;

    .line 9
    .line 10
    new-instance v0, Lh8/h;

    .line 11
    .line 12
    const-class v1, Lq7/O;

    .line 13
    .line 14
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v0, v1, v2}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    filled-new-array {v0}, [Lh8/h;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    new-instance v0, Lh8/m;

    .line 26
    .line 27
    sget-object v2, Lh8/v;->a:Lh8/v;

    .line 28
    .line 29
    new-instance v1, Lh8/h;

    .line 30
    .line 31
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-class v12, Lk7/a;

    .line 36
    .line 37
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [Lh8/h;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-class v1, Landroid/net/Uri;

    .line 45
    .line 46
    const/4 v13, 0x0

    .line 47
    const/4 v14, 0x0

    .line 48
    invoke-static {v1, v13, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const/4 v8, 0x1

    .line 53
    const/4 v9, 0x0

    .line 54
    const-string v1, "updateUrl"

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 59
    .line 60
    .line 61
    move-object v15, v0

    .line 62
    new-instance v0, Lh8/m;

    .line 63
    .line 64
    new-instance v1, Lh8/h;

    .line 65
    .line 66
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {v1}, [Lh8/h;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const/4 v1, 0x2

    .line 78
    new-array v1, v1, [Lh8/p;

    .line 79
    .line 80
    sget-object v4, Lh8/u;->l:Lh8/p$a;

    .line 81
    .line 82
    aput-object v4, v1, v13

    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    aput-object v4, v1, v5

    .line 86
    .line 87
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-class v4, Ljava/util/Map;

    .line 92
    .line 93
    invoke-static {v4, v13, v1, v14}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const-string v1, "requestHeaders"

    .line 98
    .line 99
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 100
    .line 101
    .line 102
    filled-new-array {v15, v0}, [Lh8/m;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    new-instance v12, Lh8/j;

    .line 107
    .line 108
    const-string v0, "toUpdatesConfigurationOverride"

    .line 109
    .line 110
    invoke-direct {v12, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 111
    .line 112
    .line 113
    new-instance v13, Lh8/j;

    .line 114
    .line 115
    const-string v0, "component1"

    .line 116
    .line 117
    invoke-direct {v13, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 118
    .line 119
    .line 120
    new-instance v14, Lh8/j;

    .line 121
    .line 122
    const-string v0, "component2"

    .line 123
    .line 124
    invoke-direct {v14, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 125
    .line 126
    .line 127
    new-instance v15, Lh8/j;

    .line 128
    .line 129
    const-string v0, "copy"

    .line 130
    .line 131
    invoke-direct {v15, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 132
    .line 133
    .line 134
    new-instance v0, Lh8/j;

    .line 135
    .line 136
    const-string v1, "toString"

    .line 137
    .line 138
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 139
    .line 140
    .line 141
    new-instance v1, Lh8/j;

    .line 142
    .line 143
    const-string v4, "hashCode"

    .line 144
    .line 145
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 146
    .line 147
    .line 148
    new-instance v4, Lh8/j;

    .line 149
    .line 150
    const-string v5, "equals"

    .line 151
    .line 152
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 153
    .line 154
    .line 155
    move-object/from16 v16, v0

    .line 156
    .line 157
    move-object/from16 v17, v1

    .line 158
    .line 159
    move-object/from16 v18, v4

    .line 160
    .line 161
    filled-new-array/range {v12 .. v18}, [Lh8/j;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    const/4 v5, 0x0

    .line 166
    const-class v1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 167
    .line 168
    move-object v0, v10

    .line 169
    move-object v2, v11

    .line 170
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;->b:Lh8/k;

    .line 174
    .line 175
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.updates.UpdatesModule.UpdatesConfigurationOverrideParam"

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;->getRequestHeaders()Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 19
    .line 20
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast p1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 32
    .line 33
    invoke-virtual {p1}, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;->getUpdateUrl()Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.updates.UpdatesModule.UpdatesConfigurationOverrideParam"

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 12
    .line 13
    const-string p0, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>"

    .line 14
    .line 15
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p3, Ljava/util/Map;

    .line 19
    .line 20
    iput-object p3, p1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;->requestHeaders:Ljava/util/Map;

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 24
    .line 25
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast p1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 37
    .line 38
    const-string p0, "null cannot be cast to non-null type android.net.Uri"

    .line 39
    .line 40
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p3, Landroid/net/Uri;

    .line 44
    .line 45
    iput-object p3, p1, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;->updateUrl:Landroid/net/Uri;

    .line 46
    .line 47
    return-void
.end method
