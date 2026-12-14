.class LM8/m;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Lk9/c;


# direct methods
.method public constructor <init>(Lk9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM8/m;->a:Lk9/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/m;->a:Lk9/c;

    .line 2
    .line 3
    check-cast p1, LM8/h;

    .line 4
    .line 5
    invoke-static {p0, p1}, LM8/o;->a(Lk9/c;LM8/h;)LM8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
