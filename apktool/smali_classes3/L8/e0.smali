.class LL8/e0;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LL8/f0;

.field private final b:LD9/g;


# direct methods
.method public constructor <init>(LL8/f0;LD9/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL8/e0;->a:LL8/f0;

    .line 5
    .line 6
    iput-object p2, p0, LL8/e0;->b:LD9/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LL8/e0;->a:LL8/f0;

    .line 2
    .line 3
    iget-object p0, p0, LL8/e0;->b:LD9/g;

    .line 4
    .line 5
    invoke-static {v0, p0}, LL8/f0;->b(LL8/f0;LD9/g;)Lv9/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
