.class public final Lcom/facebook/a0$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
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
    invoke-direct {p0}, Lcom/facebook/a0$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/a;->r:Lcom/facebook/a$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/a$c;->e()Lcom/facebook/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lcom/facebook/a$c;->g()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, Lcom/facebook/a0$b;->c(Lcom/facebook/a0;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-virtual {v1}, Lcom/facebook/a;->m()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v0, Lcom/facebook/a0$b$a;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/facebook/a0$b$a;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-static {p0, v0}, Le3/U;->H(Ljava/lang/String;Le3/U$a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final b()Lcom/facebook/a0;
    .locals 0

    .line 1
    sget-object p0, Lcom/facebook/c0;->d:Lcom/facebook/c0$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/c0$a;->a()Lcom/facebook/c0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/facebook/c0;->c()Lcom/facebook/a0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final c(Lcom/facebook/a0;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/facebook/c0;->d:Lcom/facebook/c0$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/c0$a;->a()Lcom/facebook/c0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Lcom/facebook/c0;->f(Lcom/facebook/a0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
