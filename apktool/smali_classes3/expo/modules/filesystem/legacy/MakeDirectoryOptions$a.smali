.class public final Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/filesystem/legacy/MakeDirectoryOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v6, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;->a:Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;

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
    const-class v3, Lk7/a;

    .line 32
    .line 33
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-direct {v1, v3, v4}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [Lh8/h;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Lh8/u;->n:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "intermediates"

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
    filled-new-array {v0}, [Lh8/m;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    new-instance v0, Lh8/j;

    .line 60
    .line 61
    const-string v1, "component1"

    .line 62
    .line 63
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 64
    .line 65
    .line 66
    new-instance v1, Lh8/j;

    .line 67
    .line 68
    const-string v4, "copy"

    .line 69
    .line 70
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 71
    .line 72
    .line 73
    new-instance v4, Lh8/j;

    .line 74
    .line 75
    const-string v5, "toString"

    .line 76
    .line 77
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lh8/j;

    .line 81
    .line 82
    const-string v6, "hashCode"

    .line 83
    .line 84
    invoke-direct {v5, v6, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 85
    .line 86
    .line 87
    new-instance v6, Lh8/j;

    .line 88
    .line 89
    const-string v7, "equals"

    .line 90
    .line 91
    invoke-direct {v6, v7, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 92
    .line 93
    .line 94
    filled-new-array {v0, v1, v4, v5, v6}, [Lh8/j;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    const/4 v5, 0x0

    .line 99
    const-class v1, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions;

    .line 100
    .line 101
    move-object v0, v10

    .line 102
    move-object v2, v11

    .line 103
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 104
    .line 105
    .line 106
    sput-object v0, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions$a;->b:Lh8/k;

    .line 107
    .line 108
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
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const-string p0, "null cannot be cast to non-null type expo.modules.filesystem.legacy.MakeDirectoryOptions"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions;

    .line 9
    .line 10
    invoke-virtual {p1}, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions;->getIntermediates()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 20
    .line 21
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const-string p0, "null cannot be cast to non-null type expo.modules.filesystem.legacy.MakeDirectoryOptions"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions;

    .line 9
    .line 10
    const-string p0, "null cannot be cast to non-null type kotlin.Boolean"

    .line 11
    .line 12
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p3, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    iput-boolean p0, p1, Lexpo/modules/filesystem/legacy/MakeDirectoryOptions;->intermediates:Z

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
.end method
