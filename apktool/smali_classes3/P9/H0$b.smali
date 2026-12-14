.class final LP9/H0$b;
.super LP9/G0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP9/H0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final e:LP9/H0;

.field private final f:LP9/H0$c;

.field private final i:LP9/v;

.field private final n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LP9/H0;LP9/H0$c;LP9/v;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/G0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP9/H0$b;->e:LP9/H0;

    .line 5
    .line 6
    iput-object p2, p0, LP9/H0$b;->f:LP9/H0$c;

    .line 7
    .line 8
    iput-object p3, p0, LP9/H0$b;->i:LP9/v;

    .line 9
    .line 10
    iput-object p4, p0, LP9/H0$b;->n:Ljava/lang/Object;

    .line 11
    .line 12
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
    .locals 2

    .line 1
    iget-object p1, p0, LP9/H0$b;->e:LP9/H0;

    .line 2
    .line 3
    iget-object v0, p0, LP9/H0$b;->f:LP9/H0$c;

    .line 4
    .line 5
    iget-object v1, p0, LP9/H0$b;->i:LP9/v;

    .line 6
    .line 7
    iget-object p0, p0, LP9/H0$b;->n:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v0, v1, p0}, LP9/H0;->q(LP9/H0;LP9/H0$c;LP9/v;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
