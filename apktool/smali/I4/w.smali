.class public final LI4/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LD4/b;


# instance fields
.field private final a:Ljavax/inject/Provider;

.field private final b:Ljavax/inject/Provider;

.field private final c:Ljavax/inject/Provider;

.field private final d:Ljavax/inject/Provider;


# direct methods
.method public constructor <init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI4/w;->a:Ljavax/inject/Provider;

    .line 5
    .line 6
    iput-object p2, p0, LI4/w;->b:Ljavax/inject/Provider;

    .line 7
    .line 8
    iput-object p3, p0, LI4/w;->c:Ljavax/inject/Provider;

    .line 9
    .line 10
    iput-object p4, p0, LI4/w;->d:Ljavax/inject/Provider;

    .line 11
    .line 12
    return-void
.end method

.method public static a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)LI4/w;
    .locals 1

    .line 1
    new-instance v0, LI4/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LI4/w;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c(Ljava/util/concurrent/Executor;LJ4/d;LI4/x;LK4/b;)LI4/v;
    .locals 1

    .line 1
    new-instance v0, LI4/v;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LI4/v;-><init>(Ljava/util/concurrent/Executor;LJ4/d;LI4/x;LK4/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b()LI4/v;
    .locals 3

    .line 1
    iget-object v0, p0, LI4/w;->a:Ljavax/inject/Provider;

    .line 2
    .line 3
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object v1, p0, LI4/w;->b:Ljavax/inject/Provider;

    .line 10
    .line 11
    invoke-interface {v1}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LJ4/d;

    .line 16
    .line 17
    iget-object v2, p0, LI4/w;->c:Ljavax/inject/Provider;

    .line 18
    .line 19
    invoke-interface {v2}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LI4/x;

    .line 24
    .line 25
    iget-object p0, p0, LI4/w;->d:Ljavax/inject/Provider;

    .line 26
    .line 27
    invoke-interface {p0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, LK4/b;

    .line 32
    .line 33
    invoke-static {v0, v1, v2, p0}, LI4/w;->c(Ljava/util/concurrent/Executor;LJ4/d;LI4/x;LK4/b;)LI4/v;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LI4/w;->b()LI4/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
