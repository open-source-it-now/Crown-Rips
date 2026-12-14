.class public final Lcom/facebook/react/views/debuggingoverlay/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:I

.field private final b:Landroid/graphics/RectF;

.field private final c:I


# direct methods
.method public constructor <init>(ILandroid/graphics/RectF;I)V
    .locals 1

    .line 1
    const-string v0, "rectangle"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/facebook/react/views/debuggingoverlay/c;->a:I

    .line 10
    .line 11
    iput-object p2, p0, Lcom/facebook/react/views/debuggingoverlay/c;->b:Landroid/graphics/RectF;

    .line 12
    .line 13
    iput p3, p0, Lcom/facebook/react/views/debuggingoverlay/c;->c:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/react/views/debuggingoverlay/c;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final b()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/react/views/debuggingoverlay/c;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final c()Landroid/graphics/RectF;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/views/debuggingoverlay/c;->b:Landroid/graphics/RectF;

    .line 2
    .line 3
    return-object p0
.end method
