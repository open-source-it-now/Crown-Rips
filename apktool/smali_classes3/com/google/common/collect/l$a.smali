.class public final Lcom/google/common/collect/l$a;
.super Lcom/google/common/collect/k$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/collect/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final f:Ljava/util/Comparator;


# direct methods
.method public constructor <init>(Ljava/util/Comparator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/common/collect/k$a;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ls5/n;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/util/Comparator;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/google/common/collect/l$a;->f:Ljava/util/Comparator;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Lcom/google/common/collect/h$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/common/collect/l$a;->k(Ljava/lang/Object;)Lcom/google/common/collect/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic h(Ljava/lang/Object;)Lcom/google/common/collect/k$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/common/collect/l$a;->k(Ljava/lang/Object;)Lcom/google/common/collect/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public k(Ljava/lang/Object;)Lcom/google/common/collect/l$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/common/collect/k$a;->h(Ljava/lang/Object;)Lcom/google/common/collect/k$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public varargs l([Ljava/lang/Object;)Lcom/google/common/collect/l$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/common/collect/k$a;->i([Ljava/lang/Object;)Lcom/google/common/collect/k$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public m()Lcom/google/common/collect/l;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/common/collect/h$a;->a:[Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/common/collect/l$a;->f:Ljava/util/Comparator;

    .line 4
    .line 5
    iget v2, p0, Lcom/google/common/collect/h$a;->b:I

    .line 6
    .line 7
    invoke-static {v1, v2, v0}, Lcom/google/common/collect/l;->C(Ljava/util/Comparator;I[Ljava/lang/Object;)Lcom/google/common/collect/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, p0, Lcom/google/common/collect/h$a;->b:I

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    iput-boolean v1, p0, Lcom/google/common/collect/h$a;->c:Z

    .line 19
    .line 20
    return-object v0
.end method
