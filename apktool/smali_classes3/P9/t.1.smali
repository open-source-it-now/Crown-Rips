.class final LP9/t;
.super LP9/G0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field public final e:LP9/p;


# direct methods
.method public constructor <init>(LP9/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/G0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP9/t;->e:LP9/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public v()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public w(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP9/t;->e:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/G0;->u()LP9/H0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1, p0}, LP9/p;->w(LP9/B0;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1, p0}, LP9/p;->L(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
