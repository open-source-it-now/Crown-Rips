.class final Lm9/i$e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/h$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "e"
.end annotation


# instance fields
.field final a:Lm9/j$b;

.field final b:I

.field final c:Lm9/y$b;

.field final d:Z

.field final e:Z


# direct methods
.method constructor <init>(Lm9/j$b;ILm9/y$b;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm9/i$e;->a:Lm9/j$b;

    .line 5
    .line 6
    iput p2, p0, Lm9/i$e;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lm9/i$e;->c:Lm9/y$b;

    .line 9
    .line 10
    iput-boolean p4, p0, Lm9/i$e;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lm9/i$e;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lm9/i$e;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public a(Lm9/i$e;)I
    .locals 0

    .line 1
    iget p0, p0, Lm9/i$e;->b:I

    .line 2
    .line 3
    iget p1, p1, Lm9/i$e;->b:I

    .line 4
    .line 5
    sub-int/2addr p0, p1

    .line 6
    return p0
.end method

.method public b()Lm9/j$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$e;->a:Lm9/j$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lm9/i$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm9/i$e;->a(Lm9/i$e;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lm9/i$e;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public getNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lm9/i$e;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public i()Lm9/y$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$e;->c:Lm9/y$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public k1(Lm9/p$a;Lm9/p;)Lm9/p$a;
    .locals 0

    .line 1
    check-cast p1, Lm9/i$b;

    .line 2
    .line 3
    check-cast p2, Lm9/i;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lm9/i$b;->k(Lm9/i;)Lm9/i$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public v1()Lm9/y$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$e;->c:Lm9/y$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm9/y$b;->a()Lm9/y$c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
