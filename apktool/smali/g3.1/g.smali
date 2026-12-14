.class public final Lg3/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:Lg3/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lg3/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lg3/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lg3/g;->a:Lg3/g;

    .line 7
    .line 8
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

.method public static synthetic a(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lg3/g;->f(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lg3/g;->e(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lg3/g;->g(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/M;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v0, Le3/s$b;->L:Le3/s$b;

    .line 9
    .line 10
    new-instance v1, Lg3/d;

    .line 11
    .line 12
    invoke-direct {v1}, Lg3/d;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Le3/s;->a(Le3/s$b;Le3/s$a;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Le3/s$b;->O:Le3/s$b;

    .line 19
    .line 20
    new-instance v1, Lg3/e;

    .line 21
    .line 22
    invoke-direct {v1}, Lg3/e;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1}, Le3/s;->a(Le3/s$b;Le3/s$a;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Le3/s$b;->P:Le3/s$b;

    .line 29
    .line 30
    new-instance v1, Lg3/f;

    .line 31
    .line 32
    invoke-direct {v1}, Lg3/f;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v1}, Le3/s;->a(Le3/s$b;Le3/s$a;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final e(Z)V
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    sget-object p0, Li3/c;->b:Li3/c$a;

    .line 4
    .line 5
    invoke-virtual {p0}, Li3/c$a;->c()V

    .line 6
    .line 7
    .line 8
    sget-object p0, Le3/s$b;->M:Le3/s$b;

    .line 9
    .line 10
    invoke-static {p0}, Le3/s;->g(Le3/s$b;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lg3/b;->b()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lj3/a;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget-object p0, Le3/s$b;->N:Le3/s$b;

    .line 23
    .line 24
    invoke-static {p0}, Le3/s;->g(Le3/s$b;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Ll3/a;->a()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private static final f(Z)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lk3/e;->d()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private static final g(Z)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lh3/e;->c()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method
