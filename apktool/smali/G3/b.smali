.class public final LG3/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/fabric/mounting/mountitems/MountItem;


# instance fields
.field private final a:I

.field private final b:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LG3/b;->a:I

    .line 5
    .line 6
    iput p2, p0, LG3/b;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public execute(LF3/h;)V
    .locals 1

    .line 1
    const-string v0, "mountingManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LG3/b;->a:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LF3/h;->e(I)LF3/m;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget p0, p0, LG3/b;->b:I

    .line 16
    .line 17
    invoke-virtual {p1, p0}, LF3/m;->n(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public getSurfaceId()I
    .locals 0

    .line 1
    iget p0, p0, LG3/b;->a:I

    .line 2
    .line 3
    return p0
.end method
