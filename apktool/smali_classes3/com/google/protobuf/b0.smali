.class public Lcom/google/protobuf/b0;
.super Ljava/util/AbstractList;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/protobuf/t;
.implements Ljava/util/RandomAccess;


# instance fields
.field private final a:Lcom/google/protobuf/t;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/b0;->a:Lcom/google/protobuf/t;

    .line 5
    .line 6
    return-void
.end method

.method static synthetic a(Lcom/google/protobuf/b0;)Lcom/google/protobuf/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/b0;->a:Lcom/google/protobuf/t;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public U(Lcom/google/protobuf/e;)V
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

.method public b(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/b0;->a:Lcom/google/protobuf/t;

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

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/b0;->b(I)Ljava/lang/String;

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
    new-instance v0, Lcom/google/protobuf/b0$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/b0$b;-><init>(Lcom/google/protobuf/b0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/b0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/google/protobuf/b0$a;-><init>(Lcom/google/protobuf/b0;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/b0;->a:Lcom/google/protobuf/t;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/protobuf/t;->o()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public size()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/b0;->a:Lcom/google/protobuf/t;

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

.method public v()Lcom/google/protobuf/t;
    .locals 0

    .line 1
    return-object p0
.end method
