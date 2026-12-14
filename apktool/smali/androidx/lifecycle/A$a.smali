.class final Landroidx/lifecycle/A$a;
.super Lkotlin/jvm/internal/o;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/A;-><init>(Landroidx/savedstate/a;Landroidx/lifecycle/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/lifecycle/J;


# direct methods
.method constructor <init>(Landroidx/lifecycle/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/A$a;->a:Landroidx/lifecycle/J;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/o;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Landroidx/lifecycle/B;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/A$a;->a:Landroidx/lifecycle/J;

    .line 2
    .line 3
    invoke-static {p0}, Landroidx/lifecycle/z;->e(Landroidx/lifecycle/J;)Landroidx/lifecycle/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/A$a;->a()Landroidx/lifecycle/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
