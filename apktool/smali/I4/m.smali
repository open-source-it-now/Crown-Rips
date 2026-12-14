.class public final synthetic LI4/m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK4/b$a;


# instance fields
.field public final synthetic a:LI4/r;

.field public final synthetic b:Ljava/lang/Iterable;

.field public final synthetic c:LB4/o;

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(LI4/r;Ljava/lang/Iterable;LB4/o;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI4/m;->a:LI4/r;

    .line 5
    .line 6
    iput-object p2, p0, LI4/m;->b:Ljava/lang/Iterable;

    .line 7
    .line 8
    iput-object p3, p0, LI4/m;->c:LB4/o;

    .line 9
    .line 10
    iput-wide p4, p0, LI4/m;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final execute()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LI4/m;->a:LI4/r;

    .line 2
    .line 3
    iget-object v1, p0, LI4/m;->b:Ljava/lang/Iterable;

    .line 4
    .line 5
    iget-object v2, p0, LI4/m;->c:LB4/o;

    .line 6
    .line 7
    iget-wide v3, p0, LI4/m;->d:J

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, v4}, LI4/r;->b(LI4/r;Ljava/lang/Iterable;LB4/o;J)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
