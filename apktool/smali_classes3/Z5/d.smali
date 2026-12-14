.class public LZ5/d;
.super LZ5/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private b:Ljava/util/LinkedList;

.field private c:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ5/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LZ5/d;->b:Ljava/util/LinkedList;

    .line 10
    .line 11
    iput p1, p0, LZ5/d;->c:I

    .line 12
    .line 13
    return-void
.end method

.method private d(Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ5/d;->b:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/LinkedList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LZ5/d;->c:I

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LZ5/d;->b:Ljava/util/LinkedList;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ5/c;->a:LZ5/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1}, LZ5/d;->d(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, LZ5/c;->b(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public c(LZ5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ5/c;->a:LZ5/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LZ5/d;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, LZ5/d;->b:Ljava/util/LinkedList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, LZ5/c;->b(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LZ5/d;->b:Ljava/util/LinkedList;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/LinkedList;->clear()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
