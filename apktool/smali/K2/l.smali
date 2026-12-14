.class public LK2/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK2/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LI1/n;LL1/d;LK2/x$a;ZZLK2/n$b;)LK2/n;
    .locals 7

    .line 1
    new-instance v1, LK2/l$a;

    .line 2
    .line 3
    invoke-direct {v1, p0}, LK2/l$a;-><init>(LK2/l;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LK2/w;

    .line 7
    .line 8
    move-object v3, p1

    .line 9
    move-object v2, p3

    .line 10
    move v5, p4

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-direct/range {v0 .. v6}, LK2/w;-><init>(LK2/D;LK2/x$a;LI1/n;LK2/n$b;ZZ)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LL1/d;->a(LL1/c;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
