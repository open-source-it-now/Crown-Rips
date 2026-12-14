.class public final synthetic Lq0/z;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;

.field public final synthetic b:Lq0/A;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Runnable;Lq0/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/z;->a:Ljava/lang/Runnable;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/z;->b:Lq0/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/z;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    iget-object p0, p0, Lq0/z;->b:Lq0/A;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lq0/A;->a(Ljava/lang/Runnable;Lq0/A;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
