.class public final Lk5/v;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ll5/f;


# instance fields
.field private final a:Ll5/f;

.field private final b:Ll5/f;


# direct methods
.method public constructor <init>(Ll5/f;Ll5/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk5/v;->a:Ll5/f;

    .line 5
    .line 6
    iput-object p2, p0, Lk5/v;->b:Ll5/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final bridge synthetic zza()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lk5/v;->a:Ll5/f;

    .line 2
    .line 3
    check-cast v0, Lk5/p;

    .line 4
    .line 5
    invoke-virtual {v0}, Lk5/p;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lk5/v;->b:Ll5/f;

    .line 10
    .line 11
    invoke-interface {p0}, Ll5/f;->zza()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v1, Lk5/u;

    .line 16
    .line 17
    check-cast p0, Lk5/w;

    .line 18
    .line 19
    invoke-direct {v1, v0, p0}, Lk5/u;-><init>(Landroid/content/Context;Lk5/w;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method
