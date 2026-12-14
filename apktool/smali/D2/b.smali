.class public final LD2/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LD2/b;

.field public static final b:LD2/c;

.field public static final c:LD2/c;

.field public static final d:LD2/c;

.field public static final e:LD2/c;

.field public static final f:LD2/c;

.field public static final g:LD2/c;

.field public static final h:LD2/c;

.field public static final i:LD2/c;

.field public static final j:LD2/c;

.field public static final k:LD2/c;

.field public static final l:LD2/c;

.field public static final m:LD2/c;

.field public static final n:LD2/c;

.field public static final o:LD2/c;

.field public static final p:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, LD2/b;

    .line 2
    .line 3
    invoke-direct {v0}, LD2/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LD2/b;->a:LD2/b;

    .line 7
    .line 8
    new-instance v1, LD2/c;

    .line 9
    .line 10
    const-string v0, "JPEG"

    .line 11
    .line 12
    const-string v2, "jpeg"

    .line 13
    .line 14
    invoke-direct {v1, v0, v2}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, LD2/b;->b:LD2/c;

    .line 18
    .line 19
    new-instance v2, LD2/c;

    .line 20
    .line 21
    const-string v0, "PNG"

    .line 22
    .line 23
    const-string v3, "png"

    .line 24
    .line 25
    invoke-direct {v2, v0, v3}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sput-object v2, LD2/b;->c:LD2/c;

    .line 29
    .line 30
    new-instance v3, LD2/c;

    .line 31
    .line 32
    const-string v0, "GIF"

    .line 33
    .line 34
    const-string v4, "gif"

    .line 35
    .line 36
    invoke-direct {v3, v0, v4}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LD2/b;->d:LD2/c;

    .line 40
    .line 41
    new-instance v4, LD2/c;

    .line 42
    .line 43
    const-string v0, "BMP"

    .line 44
    .line 45
    const-string v5, "bmp"

    .line 46
    .line 47
    invoke-direct {v4, v0, v5}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sput-object v4, LD2/b;->e:LD2/c;

    .line 51
    .line 52
    new-instance v5, LD2/c;

    .line 53
    .line 54
    const-string v0, "ICO"

    .line 55
    .line 56
    const-string v6, "ico"

    .line 57
    .line 58
    invoke-direct {v5, v0, v6}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v5, LD2/b;->f:LD2/c;

    .line 62
    .line 63
    new-instance v6, LD2/c;

    .line 64
    .line 65
    const-string v0, "WEBP_SIMPLE"

    .line 66
    .line 67
    const-string v7, "webp"

    .line 68
    .line 69
    invoke-direct {v6, v0, v7}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sput-object v6, LD2/b;->g:LD2/c;

    .line 73
    .line 74
    move-object v0, v7

    .line 75
    new-instance v7, LD2/c;

    .line 76
    .line 77
    const-string v8, "WEBP_LOSSLESS"

    .line 78
    .line 79
    invoke-direct {v7, v8, v0}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sput-object v7, LD2/b;->h:LD2/c;

    .line 83
    .line 84
    new-instance v8, LD2/c;

    .line 85
    .line 86
    const-string v9, "WEBP_EXTENDED"

    .line 87
    .line 88
    invoke-direct {v8, v9, v0}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v8, LD2/b;->i:LD2/c;

    .line 92
    .line 93
    new-instance v9, LD2/c;

    .line 94
    .line 95
    const-string v10, "WEBP_EXTENDED_WITH_ALPHA"

    .line 96
    .line 97
    invoke-direct {v9, v10, v0}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sput-object v9, LD2/b;->j:LD2/c;

    .line 101
    .line 102
    new-instance v10, LD2/c;

    .line 103
    .line 104
    const-string v11, "WEBP_ANIMATED"

    .line 105
    .line 106
    invoke-direct {v10, v11, v0}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v10, LD2/b;->k:LD2/c;

    .line 110
    .line 111
    new-instance v11, LD2/c;

    .line 112
    .line 113
    const-string v0, "HEIF"

    .line 114
    .line 115
    const-string v12, "heif"

    .line 116
    .line 117
    invoke-direct {v11, v0, v12}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sput-object v11, LD2/b;->l:LD2/c;

    .line 121
    .line 122
    new-instance v0, LD2/c;

    .line 123
    .line 124
    const-string v12, "DNG"

    .line 125
    .line 126
    const-string v13, "dng"

    .line 127
    .line 128
    invoke-direct {v0, v12, v13}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    sput-object v0, LD2/b;->m:LD2/c;

    .line 132
    .line 133
    new-instance v12, LD2/c;

    .line 134
    .line 135
    const-string v0, "BINARY_XML"

    .line 136
    .line 137
    const-string v13, "xml"

    .line 138
    .line 139
    invoke-direct {v12, v0, v13}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    sput-object v12, LD2/b;->n:LD2/c;

    .line 143
    .line 144
    new-instance v13, LD2/c;

    .line 145
    .line 146
    const-string v0, "AVIF"

    .line 147
    .line 148
    const-string v14, "avif"

    .line 149
    .line 150
    invoke-direct {v13, v0, v14}, LD2/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sput-object v13, LD2/b;->o:LD2/c;

    .line 154
    .line 155
    filled-new-array/range {v1 .. v13}, [LD2/c;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    sput-object v0, LD2/b;->p:Ljava/util/List;

    .line 164
    .line 165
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

.method public static final a(LD2/c;)Z
    .locals 1

    .line 1
    const-string v0, "imageFormat"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LD2/b;->g:LD2/c;

    .line 7
    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    sget-object v0, LD2/b;->h:LD2/c;

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    sget-object v0, LD2/b;->i:LD2/c;

    .line 15
    .line 16
    if-eq p0, v0, :cond_1

    .line 17
    .line 18
    sget-object v0, LD2/b;->j:LD2/c;

    .line 19
    .line 20
    if-ne p0, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0

    .line 25
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public static final b(LD2/c;)Z
    .locals 1

    .line 1
    const-string v0, "imageFormat"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LD2/b;->a(LD2/c;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    sget-object v0, LD2/b;->k:LD2/c;

    .line 13
    .line 14
    if-ne p0, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 20
    return p0
.end method
