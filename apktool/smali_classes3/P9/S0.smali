.class final LP9/S0;
.super LP9/G0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final e:Lo8/c;


# direct methods
.method public constructor <init>(Lo8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/G0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP9/S0;->e:Lo8/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public w(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LP9/S0;->e:Lo8/c;

    .line 2
    .line 3
    sget-object p1, Ll8/m;->b:Ll8/m$a;

    .line 4
    .line 5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    invoke-static {p1}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, p1}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
