.class Lq9/h;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LI8/l;


# direct methods
.method public constructor <init>(LI8/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq9/h;->a:LI8/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lq9/h;->a:LI8/l;

    .line 2
    .line 3
    check-cast p1, LL8/H;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lq9/i;->a(LI8/l;LL8/H;)LC9/S;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
