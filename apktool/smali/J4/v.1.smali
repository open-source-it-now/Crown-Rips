.class public final synthetic LJ4/v;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LJ4/M$b;


# instance fields
.field public final synthetic a:LJ4/M;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:LB4/o;


# direct methods
.method public synthetic constructor <init>(LJ4/M;Ljava/util/List;LB4/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/v;->a:LJ4/M;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/v;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/v;->c:LB4/o;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/v;->a:LJ4/M;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/v;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/v;->c:LB4/o;

    .line 6
    .line 7
    check-cast p1, Landroid/database/Cursor;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, LJ4/M;->K1(LJ4/M;Ljava/util/List;LB4/o;Landroid/database/Cursor;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
