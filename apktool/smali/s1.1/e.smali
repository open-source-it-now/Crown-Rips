.class public final synthetic Ls1/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:Ls1/u$a;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/E;Ls1/u$a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/e;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput-object p2, p0, Ls1/e;->b:Ls1/u$a;

    .line 7
    .line 8
    iput-object p3, p0, Ls1/e;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls1/e;->a:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iget-object v1, p0, Ls1/e;->b:Ls1/u$a;

    .line 4
    .line 5
    iget-object p0, p0, Ls1/e;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Ls1/h;->a(Lkotlin/jvm/internal/E;Ls1/u$a;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
