.class public final synthetic Le3/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroidx/activity/result/b;


# instance fields
.field public final synthetic a:Lcom/facebook/r;

.field public final synthetic b:I

.field public final synthetic c:Lkotlin/jvm/internal/E;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/r;ILkotlin/jvm/internal/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le3/i;->a:Lcom/facebook/r;

    .line 5
    .line 6
    iput p2, p0, Le3/i;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Le3/i;->c:Lkotlin/jvm/internal/E;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Le3/i;->a:Lcom/facebook/r;

    .line 2
    .line 3
    iget v1, p0, Le3/i;->b:I

    .line 4
    .line 5
    iget-object p0, p0, Le3/i;->c:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    check-cast p1, Landroid/util/Pair;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Le3/j;->a(Lcom/facebook/r;ILkotlin/jvm/internal/E;Landroid/util/Pair;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
