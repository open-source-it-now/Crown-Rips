.class public final synthetic LH4/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK4/b$a;


# instance fields
.field public final synthetic a:LH4/c;

.field public final synthetic b:LB4/o;

.field public final synthetic c:LB4/i;


# direct methods
.method public synthetic constructor <init>(LH4/c;LB4/o;LB4/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH4/b;->a:LH4/c;

    .line 5
    .line 6
    iput-object p2, p0, LH4/b;->b:LB4/o;

    .line 7
    .line 8
    iput-object p3, p0, LH4/b;->c:LB4/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final execute()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LH4/b;->a:LH4/c;

    .line 2
    .line 3
    iget-object v1, p0, LH4/b;->b:LB4/o;

    .line 4
    .line 5
    iget-object p0, p0, LH4/b;->c:LB4/i;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LH4/c;->b(LH4/c;LB4/o;LB4/i;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
