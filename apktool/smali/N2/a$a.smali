.class public final LN2/a$a;
.super Lcom/facebook/imagepipeline/producers/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN2/a;->z()Lcom/facebook/imagepipeline/producers/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:LN2/a;


# direct methods
.method constructor <init>(LN2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN2/a$a;->b:LN2/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/facebook/imagepipeline/producers/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected f()V
    .locals 0

    .line 1
    iget-object p0, p0, LN2/a$a;->b:LN2/a;

    .line 2
    .line 3
    invoke-static {p0}, LN2/a;->w(LN2/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected g(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "throwable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LN2/a$a;->b:LN2/a;

    .line 7
    .line 8
    invoke-static {p0, p1}, LN2/a;->x(LN2/a;Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method protected h(Ljava/lang/Object;I)V
    .locals 1

    .line 1
    iget-object p0, p0, LN2/a$a;->b:LN2/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LN2/a;->B()Lcom/facebook/imagepipeline/producers/i0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, LN2/a;->E(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/b0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method protected i(F)V
    .locals 0

    .line 1
    iget-object p0, p0, LN2/a$a;->b:LN2/a;

    .line 2
    .line 3
    invoke-static {p0, p1}, LN2/a;->y(LN2/a;F)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
