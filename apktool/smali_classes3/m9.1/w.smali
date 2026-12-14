.class public Lm9/w;
.super Ljava/util/AbstractList;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/RandomAccess;
.implements Lm9/n;


# instance fields
.field private final a:Lm9/n;


# direct methods
.method public constructor <init>(Lm9/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm9/w;->a:Lm9/n;

    .line 5
    .line 6
    return-void
.end method

.method static synthetic a(Lm9/w;)Lm9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/w;->a:Lm9/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/w;->a:Lm9/n;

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

.method public g1(I)Lm9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/w;->a:Lm9/n;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lm9/n;->g1(I)Lm9/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lm9/w;->b(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, Lm9/w$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lm9/w$b;-><init>(Lm9/w;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 1

    .line 1
    new-instance v0, Lm9/w$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lm9/w$a;-><init>(Lm9/w;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/w;->a:Lm9/n;

    .line 2
    .line 3
    invoke-interface {p0}, Lm9/n;->o()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public q1(Lm9/d;)V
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

.method public size()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/w;->a:Lm9/n;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public v()Lm9/n;
    .locals 0

    .line 1
    return-object p0
.end method
