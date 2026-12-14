.class Lcom/google/common/collect/i$e;
.super Lcom/google/common/collect/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/collect/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "e"
.end annotation


# instance fields
.field final transient c:I

.field final transient d:I

.field final synthetic e:Lcom/google/common/collect/i;


# direct methods
.method constructor <init>(Lcom/google/common/collect/i;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/common/collect/i$e;->e:Lcom/google/common/collect/i;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/common/collect/i;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/google/common/collect/i$e;->c:I

    .line 7
    .line 8
    iput p3, p0, Lcom/google/common/collect/i$e;->d:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public I(II)Lcom/google/common/collect/i;
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/common/collect/i$e;->d:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Ls5/n;->o(III)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/common/collect/i$e;->e:Lcom/google/common/collect/i;

    .line 7
    .line 8
    iget p0, p0, Lcom/google/common/collect/i$e;->c:I

    .line 9
    .line 10
    add-int/2addr p1, p0

    .line 11
    add-int/2addr p2, p0

    .line 12
    invoke-virtual {v0, p1, p2}, Lcom/google/common/collect/i;->I(II)Lcom/google/common/collect/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method d()[Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/common/collect/i$e;->e:Lcom/google/common/collect/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/common/collect/h;->d()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method e()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/common/collect/i$e;->e:Lcom/google/common/collect/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/h;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/google/common/collect/i$e;->c:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget p0, p0, Lcom/google/common/collect/i$e;->d:I

    .line 11
    .line 12
    add-int/2addr v0, p0

    .line 13
    return v0
.end method

.method f()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/common/collect/i$e;->e:Lcom/google/common/collect/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/h;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, Lcom/google/common/collect/i$e;->c:I

    .line 8
    .line 9
    add-int/2addr v0, p0

    .line 10
    return v0
.end method

.method g()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/common/collect/i$e;->d:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Ls5/n;->h(II)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/common/collect/i$e;->e:Lcom/google/common/collect/i;

    .line 7
    .line 8
    iget p0, p0, Lcom/google/common/collect/i$e;->c:I

    .line 9
    .line 10
    add-int/2addr p1, p0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public bridge synthetic iterator()Ljava/util/Iterator;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/common/collect/i;->i()Lcom/google/common/collect/F;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic listIterator()Ljava/util/ListIterator;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/common/collect/i;->x()Lcom/google/common/collect/G;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/common/collect/i;->y(I)Lcom/google/common/collect/G;

    move-result-object p0

    return-object p0
.end method

.method public size()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/common/collect/i$e;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/common/collect/i$e;->I(II)Lcom/google/common/collect/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
