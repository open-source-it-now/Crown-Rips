.class public LK2/n$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK2/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LM1/a;

.field public c:I

.field public d:Z

.field public final e:LK2/n$b;

.field public f:I

.field public g:I


# direct methods
.method private constructor <init>(Ljava/lang/Object;LM1/a;LK2/n$b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LK2/n$a;->a:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {p2}, LM1/a;->o(LM1/a;)LM1/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, LM1/a;

    .line 19
    .line 20
    iput-object p1, p0, LK2/n$a;->b:LM1/a;

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput p1, p0, LK2/n$a;->c:I

    .line 24
    .line 25
    iput-boolean p1, p0, LK2/n$a;->d:Z

    .line 26
    .line 27
    iput-object p3, p0, LK2/n$a;->e:LK2/n$b;

    .line 28
    .line 29
    iput p1, p0, LK2/n$a;->f:I

    .line 30
    .line 31
    iput p4, p0, LK2/n$a;->g:I

    .line 32
    .line 33
    return-void
.end method

.method public static a(Ljava/lang/Object;LM1/a;ILK2/n$b;)LK2/n$a;
    .locals 1

    .line 1
    new-instance v0, LK2/n$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p3, p2}, LK2/n$a;-><init>(Ljava/lang/Object;LM1/a;LK2/n$b;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static b(Ljava/lang/Object;LM1/a;LK2/n$b;)LK2/n$a;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-static {p0, p1, v0, p2}, LK2/n$a;->a(Ljava/lang/Object;LM1/a;ILK2/n$b;)LK2/n$a;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
