.class public abstract Lm9/i$d;
.super Lm9/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm9/i$d$a;
    }
.end annotation


# instance fields
.field private final b:Lm9/h;


# direct methods
.method protected constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lm9/i;-><init>()V

    .line 2
    invoke-static {}, Lm9/h;->t()Lm9/h;

    move-result-object v0

    iput-object v0, p0, Lm9/i$d;->b:Lm9/h;

    return-void
.end method

.method protected constructor <init>(Lm9/i$c;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lm9/i;-><init>()V

    .line 4
    invoke-static {p1}, Lm9/i$c;->m(Lm9/i$c;)Lm9/h;

    move-result-object p1

    iput-object p1, p0, Lm9/i$d;->b:Lm9/h;

    return-void
.end method

.method private A(Lm9/i$f;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lm9/i$f;->b()Lm9/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0}, Lm9/q;->a()Lm9/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p1, "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method static synthetic s(Lm9/i$d;)Lm9/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method protected m()V
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm9/h;->q()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected p(Lm9/e;Lm9/f;Lm9/g;I)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lm9/i$d;->b:Lm9/h;

    .line 2
    .line 3
    invoke-interface {p0}, Lm9/q;->a()Lm9/p;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move v5, p4

    .line 11
    invoke-static/range {v0 .. v5}, Lm9/i;->j(Lm9/h;Lm9/p;Lm9/e;Lm9/f;Lm9/g;I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method protected t()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm9/h;->n()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method protected u()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm9/h;->k()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final v(Lm9/i$f;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lm9/i$d;->A(Lm9/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 5
    .line 6
    iget-object v0, p1, Lm9/i$f;->d:Lm9/i$e;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lm9/h;->h(Lm9/h$b;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    iget-object p0, p1, Lm9/i$f;->b:Ljava/lang/Object;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1, p0}, Lm9/i$f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final w(Lm9/i$f;I)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lm9/i$d;->A(Lm9/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 5
    .line 6
    iget-object v0, p1, Lm9/i$f;->d:Lm9/i$e;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Lm9/h;->i(Lm9/h$b;I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lm9/i$f;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final x(Lm9/i$f;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm9/i$d;->A(Lm9/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 5
    .line 6
    iget-object p1, p1, Lm9/i$f;->d:Lm9/i$e;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lm9/h;->j(Lm9/h$b;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final y(Lm9/i$f;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm9/i$d;->A(Lm9/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lm9/i$d;->b:Lm9/h;

    .line 5
    .line 6
    iget-object p1, p1, Lm9/i$f;->d:Lm9/i$e;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lm9/h;->m(Lm9/h$b;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method protected z()Lm9/i$d$a;
    .locals 3

    .line 1
    new-instance v0, Lm9/i$d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p0, v1, v2}, Lm9/i$d$a;-><init>(Lm9/i$d;ZLm9/i$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
