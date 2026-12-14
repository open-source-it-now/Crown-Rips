.class public final synthetic LJ4/I;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LJ4/M$b;


# instance fields
.field public final synthetic a:LJ4/M;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LJ4/M;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/I;->a:LJ4/M;

    .line 5
    .line 6
    iput-wide p2, p0, LJ4/I;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/I;->a:LJ4/M;

    .line 2
    .line 3
    iget-wide v1, p0, LJ4/I;->b:J

    .line 4
    .line 5
    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, LJ4/M;->J1(LJ4/M;JLandroid/database/sqlite/SQLiteDatabase;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
