.class public final synthetic LI4/q;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK4/b$a;


# instance fields
.field public final synthetic a:LI4/r;

.field public final synthetic b:LB4/o;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LI4/r;LB4/o;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI4/q;->a:LI4/r;

    .line 5
    .line 6
    iput-object p2, p0, LI4/q;->b:LB4/o;

    .line 7
    .line 8
    iput-wide p3, p0, LI4/q;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final execute()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LI4/q;->a:LI4/r;

    .line 2
    .line 3
    iget-object v1, p0, LI4/q;->b:LB4/o;

    .line 4
    .line 5
    iget-wide v2, p0, LI4/q;->c:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3}, LI4/r;->g(LI4/r;LB4/o;J)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
