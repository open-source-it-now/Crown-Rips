.class public final Lexpo/modules/filesystem/WatchOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/filesystem/WatchOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/filesystem/WatchOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v6, Lexpo/modules/filesystem/WatchOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/filesystem/WatchOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/filesystem/WatchOptions$a;->a:Lexpo/modules/filesystem/WatchOptions$a;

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
    sget-object v4, Lh8/u;->d:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "debounce"

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 53
    .line 54
    .line 55
    move-object v13, v0

    .line 56
    new-instance v0, Lh8/m;

    .line 57
    .line 58
    new-instance v1, Lh8/h;

    .line 59
    .line 60
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    filled-new-array {v1}, [Lh8/h;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const/4 v1, 0x1

    .line 72
    new-array v4, v1, [Lh8/p;

    .line 73
    .line 74
    sget-object v5, Lh8/u;->l:Lh8/p$a;

    .line 75
    .line 76
    aput-object v5, v4, v7

    .line 77
    .line 78
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const/4 v5, 0x0

    .line 83
    const-class v7, Ljava/util/List;

    .line 84
    .line 85
    invoke-static {v7, v1, v4, v5}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const-string v1, "events"

    .line 90
    .line 91
    const/4 v5, 0x1

    .line 92
    const/4 v7, 0x0

    .line 93
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 94
    .line 95
    .line 96
    filled-new-array {v13, v0}, [Lh8/m;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    new-instance v4, Lh8/j;

    .line 101
    .line 102
    const-string v0, "component1"

    .line 103
    .line 104
    invoke-direct {v4, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 105
    .line 106
    .line 107
    new-instance v5, Lh8/j;

    .line 108
    .line 109
    const-string v0, "component2"

    .line 110
    .line 111
    invoke-direct {v5, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 112
    .line 113
    .line 114
    new-instance v6, Lh8/j;

    .line 115
    .line 116
    const-string v0, "copy"

    .line 117
    .line 118
    invoke-direct {v6, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 119
    .line 120
    .line 121
    new-instance v7, Lh8/j;

    .line 122
    .line 123
    const-string v0, "toString"

    .line 124
    .line 125
    invoke-direct {v7, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 126
    .line 127
    .line 128
    new-instance v8, Lh8/j;

    .line 129
    .line 130
    const-string v0, "hashCode"

    .line 131
    .line 132
    invoke-direct {v8, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 133
    .line 134
    .line 135
    new-instance v9, Lh8/j;

    .line 136
    .line 137
    const-string v0, "equals"

    .line 138
    .line 139
    invoke-direct {v9, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 140
    .line 141
    .line 142
    filled-new-array/range {v4 .. v9}, [Lh8/j;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    const/4 v5, 0x0

    .line 147
    const-class v1, Lexpo/modules/filesystem/WatchOptions;

    .line 148
    .line 149
    move-object v0, v10

    .line 150
    move-object v2, v11

    .line 151
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 152
    .line 153
    .line 154
    sput-object v0, Lexpo/modules/filesystem/WatchOptions$a;->b:Lh8/k;

    .line 155
    .line 156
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
    const-string p0, "null cannot be cast to non-null type expo.modules.filesystem.WatchOptions"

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
    check-cast p1, Lexpo/modules/filesystem/WatchOptions;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/filesystem/WatchOptions;->getEvents()Ljava/util/List;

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
    check-cast p1, Lexpo/modules/filesystem/WatchOptions;

    .line 32
    .line 33
    invoke-virtual {p1}, Lexpo/modules/filesystem/WatchOptions;->getDebounce()J

    .line 34
    .line 35
    .line 36
    move-result-wide p0

    .line 37
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.filesystem.WatchOptions"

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
    check-cast p1, Lexpo/modules/filesystem/WatchOptions;

    .line 12
    .line 13
    check-cast p3, Ljava/util/List;

    .line 14
    .line 15
    iput-object p3, p1, Lexpo/modules/filesystem/WatchOptions;->events:Ljava/util/List;

    .line 16
    .line 17
    return-void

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
    check-cast p1, Lexpo/modules/filesystem/WatchOptions;

    .line 32
    .line 33
    const-string p0, "null cannot be cast to non-null type kotlin.Long"

    .line 34
    .line 35
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast p3, Ljava/lang/Long;

    .line 39
    .line 40
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide p2

    .line 44
    iput-wide p2, p1, Lexpo/modules/filesystem/WatchOptions;->debounce:J

    .line 45
    .line 46
    return-void
.end method
