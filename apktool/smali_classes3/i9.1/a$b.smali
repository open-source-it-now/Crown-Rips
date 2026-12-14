.class public final Li9/a$b;
.super Lm9/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li9/a$b$b;
    }
.end annotation


# static fields
.field private static final n:Li9/a$b;

.field public static o:Lm9/r;


# instance fields
.field private final b:Lm9/d;

.field private c:I

.field private d:I

.field private e:I

.field private f:B

.field private i:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Li9/a$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Li9/a$b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Li9/a$b;->o:Lm9/r;

    .line 7
    .line 8
    new-instance v0, Li9/a$b;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Li9/a$b;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Li9/a$b;->n:Li9/a$b;

    .line 15
    .line 16
    invoke-direct {v0}, Li9/a$b;->B()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(Lm9/e;Lm9/g;)V
    .locals 6

    .line 11
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Li9/a$b;->f:B

    .line 13
    iput v0, p0, Li9/a$b;->i:I

    .line 14
    invoke-direct {p0}, Li9/a$b;->B()V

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
    if-nez v3, :cond_4

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lm9/e;->J()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_3

    const/16 v5, 0x10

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
    iget v4, p0, Li9/a$b;->c:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, Li9/a$b;->c:I

    .line 20
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Li9/a$b;->e:I

    goto :goto_0

    .line 21
    :cond_3
    iget v4, p0, Li9/a$b;->c:I

    or-int/2addr v4, v1

    iput v4, p0, Li9/a$b;->c:I

    .line 22
    invoke-virtual {p1}, Lm9/e;->r()I

    move-result v4

    iput v4, p0, Li9/a$b;->d:I
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 23
    :goto_1
    :try_start_1
    new-instance p2, Lm9/k;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lm9/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1

    .line 25
    :goto_2
    invoke-virtual {p1, p0}, Lm9/k;->i(Lm9/p;)Lm9/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    :catch_2
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Li9/a$b;->b:Lm9/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Li9/a$b;->b:Lm9/d;

    .line 28
    throw p1

    .line 29
    :goto_4
    invoke-virtual {p0}, Lm9/i;->m()V

    .line 30
    throw p1

    .line 31
    :cond_4
    :try_start_3
    invoke-virtual {v2}, Lm9/f;->H()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 32
    :catch_3
    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Li9/a$b;->b:Lm9/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lm9/d$b;->i()Lm9/d;

    move-result-object p2

    iput-object p2, p0, Li9/a$b;->b:Lm9/d;

    .line 33
    throw p1

    .line 34
    :goto_5
    invoke-virtual {p0}, Lm9/i;->m()V

    return-void
.end method

.method synthetic constructor <init>(Lm9/e;Lm9/g;Li9/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Li9/a$b;-><init>(Lm9/e;Lm9/g;)V

    return-void
.end method

.method private constructor <init>(Lm9/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lm9/i;-><init>(Lm9/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Li9/a$b;->f:B

    .line 5
    iput v0, p0, Li9/a$b;->i:I

    .line 6
    invoke-virtual {p1}, Lm9/i$b;->j()Lm9/d;

    move-result-object p1

    iput-object p1, p0, Li9/a$b;->b:Lm9/d;

    return-void
.end method

.method synthetic constructor <init>(Lm9/i$b;Li9/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Li9/a$b;-><init>(Lm9/i$b;)V

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lm9/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Li9/a$b;->f:B

    .line 9
    iput p1, p0, Li9/a$b;->i:I

    .line 10
    sget-object p1, Lm9/d;->a:Lm9/d;

    iput-object p1, p0, Li9/a$b;->b:Lm9/d;

    return-void
.end method

.method private B()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Li9/a$b;->d:I

    .line 3
    .line 4
    iput v0, p0, Li9/a$b;->e:I

    .line 5
    .line 6
    return-void
.end method

.method public static C()Li9/a$b$b;
    .locals 1

    .line 1
    invoke-static {}, Li9/a$b$b;->m()Li9/a$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static D(Li9/a$b;)Li9/a$b$b;
    .locals 1

    .line 1
    invoke-static {}, Li9/a$b;->C()Li9/a$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Li9/a$b$b;->s(Li9/a$b;)Li9/a$b$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic s(Li9/a$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Li9/a$b;->d:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic t(Li9/a$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Li9/a$b;->e:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic u(Li9/a$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Li9/a$b;->c:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic v(Li9/a$b;)Lm9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Li9/a$b;->b:Lm9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static w()Li9/a$b;
    .locals 1

    .line 1
    sget-object v0, Li9/a$b;->n:Li9/a$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    iget p0, p0, Li9/a$b;->c:I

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

.method public E()Li9/a$b$b;
    .locals 0

    .line 1
    invoke-static {}, Li9/a$b;->C()Li9/a$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public F()Li9/a$b$b;
    .locals 0

    .line 1
    invoke-static {p0}, Li9/a$b;->D(Li9/a$b;)Li9/a$b$b;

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
    invoke-virtual {p0}, Li9/a$b;->E()Li9/a$b$b;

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
    iget v0, p0, Li9/a$b;->i:I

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
    iget v0, p0, Li9/a$b;->c:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Li9/a$b;->d:I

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
    iget v1, p0, Li9/a$b;->c:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, Li9/a$b;->e:I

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
    iget-object v1, p0, Li9/a$b;->b:Lm9/d;

    .line 35
    .line 36
    invoke-virtual {v1}, Lm9/d;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/2addr v0, v1

    .line 41
    iput v0, p0, Li9/a$b;->i:I

    .line 42
    .line 43
    return v0
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Li9/a$b;->f:B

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
    iput-byte v1, p0, Li9/a$b;->f:B

    .line 12
    .line 13
    return v1
.end method

.method public bridge synthetic e()Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Li9/a$b;->F()Li9/a$b$b;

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
    invoke-virtual {p0}, Li9/a$b;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Li9/a$b;->c:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Li9/a$b;->d:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Li9/a$b;->c:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Li9/a$b;->e:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lm9/f;->Z(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, Li9/a$b;->b:Lm9/d;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lm9/f;->h0(Lm9/d;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public x()I
    .locals 0

    .line 1
    iget p0, p0, Li9/a$b;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public y()I
    .locals 0

    .line 1
    iget p0, p0, Li9/a$b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget p0, p0, Li9/a$b;->c:I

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
