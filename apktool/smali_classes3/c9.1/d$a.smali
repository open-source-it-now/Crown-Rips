.class final Lc9/d$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc9/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:LG9/i;

.field private final b:LU8/E;

.field private final c:LG9/q;


# direct methods
.method public constructor <init>(LG9/i;LU8/E;LG9/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc9/d$a;->a:LG9/i;

    .line 5
    .line 6
    iput-object p2, p0, Lc9/d$a;->b:LU8/E;

    .line 7
    .line 8
    iput-object p3, p0, Lc9/d$a;->c:LG9/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()LU8/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/d$a;->b:LU8/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LG9/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/d$a;->a:LG9/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()LG9/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/d$a;->c:LG9/q;

    .line 2
    .line 3
    return-object p0
.end method
