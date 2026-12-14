.class public final synthetic Lp2/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lp2/g;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lp2/g;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp2/f;->a:Lp2/g;

    .line 5
    .line 6
    iput p2, p0, Lp2/f;->b:I

    .line 7
    .line 8
    iput p3, p0, Lp2/f;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp2/f;->a:Lp2/g;

    .line 2
    .line 3
    iget v1, p0, Lp2/f;->b:I

    .line 4
    .line 5
    iget p0, p0, Lp2/f;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lp2/g;->d(Lp2/g;II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
