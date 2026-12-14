.class final Lcom/google/android/play/integrity/internal/r;
.super Lcom/google/android/play/integrity/internal/s;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field final transient d:I

.field final transient e:I

.field final synthetic f:Lcom/google/android/play/integrity/internal/s;


# direct methods
.method constructor <init>(Lcom/google/android/play/integrity/internal/s;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/play/integrity/internal/r;->f:Lcom/google/android/play/integrity/internal/s;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/play/integrity/internal/s;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/google/android/play/integrity/internal/r;->d:I

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/play/integrity/internal/r;->e:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method final b()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/play/integrity/internal/r;->f:Lcom/google/android/play/integrity/internal/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/play/integrity/internal/p;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/google/android/play/integrity/internal/r;->d:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget p0, p0, Lcom/google/android/play/integrity/internal/r;->e:I

    .line 11
    .line 12
    add-int/2addr v0, p0

    .line 13
    return v0
.end method

.method final d()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/play/integrity/internal/r;->f:Lcom/google/android/play/integrity/internal/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/play/integrity/internal/p;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, Lcom/google/android/play/integrity/internal/r;->d:I

    .line 8
    .line 9
    add-int/2addr v0, p0

    .line 10
    return v0
.end method

.method final e()[Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/play/integrity/internal/r;->f:Lcom/google/android/play/integrity/internal/s;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/play/integrity/internal/p;->e()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final f(II)Lcom/google/android/play/integrity/internal/s;
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/play/integrity/internal/r;->e:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lcom/google/android/play/integrity/internal/m;->c(III)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/google/android/play/integrity/internal/r;->d:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/android/play/integrity/internal/r;->f:Lcom/google/android/play/integrity/internal/s;

    .line 9
    .line 10
    add-int/2addr p1, v0

    .line 11
    add-int/2addr p2, v0

    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/google/android/play/integrity/internal/s;->f(II)Lcom/google/android/play/integrity/internal/s;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/play/integrity/internal/r;->e:I

    .line 2
    .line 3
    const-string v1, "index"

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/google/android/play/integrity/internal/m;->a(IILjava/lang/String;)I

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/play/integrity/internal/r;->f:Lcom/google/android/play/integrity/internal/s;

    .line 9
    .line 10
    iget p0, p0, Lcom/google/android/play/integrity/internal/r;->d:I

    .line 11
    .line 12
    add-int/2addr p1, p0

    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/play/integrity/internal/r;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/play/integrity/internal/s;->f(II)Lcom/google/android/play/integrity/internal/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
