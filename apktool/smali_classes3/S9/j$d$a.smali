.class public final LS9/j$d$a;
.super Lkotlin/coroutines/jvm/internal/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/j$d;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field synthetic b:Ljava/lang/Object;

.field c:I

.field final synthetic d:LS9/j$d;

.field e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LS9/j$d;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/j$d$a;->d:LS9/j$d;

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
    iput-object p1, p0, LS9/j$d$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LS9/j$d$a;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LS9/j$d$a;->c:I

    .line 9
    .line 10
    iget-object p1, p0, LS9/j$d$a;->d:LS9/j$d;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LS9/j$d;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
