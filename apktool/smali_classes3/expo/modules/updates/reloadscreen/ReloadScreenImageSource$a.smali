.class public final Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v6, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;->a:Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;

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
    const/4 v1, 0x1

    .line 45
    const/4 v4, 0x0

    .line 46
    const-class v5, Landroid/net/Uri;

    .line 47
    .line 48
    invoke-static {v5, v1, v4}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const/4 v8, 0x1

    .line 53
    const/4 v9, 0x0

    .line 54
    const-string v1, "url"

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
    move-object v13, v0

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
    sget-object v4, Lh8/u;->k:Lh8/p$a;

    .line 78
    .line 79
    const-string v1, "width"

    .line 80
    .line 81
    const/4 v5, 0x1

    .line 82
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 83
    .line 84
    .line 85
    move-object v14, v0

    .line 86
    new-instance v0, Lh8/m;

    .line 87
    .line 88
    new-instance v1, Lh8/h;

    .line 89
    .line 90
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 95
    .line 96
    .line 97
    filled-new-array {v1}, [Lh8/h;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    const-string v1, "height"

    .line 102
    .line 103
    const/4 v5, 0x2

    .line 104
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 105
    .line 106
    .line 107
    move-object v15, v0

    .line 108
    new-instance v0, Lh8/m;

    .line 109
    .line 110
    new-instance v1, Lh8/h;

    .line 111
    .line 112
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 117
    .line 118
    .line 119
    filled-new-array {v1}, [Lh8/h;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    const-string v1, "scale"

    .line 124
    .line 125
    const/4 v5, 0x3

    .line 126
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 127
    .line 128
    .line 129
    filled-new-array {v13, v14, v15, v0}, [Lh8/m;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    new-instance v12, Lh8/j;

    .line 134
    .line 135
    const-string v0, "component1"

    .line 136
    .line 137
    invoke-direct {v12, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 138
    .line 139
    .line 140
    new-instance v13, Lh8/j;

    .line 141
    .line 142
    const-string v0, "component2"

    .line 143
    .line 144
    invoke-direct {v13, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 145
    .line 146
    .line 147
    new-instance v14, Lh8/j;

    .line 148
    .line 149
    const-string v0, "component3"

    .line 150
    .line 151
    invoke-direct {v14, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 152
    .line 153
    .line 154
    new-instance v15, Lh8/j;

    .line 155
    .line 156
    const-string v0, "component4"

    .line 157
    .line 158
    invoke-direct {v15, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 159
    .line 160
    .line 161
    new-instance v0, Lh8/j;

    .line 162
    .line 163
    const-string v1, "copy"

    .line 164
    .line 165
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 166
    .line 167
    .line 168
    new-instance v1, Lh8/j;

    .line 169
    .line 170
    const-string v4, "toString"

    .line 171
    .line 172
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 173
    .line 174
    .line 175
    new-instance v4, Lh8/j;

    .line 176
    .line 177
    const-string v5, "hashCode"

    .line 178
    .line 179
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 180
    .line 181
    .line 182
    new-instance v5, Lh8/j;

    .line 183
    .line 184
    const-string v6, "equals"

    .line 185
    .line 186
    invoke-direct {v5, v6, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 187
    .line 188
    .line 189
    move-object/from16 v16, v0

    .line 190
    .line 191
    move-object/from16 v17, v1

    .line 192
    .line 193
    move-object/from16 v18, v4

    .line 194
    .line 195
    move-object/from16 v19, v5

    .line 196
    .line 197
    filled-new-array/range {v12 .. v19}, [Lh8/j;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    const/4 v5, 0x0

    .line 202
    const-class v1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 203
    .line 204
    move-object v0, v10

    .line 205
    move-object v2, v11

    .line 206
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 207
    .line 208
    .line 209
    sput-object v0, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource$a;->b:Lh8/k;

    .line 210
    .line 211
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
    const-string p0, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource"

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 18
    .line 19
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->getScale()Ljava/lang/Double;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 25
    .line 26
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 38
    .line 39
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->getHeight()Ljava/lang/Double;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 48
    .line 49
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->getWidth()Ljava/lang/Double;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 58
    .line 59
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->getUrl()Landroid/net/Uri;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenImageSource"

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 18
    .line 19
    check-cast p3, Ljava/lang/Double;

    .line 20
    .line 21
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->scale:Ljava/lang/Double;

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 25
    .line 26
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 38
    .line 39
    check-cast p3, Ljava/lang/Double;

    .line 40
    .line 41
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->height:Ljava/lang/Double;

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 48
    .line 49
    check-cast p3, Ljava/lang/Double;

    .line 50
    .line 51
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->width:Ljava/lang/Double;

    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 58
    .line 59
    check-cast p3, Landroid/net/Uri;

    .line 60
    .line 61
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;->url:Landroid/net/Uri;

    .line 62
    .line 63
    return-void
.end method
