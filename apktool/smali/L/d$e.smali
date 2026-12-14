.class LL/d$e;
.super LL/d$d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
.end annotation


# instance fields
.field private final b:Z


# direct methods
.method constructor <init>(LL/d$c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LL/d$d;-><init>(LL/d$c;)V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, LL/d$e;->b:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LL/d$e;->b:Z

    .line 2
    .line 3
    return p0
.end method
