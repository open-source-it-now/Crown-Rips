.class public abstract LZ5/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field protected a:LZ5/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/util/List;)V
.end method

.method protected b(Ljava/util/List;)V
    .locals 0

    .line 1
    iget-object p0, p0, LZ5/c;->a:LZ5/c;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LZ5/c;->a(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public c(LZ5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ5/c;->a:LZ5/c;

    .line 2
    .line 3
    return-void
.end method
