.class final Lcom/facebook/react/views/text/o$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/views/text/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/text/Layout;

.field private final b:I

.field private final c:I


# direct methods
.method public constructor <init>(Landroid/text/Layout;II)V
    .locals 1

    .line 1
    const-string v0, "layout"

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
    iput-object p1, p0, Lcom/facebook/react/views/text/o$b;->a:Landroid/text/Layout;

    .line 10
    .line 11
    iput p2, p0, Lcom/facebook/react/views/text/o$b;->b:I

    .line 12
    .line 13
    iput p3, p0, Lcom/facebook/react/views/text/o$b;->c:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/react/views/text/o$b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final b()Landroid/text/Layout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/views/text/o$b;->a:Landroid/text/Layout;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/react/views/text/o$b;->b:I

    .line 2
    .line 3
    return p0
.end method
