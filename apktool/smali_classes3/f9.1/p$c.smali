.class public final Lf9/p$c;
.super Lm9/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf9/p$c$b;,
        Lf9/p$c$c;
    }
.end annotation


# static fields
.field private static final o:Lf9/p$c;

.field public static p:Lm9/r;


# instance fields
.field private final b:Lm9/d;

.field private c:I

.field private d:I

.field private e:I

.field private f:Lf9/p$c$c;

.field private i:B

.field private n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lf9/p$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lf9/p$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lf9/p$c;->p:Lm9/r;

    .line 7
    .line 8
    new-instance v0, Lf9/p$c;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Lf9/p$c;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lf9/p$c;->o:Lf9/p$c;

    .line 15
    .line 16
    invoke-direct {v0}, Lf9/p$c;->E()V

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
    iput-byte v0, p0, Lf9/p$c;->i:B

    .line 13
    iput v0, p0, Lf9/p$c;->n:I

    .line 14
    invoke-direct {p0}, Lf9/p$c;->E()V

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
    if-nez v3, :cond_6

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lm9/e;->J()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_5

    const/16 v5, 0x10

    if-eq v4, v5, :cond_4

    const/16 v5, 0x18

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

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 19
    :cond_2
    invoke-virtual {p1}, Lm9/e;->m()I

    move-result v5

    .line 20
    invoke-static {v5}, Lf9/p$c$c;->a(I)Lf9/p$c$c;

    move-result-object v6

    if-nez v6, :cond_3

    .line 21
    invoke-virtual {v2, v4}, Lm9/f;->n0(I)V

    .line 22
    invoke-virtual {v2, v5}, Lm9/f;->n0(I)V

    goto :goto_0

    .line 23
    :cond_3
    iget v4, p0, Lf9/p$c;->c:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, Lf9/p$c;->c:I

    .line 24
    iput-object v6, p0, Lf9/p$c;->f:Lf9/p$c$c;

    goto :goto_0

    .line 25
    :cond_4
    iget v4, p0, Lf9/p$c;->c:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, Lf9/p$c;->c:I

    .line 26
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Lf9/p$c;->e:I

    goto :goto_0

    .line 27
    :cond_5
    iget v4, p0, Lf9/p$c;->c:I

    or-int/2addr v4, v1

    iput v4, p0, Lf9/p$c;->c:I

    .line 28
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Lf9/p$c;->d:I
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 29
    :goto_1
    :try_start_1
    new-instance p2, Lm9/k;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lm9/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1

    .line 31
    :goto_2
    invoke-virtual {p1, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 33
    :catch_2
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/p$c;->b:Lm9/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/p$c;->b:Lm9/d;

    .line 34
    throw p1

    .line 35
    :goto_4
    invoke-virtual {p0}, Lm9/i;->m()V

    .line 36
    throw p1

    .line 37
    :cond_6
    :try_start_3
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 38
    :catch_3
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Lf9/p$c;->b:Lm9/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Lf9/p$c;->b:Lm9/d;

    .line 39
    throw p1

    .line 40
    :goto_5
    invoke-virtual {p0}, Lm9/i;->m()V

    return-void
.end method

.method synthetic constructor <init>(Lm9/e;Lm9/g;Lf9/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf9/p$c;-><init>(Lm9/e;Lm9/g;)V

    return-void
.end method

.method private constructor <init>(Lm9/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lm9/i;-><init>(Lm9/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Lf9/p$c;->i:B

    .line 5
    iput v0, p0, Lf9/p$c;->n:I

    .line 6
    invoke-virtual {p1}, Lm9/i$b;->j()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Lf9/p$c;->b:Lm9/d;

    return-void
.end method

.method synthetic constructor <init>(Lm9/i$b;Lf9/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lf9/p$c;-><init>(Lm9/i$b;)V

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Lf9/p$c;->i:B

    .line 9
    iput p1, p0, Lf9/p$c;->n:I

    .line 10
    sget-object p1, Lm9/d;->a:Lm9/d;

    iput-object p1, p0, Lf9/p$c;->b:Lm9/d;

    return-void
.end method

.method private E()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lf9/p$c;->d:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lf9/p$c;->e:I

    .line 6
    .line 7
    sget-object v0, Lf9/p$c$c;->c:Lf9/p$c$c;

    .line 8
    .line 9
    iput-object v0, p0, Lf9/p$c;->f:Lf9/p$c$c;

    .line 10
    .line 11
    return-void
.end method

.method public static F()Lf9/p$c$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/p$c$b;->m()Lf9/p$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static G(Lf9/p$c;)Lf9/p$c$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/p$c;->F()Lf9/p$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lf9/p$c$b;->s(Lf9/p$c;)Lf9/p$c$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic s(Lf9/p$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/p$c;->e:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic t(Lf9/p$c;Lf9/p$c$c;)Lf9/p$c$c;
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/p$c;->f:Lf9/p$c$c;

    .line 2
    .line 3
    return-object p1
.end method

.method static synthetic u(Lf9/p$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/p$c;->c:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic v(Lf9/p$c;)Lm9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/p$c;->b:Lm9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic w(Lf9/p$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Lf9/p$c;->d:I

    .line 2
    .line 3
    return p1
.end method

.method public static x()Lf9/p$c;
    .locals 1

    .line 1
    sget-object v0, Lf9/p$c;->o:Lf9/p$c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()I
    .locals 0

    .line 1
    iget p0, p0, Lf9/p$c;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public B()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/p$c;->c:I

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

.method public C()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/p$c;->c:I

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

.method public D()Z
    .locals 1

    .line 1
    iget p0, p0, Lf9/p$c;->c:I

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

.method public H()Lf9/p$c$b;
    .locals 0

    .line 1
    invoke-static {}, Lf9/p$c;->F()Lf9/p$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public I()Lf9/p$c$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lf9/p$c;->G(Lf9/p$c;)Lf9/p$c$b;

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
    invoke-virtual {p0}, Lf9/p$c;->H()Lf9/p$c$b;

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
    iget v0, p0, Lf9/p$c;->n:I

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
    iget v0, p0, Lf9/p$c;->c:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Lf9/p$c;->d:I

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
    iget v1, p0, Lf9/p$c;->c:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, Lf9/p$c;->e:I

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
    iget v1, p0, Lf9/p$c;->c:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, Lf9/p$c;->f:Lf9/p$c$c;

    .line 41
    .line 42
    invoke-virtual {v1}, Lf9/p$c$c;->getNumber()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x3

    .line 47
    invoke-static {v2, v1}, Lm9/f;->h(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget-object v1, p0, Lf9/p$c;->b:Lm9/d;

    .line 53
    .line 54
    invoke-virtual {v1}, Lm9/d;->size()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/2addr v0, v1

    .line 59
    iput v0, p0, Lf9/p$c;->n:I

    .line 60
    .line 61
    return v0
.end method

.method public final d()Z
    .locals 3

    .line 1
    iget-byte v0, p0, Lf9/p$c;->i:B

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
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lf9/p$c;->D()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    iput-byte v2, p0, Lf9/p$c;->i:B

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iput-byte v1, p0, Lf9/p$c;->i:B

    .line 21
    .line 22
    return v1
.end method

.method public bridge synthetic e()Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/p$c;->I()Lf9/p$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f(Lm9/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lf9/p$c;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/p$c;->c:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Lf9/p$c;->d:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lf9/p$c;->c:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Lf9/p$c;->e:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Lf9/p$c;->c:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lf9/p$c;->f:Lf9/p$c$c;

    .line 33
    .line 34
    invoke-virtual {v0}, Lf9/p$c$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x3

    .line 39
    invoke-virtual {p1, v1, v0}, Lm9/f;->R(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object p0, p0, Lf9/p$c;->b:Lm9/d;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Lm9/f;->h0(Lm9/d;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public y()Lf9/p$c$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/p$c;->f:Lf9/p$c$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public z()I
    .locals 0

    .line 1
    iget p0, p0, Lf9/p$c;->d:I

    .line 2
    .line 3
    return p0
.end method
