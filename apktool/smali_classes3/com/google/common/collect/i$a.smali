.class public final Lcom/google/common/collect/i$a;
.super Lcom/google/common/collect/h$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/collect/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x4

    .line 1
    invoke-direct {p0, v0}, Lcom/google/common/collect/i$a;-><init>(I)V

    return-void
.end method

.method constructor <init>(I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/google/common/collect/h$a;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Lcom/google/common/collect/h$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/common/collect/i$a;->h(Ljava/lang/Object;)Lcom/google/common/collect/i$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public h(Ljava/lang/Object;)Lcom/google/common/collect/i$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/common/collect/h$a;->d(Ljava/lang/Object;)Lcom/google/common/collect/h$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public varargs i([Ljava/lang/Object;)Lcom/google/common/collect/i$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/common/collect/h$a;->e([Ljava/lang/Object;)Lcom/google/common/collect/h$b;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public j(Ljava/util/Iterator;)Lcom/google/common/collect/i$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/common/collect/h$b;->b(Ljava/util/Iterator;)Lcom/google/common/collect/h$b;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public k()Lcom/google/common/collect/i;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/common/collect/h$a;->c:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/common/collect/h$a;->a:[Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lcom/google/common/collect/h$a;->b:I

    .line 7
    .line 8
    invoke-static {v0, p0}, Lcom/google/common/collect/i;->l([Ljava/lang/Object;I)Lcom/google/common/collect/i;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
