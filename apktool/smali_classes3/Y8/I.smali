.class LY8/I;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LY8/U;

.field private final b:Lb9/n;

.field private final c:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(LY8/U;Lb9/n;Lkotlin/jvm/internal/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY8/I;->a:LY8/U;

    .line 5
    .line 6
    iput-object p2, p0, LY8/I;->b:Lb9/n;

    .line 7
    .line 8
    iput-object p3, p0, LY8/I;->c:Lkotlin/jvm/internal/E;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LY8/I;->a:LY8/U;

    .line 2
    .line 3
    iget-object v1, p0, LY8/I;->b:Lb9/n;

    .line 4
    .line 5
    iget-object p0, p0, LY8/I;->c:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LY8/U;->j(LY8/U;Lb9/n;Lkotlin/jvm/internal/E;)LB9/j;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
