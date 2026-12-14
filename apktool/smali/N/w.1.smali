.class public final synthetic LN/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroidx/lifecycle/i;


# instance fields
.field public final synthetic a:LN/x;

.field public final synthetic b:LN/z;


# direct methods
.method public synthetic constructor <init>(LN/x;LN/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN/w;->a:LN/x;

    .line 5
    .line 6
    iput-object p2, p0, LN/w;->b:LN/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN/w;->a:LN/x;

    .line 2
    .line 3
    iget-object p0, p0, LN/w;->b:LN/z;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, LN/x;->b(LN/x;LN/z;Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
