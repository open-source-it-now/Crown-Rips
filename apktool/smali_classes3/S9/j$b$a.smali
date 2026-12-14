.class final LS9/j$b$a;
.super Lkotlin/coroutines/jvm/internal/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/j$b;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:LS9/j$b;

.field e:I


# direct methods
.method constructor <init>(LS9/j$b;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/j$b$a;->d:LS9/j$b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/d;-><init>(Lo8/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LS9/j$b$a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LS9/j$b$a;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LS9/j$b$a;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LS9/j$b$a;->d:LS9/j$b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LS9/j$b;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
