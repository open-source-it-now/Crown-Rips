.class Lg5/h$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lg5/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lg5/h;


# direct methods
.method constructor <init>(Lg5/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg5/h$a;->a:Lg5/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lg5/d;)Lg5/d;
    .locals 1

    .line 1
    instance-of v0, p1, Lg5/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Lg5/b;

    .line 7
    .line 8
    iget-object p0, p0, Lg5/h$a;->a:Lg5/h;

    .line 9
    .line 10
    invoke-static {p0}, Lg5/h;->b(Lg5/h;)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    neg-float p0, p0

    .line 15
    invoke-direct {v0, p0, p1}, Lg5/b;-><init>(FLg5/d;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
