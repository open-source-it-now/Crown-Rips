.class final LP9/T0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final a:LP9/K;

.field private final b:LP9/n;


# direct methods
.method public constructor <init>(LP9/K;LP9/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP9/T0;->a:LP9/K;

    .line 5
    .line 6
    iput-object p2, p0, LP9/T0;->b:LP9/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LP9/T0;->b:LP9/n;

    .line 2
    .line 3
    iget-object p0, p0, LP9/T0;->a:LP9/K;

    .line 4
    .line 5
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    invoke-interface {v0, p0, v1}, LP9/n;->e(LP9/K;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
