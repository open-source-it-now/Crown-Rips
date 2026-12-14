.class Ls5/p$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ls5/p$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls5/p;->h(Ls5/c;)Ls5/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ls5/c;


# direct methods
.method constructor <init>(Ls5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls5/p$a;->a:Ls5/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ls5/p;Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ls5/p$a;->b(Ls5/p;Ljava/lang/CharSequence;)Ls5/p$d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b(Ls5/p;Ljava/lang/CharSequence;)Ls5/p$d;
    .locals 1

    .line 1
    new-instance v0, Ls5/p$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Ls5/p$a$a;-><init>(Ls5/p$a;Ls5/p;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
