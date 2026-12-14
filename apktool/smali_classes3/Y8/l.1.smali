.class LY8/l;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LY8/n;


# direct methods
.method public constructor <init>(LY8/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY8/l;->a:LY8/n;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LY8/l;->a:LY8/n;

    .line 2
    .line 3
    check-cast p1, LD9/g;

    .line 4
    .line 5
    invoke-static {p0, p1}, LY8/n;->L0(LY8/n;LD9/g;)LY8/z;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
