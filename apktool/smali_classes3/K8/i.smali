.class LK8/i;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LL8/H;

.field private final b:Z


# direct methods
.method public constructor <init>(LL8/H;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK8/i;->a:LL8/H;

    .line 5
    .line 6
    iput-boolean p2, p0, LK8/i;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LK8/i;->a:LL8/H;

    .line 2
    .line 3
    iget-boolean p0, p0, LK8/i;->b:Z

    .line 4
    .line 5
    invoke-static {v0, p0}, LK8/k;->H0(LL8/H;Z)LK8/k$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
