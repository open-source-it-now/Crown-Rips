.class public final Lk5/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ll5/f;


# instance fields
.field private final a:Ll5/f;


# direct methods
.method public constructor <init>(Ll5/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk5/j;->a:Ll5/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic zza()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lk5/j;->a:Ll5/f;

    .line 2
    .line 3
    check-cast p0, Lk5/p;

    .line 4
    .line 5
    invoke-virtual {p0}, Lk5/p;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Lk5/i;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lk5/i;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
