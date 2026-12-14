.class final Lo9/o$g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo9/o;->p(LL8/b;Ljava/util/Queue;Lo9/n;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Lo9/n;

.field final synthetic b:LL8/b;


# direct methods
.method constructor <init>(Lo9/n;LL8/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo9/o$g;->a:Lo9/n;

    .line 2
    .line 3
    iput-object p2, p0, Lo9/o$g;->b:LL8/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LL8/b;)Lkotlin/Unit;
    .locals 1

    .line 1
    iget-object v0, p0, Lo9/o$g;->a:Lo9/n;

    .line 2
    .line 3
    iget-object p0, p0, Lo9/o$g;->b:LL8/b;

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1}, Lo9/n;->b(LL8/b;LL8/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL8/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo9/o$g;->a(LL8/b;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
