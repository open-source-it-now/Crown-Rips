.class final Li9/a$e$c$a;
.super Lm9/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li9/a$e$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic c(Lm9/e;Lm9/g;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Li9/a$e$c$a;->j(Lm9/e;Lm9/g;)Li9/a$e$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public j(Lm9/e;Lm9/g;)Li9/a$e$c;
    .locals 1

    .line 1
    new-instance p0, Li9/a$e$c;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Li9/a$e$c;-><init>(Lm9/e;Lm9/g;Li9/a$a;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method
