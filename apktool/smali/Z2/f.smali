.class public final LZ2/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LZ2/d;


# instance fields
.field private final a:I

.field private final b:Z

.field private final c:LZ2/d;

.field private final d:Ljava/lang/Integer;

.field private final e:Z


# direct methods
.method public constructor <init>(IZLZ2/d;Ljava/lang/Integer;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LZ2/f;->a:I

    .line 5
    .line 6
    iput-boolean p2, p0, LZ2/f;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LZ2/f;->c:LZ2/d;

    .line 9
    .line 10
    iput-object p4, p0, LZ2/f;->d:Ljava/lang/Integer;

    .line 11
    .line 12
    iput-boolean p5, p0, LZ2/f;->e:Z

    .line 13
    .line 14
    return-void
.end method

.method private final a(LD2/c;Z)LZ2/c;
    .locals 0

    .line 1
    iget-object p0, p0, LZ2/f;->c:LZ2/d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, LZ2/d;->createImageTranscoder(LD2/c;Z)LZ2/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method private final b(LD2/c;Z)LZ2/c;
    .locals 2

    .line 1
    iget-object v0, p0, LZ2/f;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_2

    .line 15
    .line 16
    invoke-direct {p0, p1, p2}, LZ2/f;->c(LD2/c;Z)LZ2/c;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    if-ne v0, v1, :cond_3

    .line 29
    .line 30
    invoke-direct {p0, p1, p2}, LZ2/f;->d(LD2/c;Z)LZ2/c;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    const-string p1, "Invalid ImageTranscoderType"

    .line 38
    .line 39
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method private final c(LD2/c;Z)LZ2/c;
    .locals 2

    .line 1
    iget v0, p0, LZ2/f;->a:I

    .line 2
    .line 3
    iget-boolean v1, p0, LZ2/f;->b:Z

    .line 4
    .line 5
    iget-boolean p0, p0, LZ2/f;->e:Z

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/facebook/imagepipeline/nativecode/c;->a(IZZ)LZ2/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0, p1, p2}, LZ2/d;->createImageTranscoder(LD2/c;Z)LZ2/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final d(LD2/c;Z)LZ2/c;
    .locals 1

    .line 1
    new-instance v0, LZ2/h;

    .line 2
    .line 3
    iget p0, p0, LZ2/f;->a:I

    .line 4
    .line 5
    invoke-direct {v0, p0}, LZ2/h;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, LZ2/h;->createImageTranscoder(LD2/c;Z)LZ2/c;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "createImageTranscoder(...)"

    .line 13
    .line 14
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method


# virtual methods
.method public createImageTranscoder(LD2/c;Z)LZ2/c;
    .locals 2

    .line 1
    const-string v0, "imageFormat"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, LZ2/f;->a(LD2/c;Z)LZ2/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1, p2}, LZ2/f;->b(LD2/c;Z)LZ2/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, LM2/z;->a()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-direct {p0, p1, p2}, LZ2/f;->c(LD2/c;Z)LZ2/c;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_1
    if-nez v0, :cond_2

    .line 29
    .line 30
    invoke-direct {p0, p1, p2}, LZ2/f;->d(LD2/c;Z)LZ2/c;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_2
    return-object v0
.end method
