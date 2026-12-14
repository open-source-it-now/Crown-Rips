.class public final synthetic LK2/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LB1/j;


# instance fields
.field public final synthetic a:LR2/k;

.field public final synthetic b:LK2/j;


# direct methods
.method public synthetic constructor <init>(LR2/k;LK2/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK2/i;->a:LR2/k;

    .line 5
    .line 6
    iput-object p2, p0, LK2/i;->b:LK2/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/io/OutputStream;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK2/i;->a:LR2/k;

    .line 2
    .line 3
    iget-object p0, p0, LK2/i;->b:LK2/j;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, LK2/j;->a(LR2/k;LK2/j;Ljava/io/OutputStream;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
