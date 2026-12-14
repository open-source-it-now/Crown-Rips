.class final Lcom/facebook/react/views/text/o$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/views/text/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final a:Lcom/facebook/react/views/text/k;

.field private final b:I

.field private final c:I

.field private final d:Z

.field private final e:D

.field private final f:D


# direct methods
.method public constructor <init>(Lcom/facebook/react/views/text/k;IIZDD)V
    .locals 1

    .line 1
    const-string v0, "props"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/facebook/react/views/text/o$c;->a:Lcom/facebook/react/views/text/k;

    .line 10
    .line 11
    iput p2, p0, Lcom/facebook/react/views/text/o$c;->b:I

    .line 12
    .line 13
    iput p3, p0, Lcom/facebook/react/views/text/o$c;->c:I

    .line 14
    .line 15
    iput-boolean p4, p0, Lcom/facebook/react/views/text/o$c;->d:Z

    .line 16
    .line 17
    iput-wide p5, p0, Lcom/facebook/react/views/text/o$c;->e:D

    .line 18
    .line 19
    iput-wide p7, p0, Lcom/facebook/react/views/text/o$c;->f:D

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/views/text/o$c;->f:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/react/views/text/o$c;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final c()Lcom/facebook/react/views/text/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/views/text/o$c;->a:Lcom/facebook/react/views/text/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/react/views/text/o$c;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/views/text/o$c;->e:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/react/views/text/o$c;->d:Z

    .line 2
    .line 3
    return p0
.end method
