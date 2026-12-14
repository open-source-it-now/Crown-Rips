.class public final Lk5/m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ll5/f;


# instance fields
.field private final a:Ll5/f;

.field private final b:Ll5/f;

.field private final c:Ll5/f;


# direct methods
.method public constructor <init>(Ll5/f;Ll5/f;Ll5/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk5/m;->a:Ll5/f;

    .line 5
    .line 6
    iput-object p2, p0, Lk5/m;->b:Ll5/f;

    .line 7
    .line 8
    iput-object p3, p0, Lk5/m;->c:Ll5/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final bridge synthetic zza()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lk5/m;->a:Ll5/f;

    .line 2
    .line 3
    invoke-interface {v0}, Ll5/f;->zza()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lk5/m;->b:Ll5/f;

    .line 8
    .line 9
    invoke-interface {v1}, Ll5/f;->zza()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lk5/i;

    .line 14
    .line 15
    iget-object p0, p0, Lk5/m;->c:Ll5/f;

    .line 16
    .line 17
    check-cast p0, Lk5/p;

    .line 18
    .line 19
    invoke-virtual {p0}, Lk5/p;->a()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance v2, Lk5/l;

    .line 24
    .line 25
    check-cast v0, Lk5/u;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1, p0}, Lk5/l;-><init>(Lk5/u;Lk5/i;Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    return-object v2
.end method
