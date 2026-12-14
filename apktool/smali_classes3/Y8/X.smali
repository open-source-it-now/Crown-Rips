.class LY8/X;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Lk9/f;


# direct methods
.method public constructor <init>(Lk9/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY8/X;->a:Lk9/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LY8/X;->a:Lk9/f;

    .line 2
    .line 3
    check-cast p1, Lv9/k;

    .line 4
    .line 5
    invoke-static {p0, p1}, LY8/a0;->i0(Lk9/f;Lv9/k;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
