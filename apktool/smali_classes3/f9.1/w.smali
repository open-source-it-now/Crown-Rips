.class public final Lf9/w;
.super Lm9/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf9/w$b;,
        Lf9/w$d;,
        Lf9/w$c;
    }
.end annotation


# static fields
.field private static final r:Lf9/w;

.field public static s:Lm9/r;


# instance fields
.field private final b:Lm9/d;

.field private c:I

.field private d:I

.field private e:I

.field private f:Lf9/w$c;

.field private i:I

.field private n:I

.field private o:Lf9/w$d;

.field private p:B

.field private q:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lf9/w$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lf9/w$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lf9/w;->s:Lm9/r;

    .line 7
    .line 8
    new-instance v0, Lf9/w;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Lf9/w;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lf9/w;->r:Lf9/w;

    .line 15
    .line 16
    invoke-direct {v0}, Lf9/w;->N()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(Lm9/e;Lm9/g;)V
    .locals 8

    .line 11
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Lf9/w;->p:B

    .line 13
    iput v0, p0, Lf9/w;->q:I

    .line 14
    invoke-direct {p0}, Lf9/w;->N()V

    .line 15
    invoke-static {}, Lm9/d;->q()Lm9/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lm9/f;->I(Ljava/io/OutputStream;I)Lm9/f;

    move-result-object v2

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_a

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lm9/e;->J()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_9

    const/16 v6, 0x10

    if-eq v4, v6, :cond_8

    const/16 v7, 0x18

    if-eq v4, v7, :cond_6

    const/16 v7, 0x20

    if-eq v4, v7, :cond_5

    const/16 v5, 0x28

    if-eq v4, v5, :cond_4

    const/16 v5, 0x30

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v4}, Lm9/i;->p(Lm9/e;Lm9/f;Lm9/g;I)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto/16 :goto_2

    .line 19
    :cond_2
    invoke-virtual {p1}, Lm9/e;->m()I

    move-result v5

    .line 20
    invoke-static {v5}, Lf9/w$d;->a(I)Lf9/w$d;

    move-result-object v6

    if-nez v6, :cond_3

    .line 21
    invoke-virtual {v2, v4}, Lm9/f;->n0(I)V

    .line 22
    invoke-virtual {v2, v5}, Lm9/f;->n0(I)V

    goto :goto_0

    .line 23
    :cond_3
    iget v4, p0, Lf9/w;->c:I

    or-int/2addr v4, v7

    iput v4, p0, Lf9/w;->c:I

    .line 24
    iput-object v6, p0, Lf9/w;->o:Lf9/w$d;

    goto :goto_0

    .line 25
    :cond_4
    iget v4, p0, Lf9/w;->c:I

    or-int/2addr v4, v6

    iput v4, p0, Lf9/w;->c:I

    .line 26
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Lf9/w;->n:I

    goto :goto_0

    .line 27
    :cond_5
    iget v4, p0, Lf9/w;->c:I

    or-int/2addr v4, v5

    iput v4, p0, Lf9/w;->c:I

    .line 28
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Lf9/w;->i:I

    goto :goto_0

    .line 29
    :cond_6
    invoke-virtual {p1}, Lm9/e;->m()I

    move-result v5

    .line 30
    invoke-static {v5}, Lf9/w$c;->a(I)Lf9/w$c;

    move-result-object v6

    if-nez v6, :cond_7

    .line 31
    invoke-virtual {v2, v4}, Lm9/f;->n0(I)V

    .line 32
    invoke-virtual {v2, v5}, Lm9/f;->n0(I)V

    goto :goto_0

    .line 33
    :cond_7
    iget v4, p0, Lf9/w;->c:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, Lf9/w;->c:I

    .line 34
    iput-object v6, p0, Lf9/w;->f:Lf9/w$c;

    goto :goto_0

    .line 35
    :cond_8
    iget v4, p0, Lf9/w;->c:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, Lf9/w;->c:I

    .line 36
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Lf9/w;->e:I

    goto/16 :goto_0

    .line 37
    :cond_9
    iget v4, p0, Lf9/w;->c:I

    or-int/2addr v4, v1

    iput v4, p0, Lf9/w;->c:I

    .line 38
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Lf9/w;->d:I
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 39
    :goto_1
    :try_start_1
    new-instance p2, Lm9/k;

    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lm9/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1

    .line 41
    :goto_2
    invoke-virtual {p1, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    :catch_2
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/w;->b:Lm9/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/w;->b:Lm9/d;

    .line 44
    throw p1

    .line 45
    :goto_4
    invoke-virtual {p0}, Lm9/i;->m()V

    .line 46
    throw p1

    .line 47
    :cond_a
    :try_start_3
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 48
    :catch_3
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Lf9/w;->b:Lm9/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/w;->b:Lm9/d;

    .line 49
    throw p1

    .line 50
    :goto_5
    invoke-virtual {p0}, Lm9/i;->m()V

    return-void
.end method

.method synthetic constructor <init>(Lm9/e;Lm9/g;Lf9/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf9/w;-><init>(Lm9/e;Lm9/g;)V

    return-void
.end method

.method private constructor <init>(Lm9/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lm9/i;-><init>(Lm9/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Lf9/w;->p:B

    .line 5
    iput v0, p0, Lf9/w;->q:I

    .line 6
    invoke-virtual {p1}, Lm9/i$b;->j()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Lf9/w;->b:Lm9/d;

    return-void
.end method

.method synthetic constructor <init>(Lm9/i$b;Lf9/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lf9/w;-><init>(Lm9/i$b;)V

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Lf9/w;->p:B

    .line 9
    iput p1, p0, Lf9/w;->q:I

    .line 10
    sget-object p1, Lm9/d;->a:Lm9/d;

    iput-object p1, p0, Lf9/w;->b:Lm9/d;

    return-void
.end method

.method public static A()Lf9/w;
    .locals 1

    .line 1
    sget-object v0, Lf9/w;->r:Lf9/w;

    .line 2
    .line 3
    return-object v0
.end method

.method private N()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lf9/w;->d:I

    .line 3
    .line 4
    iput v0, p0, Lf9/w;->e:I

    .line 5
    .line 6
    sget-object v1, Lf9/w$c;->c:Lf9/w$c;

    .line 7
    .line 8
    iput-object v1, p0, Lf9/w;->f:Lf9/w$c;

    .line 9
    .line 10
    iput v0, p0, Lf9/w;->i:I

    .line 11
    .line 12
    iput v0, p0, Lf9/w;->n:I

    .line 13
    .line 14
    sget-object v0, Lf9/w$d;->b:Lf9/w$d;

    .line 15
    .line 16
    iput-object v0, p0, Lf9/w;->o:Lf9/w$d;

    .line 17
    .line 18
    return-void
.end method

.method public static O()Lf9/w$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/w$b;->m()Lf9/w$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static P(Lf9/w;)Lf9/w$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/w;->O()Lf9/w$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lf9/w$b;->s(Lf9/w;)Lf9/w$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic s(Lf9/w;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/w;->d:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic t(Lf9/w;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/w;->e:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic u(Lf9/w;Lf9/w$c;)Lf9/w$c;
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/w;->f:Lf9/w$c;

    .line 2
    .line 3
    return-object p1
.end method

.method static synthetic v(Lf9/w;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/w;->i:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic w(Lf9/w;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/w;->n:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic x(Lf9/w;Lf9/w$d;)Lf9/w$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/w;->o:Lf9/w$d;

    .line 2
    .line 3
    return-object p1
.end method

.method static synthetic y(Lf9/w;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/w;->c:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic z(Lf9/w;)Lm9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/w;->b:Lm9/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public B()I
    .locals 0

    .line 1
    iget p0, p0, Lf9/w;->i:I

    .line 2
    .line 3
    return p0
.end method

.method public C()Lf9/w$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/w;->f:Lf9/w$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public D()I
    .locals 0

    .line 1
    iget p0, p0, Lf9/w;->n:I

    .line 2
    .line 3
    return p0
.end method

.method public E()I
    .locals 0

    .line 1
    iget p0, p0, Lf9/w;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public F()I
    .locals 0

    .line 1
    iget p0, p0, Lf9/w;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public G()Lf9/w$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/w;->o:Lf9/w$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public H()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/w;->c:I

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/w;->c:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public J()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/w;->c:I

    .line 2
    .line 3
    const/16 v0, 0x10

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public K()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/w;->c:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public L()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/w;->c:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public M()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/w;->c:I

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public Q()Lf9/w$b;
    .locals 0

    .line 1
    invoke-static {}, Lf9/w;->O()Lf9/w$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public R()Lf9/w$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lf9/w;->P(Lf9/w;)Lf9/w$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic b()Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/w;->Q()Lf9/w$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public c()I
    .locals 4

    .line 1
    iget v0, p0, Lf9/w;->q:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lf9/w;->c:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Lf9/w;->d:I

    .line 14
    .line 15
    invoke-static {v1, v0}, Lm9/f;->o(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget v1, p0, Lf9/w;->c:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, Lf9/w;->e:I

    .line 28
    .line 29
    invoke-static {v2, v1}, Lm9/f;->o(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget v1, p0, Lf9/w;->c:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, Lf9/w;->f:Lf9/w$c;

    .line 41
    .line 42
    invoke-virtual {v1}, Lf9/w$c;->getNumber()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v3, 0x3

    .line 47
    invoke-static {v3, v1}, Lm9/f;->h(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget v1, p0, Lf9/w;->c:I

    .line 53
    .line 54
    const/16 v3, 0x8

    .line 55
    .line 56
    and-int/2addr v1, v3

    .line 57
    if-ne v1, v3, :cond_4

    .line 58
    .line 59
    iget v1, p0, Lf9/w;->i:I

    .line 60
    .line 61
    invoke-static {v2, v1}, Lm9/f;->o(II)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    add-int/2addr v0, v1

    .line 66
    :cond_4
    iget v1, p0, Lf9/w;->c:I

    .line 67
    .line 68
    const/16 v2, 0x10

    .line 69
    .line 70
    and-int/2addr v1, v2

    .line 71
    if-ne v1, v2, :cond_5

    .line 72
    .line 73
    const/4 v1, 0x5

    .line 74
    iget v2, p0, Lf9/w;->n:I

    .line 75
    .line 76
    invoke-static {v1, v2}, Lm9/f;->o(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    add-int/2addr v0, v1

    .line 81
    :cond_5
    iget v1, p0, Lf9/w;->c:I

    .line 82
    .line 83
    const/16 v2, 0x20

    .line 84
    .line 85
    and-int/2addr v1, v2

    .line 86
    if-ne v1, v2, :cond_6

    .line 87
    .line 88
    iget-object v1, p0, Lf9/w;->o:Lf9/w$d;

    .line 89
    .line 90
    invoke-virtual {v1}, Lf9/w$d;->getNumber()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v2, 0x6

    .line 95
    invoke-static {v2, v1}, Lm9/f;->h(II)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_6
    iget-object v1, p0, Lf9/w;->b:Lm9/d;

    .line 101
    .line 102
    invoke-virtual {v1}, Lm9/d;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    add-int/2addr v0, v1

    .line 107
    iput v0, p0, Lf9/w;->q:I

    .line 108
    .line 109
    return v0
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lf9/w;->p:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lf9/w;->p:B

    .line 12
    .line 13
    return v1
.end method

.method public bridge synthetic e()Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/w;->R()Lf9/w$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f(Lm9/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lf9/w;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/w;->c:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Lf9/w;->d:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lf9/w;->c:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Lf9/w;->e:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Lf9/w;->c:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lf9/w;->f:Lf9/w$c;

    .line 33
    .line 34
    invoke-virtual {v0}, Lf9/w$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-virtual {p1, v2, v0}, Lm9/f;->R(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v0, p0, Lf9/w;->c:I

    .line 43
    .line 44
    const/16 v2, 0x8

    .line 45
    .line 46
    and-int/2addr v0, v2

    .line 47
    if-ne v0, v2, :cond_3

    .line 48
    .line 49
    iget v0, p0, Lf9/w;->i:I

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget v0, p0, Lf9/w;->c:I

    .line 55
    .line 56
    const/16 v1, 0x10

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-ne v0, v1, :cond_4

    .line 60
    .line 61
    const/4 v0, 0x5

    .line 62
    iget v1, p0, Lf9/w;->n:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lm9/f;->Z(II)V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget v0, p0, Lf9/w;->c:I

    .line 68
    .line 69
    const/16 v1, 0x20

    .line 70
    .line 71
    and-int/2addr v0, v1

    .line 72
    if-ne v0, v1, :cond_5

    .line 73
    .line 74
    iget-object v0, p0, Lf9/w;->o:Lf9/w$d;

    .line 75
    .line 76
    invoke-virtual {v0}, Lf9/w$d;->getNumber()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v1, 0x6

    .line 81
    invoke-virtual {p1, v1, v0}, Lm9/f;->R(II)V

    .line 82
    .line 83
    .line 84
    :cond_5
    iget-object p0, p0, Lf9/w;->b:Lm9/d;

    .line 85
    .line 86
    invoke-virtual {p1, p0}, Lm9/f;->h0(Lm9/d;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
