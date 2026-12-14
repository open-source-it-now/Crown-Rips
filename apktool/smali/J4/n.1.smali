.class public final synthetic LJ4/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LJ4/M$b;


# instance fields
.field public final synthetic a:LJ4/M;

.field public final synthetic b:LB4/o;


# direct methods
.method public synthetic constructor <init>(LJ4/M;LB4/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/n;->a:LJ4/M;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/n;->b:LB4/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/n;->a:LJ4/M;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/n;->b:LB4/o;

    .line 4
    .line 5
    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, LJ4/M;->U(LJ4/M;LB4/o;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
