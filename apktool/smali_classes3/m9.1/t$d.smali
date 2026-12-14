.class Lm9/t$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/d$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "d"
.end annotation


# instance fields
.field private final a:Lm9/t$c;

.field private b:Lm9/d$a;

.field c:I

.field final synthetic d:Lm9/t;


# direct methods
.method private constructor <init>(Lm9/t;)V
    .locals 2

    .line 2
    iput-object p1, p0, Lm9/t$d;->d:Lm9/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lm9/t$c;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lm9/t$c;-><init>(Lm9/d;Lm9/t$a;)V

    iput-object v0, p0, Lm9/t$d;->a:Lm9/t$c;

    .line 4
    invoke-virtual {v0}, Lm9/t$c;->d()Lm9/o;

    move-result-object v0

    invoke-virtual {v0}, Lm9/o;->E()Lm9/d$a;

    move-result-object v0

    iput-object v0, p0, Lm9/t$d;->b:Lm9/d$a;

    .line 5
    invoke-virtual {p1}, Lm9/t;->size()I

    move-result p1

    iput p1, p0, Lm9/t$d;->c:I

    return-void
.end method

.method synthetic constructor <init>(Lm9/t;Lm9/t$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm9/t$d;-><init>(Lm9/t;)V

    return-void
.end method


# virtual methods
.method public a()B
    .locals 1

    .line 1
    iget-object v0, p0, Lm9/t$d;->b:Lm9/d$a;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lm9/t$d;->a:Lm9/t$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lm9/t$c;->d()Lm9/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lm9/o;->E()Lm9/d$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lm9/t$d;->b:Lm9/d$a;

    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lm9/t$d;->c:I

    .line 22
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    iput v0, p0, Lm9/t$d;->c:I

    .line 26
    .line 27
    iget-object p0, p0, Lm9/t$d;->b:Lm9/d$a;

    .line 28
    .line 29
    invoke-interface {p0}, Lm9/d$a;->a()B

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public b()Ljava/lang/Byte;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm9/t$d;->a()B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public hasNext()Z
    .locals 0

    .line 1
    iget p0, p0, Lm9/t$d;->c:I

    .line 2
    .line 3
    if-lez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm9/t$d;->b()Ljava/lang/Byte;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public remove()V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method
