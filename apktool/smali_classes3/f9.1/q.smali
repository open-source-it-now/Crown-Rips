.class public final Lf9/q;
.super Lm9/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf9/q$b;
    }
.end annotation


# static fields
.field private static final f:Lf9/q;

.field public static i:Lm9/r;


# instance fields
.field private final b:Lm9/d;

.field private c:Lm9/n;

.field private d:B

.field private e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lf9/q$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lf9/q$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lf9/q;->i:Lm9/r;

    .line 7
    .line 8
    new-instance v0, Lf9/q;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Lf9/q;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lf9/q;->f:Lf9/q;

    .line 15
    .line 16
    invoke-direct {v0}, Lf9/q;->y()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(Lm9/e;Lm9/g;)V
    .locals 7

    .line 11
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Lf9/q;->d:B

    .line 13
    iput v0, p0, Lf9/q;->e:I

    .line 14
    invoke-direct {p0}, Lf9/q;->y()V

    .line 15
    invoke-static {}, Lm9/d;->q()Lm9/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lm9/f;->I(Ljava/io/OutputStream;I)Lm9/f;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :cond_0
    :goto_0
    if-nez v3, :cond_5

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lm9/e;->J()I

    move-result v5

    if-eqz v5, :cond_1

    const/16 v6, 0xa

    if-eq v5, v6, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v5}, Lm9/i;->p(Lm9/e;Lm9/f;Lm9/g;I)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 19
    :cond_2
    invoke-virtual {p1}, Lm9/e;->k()Lm9/d;

    move-result-object v5

    if-eq v4, v1, :cond_3

    .line 20
    new-instance v6, Lm9/m;

    invoke-direct {v6}, Lm9/m;-><init>()V

    iput-object v6, p0, Lf9/q;->c:Lm9/n;

    move v4, v1

    .line 21
    :cond_3
    iget-object v6, p0, Lf9/q;->c:Lm9/n;

    invoke-interface {v6, v5}, Lm9/n;->q1(Lm9/d;)V
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 22
    :goto_1
    :try_start_1
    new-instance p2, Lm9/k;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lm9/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1

    .line 24
    :goto_2
    invoke-virtual {p1, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-ne v4, v1, :cond_4

    .line 25
    iget-object p2, p0, Lf9/q;->c:Lm9/n;

    invoke-interface {p2}, Lm9/n;->v()Lm9/n;

    move-result-object p2

    iput-object p2, p0, Lf9/q;->c:Lm9/n;

    .line 26
    :cond_4
    :try_start_2
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    :catch_2
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/q;->b:Lm9/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/q;->b:Lm9/d;

    .line 28
    throw p1

    .line 29
    :goto_4
    invoke-virtual {p0}, Lm9/i;->m()V

    .line 30
    throw p1

    :cond_5
    if-ne v4, v1, :cond_6

    .line 31
    iget-object p1, p0, Lf9/q;->c:Lm9/n;

    invoke-interface {p1}, Lm9/n;->v()Lm9/n;

    move-result-object p1

    iput-object p1, p0, Lf9/q;->c:Lm9/n;

    .line 32
    :cond_6
    :try_start_3
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 33
    :catch_3
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Lf9/q;->b:Lm9/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/q;->b:Lm9/d;

    .line 34
    throw p1

    .line 35
    :goto_5
    invoke-virtual {p0}, Lm9/i;->m()V

    return-void
.end method

.method synthetic constructor <init>(Lm9/e;Lm9/g;Lf9/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf9/q;-><init>(Lm9/e;Lm9/g;)V

    return-void
.end method

.method private constructor <init>(Lm9/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lm9/i;-><init>(Lm9/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Lf9/q;->d:B

    .line 5
    iput v0, p0, Lf9/q;->e:I

    .line 6
    invoke-virtual {p1}, Lm9/i$b;->j()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Lf9/q;->b:Lm9/d;

    return-void
.end method

.method synthetic constructor <init>(Lm9/i$b;Lf9/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lf9/q;-><init>(Lm9/i$b;)V

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Lf9/q;->d:B

    .line 9
    iput p1, p0, Lf9/q;->e:I

    .line 10
    sget-object p1, Lm9/d;->a:Lm9/d;

    iput-object p1, p0, Lf9/q;->b:Lm9/d;

    return-void
.end method

.method public static A(Lf9/q;)Lf9/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/q;->z()Lf9/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lf9/q$b;->t(Lf9/q;)Lf9/q$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic s(Lf9/q;)Lm9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/q;->c:Lm9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic t(Lf9/q;Lm9/n;)Lm9/n;
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/q;->c:Lm9/n;

    .line 2
    .line 3
    return-object p1
.end method

.method static synthetic u(Lf9/q;)Lm9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/q;->b:Lm9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static v()Lf9/q;
    .locals 1

    .line 1
    sget-object v0, Lf9/q;->f:Lf9/q;

    .line 2
    .line 3
    return-object v0
.end method

.method private y()V
    .locals 1

    .line 1
    sget-object v0, Lm9/m;->b:Lm9/n;

    .line 2
    .line 3
    iput-object v0, p0, Lf9/q;->c:Lm9/n;

    .line 4
    .line 5
    return-void
.end method

.method public static z()Lf9/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/q$b;->m()Lf9/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public B()Lf9/q$b;
    .locals 0

    .line 1
    invoke-static {}, Lf9/q;->z()Lf9/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public C()Lf9/q$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lf9/q;->A(Lf9/q;)Lf9/q$b;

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
    invoke-virtual {p0}, Lf9/q;->B()Lf9/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public c()I
    .locals 3

    .line 1
    iget v0, p0, Lf9/q;->e:I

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
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    iget-object v2, p0, Lf9/q;->c:Lm9/n;

    .line 10
    .line 11
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v0, v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lf9/q;->c:Lm9/n;

    .line 18
    .line 19
    invoke-interface {v2, v0}, Lm9/n;->g1(I)Lm9/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v2}, Lm9/f;->e(Lm9/d;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    add-int/2addr v1, v2

    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Lf9/q;->x()Lm9/s;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/2addr v1, v0

    .line 40
    iget-object v0, p0, Lf9/q;->b:Lm9/d;

    .line 41
    .line 42
    invoke-virtual {v0}, Lm9/d;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    add-int/2addr v1, v0

    .line 47
    iput v1, p0, Lf9/q;->e:I

    .line 48
    .line 49
    return v1
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lf9/q;->d:B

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
    iput-byte v1, p0, Lf9/q;->d:B

    .line 12
    .line 13
    return v1
.end method

.method public bridge synthetic e()Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/q;->C()Lf9/q$b;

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
    invoke-virtual {p0}, Lf9/q;->c()I

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Lf9/q;->c:Lm9/n;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lf9/q;->c:Lm9/n;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lm9/n;->g1(I)Lm9/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {p1, v2, v1}, Lm9/f;->N(ILm9/d;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p0, p0, Lf9/q;->b:Lm9/d;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lm9/f;->h0(Lm9/d;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public w(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/q;->c:Lm9/n;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public x()Lm9/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/q;->c:Lm9/n;

    .line 2
    .line 3
    return-object p0
.end method
