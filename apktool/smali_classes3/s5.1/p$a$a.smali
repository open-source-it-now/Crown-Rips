.class Ls5/p$a$a;
.super Ls5/p$d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls5/p$a;->b(Ls5/p;Ljava/lang/CharSequence;)Ls5/p$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic n:Ls5/p$a;


# direct methods
.method constructor <init>(Ls5/p$a;Ls5/p;Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls5/p$a$a;->n:Ls5/p$a;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Ls5/p$d;-><init>(Ls5/p;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method f(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    return p1
.end method

.method g(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Ls5/p$a$a;->n:Ls5/p$a;

    .line 2
    .line 3
    iget-object v0, v0, Ls5/p$a;->a:Ls5/c;

    .line 4
    .line 5
    iget-object p0, p0, Ls5/p$d;->c:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1}, Ls5/c;->b(Ljava/lang/CharSequence;I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
