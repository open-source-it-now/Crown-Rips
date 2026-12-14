.class LK2/l$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK2/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/l;->a(LI1/n;LL1/d;LK2/x$a;ZZLK2/n$b;)LK2/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LK2/l;


# direct methods
.method constructor <init>(LK2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/l$a;->a:LK2/l;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LR2/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK2/l$a;->b(LR2/e;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public b(LR2/e;)I
    .locals 0

    .line 1
    invoke-interface {p1}, LR2/e;->y()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
