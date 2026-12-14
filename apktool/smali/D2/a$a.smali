.class public final LD2/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LD2/a$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(LD2/a$a;[BI)LD2/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->l([BI)LD2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->m([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->n([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->o([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->p([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->q([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic g(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->r([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic h(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->s([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic i(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->t([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(LD2/a$a;[BI)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD2/a$a;->u([BI)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final k([B)I
    .locals 1

    .line 1
    array-length p0, p1

    .line 2
    const/4 v0, 0x4

    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    aget-byte p0, p1, p0

    .line 9
    .line 10
    and-int/lit16 p0, p0, 0xff

    .line 11
    .line 12
    shl-int/lit8 p0, p0, 0x18

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    aget-byte v0, p1, v0

    .line 16
    .line 17
    and-int/lit16 v0, v0, 0xff

    .line 18
    .line 19
    shl-int/lit8 v0, v0, 0x10

    .line 20
    .line 21
    or-int/2addr p0, v0

    .line 22
    const/4 v0, 0x2

    .line 23
    aget-byte v0, p1, v0

    .line 24
    .line 25
    and-int/lit16 v0, v0, 0xff

    .line 26
    .line 27
    shl-int/lit8 v0, v0, 0x8

    .line 28
    .line 29
    or-int/2addr p0, v0

    .line 30
    const/4 v0, 0x3

    .line 31
    aget-byte p1, p1, v0

    .line 32
    .line 33
    and-int/lit16 p1, p1, 0xff

    .line 34
    .line 35
    or-int/2addr p0, p1

    .line 36
    return p0
.end method

.method private final l([BI)LD2/c;
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-static {p1, p0, p2}, LR1/c;->h([BII)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    invoke-static {p1, p0}, LR1/c;->g([BI)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object p0, LD2/b;->g:LD2/c;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-static {p1, p0}, LR1/c;->f([BI)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    sget-object p0, LD2/b;->h:LD2/c;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    invoke-static {p1, p0, p2}, LR1/c;->c([BII)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_4

    .line 31
    .line 32
    invoke-static {p1, p0}, LR1/c;->b([BI)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    sget-object p0, LD2/b;->k:LD2/c;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    invoke-static {p1, p0}, LR1/c;->d([BI)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_3

    .line 46
    .line 47
    sget-object p0, LD2/b;->j:LD2/c;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_3
    sget-object p0, LD2/b;->i:LD2/c;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_4
    sget-object p0, LD2/c;->d:LD2/c;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "Check failed."

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method

.method private final m([BI)Z
    .locals 2

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ge p2, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-direct {p0, p1}, LD2/a$a;->k([B)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/16 p2, 0x8

    .line 12
    .line 13
    if-ge p0, p2, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    invoke-static {}, LD2/a;->c()[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v0, 0x4

    .line 21
    invoke-static {p1, p0, v0}, LD2/f;->b([B[BI)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_2

    .line 26
    .line 27
    return v1

    .line 28
    :cond_2
    invoke-static {}, LD2/a;->d()[B

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p1, p0, p2}, LD2/f;->b([B[BI)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0
.end method

.method private final n([BI)Z
    .locals 0

    .line 1
    const/4 p0, 0x4

    .line 2
    if-lt p2, p0, :cond_0

    .line 3
    .line 4
    invoke-static {}, LD2/a;->e()[B

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method private final o([BI)Z
    .locals 0

    .line 1
    invoke-static {}, LD2/a;->f()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length p0, p0

    .line 6
    if-ge p2, p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-static {}, LD2/a;->f()[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method private final p([BI)Z
    .locals 0

    .line 1
    invoke-static {}, LD2/a;->h()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-lt p2, p0, :cond_1

    .line 6
    .line 7
    invoke-static {}, LD2/a;->g()[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    invoke-static {}, LD2/a;->i()[B

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method private final q([BI)Z
    .locals 1

    .line 1
    const/4 p0, 0x6

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ge p2, p0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-static {}, LD2/a;->j()[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_2

    .line 15
    .line 16
    invoke-static {}, LD2/a;->k()[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return v0

    .line 28
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method private final r([BI)Z
    .locals 4

    .line 1
    const/16 p0, 0xc

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-ge p2, p0, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/4 p0, 0x3

    .line 8
    aget-byte p0, p1, p0

    .line 9
    .line 10
    const/16 p2, 0x8

    .line 11
    .line 12
    if-ge p0, p2, :cond_1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_1
    invoke-static {}, LD2/a;->l()[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-static {p1, p0, v1}, LD2/f;->b([B[BI)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-nez p0, :cond_2

    .line 25
    .line 26
    return v0

    .line 27
    :cond_2
    invoke-static {}, LD2/a;->m()[[B

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    array-length v1, p0

    .line 32
    move v2, v0

    .line 33
    :goto_0
    if-ge v2, v1, :cond_4

    .line 34
    .line 35
    aget-object v3, p0, v2

    .line 36
    .line 37
    invoke-static {p1, v3, p2}, LD2/f;->b([B[BI)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    return v0
.end method

.method private final s([BI)Z
    .locals 0

    .line 1
    invoke-static {}, LD2/a;->n()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length p0, p0

    .line 6
    if-ge p2, p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-static {}, LD2/a;->n()[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method private final t([BI)Z
    .locals 0

    .line 1
    invoke-static {}, LD2/a;->o()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length p0, p0

    .line 6
    if-lt p2, p0, :cond_0

    .line 7
    .line 8
    invoke-static {}, LD2/a;->o()[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method private final u([BI)Z
    .locals 0

    .line 1
    invoke-static {}, LD2/a;->p()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length p0, p0

    .line 6
    if-lt p2, p0, :cond_0

    .line 7
    .line 8
    invoke-static {}, LD2/a;->p()[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p1, p0}, LD2/f;->c([B[B)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method
